package androidx.core.internal.view;

// Decompiled from: Landroidx/core/internal/view/SupportMenuItem;
public interface SupportMenuItem extends android.view.MenuItem {

    // --- Static Fields ---
    public static final int SHOW_AS_ACTION_ALWAYS;
    public static final int SHOW_AS_ACTION_COLLAPSE_ACTION_VIEW;
    public static final int SHOW_AS_ACTION_IF_ROOM;
    public static final int SHOW_AS_ACTION_NEVER;
    public static final int SHOW_AS_ACTION_WITH_TEXT;

    public abstract boolean collapseActionView();

    public abstract boolean expandActionView();

    public abstract android.view.View getActionView();

    public abstract int getAlphabeticModifiers();

    public abstract java.lang.CharSequence getContentDescription();

    public abstract android.content.res.ColorStateList getIconTintList();

    public abstract android.graphics.PorterDuff$Mode getIconTintMode();

    public abstract int getNumericModifiers();

    public abstract androidx.core.view.ActionProvider getSupportActionProvider();

    public abstract java.lang.CharSequence getTooltipText();

    public abstract boolean isActionViewExpanded();

    public abstract android.view.MenuItem setActionView(int p0);

    public abstract android.view.MenuItem setActionView(android.view.View p0);

    public abstract android.view.MenuItem setAlphabeticShortcut(char p0, int p1);

    public abstract androidx.core.internal.view.SupportMenuItem setContentDescription(java.lang.CharSequence p0);

    public abstract android.view.MenuItem setIconTintList(android.content.res.ColorStateList p0);

    public abstract android.view.MenuItem setIconTintMode(android.graphics.PorterDuff$Mode p0);

    public abstract android.view.MenuItem setNumericShortcut(char p0, int p1);

    public abstract android.view.MenuItem setShortcut(char p0, char p1, int p2, int p3);

    public abstract void setShowAsAction(int p0);

    public abstract android.view.MenuItem setShowAsActionFlags(int p0);

    public abstract androidx.core.internal.view.SupportMenuItem setSupportActionProvider(androidx.core.view.ActionProvider p0);

    public abstract androidx.core.internal.view.SupportMenuItem setTooltipText(java.lang.CharSequence p0);

}
