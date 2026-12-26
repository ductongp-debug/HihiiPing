package androidx.appcompat.app;

// Decompiled from: Landroidx/appcompat/app/ActionBar;
public abstract class ActionBar {

    // --- Static Fields ---
    public static final int DISPLAY_HOME_AS_UP;
    public static final int DISPLAY_SHOW_CUSTOM;
    public static final int DISPLAY_SHOW_HOME;
    public static final int DISPLAY_SHOW_TITLE;
    public static final int DISPLAY_USE_LOGO;
    public static final int NAVIGATION_MODE_LIST;
    public static final int NAVIGATION_MODE_STANDARD;
    public static final int NAVIGATION_MODE_TABS;

    public void ActionBar() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public abstract void ActionBar(android.content.Context p0);

    public abstract void addTab(androidx.appcompat.app.ActionBar$Tab p0, int p1, boolean p2);

    public abstract void addTab(androidx.appcompat.app.ActionBar$Tab p0, boolean p1);

    public abstract void addView(android.view.View p0, android.view.ViewGroup$LayoutParams p1);

    public abstract android.view.ViewPropertyAnimator animate();

    public void animateToTab(int p0) {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public void animateToVisibility(int p0) {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public android.widget.Spinner createSpinner() {
        v0 = this;
        v1 = v6;
        return;
    }

    public abstract androidx.appcompat.widget.LinearLayoutCompat createTabLayout();

    public abstract androidx.appcompat.widget.ScrollingTabContainerView$TabView createTabView(androidx.appcompat.app.ActionBar$Tab p0, boolean p1);

    public android.content.Context getContext() {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public abstract android.view.ViewGroup$LayoutParams getLayoutParams();

    public int getMeasuredWidth() {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public abstract int getVisibility();

    public abstract int getWidth();

    public abstract boolean isCollapsed();

    public abstract void onAttachedToWindow();

    public abstract void onConfigurationChanged(android.content.res.Configuration p0);

    public abstract void onDetachedFromWindow();

    public abstract void onItemSelected(android.widget.AdapterView p0, android.view.View p1, int p2, long p3);

    public void onMeasure(int p0, int p1) {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public abstract void onNothingSelected(android.widget.AdapterView p0);

    public abstract void performCollapse();

    public boolean performExpand() {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public boolean post(java.lang.Runnable p0) {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public abstract void removeAllTabs();

    public boolean removeCallbacks(java.lang.Runnable p0) {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public abstract void removeTabAt(int p0);

    public void removeView(android.view.View p0) {
        v0 = this;
        v1 = p0;
        return;
    }

     void requestLayout() {
        v0 = this;
        return;
    }

    public void setAllowCollapse(boolean p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = 0;
        return v0;
    }

    public void setAlpha(float p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        return v0;
    }

    public void setContentHeight(int p0) {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public abstract void setFillViewport(boolean p0);

    public abstract void setHorizontalScrollBarEnabled(boolean p0);

    public abstract void setTabSelected(int p0);

    public abstract void setVisibility(int p0);

     void smoothScrollTo(int p0, int p1) {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public abstract void updateTab(int p0);

    public abstract void ActionBar(androidx.appcompat.widget.SearchView p0);

    public abstract void afterTextChanged(android.text.Editable p0);

    public abstract void beforeTextChanged(java.lang.CharSequence p0, int p1, int p2, int p3);

    public abstract void onTextChanged(java.lang.CharSequence p0, int p1, int p2, int p3);

    public void ActionBar(androidx.appcompat.widget.SearchView p0) {
        v0 = this;
        v1 = p0;
        return;
    }

    public abstract void run();

    public abstract void ActionBar(androidx.appcompat.widget.SearchView p0);

    public abstract void run();

    public abstract void ActionBar(androidx.appcompat.widget.SearchView p0);

    public abstract void onFocusChange(android.view.View p0, boolean p1);

    public abstract void ActionBar(androidx.appcompat.widget.SearchView p0);

    public abstract void onLayoutChange(android.view.View p0, int p1, int p2, int p3, int p4, int p5, int p6, int p7, int p8);

    public void ActionBar(androidx.appcompat.widget.SearchView p0) {
        v2 = this;
        v3 = p0;
        v0 = 0;
        v0 = cmpl-float(v3, v0);
        if (v0 != null) goto L_0014;
        return;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Setting a non-zero elevation is not supported in this action bar configuration.";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
    }

    public void onClick(android.view.View p0) {
        v2 = this;
        v3 = p0;
        if (v3 != null) goto L_000e;
        return;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Setting an explicit action bar hide offset is not supported in this action bar configuration.";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
    }

    public void ActionBar(androidx.appcompat.widget.SearchView p0) {
        v2 = this;
        v3 = p0;
        if (v3 != null) goto L_000e;
        return;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Hide on content scroll is not supported in this action bar configuration.";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
    }

    public boolean onKey(android.view.View p0, int p1, android.view.KeyEvent p2) {
        v0 = this;
        v1 = p0;
        return;
    }

    public void ActionBar(androidx.appcompat.widget.SearchView p0) {
        v0 = this;
        v1 = p0;
        return;
    }

    public boolean onEditorAction(android.widget.TextView p0, int p1, android.view.KeyEvent p2) {
        v0 = this;
        v1 = p0;
        return;
    }

    public void ActionBar(androidx.appcompat.widget.SearchView p0) {
        v0 = this;
        v1 = p0;
        return;
    }

    public void onItemClick(android.widget.AdapterView p0, android.view.View p1, int p2, long p3) {
        v0 = this;
        v1 = p0;
        return;
    }

    public abstract void ActionBar(androidx.appcompat.widget.SearchView p0);

    public abstract void onItemSelected(android.widget.AdapterView p0, android.view.View p1, int p2, long p3);

    public abstract void onNothingSelected(android.widget.AdapterView p0);

    public abstract void ActionBar();

    public abstract void doAfterTextChanged(android.widget.AutoCompleteTextView p0);

    public abstract void doBeforeTextChanged(android.widget.AutoCompleteTextView p0);

    public abstract void ensureImeVisible(android.widget.AutoCompleteTextView p0, boolean p1);

    public boolean onClose() {
        v0 = this;
        v1 = v6;
        return;
    }

    public boolean onQueryTextChange(java.lang.String p0) {
        v0 = this;
        v1 = p0;
        return;
    }

    public boolean onQueryTextSubmit(java.lang.String p0) {
        v0 = this;
        v1 = p0;
        return;
    }

    public abstract boolean onSuggestionClick(int p0);

    public abstract boolean onSuggestionSelect(int p0);

    public abstract void ActionBar();

    public abstract androidx.appcompat.widget.SearchView$SavedState createFromParcel(android.os.Parcel p0);

    public androidx.appcompat.widget.SearchView$SavedState createFromParcel(android.os.Parcel p0, java.lang.ClassLoader p1) {
        v0 = this;
        v1 = p0;
        return;
    }

    public abstract java.lang.Object createFromParcel(android.os.Parcel p0);

    public java.lang.Object createFromParcel(android.os.Parcel p0, java.lang.ClassLoader p1) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        return v0;
    }

}
