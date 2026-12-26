package androidx.core.content.res;

// Decompiled from: Landroidx/core/content/res/TypedArrayUtils;
public class TypedArrayUtils {

    // --- Static Fields ---
    private static java.lang.String NAMESPACE;

    static {
        v0 = "http://schemas.android.com/apk/res/android";
        androidx.core.content.res.TypedArrayUtils.NAMESPACE = v0; // static java.lang.String
        return;
    }

    private void TypedArrayUtils() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static int getAttr(android.content.Context p0, int p1, int p2) {
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v0 = new android.util.TypedValue();
        v0 = /* new android.util.TypedValue(); */ android.util.TypedValue.<init>(v0);
        // virtual: android.content.Context.getTheme -> android.content.res.Resources$Theme
        result = android.content.Context.getTheme(v3);
        v1 = result;
        v2 = 1;
        // virtual: android.content.res.Resources$Theme.resolveAttribute -> boolean
        result = android.content.res.Resources$Theme.resolveAttribute(v1, v4, v0, v2);
        v1 = v0.resourceId; // int
        if (v1 == null) goto L_0030;
        return v4;
        return v5;
    }

    public static boolean getBoolean(android.content.res.TypedArray p0, int p1, int p2, boolean p3) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v2, v4, v5);
        v0 = result;
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v2, v3, v0);
        v1 = result;
        return v1;
    }

    public static android.graphics.drawable.Drawable getDrawable(android.content.res.TypedArray p0, int p1, int p2) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        // virtual: android.content.res.TypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = android.content.res.TypedArray.getDrawable(v1, v2);
        v0 = result;
        if (v0 != null) goto L_0020;
        // virtual: android.content.res.TypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = android.content.res.TypedArray.getDrawable(v1, v3);
        v0 = result;
        return v0;
    }

    public static int getInt(android.content.res.TypedArray p0, int p1, int p2, int p3) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        // virtual: android.content.res.TypedArray.getInt -> int
        result = android.content.res.TypedArray.getInt(v2, v4, v5);
        v0 = result;
        // virtual: android.content.res.TypedArray.getInt -> int
        result = android.content.res.TypedArray.getInt(v2, v3, v0);
        v1 = result;
        return v1;
    }

    public static boolean getNamedBoolean(android.content.res.TypedArray p0, org.xmlpull.v1.XmlPullParser p1, java.lang.String p2, int p3, boolean p4) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v6 = p4;
        // static: androidx.core.content.res.TypedArrayUtils.hasAttribute -> boolean
        result = androidx.core.content.res.TypedArrayUtils.hasAttribute(v3, v4);
        v0 = result;
        if (v0 != null) goto L_0022;
        return v6;
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v2, v5, v6);
        v1 = result;
        return v1;
    }

    public static int getNamedColor(android.content.res.TypedArray p0, org.xmlpull.v1.XmlPullParser p1, java.lang.String p2, int p3, int p4) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v6 = p4;
        // static: androidx.core.content.res.TypedArrayUtils.hasAttribute -> boolean
        result = androidx.core.content.res.TypedArrayUtils.hasAttribute(v3, v4);
        v0 = result;
        if (v0 != null) goto L_0022;
        return v6;
        // virtual: android.content.res.TypedArray.getColor -> int
        result = android.content.res.TypedArray.getColor(v2, v5, v6);
        v1 = result;
        return v1;
    }

    public static androidx.core.content.res.ComplexColorCompat getNamedComplexColor(android.content.res.TypedArray p0, org.xmlpull.v1.XmlPullParser p1, android.content.res.Resources$Theme p2, java.lang.String p3, int p4, int p5) {
        v3 = p0;
        v4 = p1;
        v5 = p2;
        v6 = p3;
        v7 = p4;
        v8 = p5;
        // static: androidx.core.content.res.TypedArrayUtils.hasAttribute -> boolean
        result = androidx.core.content.res.TypedArrayUtils.hasAttribute(v4, v6);
        v0 = result;
        if (v0 == null) goto L_007a;
        v0 = new android.util.TypedValue();
        v0 = /* new android.util.TypedValue(); */ android.util.TypedValue.<init>(v0);
        // virtual: android.content.res.TypedArray.getValue -> boolean
        result = android.content.res.TypedArray.getValue(v3, v7, v0);
        v1 = v0.type; // int
        v2 = 28;
        if (v1 < v2) goto L_005a;
        v1 = v0.type; // int
        v2 = 31;
        if (v1 > v2) goto L_005a;
        v1 = v0.data; // int
        // static: androidx.core.content.res.ComplexColorCompat.from -> androidx.core.content.res.ComplexColorCompat
        result = androidx.core.content.res.ComplexColorCompat.from(v1);
        v1 = result;
        return v1;
        // virtual: android.content.res.TypedArray.getResources -> android.content.res.Resources
        result = android.content.res.TypedArray.getResources(v3);
        v1 = result;
        v2 = 0;
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v3, v7, v2);
        v2 = result;
        // static: androidx.core.content.res.ComplexColorCompat.inflate -> androidx.core.content.res.ComplexColorCompat
        result = androidx.core.content.res.ComplexColorCompat.inflate(v1, v2, v5);
        v1 = result;
        if (v1 == null) goto L_007a;
        return v1;
        // static: androidx.core.content.res.ComplexColorCompat.from -> androidx.core.content.res.ComplexColorCompat
        result = androidx.core.content.res.ComplexColorCompat.from(v8);
        v0 = result;
        return v0;
    }

    public static float getNamedFloat(android.content.res.TypedArray p0, org.xmlpull.v1.XmlPullParser p1, java.lang.String p2, int p3, float p4) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v6 = p4;
        // static: androidx.core.content.res.TypedArrayUtils.hasAttribute -> boolean
        result = androidx.core.content.res.TypedArrayUtils.hasAttribute(v3, v4);
        v0 = result;
        if (v0 != null) goto L_0022;
        return v6;
        // virtual: android.content.res.TypedArray.getFloat -> float
        result = android.content.res.TypedArray.getFloat(v2, v5, v6);
        v1 = result;
        return v1;
    }

    public static int getNamedInt(android.content.res.TypedArray p0, org.xmlpull.v1.XmlPullParser p1, java.lang.String p2, int p3, int p4) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v6 = p4;
        // static: androidx.core.content.res.TypedArrayUtils.hasAttribute -> boolean
        result = androidx.core.content.res.TypedArrayUtils.hasAttribute(v3, v4);
        v0 = result;
        if (v0 != null) goto L_0022;
        return v6;
        // virtual: android.content.res.TypedArray.getInt -> int
        result = android.content.res.TypedArray.getInt(v2, v5, v6);
        v1 = result;
        return v1;
    }

    public static int getNamedResourceId(android.content.res.TypedArray p0, org.xmlpull.v1.XmlPullParser p1, java.lang.String p2, int p3, int p4) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v6 = p4;
        // static: androidx.core.content.res.TypedArrayUtils.hasAttribute -> boolean
        result = androidx.core.content.res.TypedArrayUtils.hasAttribute(v3, v4);
        v0 = result;
        if (v0 != null) goto L_0022;
        return v6;
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v2, v5, v6);
        v1 = result;
        return v1;
    }

    public static java.lang.String getNamedString(android.content.res.TypedArray p0, org.xmlpull.v1.XmlPullParser p1, java.lang.String p2, int p3) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        // static: androidx.core.content.res.TypedArrayUtils.hasAttribute -> boolean
        result = androidx.core.content.res.TypedArrayUtils.hasAttribute(v3, v4);
        v0 = result;
        if (v0 != null) goto L_0020;
        v1 = 0;
        return v1;
        // virtual: android.content.res.TypedArray.getString -> java.lang.String
        result = android.content.res.TypedArray.getString(v2, v5);
        v1 = result;
        return v1;
    }

    public static int getResourceId(android.content.res.TypedArray p0, int p1, int p2, int p3) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v2, v4, v5);
        v0 = result;
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v2, v3, v0);
        v1 = result;
        return v1;
    }

    public static java.lang.String getString(android.content.res.TypedArray p0, int p1, int p2) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        // virtual: android.content.res.TypedArray.getString -> java.lang.String
        result = android.content.res.TypedArray.getString(v1, v2);
        v0 = result;
        if (v0 != null) goto L_0020;
        // virtual: android.content.res.TypedArray.getString -> java.lang.String
        result = android.content.res.TypedArray.getString(v1, v3);
        v0 = result;
        return v0;
    }

    public static java.lang.CharSequence getText(android.content.res.TypedArray p0, int p1, int p2) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        // virtual: android.content.res.TypedArray.getText -> java.lang.CharSequence
        result = android.content.res.TypedArray.getText(v1, v2);
        v0 = result;
        if (v0 != null) goto L_0020;
        // virtual: android.content.res.TypedArray.getText -> java.lang.CharSequence
        result = android.content.res.TypedArray.getText(v1, v3);
        v0 = result;
        return v0;
    }

    public static java.lang.CharSequence[] getTextArray(android.content.res.TypedArray p0, int p1, int p2) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        // virtual: android.content.res.TypedArray.getTextArray -> java.lang.CharSequence[]
        result = android.content.res.TypedArray.getTextArray(v1, v2);
        v0 = result;
        if (v0 != null) goto L_0020;
        // virtual: android.content.res.TypedArray.getTextArray -> java.lang.CharSequence[]
        result = android.content.res.TypedArray.getTextArray(v1, v3);
        v0 = result;
        return v0;
    }

    public static boolean hasAttribute(org.xmlpull.v1.XmlPullParser p0, java.lang.String p1) {
        v1 = p0;
        v2 = p1;
        v0 = "http://schemas.android.com/apk/res/android";
        // interface: org.xmlpull.v1.XmlPullParser.getAttributeValue -> java.lang.String
        result = org.xmlpull.v1.XmlPullParser.getAttributeValue(v1, v0, v2);
        v0 = result;
        if (v0 == null) goto L_001e;
        v0 = 1;
        goto L_0020;
        v0 = 0;
        return v0;
    }

    public static android.content.res.TypedArray obtainAttributes(android.content.res.Resources p0, android.content.res.Resources$Theme p1, android.util.AttributeSet p2, int[] p3) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v4 = p3;
        if (v2 != null) goto L_001e;
        // virtual: android.content.res.Resources.obtainAttributes -> android.content.res.TypedArray
        result = android.content.res.Resources.obtainAttributes(v1, v3, v4);
        v0 = result;
        return v0;
        v0 = 0;
        // virtual: android.content.res.Resources$Theme.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.res.Resources$Theme.obtainStyledAttributes(v2, v3, v4, v0, v0);
        v0 = result;
        return v0;
    }

    public static android.util.TypedValue peekNamedValue(android.content.res.TypedArray p0, org.xmlpull.v1.XmlPullParser p1, java.lang.String p2, int p3) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        // static: androidx.core.content.res.TypedArrayUtils.hasAttribute -> boolean
        result = androidx.core.content.res.TypedArrayUtils.hasAttribute(v3, v4);
        v0 = result;
        if (v0 != null) goto L_0020;
        v1 = 0;
        return v1;
        // virtual: android.content.res.TypedArray.peekValue -> android.util.TypedValue
        result = android.content.res.TypedArray.peekValue(v2, v5);
        v1 = result;
        return v1;
    }

}
