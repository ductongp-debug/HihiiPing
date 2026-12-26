package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/DecorContentParent;
public interface DecorContentParent {


    public abstract boolean canShowOverflowMenu();

    public abstract void dismissPopups();

    public abstract java.lang.CharSequence getTitle();

    public abstract boolean hasIcon();

    public abstract boolean hasLogo();

    public abstract boolean hideOverflowMenu();

    public abstract void initFeature(int p0);

    public abstract boolean isOverflowMenuShowPending();

    public abstract boolean isOverflowMenuShowing();

    public abstract void restoreToolbarHierarchyState(android.util.SparseArray p0);

    public abstract void saveToolbarHierarchyState(android.util.SparseArray p0);

    public abstract void setIcon(int p0);

    public abstract void setIcon(android.graphics.drawable.Drawable p0);

    public abstract void setLogo(int p0);

    public abstract void setMenu(android.view.Menu p0, androidx.appcompat.view.menu.MenuPresenter$Callback p1);

    public abstract void setMenuPrepared();

    public abstract void setUiOptions(int p0);

    public abstract void setWindowCallback(android.view.Window$Callback p0);

    public abstract void setWindowTitle(java.lang.CharSequence p0);

    public abstract boolean showOverflowMenu();

}
