package androidx.appcompat.view;

// Decompiled from: Landroidx/appcompat/view/StandaloneActionMode;
public class StandaloneActionMode extends androidx.appcompat.view.ActionMode implements androidx.appcompat.view.menu.MenuBuilder$Callback {


    // --- Instance Fields ---
    private androidx.appcompat.view.ActionMode$Callback mCallback;
    private android.content.Context mContext;
    private androidx.appcompat.widget.ActionBarContextView mContextView;
    private java.lang.ref.WeakReference mCustomView;
    private boolean mFinished;
    private boolean mFocusable;
    private androidx.appcompat.view.menu.MenuBuilder mMenu;

    public void StandaloneActionMode(android.content.Context p0, androidx.appcompat.widget.ActionBarContextView p1, androidx.appcompat.view.ActionMode$Callback p2, boolean p3) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v6 = p3;
        v2 = /* new androidx.appcompat.view.ActionMode(); */ androidx.appcompat.view.ActionMode.<init>(v2);
        v2.mContext = v3; // android.content.Context
        v2.mContextView = v4; // androidx.appcompat.widget.ActionBarContextView
        v2.mCallback = v5; // androidx.appcompat.view.ActionMode$Callback
        v0 = new androidx.appcompat.view.menu.MenuBuilder();
        // virtual: androidx.appcompat.widget.ActionBarContextView.getContext -> android.content.Context
        result = androidx.appcompat.widget.ActionBarContextView.getContext(v4);
        v1 = result;
        v0 = /* new androidx.appcompat.view.menu.MenuBuilder(v1); */ androidx.appcompat.view.menu.MenuBuilder.<init>(v0, v1);
        v1 = 1;
        // virtual: androidx.appcompat.view.menu.MenuBuilder.setDefaultShowAsAction -> androidx.appcompat.view.menu.MenuBuilder
        result = androidx.appcompat.view.menu.MenuBuilder.setDefaultShowAsAction(v0, v1);
        v0 = result;
        v2.mMenu = v0; // androidx.appcompat.view.menu.MenuBuilder
        androidx.appcompat.view.menu.MenuBuilder.setCallback(v0, v2);
        v2.mFocusable = v6; // boolean
        return;
    }

    public void StandaloneActionMode(androidx.core.content.res.ResourcesCompat$FontCallback p0, int p1) {
        v2 = this;
        v0 = v2.mFinished; // boolean
        if (v0 == null) goto L_000e;
        return;
        v0 = 1;
        v2.mFinished = v0; // boolean
        v0 = v2.mContextView; // androidx.appcompat.widget.ActionBarContextView
        v1 = 32;
        androidx.appcompat.widget.ActionBarContextView.sendAccessibilityEvent(v0, v1);
        v0 = v2.mCallback; // androidx.appcompat.view.ActionMode$Callback
        androidx.appcompat.view.ActionMode$Callback.onDestroyActionMode(v0, v2);
        return;
    }

    public void run() {
        v1 = this;
        v0 = v1.mCustomView; // java.lang.ref.WeakReference
        if (v0 == null) goto L_001a;
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (android.view.View) v0;
        goto L_001c;
        v0 = 0;
        return v0;
    }

    public void StandaloneActionMode() {
        v1 = this;
        v0 = v1.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        return v0;
    }

    public void callbackFailAsync(int p0, android.os.Handler p1) {
        v2 = this;
        v0 = new androidx.appcompat.view.SupportMenuInflater();
        v1 = v2.mContextView; // androidx.appcompat.widget.ActionBarContextView
        // virtual: androidx.appcompat.widget.ActionBarContextView.getContext -> android.content.Context
        result = androidx.appcompat.widget.ActionBarContextView.getContext(v1);
        v1 = result;
        v0 = /* new androidx.appcompat.view.SupportMenuInflater(v1); */ androidx.appcompat.view.SupportMenuInflater.<init>(v0, v1);
        return v0;
    }

    public void callbackSuccessAsync(android.graphics.Typeface p0, android.os.Handler p1) {
        v1 = this;
        v0 = v1.mContextView; // androidx.appcompat.widget.ActionBarContextView
        // virtual: androidx.appcompat.widget.ActionBarContextView.getSubtitle -> java.lang.CharSequence
        result = androidx.appcompat.widget.ActionBarContextView.getSubtitle(v0);
        v0 = result;
        return v0;
    }

    public void onFontRetrievalFailed(int p0) {
        v1 = this;
        v0 = v1.mContextView; // androidx.appcompat.widget.ActionBarContextView
        // virtual: androidx.appcompat.widget.ActionBarContextView.getTitle -> java.lang.CharSequence
        result = androidx.appcompat.widget.ActionBarContextView.getTitle(v0);
        v0 = result;
        return v0;
    }

    public void onFontRetrieved(android.graphics.Typeface p0) {
        v2 = this;
        v0 = v2.mCallback; // androidx.appcompat.view.ActionMode$Callback
        v1 = v2.mMenu; // androidx.appcompat.view.menu.MenuBuilder
        // interface: androidx.appcompat.view.ActionMode$Callback.onPrepareActionMode -> boolean
        result = androidx.appcompat.view.ActionMode$Callback.onPrepareActionMode(v0, v2, v1);
        return;
    }

    static {
        v1 = v5;
        v0 = v1.mContextView; // androidx.appcompat.widget.ActionBarContextView
        // virtual: androidx.appcompat.widget.ActionBarContextView.isTitleOptional -> boolean
        result = androidx.appcompat.widget.ActionBarContextView.isTitleOptional(v0);
        v0 = result;
        return v0;
    }

    public void StandaloneActionMode() {
        v1 = this;
        v0 = v1.mFocusable; // boolean
        return v0;
    }

    public int getColor(android.content.res.Resources p0, int p1, android.content.res.Resources$Theme p2) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        return;
    }

    public android.content.res.ColorStateList getColorStateList(android.content.res.Resources p0, int p1, android.content.res.Resources$Theme p2) {
        v0 = this;
        v1 = p0;
        return;
    }

    public android.graphics.drawable.Drawable getDrawable(android.content.res.Resources p0, int p1, android.content.res.Resources$Theme p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = v1.mCallback; // androidx.appcompat.view.ActionMode$Callback
        // interface: androidx.appcompat.view.ActionMode$Callback.onActionItemClicked -> boolean
        result = androidx.appcompat.view.ActionMode$Callback.onActionItemClicked(v0, v1, v3);
        v0 = result;
        return v0;
    }

    public android.graphics.drawable.Drawable getDrawableForDensity(android.content.res.Resources p0, int p1, int p2, android.content.res.Resources$Theme p3) {
        v1 = this;
        v2 = p0;
        androidx.appcompat.view.StandaloneActionMode.invalidate(v1);
        v0 = v1.mContextView; // androidx.appcompat.widget.ActionBarContextView
        // virtual: androidx.appcompat.widget.ActionBarContextView.showOverflowMenu -> boolean
        result = androidx.appcompat.widget.ActionBarContextView.showOverflowMenu(v0);
        return;
    }

    public android.graphics.Typeface getFont(android.content.Context p0, int p1) {
        v3 = this;
        v4 = p0;
        // virtual: androidx.appcompat.view.menu.SubMenuBuilder.hasVisibleItems -> boolean
        result = androidx.appcompat.view.menu.SubMenuBuilder.hasVisibleItems(v4);
        v0 = result;
        v1 = 1;
        if (v0 != null) goto L_0018;
        return v1;
        v0 = new androidx.appcompat.view.menu.MenuPopupHelper();
        v2 = v3.mContextView; // androidx.appcompat.widget.ActionBarContextView
        // virtual: androidx.appcompat.widget.ActionBarContextView.getContext -> android.content.Context
        result = androidx.appcompat.widget.ActionBarContextView.getContext(v2);
        v2 = result;
        v0 = /* new androidx.appcompat.view.menu.MenuPopupHelper(v2, v4); */ androidx.appcompat.view.menu.MenuPopupHelper.<init>(v0, v2, v4);
        androidx.appcompat.view.menu.MenuPopupHelper.show(v0);
        return v1;
    }

    public android.graphics.Typeface getFont(android.content.Context p0, int p1, android.util.TypedValue p2, int p3, androidx.core.content.res.ResourcesCompat$FontCallback p4) {
        v1 = this;
        v2 = p0;
        v0 = v1.mContextView; // androidx.appcompat.widget.ActionBarContextView
        androidx.appcompat.widget.ActionBarContextView.setCustomView(v0, v2);
        if (v2 == null) goto L_0022;
        v0 = new java.lang.ref.WeakReference();
        v0 = /* new java.lang.ref.WeakReference(v2); */ java.lang.ref.WeakReference.<init>(v0, v2);
        goto L_0024;
        v0 = 0;
        v1.mCustomView = v0; // java.lang.ref.WeakReference
        return;
    }

    public void getFont(android.content.Context p0, int p1, androidx.core.content.res.ResourcesCompat$FontCallback p2, android.os.Handler p3) {
        v1 = this;
        v2 = p0;
        v0 = v1.mContext; // android.content.Context
        // virtual: android.content.Context.getString -> java.lang.String
        result = android.content.Context.getString(v0, v2);
        v0 = result;
        androidx.appcompat.view.StandaloneActionMode.setSubtitle(v1, v0);
        return;
    }

    public android.graphics.Typeface loadFont(android.content.Context p0, int p1, android.util.TypedValue p2, int p3, androidx.core.content.res.ResourcesCompat$FontCallback p4, android.os.Handler p5, boolean p6) {
        v1 = this;
        v2 = p0;
        v0 = v1.mContextView; // androidx.appcompat.widget.ActionBarContextView
        androidx.appcompat.widget.ActionBarContextView.setSubtitle(v0, v2);
        return;
    }

    public android.graphics.Typeface loadFont(android.content.Context p0, android.content.res.Resources p1, android.util.TypedValue p2, int p3, int p4, androidx.core.content.res.ResourcesCompat$FontCallback p5, android.os.Handler p6, boolean p7) {
        v1 = this;
        v2 = p0;
        v0 = v1.mContext; // android.content.Context
        // virtual: android.content.Context.getString -> java.lang.String
        result = android.content.Context.getString(v0, v2);
        v0 = result;
        androidx.appcompat.view.StandaloneActionMode.setTitle(v1, v0);
        return;
    }

    static {
        v1 = v6;
        v2 = v7;
        v0 = v1.mContextView; // androidx.appcompat.widget.ActionBarContextView
        androidx.appcompat.widget.ActionBarContextView.setTitle(v0, v2);
        return;
    }

    public void StandaloneActionMode() {
        v1 = this;
        v2 = v7;
        androidx.appcompat.view.ActionMode.setTitleOptionalHint(v1, v2);
        v0 = v1.mContextView; // androidx.appcompat.widget.ActionBarContextView
        androidx.appcompat.widget.ActionBarContextView.setTitleOptional(v0, v2);
        return;
    }

}
