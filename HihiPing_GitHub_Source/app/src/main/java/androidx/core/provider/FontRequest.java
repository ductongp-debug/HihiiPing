package androidx.core.provider;

// Decompiled from: Landroidx/core/provider/FontRequest;
public final class FontRequest {


    // --- Instance Fields ---
    private final java.util.List mCertificates;
    private final int mCertificatesArray;
    private final java.lang.String mIdentifier;
    private final java.lang.String mProviderAuthority;
    private final java.lang.String mProviderPackage;
    private final java.lang.String mQuery;

    public void FontRequest(java.lang.String p0, java.lang.String p1, java.lang.String p2, int p3) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v7 = p2;
        v8 = p3;
        v4 = /* new java.lang.Object(); */ java.lang.Object.<init>(v4);
        // static: androidx.core.util.Preconditions.checkNotNull -> java.lang.Object
        result = androidx.core.util.Preconditions.checkNotNull(v5);
        v0 = result;
        v0 = (java.lang.String) v0;
        v4.mProviderAuthority = v0; // java.lang.String
        // static: androidx.core.util.Preconditions.checkNotNull -> java.lang.Object
        result = androidx.core.util.Preconditions.checkNotNull(v6);
        v1 = result;
        v1 = (java.lang.String) v0;
        v4.mProviderPackage = v1; // java.lang.String
        // static: androidx.core.util.Preconditions.checkNotNull -> java.lang.Object
        result = androidx.core.util.Preconditions.checkNotNull(v7);
        v2 = result;
        v2 = (java.lang.String) v0;
        v4.mQuery = v2; // java.lang.String
        v3 = 0;
        v4.mCertificates = v3; // java.util.List
        if (v8 == null) goto L_0058;
        v3 = 1;
        goto L_005a;
        v3 = 0;
        androidx.core.util.Preconditions.checkArgument(v3);
        v4.mCertificatesArray = v8; // int
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(v0); */ java.lang.StringBuilder.<init>(v3, v0);
        v0 = "-";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v0);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v0);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v0 = result;
        v4.mIdentifier = v0; // java.lang.String
        return;
    }

    public void FontRequest(java.lang.String p0, java.lang.String p1, java.lang.String p2, java.util.List p3) {
        v4 = this;
        v5 = p0;
        v6 = p1;
        v7 = p2;
        v8 = p3;
        v4 = /* new java.lang.Object(); */ java.lang.Object.<init>(v4);
        // static: androidx.core.util.Preconditions.checkNotNull -> java.lang.Object
        result = androidx.core.util.Preconditions.checkNotNull(v5);
        v0 = result;
        v0 = (java.lang.String) v0;
        v4.mProviderAuthority = v0; // java.lang.String
        // static: androidx.core.util.Preconditions.checkNotNull -> java.lang.Object
        result = androidx.core.util.Preconditions.checkNotNull(v6);
        v1 = result;
        v1 = (java.lang.String) v0;
        v4.mProviderPackage = v1; // java.lang.String
        // static: androidx.core.util.Preconditions.checkNotNull -> java.lang.Object
        result = androidx.core.util.Preconditions.checkNotNull(v7);
        v2 = result;
        v2 = (java.lang.String) v0;
        v4.mQuery = v2; // java.lang.String
        // static: androidx.core.util.Preconditions.checkNotNull -> java.lang.Object
        result = androidx.core.util.Preconditions.checkNotNull(v8);
        v3 = result;
        v3 = (java.util.List) v0;
        v4.mCertificates = v3; // java.util.List
        v3 = 0;
        v4.mCertificatesArray = v3; // int
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(v0); */ java.lang.StringBuilder.<init>(v3, v0);
        v0 = "-";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v0);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v0);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v0 = result;
        v4.mIdentifier = v0; // java.lang.String
        return;
    }

    public void FontRequest(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v0 = v1.mCertificates; // java.util.List
        return v0;
    }

    public void FontRequest(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v1 = this;
        v0 = v1.mCertificatesArray; // int
        return v0;
    }

    public java.lang.CharSequence getHint() {
        v1 = this;
        v0 = v1.mIdentifier; // java.lang.String
        return v0;
    }

    public java.lang.CharSequence getHintFromLayout() {
        v1 = this;
        v0 = v1.mProviderAuthority; // java.lang.String
        return v0;
    }

    public android.view.ViewParent getParent() {
        v1 = this;
        v0 = v1.mProviderPackage; // java.lang.String
        return v0;
    }

    public com.google.android.material.textfield.TextInputLayout getTextInputLayout() {
        v1 = this;
        v0 = v1.mQuery; // java.lang.String
        return v0;
    }

    public android.view.inputmethod.InputConnection onCreateInputConnection(android.view.inputmethod.EditorInfo p0) {
        v6 = this;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "FontRequest {mProviderAuthority: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = v6.mProviderAuthority; // java.lang.String
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = ", mProviderPackage: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = v6.mProviderPackage; // java.lang.String
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = ", mQuery: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = v6.mQuery; // java.lang.String
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = ", mCertificates:";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = 0;
        v2 = v6.mCertificates; // java.util.List
        // interface: java.util.List.size -> int
        result = java.util.List.size(v2);
        v2 = result;
        if (v1 >= v2) goto L_00fc;
        v2 = " [";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v2);
        v2 = v6.mCertificates; // java.util.List
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v2, v1);
        v2 = result;
        v2 = (java.util.List) v0;
        v3 = 0;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v2);
        v4 = result;
        if (v3 >= v4) goto L_00ea;
        v4 = " \"";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v4);
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v2, v3);
        v4 = result;
        v4 = (byte[]) v0;
        v5 = 0;
        // static: android.util.Base64.encodeToString -> java.lang.String
        result = android.util.Base64.encodeToString(v4, v5);
        v5 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v5);
        v5 = "\"";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v5);
        v3 = v3 + 1;
        goto L_00a4;
        v3 = " ]";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v3);
        v1 = v1 + 1;
        goto L_0076;
        v1 = "}";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "mCertificatesArray: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = v6.mCertificatesArray; // int
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v1 = result;
        return v1;
    }

}
