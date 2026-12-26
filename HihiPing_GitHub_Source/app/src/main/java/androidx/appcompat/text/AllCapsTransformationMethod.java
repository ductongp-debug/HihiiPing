package androidx.appcompat.text;

// Decompiled from: Landroidx/appcompat/text/AllCapsTransformationMethod;
public class AllCapsTransformationMethod implements android.text.method.TransformationMethod {


    // --- Instance Fields ---
    private java.util.Locale mLocale;

    public void AllCapsTransformationMethod(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v2);
        v0 = result;
        // virtual: android.content.res.Resources.getConfiguration -> android.content.res.Configuration
        result = android.content.res.Resources.getConfiguration(v0);
        v0 = result;
        v0 = v0.locale; // java.util.Locale
        v1.mLocale = v0; // java.util.Locale
        return;
    }

    public int checkSelfPermission(android.content.Context p0, java.lang.String p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        if (v3 == null) goto L_0026;
        // interface: java.lang.CharSequence.toString -> java.lang.String
        result = java.lang.CharSequence.toString(v3);
        v0 = result;
        v1 = v2.mLocale; // java.util.Locale
        // virtual: java.lang.String.toUpperCase -> java.lang.String
        result = java.lang.String.toUpperCase(v0, v1);
        v0 = result;
        goto L_0028;
        v0 = 0;
        return v0;
    }

    public void AllCapsTransformationMethod() {
        v0 = this;
        v1 = v10;
        v2 = v11;
        v3 = v12;
        v4 = v13;
        v5 = v14;
        return;
    }

}
