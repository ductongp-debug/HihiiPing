package androidx.appcompat.app;

// Decompiled from: Landroidx/appcompat/app/NavItemSelectedListener;
 class NavItemSelectedListener implements android.widget.AdapterView$OnItemSelectedListener {


    // --- Instance Fields ---
    private final androidx.appcompat.app.ActionBar$OnNavigationListener mListener;

    public void NavItemSelectedListener(androidx.appcompat.app.ActionBar$OnNavigationListener p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.mListener = v1; // androidx.appcompat.app.ActionBar$OnNavigationListener
        return;
    }

    public java.lang.Object create(java.lang.Object p0) {
        v1 = this;
        v2 = p0;
        v3 = v12;
        v4 = v13;
        v5 = v0;
        v0 = v1.mListener; // androidx.appcompat.app.ActionBar$OnNavigationListener
        if (v0 == null) goto L_0022;
        // interface: androidx.appcompat.app.ActionBar$OnNavigationListener.onNavigationItemSelected -> boolean
        result = androidx.appcompat.app.ActionBar$OnNavigationListener.onNavigationItemSelected(v0, v4, v5, v6);
        return;
    }

    public int createCount() {
        v0 = this;
        v1 = v6;
        return;
    }

}
