package androidx.core.content.res;

// Decompiled from: Landroidx/core/content/res/ComplexColorCompat;
public final class ComplexColorCompat {

    // --- Static Fields ---
    private static java.lang.String LOG_TAG;

    // --- Instance Fields ---
    private int mColor;
    private final android.content.res.ColorStateList mColorStateList;
    private final android.graphics.Shader mShader;

    static {
        v0 = "ComplexColorCompat";
        androidx.core.content.res.ComplexColorCompat.LOG_TAG = v0; // static java.lang.String
        return;
    }

    private void ComplexColorCompat(android.graphics.Shader p0, android.content.res.ColorStateList p1, int p2) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.mShader = v1; // android.graphics.Shader
        v0.mColorStateList = v2; // android.content.res.ColorStateList
        v0.mColor = v3; // int
        return;
    }

    private static androidx.core.content.res.ComplexColorCompat createFromXml(android.content.res.Resources p0, int p1, android.content.res.Resources$Theme p2) {
        v7 = p0;
        v8 = p1;
        v9 = p2;
        // virtual: android.content.res.Resources.getXml -> android.content.res.XmlResourceParser
        result = android.content.res.Resources.getXml(v7, v8);
        v0 = result;
        // static: android.util.Xml.asAttributeSet -> android.util.AttributeSet
        result = android.util.Xml.asAttributeSet(v0);
        v1 = result;
        // interface: org.xmlpull.v1.XmlPullParser.next -> int
        result = org.xmlpull.v1.XmlPullParser.next(v0);
        v2 = result;
        v3 = v2;
        v4 = 1;
        v5 = 2;
        if (v2 == v5) goto L_0034;
        if (v3 == v4) goto L_0034;
        goto L_001c;
        if (v3 != v5) goto L_00e6;
        // interface: org.xmlpull.v1.XmlPullParser.getName -> java.lang.String
        result = org.xmlpull.v1.XmlPullParser.getName(v0);
        v2 = result;
        v5 = -1;
        // virtual: java.lang.String.hashCode -> int
        result = java.lang.String.hashCode(v2);
        v6 = result;
        switch (v6) { /* packed/sparse-switch */ }
        goto L_007c;
        v4 = "selector";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v2, v4);
        v4 = result;
        if (v4 == null) goto L_0050;
        v4 = 0;
        goto L_007e;
        v6 = "gradient";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v2, v6);
        v6 = result;
        if (v6 == null) goto L_0050;
        goto L_007e;
        v4 = -1;
        switch (v4) { /* packed/sparse-switch */ }
        v4 = new org.xmlpull.v1.XmlPullParserException();
        v5 = new java.lang.StringBuilder();
        v5 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v5);
        // interface: org.xmlpull.v1.XmlPullParser.getPositionDescription -> java.lang.String
        result = org.xmlpull.v1.XmlPullParser.getPositionDescription(v0);
        v6 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        v6 = ": unsupported complex color tag ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v5);
        v5 = result;
        v4 = /* new org.xmlpull.v1.XmlPullParserException(v5); */ org.xmlpull.v1.XmlPullParserException.<init>(v4, v5);
        throw v4;
        // static: androidx.core.content.res.GradientColorInflaterCompat.createFromXmlInner -> android.graphics.Shader
        result = androidx.core.content.res.GradientColorInflaterCompat.createFromXmlInner(v7, v0, v1, v9);
        v4 = result;
        // static: androidx.core.content.res.ComplexColorCompat.from -> androidx.core.content.res.ComplexColorCompat
        result = androidx.core.content.res.ComplexColorCompat.from(v4);
        v4 = result;
        return v4;
        // static: androidx.core.content.res.ColorStateListInflaterCompat.createFromXmlInner -> android.content.res.ColorStateList
        result = androidx.core.content.res.ColorStateListInflaterCompat.createFromXmlInner(v7, v0, v1, v9);
        v4 = result;
        // static: androidx.core.content.res.ComplexColorCompat.from -> androidx.core.content.res.ComplexColorCompat
        result = androidx.core.content.res.ComplexColorCompat.from(v4);
        v4 = result;
        return v4;
        v2 = new org.xmlpull.v1.XmlPullParserException();
        v4 = "No start tag found";
        v2 = /* new org.xmlpull.v1.XmlPullParserException(v4); */ org.xmlpull.v1.XmlPullParserException.<init>(v2, v4);
        throw v2;
        v0 = v63280;
        v5 = v0.field_62431; // Object
        v7 = v4;
        v0 = v0;
        v0 = v0;
        switch (v0) { /* packed/sparse-switch */ }
    }

    static androidx.core.content.res.ComplexColorCompat from(int p0) {
        v2 = p0;
        v0 = new androidx.core.content.res.ComplexColorCompat();
        v1 = 0;
        v0 = /* new androidx.core.content.res.ComplexColorCompat(v1, v1, v2); */ androidx.core.content.res.ComplexColorCompat.<init>(v0, v1, v1, v2);
        return v0;
    }

    static androidx.core.content.res.ComplexColorCompat from(android.content.res.ColorStateList p0) {
        v3 = p0;
        v0 = new androidx.core.content.res.ComplexColorCompat();
        // virtual: android.content.res.ColorStateList.getDefaultColor -> int
        result = android.content.res.ColorStateList.getDefaultColor(v3);
        v1 = result;
        v2 = 0;
        v0 = /* new androidx.core.content.res.ComplexColorCompat(v2, v3, v1); */ androidx.core.content.res.ComplexColorCompat.<init>(v0, v2, v3, v1);
        return v0;
    }

    static androidx.core.content.res.ComplexColorCompat from(android.graphics.Shader p0) {
        v3 = p0;
        v0 = new androidx.core.content.res.ComplexColorCompat();
        v1 = 0;
        v2 = 0;
        v0 = /* new androidx.core.content.res.ComplexColorCompat(v3, v1, v2); */ androidx.core.content.res.ComplexColorCompat.<init>(v0, v3, v1, v2);
        return v0;
    }

    public static androidx.core.content.res.ComplexColorCompat inflate(android.content.res.Resources p0, int p1, android.content.res.Resources$Theme p2) {
        v3 = p0;
        v4 = p1;
        v5 = p2;
        // static: androidx.core.content.res.ComplexColorCompat.createFromXml -> androidx.core.content.res.ComplexColorCompat
        result = androidx.core.content.res.ComplexColorCompat.createFromXml(v3, v4, v5);
        v0 = result;
        return v0;
        v0 = exception;
        v1 = "ComplexColorCompat";
        v2 = "Failed to inflate ComplexColor.";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v2, v0);
        v0 = 0;
        return v0;
    }

    public android.graphics.drawable.Drawable getCircularRevealOverlayDrawable() {
        v1 = this;
        v0 = v1.mColor; // int
        return v0;
    }

    public int getCircularRevealScrimColor() {
        v1 = this;
        v0 = v1.mShader; // android.graphics.Shader
        return v0;
    }

    public boolean isOpaque() {
        v1 = this;
        v0 = v1.mShader; // android.graphics.Shader
        if (v0 == null) goto L_0010;
        v0 = 1;
        goto L_0012;
        v0 = 0;
        return v0;
    }

    public void setCircularRevealOverlayDrawable(android.graphics.drawable.Drawable p0) {
        v1 = this;
        v0 = v1.mShader; // android.graphics.Shader
        if (v0 != null) goto L_0024;
        v0 = v1.mColorStateList; // android.content.res.ColorStateList
        if (v0 == null) goto L_0024;
        // virtual: android.content.res.ColorStateList.isStateful -> boolean
        result = android.content.res.ColorStateList.isStateful(v0);
        v0 = result;
        if (v0 == null) goto L_0024;
        v0 = 1;
        goto L_0026;
        v0 = 0;
        return v0;
    }

    public void setCircularRevealScrimColor(int p0) {
        v3 = this;
        v4 = p0;
        v0 = 0;
        // virtual: androidx.core.content.res.ComplexColorCompat.isStateful -> boolean
        result = androidx.core.content.res.ComplexColorCompat.isStateful(v3);
        v1 = result;
        if (v1 == null) goto L_0038;
        v1 = v3.mColorStateList; // android.content.res.ColorStateList
        // virtual: android.content.res.ColorStateList.getDefaultColor -> int
        result = android.content.res.ColorStateList.getDefaultColor(v1);
        v2 = result;
        // virtual: android.content.res.ColorStateList.getColorForState -> int
        result = android.content.res.ColorStateList.getColorForState(v1, v4, v2);
        v1 = result;
        v2 = v3.mColor; // int
        if (v1 == v2) goto L_0038;
        v0 = 1;
        v3.mColor = v1; // int
        return v0;
    }

    public void setRevealInfo(com.google.android.material.circularreveal.CircularRevealWidget$RevealInfo p0) {
        v0 = this;
        v1 = p0;
        v0.mColor = v1; // int
        return;
    }

    static {
        v1 = v5;
        // virtual: androidx.core.content.res.ComplexColorCompat.isGradient -> boolean
        result = androidx.core.content.res.ComplexColorCompat.isGradient(v1);
        v0 = result;
        if (v0 != null) goto L_001e;
        v0 = v1.mColor; // int
        if (v0 == null) goto L_001a;
        goto L_001e;
        v0 = 0;
        goto L_0020;
        v0 = 1;
        return v0;
    }

}
