package androidx.appcompat.view.menu;

// Decompiled from: Landroidx/appcompat/view/menu/MenuPresenter;
public interface MenuPresenter {


    public abstract boolean collapseItemActionView(androidx.appcompat.view.menu.MenuBuilder p0, androidx.appcompat.view.menu.MenuItemImpl p1);

    public abstract boolean expandItemActionView(androidx.appcompat.view.menu.MenuBuilder p0, androidx.appcompat.view.menu.MenuItemImpl p1);

    public abstract boolean flagActionItems();

    public abstract int getId();

    public abstract androidx.appcompat.view.menu.MenuView getMenuView(android.view.ViewGroup p0);

    public abstract void initForMenu(android.content.Context p0, androidx.appcompat.view.menu.MenuBuilder p1);

    public abstract void onCloseMenu(androidx.appcompat.view.menu.MenuBuilder p0, boolean p1);

    public abstract void onRestoreInstanceState(android.os.Parcelable p0);

    public abstract android.os.Parcelable onSaveInstanceState();

    public abstract boolean onSubMenuSelected(androidx.appcompat.view.menu.SubMenuBuilder p0);

    public abstract void setCallback(androidx.appcompat.view.menu.MenuPresenter$Callback p0);

    public abstract void updateMenuView(boolean p0);

}
