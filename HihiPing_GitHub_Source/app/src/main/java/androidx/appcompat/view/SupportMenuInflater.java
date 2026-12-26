package androidx.appcompat.view;

// Decompiled from: Landroidx/appcompat/view/SupportMenuInflater;
public class SupportMenuInflater extends android.view.MenuInflater {

    // --- Static Fields ---
    static final java.lang.Class[] ACTION_PROVIDER_CONSTRUCTOR_SIGNATURE;
    static final java.lang.Class[] ACTION_VIEW_CONSTRUCTOR_SIGNATURE;
    static java.lang.String LOG_TAG;
    static final int NO_ID;
    private static java.lang.String XML_GROUP;
    private static java.lang.String XML_ITEM;
    private static java.lang.String XML_MENU;

    // --- Instance Fields ---
    final java.lang.Object[] mActionProviderConstructorArguments;
    final java.lang.Object[] mActionViewConstructorArguments;
     android.content.Context mContext;
    private java.lang.Object mRealOwner;

    static {
        v0 = "SupportMenuInflater";
        androidx.appcompat.view.SupportMenuInflater.LOG_TAG = v0; // static java.lang.String
        v0 = "group";
        androidx.appcompat.view.SupportMenuInflater.XML_GROUP = v0; // static java.lang.String
        v0 = "item";
        androidx.appcompat.view.SupportMenuInflater.XML_ITEM = v0; // static java.lang.String
        v0 = "menu";
        androidx.appcompat.view.SupportMenuInflater.XML_MENU = v0; // static java.lang.String
        v0 = 1;
        v0 = new java.lang.Class[v0];
        v1 = 0;
        v2 = android.content.Context.class;
        v0[v0] = v2;
        androidx.appcompat.view.SupportMenuInflater.ACTION_VIEW_CONSTRUCTOR_SIGNATURE = v0; // static java.lang.Class[]
        androidx.appcompat.view.SupportMenuInflater.ACTION_PROVIDER_CONSTRUCTOR_SIGNATURE = v0; // static java.lang.Class[]
        return;
    }

    public void SupportMenuInflater(android.content.Context p0) {
        v2 = this;
        v3 = p0;
        v2 = /* new android.view.MenuInflater(v3); */ android.view.MenuInflater.<init>(v2, v3);
        v2.mContext = v3; // android.content.Context
        v0 = 1;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = v3;
        v2.mActionViewConstructorArguments = v0; // java.lang.Object[]
        v2.mActionProviderConstructorArguments = v0; // java.lang.Object[]
        return;
    }

    private java.lang.Object findRealOwner(java.lang.Object p0) {
        v1 = this;
        v2 = p0;
        v0 = (v2 instanceof android.app.Activity) ? 1 : 0;
        if (v0 == null) goto L_0012;
        return v2;
        v0 = (v2 instanceof android.content.ContextWrapper) ? 1 : 0;
        if (v0 == null) goto L_0032;
        v0 = v2;
        v0 = (android.content.ContextWrapper) v0;
        // virtual: android.content.ContextWrapper.getBaseContext -> android.content.Context
        result = android.content.ContextWrapper.getBaseContext(v0);
        v0 = result;
        // direct: androidx.appcompat.view.SupportMenuInflater.findRealOwner -> java.lang.Object
        result = androidx.appcompat.view.SupportMenuInflater.findRealOwner(v1, v0);
        v0 = result;
        return v0;
        return v2;
    }

    private void parseMenu(org.xmlpull.v1.XmlPullParser p0, android.util.AttributeSet p1, android.view.Menu p2) {
        v10 = this;
        v11 = p0;
        v12 = p1;
        v13 = p2;
        v0 = new androidx.appcompat.view.SupportMenuInflater$MenuState();
        v0 = /* new androidx.appcompat.view.SupportMenuInflater$MenuState(v10, v13); */ androidx.appcompat.view.SupportMenuInflater$MenuState.<init>(v0, v10, v13);
        // interface: org.xmlpull.v1.XmlPullParser.getEventType -> int
        result = org.xmlpull.v1.XmlPullParser.getEventType(v11);
        v1 = result;
        v2 = 0;
        v3 = 0;
        v4 = 2;
        v5 = "menu";
        if (v1 != v4) goto L_0080;
        // interface: org.xmlpull.v1.XmlPullParser.getName -> java.lang.String
        result = org.xmlpull.v1.XmlPullParser.getName(v11);
        v4 = result;
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v4, v5);
        v6 = result;
        if (v6 == null) goto L_0050;
        // interface: org.xmlpull.v1.XmlPullParser.next -> int
        result = org.xmlpull.v1.XmlPullParser.next(v11);
        v1 = result;
        goto L_008e;
        v5 = new java.lang.RuntimeException();
        v6 = new java.lang.StringBuilder();
        v6 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v6);
        v7 = "Expecting menu, got ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v7);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v6);
        v6 = result;
        v5 = /* new java.lang.RuntimeException(v6); */ java.lang.RuntimeException.<init>(v5, v6);
        throw v5;
        // interface: org.xmlpull.v1.XmlPullParser.next -> int
        result = org.xmlpull.v1.XmlPullParser.next(v11);
        v1 = result;
        v4 = 1;
        if (v1 != v4) goto L_0026;
        v4 = 0;
        if (v4 != null) goto L_01a4;
        v6 = "item";
        v7 = "group";
        switch (v1) { /* packed/sparse-switch */ }
        goto L_0198;
        // interface: org.xmlpull.v1.XmlPullParser.getName -> java.lang.String
        result = org.xmlpull.v1.XmlPullParser.getName(v11);
        v8 = result;
        if (v2 == null) goto L_00ca;
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v8, v3);
        v9 = result;
        if (v9 == null) goto L_00ca;
        v2 = 0;
        v3 = 0;
        goto L_0198;
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v8, v7);
        v7 = result;
        if (v7 == null) goto L_00de;
        androidx.appcompat.view.SupportMenuInflater$MenuState.resetGroup(v0);
        goto L_0198;
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v8, v6);
        v6 = result;
        if (v6 == null) goto L_011e;
        // virtual: androidx.appcompat.view.SupportMenuInflater$MenuState.hasAddedItem -> boolean
        result = androidx.appcompat.view.SupportMenuInflater$MenuState.hasAddedItem(v0);
        v6 = result;
        if (v6 != null) goto L_0198;
        v6 = v0.itemActionProvider; // androidx.core.view.ActionProvider
        if (v6 == null) goto L_0116;
        v6 = v0.itemActionProvider; // androidx.core.view.ActionProvider
        // virtual: androidx.core.view.ActionProvider.hasSubMenu -> boolean
        result = androidx.core.view.ActionProvider.hasSubMenu(v6);
        v6 = result;
        if (v6 == null) goto L_0116;
        // virtual: androidx.appcompat.view.SupportMenuInflater$MenuState.addSubMenuItem -> android.view.SubMenu
        result = androidx.appcompat.view.SupportMenuInflater$MenuState.addSubMenuItem(v0);
        goto L_0198;
        androidx.appcompat.view.SupportMenuInflater$MenuState.addItem(v0);
        goto L_0198;
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v8, v5);
        v6 = result;
        if (v6 == null) goto L_0198;
        v4 = 1;
        goto L_0198;
        if (v2 == null) goto L_0134;
        goto L_0198;
        // interface: org.xmlpull.v1.XmlPullParser.getName -> java.lang.String
        result = org.xmlpull.v1.XmlPullParser.getName(v11);
        v8 = result;
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v8, v7);
        v7 = result;
        if (v7 == null) goto L_0150;
        androidx.appcompat.view.SupportMenuInflater$MenuState.readGroup(v0, v12);
        goto L_0198;
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v8, v6);
        v6 = result;
        if (v6 == null) goto L_0164;
        androidx.appcompat.view.SupportMenuInflater$MenuState.readItem(v0, v12);
        goto L_0198;
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v8, v5);
        v6 = result;
        if (v6 == null) goto L_0180;
        // virtual: androidx.appcompat.view.SupportMenuInflater$MenuState.addSubMenuItem -> android.view.SubMenu
        result = androidx.appcompat.view.SupportMenuInflater$MenuState.addSubMenuItem(v0);
        v6 = result;
        androidx.appcompat.view.SupportMenuInflater.parseMenu(v10, v11, v12, v6);
        goto L_0198;
        v2 = 1;
        v3 = v8;
        goto L_0198;
        v5 = new java.lang.RuntimeException();
        v6 = "Unexpected end of document";
        v5 = /* new java.lang.RuntimeException(v6); */ java.lang.RuntimeException.<init>(v5, v6);
        throw v5;
        // interface: org.xmlpull.v1.XmlPullParser.next -> int
        result = org.xmlpull.v1.XmlPullParser.next(v11);
        v1 = result;
        goto L_0090;
        return;
        v1 = v0;
        // op_0x73
        v0 = v0[v0];
        v0 = v0;
    }

     android.graphics.Typeface createFromResourcesFontFile(android.content.Context p0, android.content.res.Resources p1, int p2, java.lang.String p3, int p4) {
        v1 = this;
        v0 = v1.mRealOwner; // java.lang.Object
        if (v0 != null) goto L_001c;
        v0 = v1.mContext; // android.content.Context
        // direct: androidx.appcompat.view.SupportMenuInflater.findRealOwner -> java.lang.Object
        result = androidx.appcompat.view.SupportMenuInflater.findRealOwner(v1, v0);
        v0 = result;
        v1.mRealOwner = v0; // java.lang.Object
        v0 = v1.mRealOwner; // java.lang.Object
        return v0;
    }

    public androidx.core.provider.FontsContractCompat$FontInfo findBestInfo(androidx.core.provider.FontsContractCompat$FontInfo[] p0, int p1) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v0 = "Error inflating menu XML";
        v1 = (v6 instanceof androidx.core.internal.view.SupportMenu) ? 1 : 0;
        if (v1 != null) goto L_0022;
        android.view.MenuInflater.inflate(v4, v5, v6);
        return;
        v1 = 0;
        v2 = v4.mContext; // android.content.Context
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v2);
        v2 = result;
        // virtual: android.content.res.Resources.getLayout -> android.content.res.XmlResourceParser
        result = android.content.res.Resources.getLayout(v2, v5);
        v2 = result;
        v1 = v2;
        // static: android.util.Xml.asAttributeSet -> android.util.AttributeSet
        result = android.util.Xml.asAttributeSet(v1);
        v2 = result;
        androidx.appcompat.view.SupportMenuInflater.parseMenu(v4, v1, v2, v6);
        if (v1 == null) goto L_0052;
        android.content.res.XmlResourceParser.close(v1);
        return;
        v0 = exception;
        goto L_0074;
        v2 = exception;
        v3 = new android.view.InflateException();
        v3 = /* new android.view.InflateException(v0, v2); */ android.view.InflateException.<init>(v3, v0, v2);
        throw v3;
        v2 = exception;
        v3 = new android.view.InflateException();
        v3 = /* new android.view.InflateException(v0, v2); */ android.view.InflateException.<init>(v3, v0, v2);
        throw v3;
        if (v1 == null) goto L_007e;
        android.content.res.XmlResourceParser.close(v1);
        throw v0;
    }

}
