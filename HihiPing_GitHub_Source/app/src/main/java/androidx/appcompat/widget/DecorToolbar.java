package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/DecorToolbar;
public interface DecorToolbar {


    public abstract void animateToVisibility(int p0);

    public abstract boolean canShowOverflowMenu();

    public abstract void collapseActionView();

    public abstract void dismissPopupMenus();

    public abstract android.content.Context getContext();

    public abstract android.view.View getCustomView();

    public abstract int getDisplayOptions();

    public abstract int getDropdownItemCount();

    public abstract int getDropdownSelectedPosition();

    public abstract int getHeight();

    public abstract android.view.Menu getMenu();

    public abstract int getNavigationMode();

    public abstract java.lang.CharSequence getSubtitle();

    public abstract java.lang.CharSequence getTitle();

    public abstract android.view.ViewGroup getViewGroup();

    public abstract int getVisibility();

    public abstract boolean hasEmbeddedTabs();

    public abstract boolean hasExpandedActionView();

    public abstract boolean hasIcon();

    public abstract boolean hasLogo();

    public abstract boolean hideOverflowMenu();

    public abstract void initIndeterminateProgress();

    public abstract void initProgress();

    public abstract boolean isOverflowMenuShowPending();

    public abstract boolean isOverflowMenuShowing();

    public abstract boolean isTitleTruncated();

    public abstract void restoreHierarchyState(android.util.SparseArray p0);

    public abstract void saveHierarchyState(android.util.SparseArray p0);

    public abstract void setBackgroundDrawable(android.graphics.drawable.Drawable p0);

    public abstract void setCollapsible(boolean p0);

    public abstract void setCustomView(android.view.View p0);

    public abstract void setDefaultNavigationContentDescription(int p0);

    public abstract void setDefaultNavigationIcon(android.graphics.drawable.Drawable p0);

    public abstract void setDisplayOptions(int p0);

    public abstract void setDropdownParams(android.widget.SpinnerAdapter p0, android.widget.AdapterView$OnItemSelectedListener p1);

    public abstract void setDropdownSelectedPosition(int p0);

    public abstract void setEmbeddedTabView(androidx.appcompat.widget.ScrollingTabContainerView p0);

    public abstract void setHomeButtonEnabled(boolean p0);

    public abstract void setIcon(int p0);

    public abstract void setIcon(android.graphics.drawable.Drawable p0);

    public abstract void setLogo(int p0);

    public abstract void setLogo(android.graphics.drawable.Drawable p0);

    public abstract void setMenu(android.view.Menu p0, androidx.appcompat.view.menu.MenuPresenter$Callback p1);

    public abstract void setMenuCallbacks(androidx.appcompat.view.menu.MenuPresenter$Callback p0, androidx.appcompat.view.menu.MenuBuilder$Callback p1);

    public abstract void setMenuPrepared();

    public abstract void setNavigationContentDescription(int p0);

    public abstract void setNavigationContentDescription(java.lang.CharSequence p0);

    public abstract void setNavigationIcon(int p0);

    public abstract void setNavigationIcon(android.graphics.drawable.Drawable p0);

    public abstract void setNavigationMode(int p0);

    public abstract void setSubtitle(java.lang.CharSequence p0);

    public abstract void setTitle(java.lang.CharSequence p0);

    public abstract void setVisibility(int p0);

    public abstract void setWindowCallback(android.view.Window$Callback p0);

    public abstract void setWindowTitle(java.lang.CharSequence p0);

    public abstract androidx.core.view.ViewPropertyAnimatorCompat setupAnimatorToVisibility(int p0, long p1);

    public abstract boolean showOverflowMenu();

}
