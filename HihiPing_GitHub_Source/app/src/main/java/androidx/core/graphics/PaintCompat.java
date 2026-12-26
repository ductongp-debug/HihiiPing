package androidx.core.graphics;

// Decompiled from: Landroidx/core/graphics/PaintCompat;
public final class PaintCompat {

    // --- Static Fields ---
    private static java.lang.String EM_STRING;
    private static java.lang.String TOFU_STRING;
    private static final java.lang.ThreadLocal sRectThreadLocal;

    static {
        v0 = "m";
        androidx.core.graphics.PaintCompat.EM_STRING = v0; // static java.lang.String
        v0 = "��";
        androidx.core.graphics.PaintCompat.TOFU_STRING = v0; // static java.lang.String
        v0 = new java.lang.ThreadLocal();
        v0 = /* new java.lang.ThreadLocal(); */ java.lang.ThreadLocal.<init>(v0);
        androidx.core.graphics.PaintCompat.sRectThreadLocal = v0; // static java.lang.ThreadLocal
        return;
    }

    private void PaintCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static boolean hasGlyph(android.graphics.Paint p0, java.lang.String p1) {
        v11 = p0;
        v12 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 < v1) goto L_001e;
        // virtual: android.graphics.Paint.hasGlyph -> boolean
        result = android.graphics.Paint.hasGlyph(v11, v12);
        v0 = result;
        return v0;
        // virtual: java.lang.String.length -> int
        result = java.lang.String.length(v12);
        v0 = result;
        v1 = 1;
        v2 = 0;
        if (v0 != v1) goto L_0044;
        // virtual: java.lang.String.charAt -> char
        result = java.lang.String.charAt(v12, v2);
        v3 = result;
        // static: java.lang.Character.isWhitespace -> boolean
        result = java.lang.Character.isWhitespace(v3);
        v3 = result;
        if (v3 == null) goto L_0044;
        return v1;
        v3 = "��";
        // virtual: android.graphics.Paint.measureText -> float
        result = android.graphics.Paint.measureText(v11, v3);
        v4 = result;
        v5 = "m";
        // virtual: android.graphics.Paint.measureText -> float
        result = android.graphics.Paint.measureText(v11, v5);
        v5 = result;
        // virtual: android.graphics.Paint.measureText -> float
        result = android.graphics.Paint.measureText(v11, v12);
        v6 = result;
        v7 = 0;
        v7 = cmpl-float(v6, v7);
        if (v7 != null) goto L_0074;
        return v2;
        // virtual: java.lang.String.length -> int
        result = java.lang.String.length(v12);
        v7 = result;
        // virtual: java.lang.String.codePointCount -> int
        result = java.lang.String.codePointCount(v12, v2, v7);
        v7 = result;
        if (v7 <= v1) goto L_00ce;
        v7 = 2.0f; // 0x40000000
        v7 = v7 * v5;
        v7 = cmpl-float(v6, v7);
        if (v7 <= 0) goto L_009a;
        return v2;
        v7 = 0;
        v8 = 0;
        if (v8 >= v0) goto L_00c4;
        // virtual: java.lang.String.codePointAt -> int
        result = java.lang.String.codePointAt(v12, v8);
        v9 = result;
        // static: java.lang.Character.charCount -> int
        result = java.lang.Character.charCount(v9);
        v9 = result;
        v10 = v8 + v9;
        // virtual: android.graphics.Paint.measureText -> float
        result = android.graphics.Paint.measureText(v11, v12, v8, v10);
        v10 = result;
        v7 += v10;
        v8 += v9;
        goto L_009e;
        v9 = cmpl-float(v6, v7);
        if (v9 < 0) goto L_00ce;
        return v2;
        v7 = cmpl-float(v6, v4);
        if (v7 == null) goto L_00d8;
        return v1;
        // static: androidx.core.graphics.PaintCompat.obtainEmptyRects -> androidx.core.util.Pair
        result = androidx.core.graphics.PaintCompat.obtainEmptyRects();
        v7 = result;
        // virtual: java.lang.String.length -> int
        result = java.lang.String.length(v3);
        v8 = result;
        v9 = v7.first; // java.lang.Object
        v9 = (android.graphics.Rect) v0;
        android.graphics.Paint.getTextBounds(v11, v3, v2, v8, v9);
        v3 = v7.second; // java.lang.Object
        v3 = (android.graphics.Rect) v0;
        android.graphics.Paint.getTextBounds(v11, v12, v2, v0, v3);
        v2 = v7.first; // java.lang.Object
        v2 = (android.graphics.Rect) v0;
        v3 = v7.second; // java.lang.Object
        // virtual: android.graphics.Rect.equals -> boolean
        result = android.graphics.Rect.equals(v2, v3);
        v2 = result;
        v1 ^= v2;
        return v1;
    }

    private static androidx.core.util.Pair obtainEmptyRects() {
        v0 = androidx.core.graphics.PaintCompat.sRectThreadLocal; // static java.lang.ThreadLocal
        // virtual: java.lang.ThreadLocal.get -> java.lang.Object
        result = java.lang.ThreadLocal.get(v0);
        v1 = result;
        v1 = (androidx.core.util.Pair) v0;
        if (v1 != null) goto L_003c;
        v2 = new androidx.core.util.Pair();
        v3 = new android.graphics.Rect();
        v3 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v3);
        v4 = new android.graphics.Rect();
        v4 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v4);
        v2 = /* new androidx.core.util.Pair(v3, v4); */ androidx.core.util.Pair.<init>(v2, v3, v4);
        v1 = v2;
        java.lang.ThreadLocal.set(v0, v1);
        goto L_0058;
        v0 = v1.first; // java.lang.Object
        v0 = (android.graphics.Rect) v0;
        android.graphics.Rect.setEmpty(v0);
        v0 = v1.second; // java.lang.Object
        v0 = (android.graphics.Rect) v0;
        android.graphics.Rect.setEmpty(v0);
        return v1;
    }

}
