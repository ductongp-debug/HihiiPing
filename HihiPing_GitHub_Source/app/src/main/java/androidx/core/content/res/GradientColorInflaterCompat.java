package androidx.core.content.res;

// Decompiled from: Landroidx/core/content/res/GradientColorInflaterCompat;
final class GradientColorInflaterCompat {

    // --- Static Fields ---
    private static final int TILE_MODE_CLAMP;
    private static final int TILE_MODE_MIRROR;
    private static final int TILE_MODE_REPEAT;

    private void GradientColorInflaterCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    private static androidx.core.content.res.GradientColorInflaterCompat$ColorStops checkColors(androidx.core.content.res.GradientColorInflaterCompat$ColorStops p0, int p1, int p2, boolean p3, int p4) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v4 = p3;
        v5 = p4;
        if (v1 == null) goto L_001a;
        return v1;
        if (v4 == null) goto L_002a;
        v0 = new androidx.core.content.res.GradientColorInflaterCompat$ColorStops();
        v0 = /* new androidx.core.content.res.GradientColorInflaterCompat$ColorStops(v2, v5, v3); */ androidx.core.content.res.GradientColorInflaterCompat$ColorStops.<init>(v0, v2, v5, v3);
        return v0;
        v0 = new androidx.core.content.res.GradientColorInflaterCompat$ColorStops();
        v0 = /* new androidx.core.content.res.GradientColorInflaterCompat$ColorStops(v2, v3); */ androidx.core.content.res.GradientColorInflaterCompat$ColorStops.<init>(v0, v2, v3);
        return v0;
    }

    static android.graphics.Shader createFromXml(android.content.res.Resources p0, org.xmlpull.v1.XmlPullParser p1, android.content.res.Resources$Theme p2) {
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
        // static: androidx.core.content.res.GradientColorInflaterCompat.createFromXmlInner -> android.graphics.Shader
        result = androidx.core.content.res.GradientColorInflaterCompat.createFromXmlInner(v4, v5, v0, v6);
        v1 = result;
        return v1;
        v1 = new org.xmlpull.v1.XmlPullParserException();
        v3 = "No start tag found";
        v1 = /* new org.xmlpull.v1.XmlPullParserException(v3); */ org.xmlpull.v1.XmlPullParserException.<init>(v1, v3);
        throw v1;
    }

    static android.graphics.Shader createFromXmlInner(android.content.res.Resources p0, org.xmlpull.v1.XmlPullParser p1, android.util.AttributeSet p2, android.content.res.Resources$Theme p3) {
        v28 = p0;
        v29 = p1;
        v30 = p2;
        v31 = p3;
        v0 = v29;
        result = org.xmlpull.v1.XmlPullParser.getName(v29); // java.lang.String
        v1 = result;
        v2 = "gradient";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v1, v2);
        v2 = result;
        if (v2 == null) goto L_01fa;
        v2 = androidx.core.R$styleable.GradientColor; // static int[]
        v3 = v28;
        v4 = v30;
        v5 = v31;
        // static: androidx.core.content.res.TypedArrayUtils.obtainAttributes -> android.content.res.TypedArray
        result = androidx.core.content.res.TypedArrayUtils.obtainAttributes(v3, v5, v4, v2);
        v2 = result;
        v6 = androidx.core.R$styleable.GradientColor_android_startX; // static int
        v7 = "startX";
        v8 = 0;
        // static: androidx.core.content.res.TypedArrayUtils.getNamedFloat -> float
        result = androidx.core.content.res.TypedArrayUtils.getNamedFloat(v2, v0, v7, v6, v8);
        v6 = result;
        v7 = androidx.core.R$styleable.GradientColor_android_startY; // static int
        v9 = "startY";
        // static: androidx.core.content.res.TypedArrayUtils.getNamedFloat -> float
        result = androidx.core.content.res.TypedArrayUtils.getNamedFloat(v2, v0, v9, v7, v8);
        v7 = result;
        v9 = androidx.core.R$styleable.GradientColor_android_endX; // static int
        v10 = "endX";
        // static: androidx.core.content.res.TypedArrayUtils.getNamedFloat -> float
        result = androidx.core.content.res.TypedArrayUtils.getNamedFloat(v2, v0, v10, v9, v8);
        v17 = result;
        v9 = androidx.core.R$styleable.GradientColor_android_endY; // static int
        v10 = "endY";
        // static: androidx.core.content.res.TypedArrayUtils.getNamedFloat -> float
        result = androidx.core.content.res.TypedArrayUtils.getNamedFloat(v2, v0, v10, v9, v8);
        v18 = result;
        v9 = androidx.core.R$styleable.GradientColor_android_centerX; // static int
        v10 = "centerX";
        // static: androidx.core.content.res.TypedArrayUtils.getNamedFloat -> float
        result = androidx.core.content.res.TypedArrayUtils.getNamedFloat(v2, v0, v10, v9, v8);
        v15 = result;
        v9 = androidx.core.R$styleable.GradientColor_android_centerY; // static int
        v10 = "centerY";
        // static: androidx.core.content.res.TypedArrayUtils.getNamedFloat -> float
        result = androidx.core.content.res.TypedArrayUtils.getNamedFloat(v2, v0, v10, v9, v8);
        v14 = result;
        v9 = androidx.core.R$styleable.GradientColor_android_type; // static int
        v10 = "type";
        v11 = 0;
        // static: androidx.core.content.res.TypedArrayUtils.getNamedInt -> int
        result = androidx.core.content.res.TypedArrayUtils.getNamedInt(v2, v0, v10, v9, v11);
        v26 = result;
        v9 = androidx.core.R$styleable.GradientColor_android_startColor; // static int
        v10 = "startColor";
        // static: androidx.core.content.res.TypedArrayUtils.getNamedColor -> int
        result = androidx.core.content.res.TypedArrayUtils.getNamedColor(v2, v0, v10, v9, v11);
        v13 = result;
        v9 = "centerColor";
        // static: androidx.core.content.res.TypedArrayUtils.hasAttribute -> boolean
        result = androidx.core.content.res.TypedArrayUtils.hasAttribute(v0, v9);
        v12 = result;
        v10 = androidx.core.R$styleable.GradientColor_android_centerColor; // static int
        // static: androidx.core.content.res.TypedArrayUtils.getNamedColor -> int
        result = androidx.core.content.res.TypedArrayUtils.getNamedColor(v2, v0, v9, v10, v11);
        v10 = result;
        v9 = androidx.core.R$styleable.GradientColor_android_endColor; // static int
        v8 = "endColor";
        // static: androidx.core.content.res.TypedArrayUtils.getNamedColor -> int
        result = androidx.core.content.res.TypedArrayUtils.getNamedColor(v2, v0, v8, v9, v11);
        v8 = result;
        v9 = androidx.core.R$styleable.GradientColor_android_tileMode; // static int
        v3 = "tileMode";
        // static: androidx.core.content.res.TypedArrayUtils.getNamedInt -> int
        result = androidx.core.content.res.TypedArrayUtils.getNamedInt(v2, v0, v3, v9, v11);
        v3 = result;
        v9 = androidx.core.R$styleable.GradientColor_android_gradientRadius; // static int
        v11 = "gradientRadius";
        v4 = 0;
        // static: androidx.core.content.res.TypedArrayUtils.getNamedFloat -> float
        result = androidx.core.content.res.TypedArrayUtils.getNamedFloat(v2, v0, v11, v9, v4);
        v27 = result;
        android.content.res.TypedArray.recycle(v2);
        result = androidx.core.content.res.GradientColorInflaterCompat.inflateChildElements(v28, v29, v30, v31); // androidx.core.content.res.GradientColorInflaterCompat$ColorStops
        v4 = result;
        // static: androidx.core.content.res.GradientColorInflaterCompat.checkColors -> androidx.core.content.res.GradientColorInflaterCompat$ColorStops
        result = androidx.core.content.res.GradientColorInflaterCompat.checkColors(v4, v13, v8, v12, v10);
        v4 = result;
        switch (v26) { /* packed/sparse-switch */ }
        v0 = new android.graphics.LinearGradient();
        v11 = v4.mColors; // int[]
        v9 = v4.mOffsets; // float[]
        // static: androidx.core.content.res.GradientColorInflaterCompat.parseTileMode -> android.graphics.Shader$TileMode
        result = androidx.core.content.res.GradientColorInflaterCompat.parseTileMode(v3);
        v16 = result;
        v19 = v9;
        v9 = v0;
        v20 = v10;
        v10 = v6;
        v21 = v11;
        v11 = v7;
        v22 = v12;
        v12 = v17;
        v23 = v13;
        v13 = v18;
        v24 = v14;
        v14 = v21;
        v21 = v15;
        v15 = v19;
        android.graphics.LinearGradient.<init>(v9, v10, v11, v12, v13, v14, v15, v16);
        return v0;
        v9 = new android.graphics.SweepGradient();
        v11 = v4.mColors; // int[]
        v0 = v4.mOffsets; // float[]
        v9 = /* new android.graphics.SweepGradient(v15, v14, v11, v0); */ android.graphics.SweepGradient.<init>(v9, v15, v14, v11, v0);
        return v9;
        v0 = 0;
        v0 = cmpg-float(v27, v0);
        if (v0 <= 0) goto L_01e8;
        v0 = new android.graphics.RadialGradient();
        v9 = v4.mColors; // int[]
        v11 = v4.mOffsets; // float[]
        // static: androidx.core.content.res.GradientColorInflaterCompat.parseTileMode -> android.graphics.Shader$TileMode
        result = androidx.core.content.res.GradientColorInflaterCompat.parseTileMode(v3);
        v25 = result;
        v19 = v0;
        v20 = v15;
        v21 = v14;
        v22 = v27;
        v23 = v9;
        v24 = v11;
        android.graphics.RadialGradient.<init>(v19, v20, v21, v22, v23, v24, v25);
        return v0;
        v0 = new org.xmlpull.v1.XmlPullParserException();
        v9 = "<gradient> tag requires 'gradientRadius' attribute with radial type";
        v0 = /* new org.xmlpull.v1.XmlPullParserException(v9); */ org.xmlpull.v1.XmlPullParserException.<init>(v0, v9);
        throw v0;
        v5 = v31;
        v0 = new org.xmlpull.v1.XmlPullParserException();
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        result = org.xmlpull.v1.XmlPullParser.getPositionDescription(v29); // java.lang.String
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        v3 = ": invalid gradient color tag ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        v0 = /* new org.xmlpull.v1.XmlPullParserException(v2); */ org.xmlpull.v1.XmlPullParserException.<init>(v0, v2);
        throw v0;
        v0 = v1;
        if (v0 < v0) goto L_0244;
        goto L_0248;
    }

    private static androidx.core.content.res.GradientColorInflaterCompat$ColorStops inflateChildElements(android.content.res.Resources p0, org.xmlpull.v1.XmlPullParser p1, android.util.AttributeSet p2, android.content.res.Resources$Theme p3) {
        v12 = p0;
        v13 = p1;
        v14 = p2;
        v15 = p3;
        // interface: org.xmlpull.v1.XmlPullParser.getDepth -> int
        result = org.xmlpull.v1.XmlPullParser.getDepth(v13);
        v0 = result;
        v1 = 1;
        v0 += v1;
        v2 = new java.util.ArrayList();
        v3 = 20;
        v2 = /* new java.util.ArrayList(v3); */ java.util.ArrayList.<init>(v2, v3);
        v4 = new java.util.ArrayList();
        v4 = /* new java.util.ArrayList(v3); */ java.util.ArrayList.<init>(v4, v3);
        v3 = v4;
        // interface: org.xmlpull.v1.XmlPullParser.next -> int
        result = org.xmlpull.v1.XmlPullParser.next(v13);
        v4 = result;
        v5 = v4;
        if (v4 == v1) goto L_0130;
        // interface: org.xmlpull.v1.XmlPullParser.getDepth -> int
        result = org.xmlpull.v1.XmlPullParser.getDepth(v13);
        v4 = result;
        v6 = v4;
        if (v4 >= v0) goto L_0058;
        v4 = 3;
        if (v5 == v4) goto L_0130;
        v4 = 2;
        if (v5 == v4) goto L_0060;
        goto L_0036;
        if (v6 > v0) goto L_0036;
        // interface: org.xmlpull.v1.XmlPullParser.getName -> java.lang.String
        result = org.xmlpull.v1.XmlPullParser.getName(v13);
        v4 = result;
        v7 = "item";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v4, v7);
        v4 = result;
        if (v4 != null) goto L_0080;
        goto L_0036;
        v4 = androidx.core.R$styleable.GradientColorItem; // static int[]
        // static: androidx.core.content.res.TypedArrayUtils.obtainAttributes -> android.content.res.TypedArray
        result = androidx.core.content.res.TypedArrayUtils.obtainAttributes(v12, v15, v14, v4);
        v4 = result;
        v7 = androidx.core.R$styleable.GradientColorItem_android_color; // static int
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v4, v7);
        v7 = result;
        v8 = androidx.core.R$styleable.GradientColorItem_android_offset; // static int
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v4, v8);
        v8 = result;
        if (v7 == null) goto L_00ec;
        if (v8 == null) goto L_00ec;
        v9 = androidx.core.R$styleable.GradientColorItem_android_color; // static int
        v10 = 0;
        // virtual: android.content.res.TypedArray.getColor -> int
        result = android.content.res.TypedArray.getColor(v4, v9, v10);
        v9 = result;
        v10 = androidx.core.R$styleable.GradientColorItem_android_offset; // static int
        v11 = 0;
        // virtual: android.content.res.TypedArray.getFloat -> float
        result = android.content.res.TypedArray.getFloat(v4, v10, v11);
        v10 = result;
        android.content.res.TypedArray.recycle(v4);
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v9);
        v11 = result;
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v3, v11);
        // static: java.lang.Float.valueOf -> java.lang.Float
        result = java.lang.Float.valueOf(v10);
        v11 = result;
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v2, v11);
        goto L_0036;
        v1 = new org.xmlpull.v1.XmlPullParserException();
        v9 = new java.lang.StringBuilder();
        v9 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v9);
        // interface: org.xmlpull.v1.XmlPullParser.getPositionDescription -> java.lang.String
        result = org.xmlpull.v1.XmlPullParser.getPositionDescription(v13);
        v10 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v9, v10);
        v10 = ": <item> tag requires a 'color' attribute and a 'offset' ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v9, v10);
        v10 = "attribute!";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v9, v10);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v9);
        v9 = result;
        v1 = /* new org.xmlpull.v1.XmlPullParserException(v9); */ org.xmlpull.v1.XmlPullParserException.<init>(v1, v9);
        throw v1;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v3);
        v1 = result;
        if (v1 <= 0) goto L_0148;
        v1 = new androidx.core.content.res.GradientColorInflaterCompat$ColorStops();
        v1 = /* new androidx.core.content.res.GradientColorInflaterCompat$ColorStops(v3, v2); */ androidx.core.content.res.GradientColorInflaterCompat$ColorStops.<init>(v1, v3, v2);
        return v1;
        v1 = 0;
        return v1;
    }

    private static android.graphics.Shader$TileMode parseTileMode(int p0) {
        v1 = p0;
        switch (v1) { /* packed/sparse-switch */ }
        v0 = android.graphics.Shader$TileMode.CLAMP; // static android.graphics.Shader$TileMode
        return v0;
        v0 = android.graphics.Shader$TileMode.MIRROR; // static android.graphics.Shader$TileMode
        return v0;
        v0 = android.graphics.Shader$TileMode.REPEAT; // static android.graphics.Shader$TileMode
        return v0;
        v0 = v1;
        v0 = v6;
    }

}
