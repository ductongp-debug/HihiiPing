package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/ShareActionProvider;
public class ShareActionProvider extends androidx.core.view.ActionProvider {

    // --- Static Fields ---
    private static final int DEFAULT_INITIAL_ACTIVITY_COUNT;
    public static java.lang.String DEFAULT_SHARE_HISTORY_FILE_NAME;

    // --- Instance Fields ---
    final android.content.Context mContext;
    private int mMaxShownActivityCount;
    private androidx.appcompat.widget.ActivityChooserModel$OnChooseActivityListener mOnChooseActivityListener;
    private final androidx.appcompat.widget.ShareActionProvider$ShareMenuItemOnMenuItemClickListener mOnMenuItemClickListener;
     androidx.appcompat.widget.ShareActionProvider$OnShareTargetSelectedListener mOnShareTargetSelectedListener;
     java.lang.String mShareHistoryFileName;

    static {
        v0 = "share_history.xml";
        androidx.appcompat.widget.ShareActionProvider.DEFAULT_SHARE_HISTORY_FILE_NAME = v0; // static java.lang.String
        return;
    }

    public void ShareActionProvider(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new androidx.core.view.ActionProvider(v2); */ androidx.core.view.ActionProvider.<init>(v1, v2);
        v0 = 4;
        v1.mMaxShownActivityCount = v0; // int
        v0 = new androidx.appcompat.widget.ShareActionProvider$ShareMenuItemOnMenuItemClickListener();
        v0 = /* new androidx.appcompat.widget.ShareActionProvider$ShareMenuItemOnMenuItemClickListener(v1); */ androidx.appcompat.widget.ShareActionProvider$ShareMenuItemOnMenuItemClickListener.<init>(v0, v1);
        v1.mOnMenuItemClickListener = v0; // androidx.appcompat.widget.ShareActionProvider$ShareMenuItemOnMenuItemClickListener
        v0 = "share_history.xml";
        v1.mShareHistoryFileName = v0; // java.lang.String
        v1.mContext = v2; // android.content.Context
        return;
    }

    private void setActivityChooserPolicyIfNeeded() {
        v2 = this;
        v0 = v2.mOnShareTargetSelectedListener; // androidx.appcompat.widget.ShareActionProvider$OnShareTargetSelectedListener
        if (v0 != null) goto L_000e;
        return;
        v0 = v2.mOnChooseActivityListener; // androidx.appcompat.widget.ActivityChooserModel$OnChooseActivityListener
        if (v0 != null) goto L_0024;
        v0 = new androidx.appcompat.widget.ShareActionProvider$ShareActivityChooserModelPolicy();
        v0 = /* new androidx.appcompat.widget.ShareActionProvider$ShareActivityChooserModelPolicy(v2); */ androidx.appcompat.widget.ShareActionProvider$ShareActivityChooserModelPolicy.<init>(v0, v2);
        v2.mOnChooseActivityListener = v0; // androidx.appcompat.widget.ActivityChooserModel$OnChooseActivityListener
        v0 = v2.mContext; // android.content.Context
        v1 = v2.mShareHistoryFileName; // java.lang.String
        // static: androidx.appcompat.widget.ActivityChooserModel.get -> androidx.appcompat.widget.ActivityChooserModel
        result = androidx.appcompat.widget.ActivityChooserModel.get(v0, v1);
        v0 = result;
        v1 = v2.mOnChooseActivityListener; // androidx.appcompat.widget.ActivityChooserModel$OnChooseActivityListener
        androidx.appcompat.widget.ActivityChooserModel.setOnChooseActivityListener(v0, v1);
        return;
    }

    public void setRecycledViewPool(androidx.recyclerview.widget.RecyclerView$RecycledViewPool p0) {
        v1 = this;
        v0 = 1;
        return v0;
    }

    public void setViewCacheExtension(androidx.recyclerview.widget.RecyclerView$ViewCacheExtension p0) {
        v5 = this;
        v0 = new androidx.appcompat.widget.ActivityChooserView();
        v1 = v5.mContext; // android.content.Context
        v0 = /* new androidx.appcompat.widget.ActivityChooserView(v1); */ androidx.appcompat.widget.ActivityChooserView.<init>(v0, v1);
        // virtual: androidx.appcompat.widget.ActivityChooserView.isInEditMode -> boolean
        result = androidx.appcompat.widget.ActivityChooserView.isInEditMode(v0);
        v1 = result;
        if (v1 != null) goto L_0034;
        v1 = v5.mContext; // android.content.Context
        v2 = v5.mShareHistoryFileName; // java.lang.String
        // static: androidx.appcompat.widget.ActivityChooserModel.get -> androidx.appcompat.widget.ActivityChooserModel
        result = androidx.appcompat.widget.ActivityChooserModel.get(v1, v2);
        v1 = result;
        androidx.appcompat.widget.ActivityChooserView.setActivityChooserModel(v0, v1);
        v1 = new android.util.TypedValue();
        v1 = /* new android.util.TypedValue(); */ android.util.TypedValue.<init>(v1);
        v2 = v5.mContext; // android.content.Context
        // virtual: android.content.Context.getTheme -> android.content.res.Resources$Theme
        result = android.content.Context.getTheme(v2);
        v2 = result;
        v3 = androidx.appcompat.R$attr.actionModeShareDrawable; // static int
        v4 = 1;
        // virtual: android.content.res.Resources$Theme.resolveAttribute -> boolean
        result = android.content.res.Resources$Theme.resolveAttribute(v2, v3, v1, v4);
        v2 = v5.mContext; // android.content.Context
        v3 = v1.resourceId; // int
        // static: androidx.appcompat.content.res.AppCompatResources.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.content.res.AppCompatResources.getDrawable(v2, v3);
        v2 = result;
        androidx.appcompat.widget.ActivityChooserView.setExpandActivityOverflowButtonDrawable(v0, v2);
        androidx.appcompat.widget.ActivityChooserView.setProvider(v0, v5);
        v3 = androidx.appcompat.R$string.abc_shareactionprovider_share_with_application; // static int
        androidx.appcompat.widget.ActivityChooserView.setDefaultActionButtonContentDescription(v0, v3);
        v3 = androidx.appcompat.R$string.abc_shareactionprovider_share_with; // static int
        androidx.appcompat.widget.ActivityChooserView.setExpandActivityOverflowButtonContentDescription(v0, v3);
        return v0;
    }

    public void setViewCacheSize(int p0) {
        v10 = this;
        v11 = p0;
        android.view.SubMenu.clear(v11);
        v0 = v10.mContext; // android.content.Context
        v1 = v10.mShareHistoryFileName; // java.lang.String
        // static: androidx.appcompat.widget.ActivityChooserModel.get -> androidx.appcompat.widget.ActivityChooserModel
        result = androidx.appcompat.widget.ActivityChooserModel.get(v0, v1);
        v0 = result;
        v1 = v10.mContext; // android.content.Context
        // virtual: android.content.Context.getPackageManager -> android.content.pm.PackageManager
        result = android.content.Context.getPackageManager(v1);
        v1 = result;
        // virtual: androidx.appcompat.widget.ActivityChooserModel.getActivityCount -> int
        result = androidx.appcompat.widget.ActivityChooserModel.getActivityCount(v0);
        v2 = result;
        v3 = v10.mMaxShownActivityCount; // int
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v2, v3);
        v3 = result;
        v4 = 0;
        v5 = 0;
        if (v4 >= v3) goto L_007e;
        // virtual: androidx.appcompat.widget.ActivityChooserModel.getActivity -> android.content.pm.ResolveInfo
        result = androidx.appcompat.widget.ActivityChooserModel.getActivity(v0, v4);
        v6 = result;
        // virtual: android.content.pm.ResolveInfo.loadLabel -> java.lang.CharSequence
        result = android.content.pm.ResolveInfo.loadLabel(v6, v1);
        v7 = result;
        // interface: android.view.SubMenu.add -> android.view.MenuItem
        result = android.view.SubMenu.add(v11, v5, v4, v4, v7);
        v5 = result;
        // virtual: android.content.pm.ResolveInfo.loadIcon -> android.graphics.drawable.Drawable
        result = android.content.pm.ResolveInfo.loadIcon(v6, v1);
        v7 = result;
        // interface: android.view.MenuItem.setIcon -> android.view.MenuItem
        result = android.view.MenuItem.setIcon(v5, v7);
        v5 = result;
        v7 = v10.mOnMenuItemClickListener; // androidx.appcompat.widget.ShareActionProvider$ShareMenuItemOnMenuItemClickListener
        // interface: android.view.MenuItem.setOnMenuItemClickListener -> android.view.MenuItem
        result = android.view.MenuItem.setOnMenuItemClickListener(v5, v7);
        v4 = v4 + 1;
        goto L_0040;
        if (v3 >= v2) goto L_00d8;
        v4 = v10.mContext; // android.content.Context
        v6 = androidx.appcompat.R$string.abc_activity_chooser_view_see_all; // static int
        // virtual: android.content.Context.getString -> java.lang.String
        result = android.content.Context.getString(v4, v6);
        v4 = result;
        // interface: android.view.SubMenu.addSubMenu -> android.view.SubMenu
        result = android.view.SubMenu.addSubMenu(v11, v5, v3, v3, v4);
        v4 = result;
        v6 = 0;
        if (v6 >= v2) goto L_00d8;
        // virtual: androidx.appcompat.widget.ActivityChooserModel.getActivity -> android.content.pm.ResolveInfo
        result = androidx.appcompat.widget.ActivityChooserModel.getActivity(v0, v6);
        v7 = result;
        // virtual: android.content.pm.ResolveInfo.loadLabel -> java.lang.CharSequence
        result = android.content.pm.ResolveInfo.loadLabel(v7, v1);
        v8 = result;
        // interface: android.view.SubMenu.add -> android.view.MenuItem
        result = android.view.SubMenu.add(v4, v5, v6, v6, v8);
        v8 = result;
        // virtual: android.content.pm.ResolveInfo.loadIcon -> android.graphics.drawable.Drawable
        result = android.content.pm.ResolveInfo.loadIcon(v7, v1);
        v9 = result;
        // interface: android.view.MenuItem.setIcon -> android.view.MenuItem
        result = android.view.MenuItem.setIcon(v8, v9);
        v8 = result;
        v9 = v10.mOnMenuItemClickListener; // androidx.appcompat.widget.ShareActionProvider$ShareMenuItemOnMenuItemClickListener
        // interface: android.view.MenuItem.setOnMenuItemClickListener -> android.view.MenuItem
        result = android.view.MenuItem.setOnMenuItemClickListener(v8, v9);
        v6 = v6 + 1;
        goto L_009c;
        return;
    }

    public androidx.recyclerview.widget.RecyclerView$ViewHolder tryGetViewHolderForPositionByDeadline(int p0, boolean p1, long p2) {
        v0 = this;
        v1 = p0;
        v0.mOnShareTargetSelectedListener = v1; // androidx.appcompat.widget.ShareActionProvider$OnShareTargetSelectedListener
        androidx.appcompat.widget.ShareActionProvider.setActivityChooserPolicyIfNeeded(v0);
        return;
    }

    public void unscrapView(androidx.recyclerview.widget.RecyclerView$ViewHolder p0) {
        v0 = this;
        v1 = p0;
        v0.mShareHistoryFileName = v1; // java.lang.String
        androidx.appcompat.widget.ShareActionProvider.setActivityChooserPolicyIfNeeded(v0);
        return;
    }

    public void updateViewCacheSize() {
        v2 = this;
        v3 = v8;
        if (v3 == null) goto L_003e;
        // virtual: android.content.Intent.getAction -> java.lang.String
        result = android.content.Intent.getAction(v3);
        v0 = result;
        v1 = "android.intent.action.SEND";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v1, v0);
        v1 = result;
        if (v1 != null) goto L_0038;
        v1 = "android.intent.action.SEND_MULTIPLE";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v1, v0);
        v1 = result;
        if (v1 == null) goto L_003e;
        androidx.appcompat.widget.ShareActionProvider.updateIntent(v2, v3);
        v0 = v2.mContext; // android.content.Context
        v1 = v2.mShareHistoryFileName; // java.lang.String
        // static: androidx.appcompat.widget.ActivityChooserModel.get -> androidx.appcompat.widget.ActivityChooserModel
        result = androidx.appcompat.widget.ActivityChooserModel.get(v0, v1);
        v0 = result;
        androidx.appcompat.widget.ActivityChooserModel.setIntent(v0, v3);
        return;
    }

     boolean validateViewHolderForOffsetPosition(androidx.recyclerview.widget.RecyclerView$ViewHolder p0) {
        v2 = this;
        v3 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0020;
        v0 = 4.092601131822876e-34f; // 0x08080000
        // virtual: android.content.Intent.addFlags -> android.content.Intent
        result = android.content.Intent.addFlags(v3, v0);
        goto L_002a;
        v0 = 7.346839692639297e-40f; // 0x00080000
        // virtual: android.content.Intent.addFlags -> android.content.Intent
        result = android.content.Intent.addFlags(v3, v0);
        return;
    }

}
