package androidx.appcompat.view.menu;

// Decompiled from: Landroidx/appcompat/view/menu/ListMenuItemView;
public class ListMenuItemView extends android.widget.LinearLayout implements androidx.appcompat.view.menu.MenuView$ItemView, android.widget.AbsListView$SelectionBoundsAdjuster {

    // --- Static Fields ---
    private static java.lang.String TAG;

    // --- Instance Fields ---
    private android.graphics.drawable.Drawable mBackground;
    private android.widget.CheckBox mCheckBox;
    private android.widget.LinearLayout mContent;
    private boolean mForceShowIcon;
    private android.widget.ImageView mGroupDivider;
    private boolean mHasListDivider;
    private android.widget.ImageView mIconView;
    private android.view.LayoutInflater mInflater;
    private androidx.appcompat.view.menu.MenuItemImpl mItemData;
    private int mMenuType;
    private boolean mPreserveIconSpacing;
    private android.widget.RadioButton mRadioButton;
    private android.widget.TextView mShortcutView;
    private android.graphics.drawable.Drawable mSubMenuArrow;
    private android.widget.ImageView mSubMenuArrowView;
    private int mTextAppearance;
    private android.content.Context mTextAppearanceContext;
    private android.widget.TextView mTitleView;

    static {
        v0 = "ListMenuItemView";
        androidx.appcompat.view.menu.ListMenuItemView.TAG = v0; // static java.lang.String
        return;
    }

    public void ListMenuItemView(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = androidx.appcompat.R$attr.listMenuViewStyle; // static int
        v1 = /* new androidx.appcompat.view.menu.ListMenuItemView(v2, v3, v0); */ androidx.appcompat.view.menu.ListMenuItemView.<init>(v1, v2, v3, v0);
        return;
    }

    public void ListMenuItemView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v6 = /* new android.widget.LinearLayout(v7, v8); */ android.widget.LinearLayout.<init>(v6, v7, v8);
        // virtual: androidx.appcompat.view.menu.ListMenuItemView.getContext -> android.content.Context
        result = androidx.appcompat.view.menu.ListMenuItemView.getContext(v6);
        v0 = result;
        v1 = androidx.appcompat.R$styleable.MenuView; // static int[]
        v2 = 0;
        // static: androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes -> androidx.appcompat.widget.TintTypedArray
        result = androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(v0, v8, v1, v9, v2);
        v0 = result;
        v1 = androidx.appcompat.R$styleable.MenuView_android_itemBackground; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.TintTypedArray.getDrawable(v0, v1);
        v1 = result;
        v6.mBackground = v1; // android.graphics.drawable.Drawable
        v1 = androidx.appcompat.R$styleable.MenuView_android_itemTextAppearance; // static int
        v3 = -1;
        // virtual: androidx.appcompat.widget.TintTypedArray.getResourceId -> int
        result = androidx.appcompat.widget.TintTypedArray.getResourceId(v0, v1, v3);
        v1 = result;
        v6.mTextAppearance = v1; // int
        v1 = androidx.appcompat.R$styleable.MenuView_preserveIconSpacing; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getBoolean -> boolean
        result = androidx.appcompat.widget.TintTypedArray.getBoolean(v0, v1, v2);
        v1 = result;
        v6.mPreserveIconSpacing = v1; // boolean
        v6.mTextAppearanceContext = v7; // android.content.Context
        v1 = androidx.appcompat.R$styleable.MenuView_subMenuArrow; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.TintTypedArray.getDrawable(v0, v1);
        v1 = result;
        v6.mSubMenuArrow = v1; // android.graphics.drawable.Drawable
        // virtual: android.content.Context.getTheme -> android.content.res.Resources$Theme
        result = android.content.Context.getTheme(v7);
        v1 = result;
        v3 = 1;
        v3 = new int[v3];
        v4 = 16843049;
        v0[v3] = v4;
        v4 = androidx.appcompat.R$attr.dropDownListViewStyle; // static int
        v5 = 0;
        // virtual: android.content.res.Resources$Theme.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.res.Resources$Theme.obtainStyledAttributes(v1, v5, v3, v4, v2);
        v1 = result;
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v1, v2);
        v2 = result;
        v6.mHasListDivider = v2; // boolean
        androidx.appcompat.widget.TintTypedArray.recycle(v0);
        android.content.res.TypedArray.recycle(v1);
        return;
    }

    private void addContentView(android.view.View p0) {
        v1 = this;
        v2 = p0;
        v0 = -1;
        androidx.appcompat.view.menu.ListMenuItemView.addContentView(v1, v2, v0);
        return;
    }

    private void addContentView(android.view.View p0, int p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = v1.mContent; // android.widget.LinearLayout
        if (v0 == null) goto L_001c;
        android.widget.LinearLayout.addView(v0, v2, v3);
        goto L_0022;
        androidx.appcompat.view.menu.ListMenuItemView.addView(v1, v2, v3);
        return;
    }

    private android.view.LayoutInflater getInflater() {
        v1 = this;
        v0 = v1.mInflater; // android.view.LayoutInflater
        if (v0 != null) goto L_0020;
        // virtual: androidx.appcompat.view.menu.ListMenuItemView.getContext -> android.content.Context
        result = androidx.appcompat.view.menu.ListMenuItemView.getContext(v1);
        v0 = result;
        // static: android.view.LayoutInflater.from -> android.view.LayoutInflater
        result = android.view.LayoutInflater.from(v0);
        v0 = result;
        v1.mInflater = v0; // android.view.LayoutInflater
        v0 = v1.mInflater; // android.view.LayoutInflater
        return v0;
    }

    private void insertCheckBox() {
        v3 = this;
        // direct: androidx.appcompat.view.menu.ListMenuItemView.getInflater -> android.view.LayoutInflater
        result = androidx.appcompat.view.menu.ListMenuItemView.getInflater(v3);
        v0 = result;
        v1 = androidx.appcompat.R$layout.abc_list_menu_item_checkbox; // static int
        v2 = 0;
        // virtual: android.view.LayoutInflater.inflate -> android.view.View
        result = android.view.LayoutInflater.inflate(v0, v1, v3, v2);
        v1 = result;
        v1 = (android.widget.CheckBox) v0;
        v3.mCheckBox = v1; // android.widget.CheckBox
        androidx.appcompat.view.menu.ListMenuItemView.addContentView(v3, v1);
        return;
    }

    private void insertIconView() {
        v3 = this;
        // direct: androidx.appcompat.view.menu.ListMenuItemView.getInflater -> android.view.LayoutInflater
        result = androidx.appcompat.view.menu.ListMenuItemView.getInflater(v3);
        v0 = result;
        v1 = androidx.appcompat.R$layout.abc_list_menu_item_icon; // static int
        v2 = 0;
        // virtual: android.view.LayoutInflater.inflate -> android.view.View
        result = android.view.LayoutInflater.inflate(v0, v1, v3, v2);
        v1 = result;
        v1 = (android.widget.ImageView) v0;
        v3.mIconView = v1; // android.widget.ImageView
        androidx.appcompat.view.menu.ListMenuItemView.addContentView(v3, v1, v2);
        return;
    }

    private void insertRadioButton() {
        v3 = this;
        // direct: androidx.appcompat.view.menu.ListMenuItemView.getInflater -> android.view.LayoutInflater
        result = androidx.appcompat.view.menu.ListMenuItemView.getInflater(v3);
        v0 = result;
        v1 = androidx.appcompat.R$layout.abc_list_menu_item_radio; // static int
        v2 = 0;
        // virtual: android.view.LayoutInflater.inflate -> android.view.View
        result = android.view.LayoutInflater.inflate(v0, v1, v3, v2);
        v1 = result;
        v1 = (android.widget.RadioButton) v0;
        v3.mRadioButton = v1; // android.widget.RadioButton
        androidx.appcompat.view.menu.ListMenuItemView.addContentView(v3, v1);
        return;
    }

    private void setSubMenuArrowVisible(boolean p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mSubMenuArrowView; // android.widget.ImageView
        if (v0 == null) goto L_0022;
        if (v3 == null) goto L_0018;
        v1 = 0;
        goto L_001c;
        v1 = 8;
        android.widget.ImageView.setVisibility(v0, v1);
        return;
    }

    public int hashCode() {
        v4 = this;
        v5 = v10;
        v0 = v4.mGroupDivider; // android.widget.ImageView
        if (v0 == null) goto L_004e;
        // virtual: android.widget.ImageView.getVisibility -> int
        result = android.widget.ImageView.getVisibility(v0);
        v0 = result;
        if (v0 != null) goto L_004e;
        v0 = v4.mGroupDivider; // android.widget.ImageView
        // virtual: android.widget.ImageView.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.widget.ImageView.getLayoutParams(v0);
        v0 = result;
        v0 = (android.widget.LinearLayout$LayoutParams) v0;
        v1 = v5.top; // int
        v2 = v4.mGroupDivider; // android.widget.ImageView
        // virtual: android.widget.ImageView.getHeight -> int
        result = android.widget.ImageView.getHeight(v2);
        v2 = result;
        v3 = v0.topMargin; // int
        v2 += v3;
        v3 = v0.bottomMargin; // int
        v2 += v3;
        v1 += v2;
        v5.top = v1; // int
        return;
    }

    public int size() {
        v1 = this;
        v0 = v1.mItemData; // androidx.appcompat.view.menu.MenuItemImpl
        return v0;
    }

    public java.lang.String toString() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v2.mItemData = v3; // androidx.appcompat.view.menu.MenuItemImpl
        v2.mMenuType = v4; // int
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.isVisible -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.isVisible(v3);
        v0 = result;
        if (v0 == null) goto L_0024;
        v0 = 0;
        goto L_0028;
        v0 = 8;
        androidx.appcompat.view.menu.ListMenuItemView.setVisibility(v2, v0);
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getTitleForItemView -> java.lang.CharSequence
        result = androidx.appcompat.view.menu.MenuItemImpl.getTitleForItemView(v3, v2);
        v0 = result;
        androidx.appcompat.view.menu.ListMenuItemView.setTitle(v2, v0);
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.isCheckable -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.isCheckable(v3);
        v0 = result;
        androidx.appcompat.view.menu.ListMenuItemView.setCheckable(v2, v0);
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.shouldShowShortcut -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.shouldShowShortcut(v3);
        v0 = result;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getShortcut -> char
        result = androidx.appcompat.view.menu.MenuItemImpl.getShortcut(v3);
        v1 = result;
        androidx.appcompat.view.menu.ListMenuItemView.setShortcut(v2, v0, v1);
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getIcon -> android.graphics.drawable.Drawable
        result = androidx.appcompat.view.menu.MenuItemImpl.getIcon(v3);
        v0 = result;
        androidx.appcompat.view.menu.ListMenuItemView.setIcon(v2, v0);
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.isEnabled -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.isEnabled(v3);
        v0 = result;
        androidx.appcompat.view.menu.ListMenuItemView.setEnabled(v2, v0);
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.hasSubMenu -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.hasSubMenu(v3);
        v0 = result;
        androidx.appcompat.view.menu.ListMenuItemView.setSubMenuArrowVisible(v2, v0);
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getContentDescription -> java.lang.CharSequence
        result = androidx.appcompat.view.menu.MenuItemImpl.getContentDescription(v3);
        v0 = result;
        androidx.appcompat.view.menu.ListMenuItemView.setContentDescription(v2, v0);
        return;
    }

    protected void writeBoolean(android.os.Parcel p0, boolean p1) {
        v3 = this;
        android.widget.LinearLayout.onFinishInflate(v3);
        v0 = v3.mBackground; // android.graphics.drawable.Drawable
        androidx.core.view.ViewCompat.setBackground(v3, v0);
        v0 = androidx.appcompat.R$id.title; // static int
        // virtual: androidx.appcompat.view.menu.ListMenuItemView.findViewById -> android.view.View
        result = androidx.appcompat.view.menu.ListMenuItemView.findViewById(v3, v0);
        v0 = result;
        v0 = (android.widget.TextView) v0;
        v3.mTitleView = v0; // android.widget.TextView
        v1 = v3.mTextAppearance; // int
        v2 = -1;
        if (v1 == v2) goto L_003c;
        v2 = v3.mTextAppearanceContext; // android.content.Context
        android.widget.TextView.setTextAppearance(v0, v2, v1);
        v0 = androidx.appcompat.R$id.shortcut; // static int
        // virtual: androidx.appcompat.view.menu.ListMenuItemView.findViewById -> android.view.View
        result = androidx.appcompat.view.menu.ListMenuItemView.findViewById(v3, v0);
        v0 = result;
        v0 = (android.widget.TextView) v0;
        v3.mShortcutView = v0; // android.widget.TextView
        v0 = androidx.appcompat.R$id.submenuarrow; // static int
        // virtual: androidx.appcompat.view.menu.ListMenuItemView.findViewById -> android.view.View
        result = androidx.appcompat.view.menu.ListMenuItemView.findViewById(v3, v0);
        v0 = result;
        v0 = (android.widget.ImageView) v0;
        v3.mSubMenuArrowView = v0; // android.widget.ImageView
        if (v0 == null) goto L_0072;
        v1 = v3.mSubMenuArrow; // android.graphics.drawable.Drawable
        android.widget.ImageView.setImageDrawable(v0, v1);
        v0 = androidx.appcompat.R$id.group_divider; // static int
        // virtual: androidx.appcompat.view.menu.ListMenuItemView.findViewById -> android.view.View
        result = androidx.appcompat.view.menu.ListMenuItemView.findViewById(v3, v0);
        v0 = result;
        v0 = (android.widget.ImageView) v0;
        v3.mGroupDivider = v0; // android.widget.ImageView
        v0 = androidx.appcompat.R$id.content; // static int
        // virtual: androidx.appcompat.view.menu.ListMenuItemView.findViewById -> android.view.View
        result = androidx.appcompat.view.menu.ListMenuItemView.findViewById(v3, v0);
        v0 = result;
        v0 = (android.widget.LinearLayout) v0;
        v3.mContent = v0; // android.widget.LinearLayout
        return;
    }

    protected void ListMenuItemView(androidx.core.os.ParcelableCompatCreatorCallbacks p0) {
        v3 = this;
        v4 = p0;
        v5 = v11;
        v0 = v3.mIconView; // android.widget.ImageView
        if (v0 == null) goto L_004c;
        v0 = v3.mPreserveIconSpacing; // boolean
        if (v0 == null) goto L_004c;
        // virtual: androidx.appcompat.view.menu.ListMenuItemView.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = androidx.appcompat.view.menu.ListMenuItemView.getLayoutParams(v3);
        v0 = result;
        v1 = v3.mIconView; // android.widget.ImageView
        // virtual: android.widget.ImageView.getLayoutParams -> android.view.ViewGroup$LayoutParams
        result = android.widget.ImageView.getLayoutParams(v1);
        v1 = result;
        v1 = (android.widget.LinearLayout$LayoutParams) v0;
        v2 = v0.height; // int
        if (v2 <= 0) goto L_004c;
        v2 = v1.width; // int
        if (v2 > 0) goto L_004c;
        v2 = v0.height; // int
        v1.width = v2; // int
        android.widget.LinearLayout.onMeasure(v3, v4, v5);
        return;
    }

    public java.lang.Object createFromParcel(android.os.Parcel p0) {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public java.lang.Object createFromParcel(android.os.Parcel p0, java.lang.ClassLoader p1) {
        v4 = this;
        v5 = p0;
        if (v5 != null) goto L_001e;
        v0 = v4.mRadioButton; // android.widget.RadioButton
        if (v0 != null) goto L_001e;
        v0 = v4.mCheckBox; // android.widget.CheckBox
        if (v0 != null) goto L_001e;
        return;
        v0 = v4.mItemData; // androidx.appcompat.view.menu.MenuItemImpl
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.isExclusiveCheckable -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.isExclusiveCheckable(v0);
        v0 = result;
        if (v0 == null) goto L_0046;
        v0 = v4.mRadioButton; // android.widget.RadioButton
        if (v0 != null) goto L_003c;
        androidx.appcompat.view.menu.ListMenuItemView.insertRadioButton(v4);
        v0 = v4.mRadioButton; // android.widget.RadioButton
        v1 = v4.mCheckBox; // android.widget.CheckBox
        goto L_005c;
        v0 = v4.mCheckBox; // android.widget.CheckBox
        if (v0 != null) goto L_0054;
        androidx.appcompat.view.menu.ListMenuItemView.insertCheckBox(v4);
        v0 = v4.mCheckBox; // android.widget.CheckBox
        v1 = v4.mRadioButton; // android.widget.RadioButton
        v2 = 8;
        if (v5 == null) goto L_00a2;
        v3 = v4.mItemData; // androidx.appcompat.view.menu.MenuItemImpl
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.isChecked -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.isChecked(v3);
        v3 = result;
        android.widget.CompoundButton.setChecked(v0, v3);
        // virtual: android.widget.CompoundButton.getVisibility -> int
        result = android.widget.CompoundButton.getVisibility(v0);
        v3 = result;
        if (v3 == null) goto L_008a;
        v3 = 0;
        android.widget.CompoundButton.setVisibility(v0, v3);
        if (v1 == null) goto L_00be;
        // virtual: android.widget.CompoundButton.getVisibility -> int
        result = android.widget.CompoundButton.getVisibility(v1);
        v3 = result;
        if (v3 == v2) goto L_00be;
        android.widget.CompoundButton.setVisibility(v1, v2);
        goto L_00be;
        v3 = v4.mCheckBox; // android.widget.CheckBox
        if (v3 == null) goto L_00b0;
        android.widget.CheckBox.setVisibility(v3, v2);
        v3 = v4.mRadioButton; // android.widget.RadioButton
        if (v3 == null) goto L_00be;
        android.widget.RadioButton.setVisibility(v3, v2);
        return;
    }

    public java.lang.Object[] newArray(int p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mItemData; // androidx.appcompat.view.menu.MenuItemImpl
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.isExclusiveCheckable -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.isExclusiveCheckable(v0);
        v0 = result;
        if (v0 == null) goto L_002c;
        v0 = v1.mRadioButton; // android.widget.RadioButton
        if (v0 != null) goto L_0026;
        androidx.appcompat.view.menu.ListMenuItemView.insertRadioButton(v1);
        v0 = v1.mRadioButton; // android.widget.RadioButton
        goto L_003e;
        v0 = v1.mCheckBox; // android.widget.CheckBox
        if (v0 != null) goto L_003a;
        androidx.appcompat.view.menu.ListMenuItemView.insertCheckBox(v1);
        v0 = v1.mCheckBox; // android.widget.CheckBox
        android.widget.CompoundButton.setChecked(v0, v2);
        return;
    }

    public java.lang.Object createFromParcel(android.os.Parcel p0, java.lang.ClassLoader p1) {
        v0 = this;
        v1 = p0;
        v0.mForceShowIcon = v1; // boolean
        v0.mPreserveIconSpacing = v1; // boolean
        return;
    }

    public java.lang.Object[] newArray(int p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mGroupDivider; // android.widget.ImageView
        if (v0 == null) goto L_002a;
        v1 = v2.mHasListDivider; // boolean
        if (v1 != null) goto L_0020;
        if (v3 == null) goto L_0020;
        v1 = 0;
        goto L_0024;
        v1 = 8;
        android.widget.ImageView.setVisibility(v0, v1);
        return;
    }

    public void ListMenuItemView() {
        v4 = this;
        v5 = v10;
        v0 = v4.mItemData; // androidx.appcompat.view.menu.MenuItemImpl
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.shouldShowIcon -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.shouldShowIcon(v0);
        v0 = result;
        v1 = 0;
        if (v0 != null) goto L_0028;
        v0 = v4.mForceShowIcon; // boolean
        if (v0 == null) goto L_0024;
        goto L_0028;
        v0 = 0;
        goto L_002a;
        v0 = 1;
        if (v0 != null) goto L_0038;
        v2 = v4.mPreserveIconSpacing; // boolean
        if (v2 != null) goto L_0038;
        return;
        v2 = v4.mIconView; // android.widget.ImageView
        if (v2 != null) goto L_004e;
        if (v5 != null) goto L_004e;
        v3 = v4.mPreserveIconSpacing; // boolean
        if (v3 != null) goto L_004e;
        return;
        if (v2 != null) goto L_0058;
        androidx.appcompat.view.menu.ListMenuItemView.insertIconView(v4);
        if (v5 != null) goto L_0076;
        v2 = v4.mPreserveIconSpacing; // boolean
        if (v2 == null) goto L_0066;
        goto L_0076;
        v1 = v4.mIconView; // android.widget.ImageView
        v2 = 8;
        android.widget.ImageView.setVisibility(v1, v2);
        goto L_00a4;
        v2 = v4.mIconView; // android.widget.ImageView
        if (v0 == null) goto L_0082;
        v3 = v5;
        goto L_0084;
        v3 = 0;
        android.widget.ImageView.setImageDrawable(v2, v3);
        v2 = v4.mIconView; // android.widget.ImageView
        // virtual: android.widget.ImageView.getVisibility -> int
        result = android.widget.ImageView.getVisibility(v2);
        v2 = result;
        if (v2 == null) goto L_00a4;
        v2 = v4.mIconView; // android.widget.ImageView
        android.widget.ImageView.setVisibility(v2, v1);
        return;
    }

    public void beginSection(java.lang.String p0) {
        v3 = this;
        v4 = p0;
        v5 = v11;
        if (v4 == null) goto L_0024;
        v0 = v3.mItemData; // androidx.appcompat.view.menu.MenuItemImpl
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.shouldShowShortcut -> boolean
        result = androidx.appcompat.view.menu.MenuItemImpl.shouldShowShortcut(v0);
        v0 = result;
        if (v0 == null) goto L_0024;
        v0 = 0;
        goto L_0028;
        v0 = 8;
        if (v0 != null) goto L_0042;
        v1 = v3.mShortcutView; // android.widget.TextView
        v2 = v3.mItemData; // androidx.appcompat.view.menu.MenuItemImpl
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getShortcutLabel -> java.lang.String
        result = androidx.appcompat.view.menu.MenuItemImpl.getShortcutLabel(v2);
        v2 = result;
        android.widget.TextView.setText(v1, v2);
        v1 = v3.mShortcutView; // android.widget.TextView
        // virtual: android.widget.TextView.getVisibility -> int
        result = android.widget.TextView.getVisibility(v1);
        v1 = result;
        if (v1 == v0) goto L_005c;
        v1 = v3.mShortcutView; // android.widget.TextView
        android.widget.TextView.setVisibility(v1, v0);
        return;
    }

    public void ListMenuItemView() {
        v2 = this;
        v3 = v8;
        if (v3 == null) goto L_0034;
        v0 = v2.mTitleView; // android.widget.TextView
        android.widget.TextView.setText(v0, v3);
        v0 = v2.mTitleView; // android.widget.TextView
        // virtual: android.widget.TextView.getVisibility -> int
        result = android.widget.TextView.getVisibility(v0);
        v0 = result;
        if (v0 == null) goto L_0052;
        v0 = v2.mTitleView; // android.widget.TextView
        v1 = 0;
        android.widget.TextView.setVisibility(v0, v1);
        goto L_0052;
        v0 = v2.mTitleView; // android.widget.TextView
        // virtual: android.widget.TextView.getVisibility -> int
        result = android.widget.TextView.getVisibility(v0);
        v0 = result;
        v1 = 8;
        if (v0 == v1) goto L_0052;
        v0 = v2.mTitleView; // android.widget.TextView
        android.widget.TextView.setVisibility(v0, v1);
        return;
    }

    public void ListMenuItemView(java.lang.String p0, java.lang.String p1, java.lang.String p2, int p3) {
        v1 = this;
        v0 = v1.mForceShowIcon; // boolean
        return v0;
    }

}
