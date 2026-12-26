package androidx.appcompat.view.menu;

// Decompiled from: Landroidx/appcompat/view/menu/SubMenuBuilder;
public class SubMenuBuilder extends androidx.appcompat.view.menu.MenuBuilder implements android.view.SubMenu {


    // --- Instance Fields ---
    private androidx.appcompat.view.menu.MenuItemImpl mItem;
    private androidx.appcompat.view.menu.MenuBuilder mParentMenu;

    public void SubMenuBuilder(android.content.Context p0, androidx.appcompat.view.menu.MenuBuilder p1, androidx.appcompat.view.menu.MenuItemImpl p2) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v0 = /* new androidx.appcompat.view.menu.MenuBuilder(v1); */ androidx.appcompat.view.menu.MenuBuilder.<init>(v0, v1);
        v0.mParentMenu = v2; // androidx.appcompat.view.menu.MenuBuilder
        v0.mItem = v3; // androidx.appcompat.view.menu.MenuItemImpl
        return;
    }

    public int getMovementGranularities() {
        v1 = this;
        v2 = v7;
        v0 = v1.mParentMenu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.collapseItemActionView -> boolean
        result = androidx.appcompat.view.menu.MenuBuilder.collapseItemActionView(v0, v2);
        v0 = result;
        return v0;
    }

     java.lang.CharSequence getPackageName() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        // super: androidx.appcompat.view.menu.MenuBuilder.dispatchMenuItemSelected -> boolean
        result = androidx.appcompat.view.menu.MenuBuilder.dispatchMenuItemSelected(v1, v2, v3);
        v0 = result;
        if (v0 != null) goto L_002e;
        v0 = v1.mParentMenu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.dispatchMenuItemSelected -> boolean
        result = androidx.appcompat.view.menu.MenuBuilder.dispatchMenuItemSelected(v0, v2, v3);
        v0 = result;
        if (v0 == null) goto L_002a;
        goto L_002e;
        v0 = 0;
        goto L_0030;
        v0 = 1;
        return v0;
    }

    public java.lang.CharSequence getPaneTitle() {
        v1 = this;
        v2 = v7;
        v0 = v1.mParentMenu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.expandItemActionView -> boolean
        result = androidx.appcompat.view.menu.MenuBuilder.expandItemActionView(v0, v2);
        v0 = result;
        return v0;
    }

    public androidx.core.view.accessibility.AccessibilityNodeInfoCompat getParent() {
        v3 = this;
        v0 = v3.mItem; // androidx.appcompat.view.menu.MenuItemImpl
        if (v0 == null) goto L_0016;
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.getItemId -> int
        result = androidx.appcompat.view.menu.MenuItemImpl.getItemId(v0);
        v0 = result;
        goto L_0018;
        v0 = 0;
        if (v0 != null) goto L_0020;
        v1 = 0;
        return v1;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        // super: androidx.appcompat.view.menu.MenuBuilder.getActionViewStatesKey -> java.lang.String
        result = androidx.appcompat.view.menu.MenuBuilder.getActionViewStatesKey(v3);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = ":";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v0);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        return v1;
    }

    public androidx.core.view.accessibility.AccessibilityNodeInfoCompat$RangeInfoCompat getRangeInfo() {
        v1 = this;
        v0 = v1.mItem; // androidx.appcompat.view.menu.MenuItemImpl
        return v0;
    }

    public java.lang.CharSequence getText() {
        v1 = this;
        v0 = v1.mParentMenu; // androidx.appcompat.view.menu.MenuBuilder
        return v0;
    }

    public int getTextSelectionEnd() {
        v1 = this;
        v0 = v1.mParentMenu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.getRootMenu -> androidx.appcompat.view.menu.MenuBuilder
        result = androidx.appcompat.view.menu.MenuBuilder.getRootMenu(v0);
        v0 = result;
        return v0;
    }

    public java.lang.CharSequence getTooltipText() {
        v1 = this;
        v0 = v1.mParentMenu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.isGroupDividerEnabled -> boolean
        result = androidx.appcompat.view.menu.MenuBuilder.isGroupDividerEnabled(v0);
        v0 = result;
        return v0;
    }

    public androidx.core.view.accessibility.AccessibilityNodeInfoCompat getTraversalAfter() {
        v1 = this;
        v0 = v1.mParentMenu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.isQwertyMode -> boolean
        result = androidx.appcompat.view.menu.MenuBuilder.isQwertyMode(v0);
        v0 = result;
        return v0;
    }

    public androidx.core.view.accessibility.AccessibilityNodeInfoCompat getTraversalBefore() {
        v1 = this;
        v0 = v1.mParentMenu; // androidx.appcompat.view.menu.MenuBuilder
        // virtual: androidx.appcompat.view.menu.MenuBuilder.isShortcutsVisible -> boolean
        result = androidx.appcompat.view.menu.MenuBuilder.isShortcutsVisible(v0);
        v0 = result;
        return v0;
    }

    public int hashCode() {
        v1 = this;
        v2 = v7;
        v0 = v1.mParentMenu; // androidx.appcompat.view.menu.MenuBuilder
        androidx.appcompat.view.menu.MenuBuilder.setCallback(v0, v2);
        return;
    }

    public boolean isAccessibilityFocused() {
        v1 = this;
        v2 = v7;
        v0 = v1.mParentMenu; // androidx.appcompat.view.menu.MenuBuilder
        androidx.appcompat.view.menu.MenuBuilder.setGroupDividerEnabled(v0, v2);
        return;
    }

    public boolean isCheckable() {
        v1 = this;
        v2 = v7;
        // super: androidx.appcompat.view.menu.MenuBuilder.setHeaderIconInt -> androidx.appcompat.view.menu.MenuBuilder
        result = androidx.appcompat.view.menu.MenuBuilder.setHeaderIconInt(v1, v2);
        v0 = result;
        v0 = (android.view.SubMenu) v0;
        return v0;
    }

    public boolean isChecked() {
        v1 = this;
        v2 = v7;
        // super: androidx.appcompat.view.menu.MenuBuilder.setHeaderIconInt -> androidx.appcompat.view.menu.MenuBuilder
        result = androidx.appcompat.view.menu.MenuBuilder.setHeaderIconInt(v1, v2);
        v0 = result;
        v0 = (android.view.SubMenu) v0;
        return v0;
    }

    public boolean isClickable() {
        v1 = this;
        v2 = v7;
        // super: androidx.appcompat.view.menu.MenuBuilder.setHeaderTitleInt -> androidx.appcompat.view.menu.MenuBuilder
        result = androidx.appcompat.view.menu.MenuBuilder.setHeaderTitleInt(v1, v2);
        v0 = result;
        v0 = (android.view.SubMenu) v0;
        return v0;
    }

    public boolean isContentInvalid() {
        v1 = this;
        v2 = v7;
        // super: androidx.appcompat.view.menu.MenuBuilder.setHeaderTitleInt -> androidx.appcompat.view.menu.MenuBuilder
        result = androidx.appcompat.view.menu.MenuBuilder.setHeaderTitleInt(v1, v2);
        v0 = result;
        v0 = (android.view.SubMenu) v0;
        return v0;
    }

    public boolean isContextClickable() {
        v1 = this;
        v2 = v7;
        // super: androidx.appcompat.view.menu.MenuBuilder.setHeaderViewInt -> androidx.appcompat.view.menu.MenuBuilder
        result = androidx.appcompat.view.menu.MenuBuilder.setHeaderViewInt(v1, v2);
        v0 = result;
        v0 = (android.view.SubMenu) v0;
        return v0;
    }

    public boolean isDismissable() {
        v1 = this;
        v2 = v7;
        v0 = v1.mItem; // androidx.appcompat.view.menu.MenuItemImpl
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.setIcon -> android.view.MenuItem
        result = androidx.appcompat.view.menu.MenuItemImpl.setIcon(v0, v2);
        return v1;
    }

    public boolean isEditable() {
        v1 = this;
        v2 = v7;
        v0 = v1.mItem; // androidx.appcompat.view.menu.MenuItemImpl
        // virtual: androidx.appcompat.view.menu.MenuItemImpl.setIcon -> android.view.MenuItem
        result = androidx.appcompat.view.menu.MenuItemImpl.setIcon(v0, v2);
        return v1;
    }

    public boolean isEnabled() {
        v1 = this;
        v2 = v7;
        v0 = v1.mParentMenu; // androidx.appcompat.view.menu.MenuBuilder
        androidx.appcompat.view.menu.MenuBuilder.setQwertyMode(v0, v2);
        return;
    }

    public boolean isFocusable() {
        v1 = this;
        v2 = v7;
        v0 = v1.mParentMenu; // androidx.appcompat.view.menu.MenuBuilder
        androidx.appcompat.view.menu.MenuBuilder.setShortcutsVisible(v0, v2);
        return;
    }

}
