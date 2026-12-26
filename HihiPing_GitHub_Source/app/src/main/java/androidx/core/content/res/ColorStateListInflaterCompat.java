package androidx.core.content.res;

// Decompiled from: Landroidx/core/content/res/ColorStateListInflaterCompat;
public final class ColorStateListInflaterCompat {

    // --- Static Fields ---
    private static final int DEFAULT_COLOR;

    private void ColorStateListInflaterCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static android.content.res.ColorStateList createFromXml(android.content.res.Resources p0, org.xmlpull.v1.XmlPullParser p1, android.content.res.Resources$Theme p2) {
        v4 = p0;
        v5 = p1;
        v6 = p2;
        // static: android.util.Xml.asAttributeSet -> android.util.AttributeSet
        result = android.util.Xml.asAttributeSet(v5);
        v0 = result;
        // interface: org.xmlpull.v1.XmlPullParser.next -> int
        result = org.xmlpull.v1.XmlPullParser.next(v5);
        v1 = result;
        v2 = v1;
        v3 = 2;
        if (v1 == v3) goto L_002c;
        v1 = 1;
        if (v2 == v1) goto L_002c;
        goto L_0014;
        if (v2 != v3) goto L_003a;
        // static: androidx.core.content.res.ColorStateListInflaterCompat.createFromXmlInner -> android.content.res.ColorStateList
        result = androidx.core.content.res.ColorStateListInflaterCompat.createFromXmlInner(v4, v5, v0, v6);
        v1 = result;
        return v1;
        v1 = new org.xmlpull.v1.XmlPullParserException();
        v3 = "No start tag found";
        v1 = /* new org.xmlpull.v1.XmlPullParserException(v3); */ org.xmlpull.v1.XmlPullParserException.<init>(v1, v3);
        throw v1;
    }

    public static android.content.res.ColorStateList createFromXmlInner(android.content.res.Resources p0, org.xmlpull.v1.XmlPullParser p1, android.util.AttributeSet p2, android.content.res.Resources$Theme p3) {
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v7 = p3;
        // interface: org.xmlpull.v1.XmlPullParser.getName -> java.lang.String
        result = org.xmlpull.v1.XmlPullParser.getName(v5);
        v0 = result;
        v1 = "selector";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v0, v1);
        v1 = result;
        if (v1 == null) goto L_0034;
        // static: androidx.core.content.res.ColorStateListInflaterCompat.inflate -> android.content.res.ColorStateList
        result = androidx.core.content.res.ColorStateListInflaterCompat.inflate(v4, v5, v6, v7);
        v1 = result;
        return v1;
        v1 = new org.xmlpull.v1.XmlPullParserException();
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        // interface: org.xmlpull.v1.XmlPullParser.getPositionDescription -> java.lang.String
        result = org.xmlpull.v1.XmlPullParser.getPositionDescription(v5);
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        v3 = ": invalid color state list tag ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v0);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        v1 = /* new org.xmlpull.v1.XmlPullParserException(v2); */ org.xmlpull.v1.XmlPullParserException.<init>(v1, v2);
        throw v1;
    }

    private static android.content.res.ColorStateList inflate(android.content.res.Resources p0, org.xmlpull.v1.XmlPullParser p1, android.util.AttributeSet p2, android.content.res.Resources$Theme p3) {
        v22 = p0;
        v23 = p1;
        v24 = p2;
        v25 = p3;
        v0 = v24;
        result = org.xmlpull.v1.XmlPullParser.getDepth(v23); // int
        v1 = result;
        v2 = 1;
        v1 += v2;
        v3 = nanf; // 0xffff0000
        v4 = 20;
        v4 = new int[v4];
        v5 = v4.length;
        v5 = new int[v5];
        v6 = 0;
        result = org.xmlpull.v1.XmlPullParser.next(v23); // int
        v7 = result;
        v8 = v7;
        if (v7 == v2) goto L_01fe;
        result = org.xmlpull.v1.XmlPullParser.getDepth(v23); // int
        v7 = result;
        v10 = v7;
        if (v7 >= v1) goto L_006c;
        v7 = 3;
        if (v8 == v7) goto L_0058;
        goto L_006c;
        v11 = v22;
        v12 = v25;
        v16 = v1;
        v18 = v3;
        goto L_020e;
        v7 = 2;
        if (v8 != v7) goto L_01e0;
        if (v10 > v1) goto L_01e0;
        result = org.xmlpull.v1.XmlPullParser.getName(v23); // java.lang.String
        v7 = result;
        v11 = "item";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v7, v11);
        v7 = result;
        if (v7 != null) goto L_00a4;
        v11 = v22;
        v12 = v25;
        v16 = v1;
        v18 = v3;
        goto L_01f0;
        v7 = androidx.core.R$styleable.ColorStateListItem; // static int[]
        v11 = v22;
        v12 = v25;
        // static: androidx.core.content.res.ColorStateListInflaterCompat.obtainAttributes -> android.content.res.TypedArray
        result = androidx.core.content.res.ColorStateListInflaterCompat.obtainAttributes(v11, v12, v0, v7);
        v7 = result;
        v13 = androidx.core.R$styleable.ColorStateListItem_android_color; // static int
        v14 = -65281;
        // virtual: android.content.res.TypedArray.getColor -> int
        result = android.content.res.TypedArray.getColor(v7, v13, v14);
        v13 = result;
        v14 = 1.0f; // 0x3f800000
        v15 = androidx.core.R$styleable.ColorStateListItem_android_alpha; // static int
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v7, v15);
        v15 = result;
        if (v15 == null) goto L_00ec;
        v15 = androidx.core.R$styleable.ColorStateListItem_android_alpha; // static int
        // virtual: android.content.res.TypedArray.getFloat -> float
        result = android.content.res.TypedArray.getFloat(v7, v15, v14);
        v14 = result;
        goto L_0108;
        v15 = androidx.core.R$styleable.ColorStateListItem_alpha; // static int
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v7, v15);
        v15 = result;
        if (v15 == null) goto L_0108;
        v15 = androidx.core.R$styleable.ColorStateListItem_alpha; // static int
        // virtual: android.content.res.TypedArray.getFloat -> float
        result = android.content.res.TypedArray.getFloat(v7, v15, v14);
        v14 = result;
        android.content.res.TypedArray.recycle(v7);
        v15 = 0;
        result = android.util.AttributeSet.getAttributeCount(v24); // int
        v2 = result;
        v9 = new int[v2];
        v16 = 0;
        v21 = v16;
        v16 = v1;
        v1 = v21;
        if (v1 >= v2) goto L_018e;
        v17 = v2;
        // interface: android.util.AttributeSet.getAttributeNameResource -> int
        result = android.util.AttributeSet.getAttributeNameResource(v0, v1);
        v2 = result;
        v18 = v3;
        v3 = 16843173;
        if (v2 == v3) goto L_0180;
        v3 = 16843551;
        if (v2 == v3) goto L_0180;
        v3 = androidx.core.R$attr.alpha; // static int
        if (v2 == v3) goto L_0180;
        v3 = v15 + 1;
        v19 = v3;
        v3 = 0;
        // interface: android.util.AttributeSet.getAttributeBooleanValue -> boolean
        result = android.util.AttributeSet.getAttributeBooleanValue(v0, v1, v3);
        v20 = result;
        if (v20 == null) goto L_0176;
        v3 = v2;
        goto L_0178;
        v3 = -v2;
        v0[v9] = v3;
        v15 = v19;
        v1 = v1 + 1;
        v2 = v17;
        v3 = v18;
        goto L_012c;
        v17 = v2;
        v18 = v3;
        // static: android.util.StateSet.trimStateSet -> int[]
        result = android.util.StateSet.trimStateSet(v9, v15);
        v1 = result;
        // static: androidx.core.content.res.ColorStateListInflaterCompat.modulateColorAlpha -> int
        result = androidx.core.content.res.ColorStateListInflaterCompat.modulateColorAlpha(v13, v14);
        v2 = result;
        if (v6 == null) goto L_01b8;
        v3 = v1.length;
        if (v3 != null) goto L_01b2;
        goto L_01b8;
        v3 = v18;
        goto L_01ba;
        v3 = v2;
        // static: androidx.core.content.res.GrowingArrayUtils.append -> int[]
        result = androidx.core.content.res.GrowingArrayUtils.append(v5, v6, v2);
        v5 = result;
        // static: androidx.core.content.res.GrowingArrayUtils.append -> java.lang.Object[]
        result = androidx.core.content.res.GrowingArrayUtils.append(v4, v6, v1);
        v9 = result;
        v4 = v9;
        v4 = (int[][]) v0;
        v6 = v6 + 1;
        v1 = v16;
        v2 = 1;
        goto L_0034;
        v11 = v22;
        v12 = v25;
        v16 = v1;
        v18 = v3;
        v1 = v16;
        v3 = v18;
        v2 = 1;
        goto L_0034;
        v11 = v22;
        v12 = v25;
        v16 = v1;
        v18 = v3;
        v1 = new int[v6];
        v2 = new int[v6];
        v3 = 0;
        java.lang.System.arraycopy(v5, v3, v1, v3, v6);
        java.lang.System.arraycopy(v4, v3, v2, v3, v6);
        v3 = new android.content.res.ColorStateList();
        v3 = /* new android.content.res.ColorStateList(v2, v1); */ android.content.res.ColorStateList.<init>(v3, v2, v1);
        return v3;
    }

    private static int modulateColorAlpha(int p0, float p1) {
        v3 = p0;
        v4 = p1;
        // static: android.graphics.Color.alpha -> int
        result = android.graphics.Color.alpha(v3);
        v0 = result;
        v0 = (float) v0;
        v0 = v0 * v4;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v0);
        v0 = result;
        v1 = 16777215;
        v1 &= v3;
        v2 = v0 << 24;
        v1 |= v2;
        return v1;
    }

    private static android.content.res.TypedArray obtainAttributes(android.content.res.Resources p0, android.content.res.Resources$Theme p1, android.util.AttributeSet p2, int[] p3) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v4 = p3;
        if (v2 != null) goto L_001e;
        // virtual: android.content.res.Resources.obtainAttributes -> android.content.res.TypedArray
        result = android.content.res.Resources.obtainAttributes(v1, v3, v4);
        v0 = result;
        goto L_0028;
        v0 = 0;
        // virtual: android.content.res.Resources$Theme.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.res.Resources$Theme.obtainStyledAttributes(v2, v3, v4, v0, v0);
        v0 = result;
        return v0;
    }

}
