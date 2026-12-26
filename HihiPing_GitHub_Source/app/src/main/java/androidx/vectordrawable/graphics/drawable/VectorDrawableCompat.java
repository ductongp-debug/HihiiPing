package androidx.vectordrawable.graphics.drawable;

// Decompiled from: Landroidx/vectordrawable/graphics/drawable/VectorDrawableCompat;
public class VectorDrawableCompat extends androidx.vectordrawable.graphics.drawable.VectorDrawableCommon {

    // --- Static Fields ---
    private static final boolean DBG_VECTOR_DRAWABLE;
    static final android.graphics.PorterDuff$Mode DEFAULT_TINT_MODE;
    private static final int LINECAP_BUTT;
    private static final int LINECAP_ROUND;
    private static final int LINECAP_SQUARE;
    private static final int LINEJOIN_BEVEL;
    private static final int LINEJOIN_MITER;
    private static final int LINEJOIN_ROUND;
    static java.lang.String LOGTAG;
    private static final int MAX_CACHED_BITMAP_SIZE;
    private static java.lang.String SHAPE_CLIP_PATH;
    private static java.lang.String SHAPE_GROUP;
    private static java.lang.String SHAPE_PATH;
    private static java.lang.String SHAPE_VECTOR;

    // --- Instance Fields ---
    private boolean mAllowCaching;
    private android.graphics.drawable.Drawable$ConstantState mCachedConstantStateDelegate;
    private android.graphics.ColorFilter mColorFilter;
    private boolean mMutated;
    private android.graphics.PorterDuffColorFilter mTintFilter;
    private final android.graphics.Rect mTmpBounds;
    private final float[] mTmpFloats;
    private final android.graphics.Matrix mTmpMatrix;
    private androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState mVectorState;

    static {
        v0 = "VectorDrawableCompat";
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.LOGTAG = v0; // static java.lang.String
        v0 = "clip-path";
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.SHAPE_CLIP_PATH = v0; // static java.lang.String
        v0 = "group";
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.SHAPE_GROUP = v0; // static java.lang.String
        v0 = "path";
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.SHAPE_PATH = v0; // static java.lang.String
        v0 = "vector";
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.SHAPE_VECTOR = v0; // static java.lang.String
        v0 = android.graphics.PorterDuff$Mode.SRC_IN; // static android.graphics.PorterDuff$Mode
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.DEFAULT_TINT_MODE = v0; // static android.graphics.PorterDuff$Mode
        return;
    }

     void VectorDrawableCompat() {
        v1 = this;
        v1 = /* new androidx.vectordrawable.graphics.drawable.VectorDrawableCommon(); */ androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.<init>(v1);
        v0 = 1;
        v1.mAllowCaching = v0; // boolean
        v0 = 9;
        v0 = new float[v0];
        v1.mTmpFloats = v0; // float[]
        v0 = new android.graphics.Matrix();
        v0 = /* new android.graphics.Matrix(); */ android.graphics.Matrix.<init>(v0);
        v1.mTmpMatrix = v0; // android.graphics.Matrix
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v1.mTmpBounds = v0; // android.graphics.Rect
        v0 = new androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState();
        v0 = /* new androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState(); */ androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState.<init>(v0);
        v1.mVectorState = v0; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState
        return;
    }

     void VectorDrawableCompat(androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState p0) {
        v3 = this;
        v4 = p0;
        v3 = /* new androidx.vectordrawable.graphics.drawable.VectorDrawableCommon(); */ androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.<init>(v3);
        v0 = 1;
        v3.mAllowCaching = v0; // boolean
        v0 = 9;
        v0 = new float[v0];
        v3.mTmpFloats = v0; // float[]
        v0 = new android.graphics.Matrix();
        v0 = /* new android.graphics.Matrix(); */ android.graphics.Matrix.<init>(v0);
        v3.mTmpMatrix = v0; // android.graphics.Matrix
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        v3.mTmpBounds = v0; // android.graphics.Rect
        v3.mVectorState = v4; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState
        v0 = v3.mTintFilter; // android.graphics.PorterDuffColorFilter
        v1 = v4.mTint; // android.content.res.ColorStateList
        v2 = v4.mTintMode; // android.graphics.PorterDuff$Mode
        // virtual: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.updateTintFilter -> android.graphics.PorterDuffColorFilter
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.updateTintFilter(v3, v0, v1, v2);
        v0 = result;
        v3.mTintFilter = v0; // android.graphics.PorterDuffColorFilter
        return;
    }

    static int applyAlpha(int p0, float p1) {
        v2 = p0;
        v3 = p1;
        // static: android.graphics.Color.alpha -> int
        result = android.graphics.Color.alpha(v2);
        v0 = result;
        v1 = 16777215;
        v2 &= v1;
        v1 = (float) v0;
        v1 = v1 * v3;
        v1 = (int) v1;
        v1 = v1 << 24;
        v2 |= v1;
        return v2;
    }

    public static androidx.vectordrawable.graphics.drawable.VectorDrawableCompat create(android.content.res.Resources p0, int p1, android.content.res.Resources$Theme p2) {
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v0 = "parser error";
        v1 = "VectorDrawableCompat";
        v2 = android.os.Build$VERSION.SDK_INT; // static int
        v3 = 24;
        if (v2 < v3) goto L_0056;
        v0 = new androidx.vectordrawable.graphics.drawable.VectorDrawableCompat();
        v0 = /* new androidx.vectordrawable.graphics.drawable.VectorDrawableCompat(); */ androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.<init>(v0);
        // static: androidx.core.content.res.ResourcesCompat.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.core.content.res.ResourcesCompat.getDrawable(v7, v8, v9);
        v1 = result;
        v0.mDelegateDrawable = v1; // android.graphics.drawable.Drawable
        v1 = new androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableDelegateState();
        v2 = v0.mDelegateDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getConstantState -> android.graphics.drawable.Drawable$ConstantState
        result = android.graphics.drawable.Drawable.getConstantState(v2);
        v2 = result;
        v1 = /* new androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableDelegateState(v2); */ androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableDelegateState.<init>(v1, v2);
        v0.mCachedConstantStateDelegate = v1; // android.graphics.drawable.Drawable$ConstantState
        return v0;
        // virtual: android.content.res.Resources.getXml -> android.content.res.XmlResourceParser
        result = android.content.res.Resources.getXml(v7, v8);
        v2 = result;
        // static: android.util.Xml.asAttributeSet -> android.util.AttributeSet
        result = android.util.Xml.asAttributeSet(v2);
        v3 = result;
        // interface: org.xmlpull.v1.XmlPullParser.next -> int
        result = org.xmlpull.v1.XmlPullParser.next(v2);
        v4 = result;
        v5 = v4;
        v6 = 2;
        if (v4 == v6) goto L_007e;
        v4 = 1;
        if (v5 == v4) goto L_007e;
        goto L_0066;
        if (v5 != v6) goto L_008c;
        // static: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.createFromXmlInner -> androidx.vectordrawable.graphics.drawable.VectorDrawableCompat
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.createFromXmlInner(v7, v2, v3, v9);
        v0 = result;
        return v0;
        v4 = new org.xmlpull.v1.XmlPullParserException();
        v6 = "No start tag found";
        v4 = /* new org.xmlpull.v1.XmlPullParserException(v6); */ org.xmlpull.v1.XmlPullParserException.<init>(v4, v6);
        throw v4;
        v2 = exception;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v0, v2);
        goto L_00b2;
        v2 = exception;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v0, v2);
        v0 = 0;
        return v0;
    }

    public static androidx.vectordrawable.graphics.drawable.VectorDrawableCompat createFromXmlInner(android.content.res.Resources p0, org.xmlpull.v1.XmlPullParser p1, android.util.AttributeSet p2, android.content.res.Resources$Theme p3) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v4 = p3;
        v0 = new androidx.vectordrawable.graphics.drawable.VectorDrawableCompat();
        v0 = /* new androidx.vectordrawable.graphics.drawable.VectorDrawableCompat(); */ androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.<init>(v0);
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.inflate(v0, v1, v2, v3, v4);
        return v0;
    }

    private void inflateInternal(android.content.res.Resources p0, org.xmlpull.v1.XmlPullParser p1, android.util.AttributeSet p2, android.content.res.Resources$Theme p3) {
        v16 = this;
        v17 = p0;
        v18 = p1;
        v19 = p2;
        v20 = p3;
        v0 = v17;
        v1 = v18;
        v2 = v19;
        v3 = v20;
        v4 = v16;
        v5 = v4.mVectorState; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState
        v6 = v5.mVPathRenderer; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer
        v7 = 1;
        v8 = new java.util.ArrayDeque();
        v8 = /* new java.util.ArrayDeque(); */ java.util.ArrayDeque.<init>(v8);
        v9 = v6.mRootGroup; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup
        java.util.ArrayDeque.push(v8, v9);
        result = org.xmlpull.v1.XmlPullParser.getEventType(v18); // int
        v9 = result;
        result = org.xmlpull.v1.XmlPullParser.getDepth(v18); // int
        v10 = result;
        v11 = 1;
        v10 += v11;
        if (v9 == v11) goto L_01d0;
        result = org.xmlpull.v1.XmlPullParser.getDepth(v18); // int
        v12 = result;
        v13 = 3;
        if (v12 >= v10) goto L_0070;
        if (v9 == v13) goto L_01d0;
        v12 = 2;
        v14 = "group";
        if (v9 != v12) goto L_01a4;
        result = org.xmlpull.v1.XmlPullParser.getName(v18); // java.lang.String
        v12 = result;
        // virtual: java.util.ArrayDeque.peek -> java.lang.Object
        result = java.util.ArrayDeque.peek(v8);
        v13 = result;
        v13 = (androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) v0;
        v15 = "path";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v15, v12);
        v15 = result;
        if (v15 == null) goto L_00ec;
        v14 = new androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath();
        v14 = /* new androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath(); */ androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath.<init>(v14);
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath.inflate(v14, v0, v2, v3, v1);
        v15 = v13.mChildren; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v15, v14);
        // virtual: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath.getPathName -> java.lang.String
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath.getPathName(v14);
        v15 = result;
        if (v15 == null) goto L_00da;
        v15 = v6.mVGTargetsMap; // androidx.collection.ArrayMap
        // virtual: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath.getPathName -> java.lang.String
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath.getPathName(v14);
        v11 = result;
        // virtual: androidx.collection.ArrayMap.put -> java.lang.Object
        result = androidx.collection.ArrayMap.put(v15, v11, v14);
        v7 = 0;
        v11 = v5.mChangingConfigurations; // int
        v15 = v14.mChangingConfigurations; // int
        v11 |= v15;
        v5.mChangingConfigurations = v11; // int
        goto L_01a2;
        v11 = "clip-path";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v11, v12);
        v11 = result;
        if (v11 == null) goto L_0146;
        v11 = new androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VClipPath();
        v11 = /* new androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VClipPath(); */ androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VClipPath.<init>(v11);
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VClipPath.inflate(v11, v0, v2, v3, v1);
        v14 = v13.mChildren; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v14, v11);
        // virtual: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VClipPath.getPathName -> java.lang.String
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VClipPath.getPathName(v11);
        v14 = result;
        if (v14 == null) goto L_0136;
        v14 = v6.mVGTargetsMap; // androidx.collection.ArrayMap
        // virtual: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VClipPath.getPathName -> java.lang.String
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VClipPath.getPathName(v11);
        v15 = result;
        // virtual: androidx.collection.ArrayMap.put -> java.lang.Object
        result = androidx.collection.ArrayMap.put(v14, v15, v11);
        v14 = v5.mChangingConfigurations; // int
        v15 = v11.mChangingConfigurations; // int
        v14 |= v15;
        v5.mChangingConfigurations = v14; // int
        goto L_01a0;
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v14, v12);
        v11 = result;
        if (v11 == null) goto L_01a0;
        v11 = new androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup();
        v11 = /* new androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup(); */ androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup.<init>(v11);
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup.inflate(v11, v0, v2, v3, v1);
        v14 = v13.mChildren; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v14, v11);
        java.util.ArrayDeque.push(v8, v11);
        // virtual: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup.getGroupName -> java.lang.String
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup.getGroupName(v11);
        v14 = result;
        if (v14 == null) goto L_0190;
        v14 = v6.mVGTargetsMap; // androidx.collection.ArrayMap
        // virtual: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup.getGroupName -> java.lang.String
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup.getGroupName(v11);
        v15 = result;
        // virtual: androidx.collection.ArrayMap.put -> java.lang.Object
        result = androidx.collection.ArrayMap.put(v14, v15, v11);
        v14 = v5.mChangingConfigurations; // int
        v15 = v11.mChangingConfigurations; // int
        v14 |= v15;
        v5.mChangingConfigurations = v14; // int
        goto L_01a2;
        goto L_01c2;
        if (v9 != v13) goto L_01a2;
        result = org.xmlpull.v1.XmlPullParser.getName(v18); // java.lang.String
        v11 = result;
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v14, v11);
        v12 = result;
        if (v12 == null) goto L_01c2;
        // virtual: java.util.ArrayDeque.pop -> java.lang.Object
        result = java.util.ArrayDeque.pop(v8);
        result = org.xmlpull.v1.XmlPullParser.next(v18); // int
        v9 = result;
        v11 = 1;
        goto L_005a;
        if (v7 != null) goto L_01d6;
        return;
        v11 = new org.xmlpull.v1.XmlPullParserException();
        v12 = "no path defined";
        v11 = /* new org.xmlpull.v1.XmlPullParserException(v12); */ org.xmlpull.v1.XmlPullParserException.<init>(v11, v12);
        throw v11;
    }

    private boolean needMirroring() {
        v3 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 0;
        v2 = 17;
        if (v0 < v2) goto L_0034;
        // virtual: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.isAutoMirrored -> boolean
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.isAutoMirrored(v3);
        v0 = result;
        v2 = 1;
        if (v0 == null) goto L_0030;
        // static: androidx.core.graphics.drawable.DrawableCompat.getLayoutDirection -> int
        result = androidx.core.graphics.drawable.DrawableCompat.getLayoutDirection(v3);
        v0 = result;
        if (v0 != v2) goto L_0030;
        v1 = 1;
        goto L_0032;
        return v1;
        return v1;
    }

    private static android.graphics.PorterDuff$Mode parseTintModeCompat(int p0, android.graphics.PorterDuff$Mode p1) {
        v1 = p0;
        v2 = p1;
        switch (v1) { /* packed/sparse-switch */ }
        return v2;
        v0 = android.graphics.PorterDuff$Mode.ADD; // static android.graphics.PorterDuff$Mode
        return v0;
        v0 = android.graphics.PorterDuff$Mode.SCREEN; // static android.graphics.PorterDuff$Mode
        return v0;
        v0 = android.graphics.PorterDuff$Mode.MULTIPLY; // static android.graphics.PorterDuff$Mode
        return v0;
        v0 = android.graphics.PorterDuff$Mode.SRC_ATOP; // static android.graphics.PorterDuff$Mode
        return v0;
        v0 = android.graphics.PorterDuff$Mode.SRC_IN; // static android.graphics.PorterDuff$Mode
        return v0;
        v0 = android.graphics.PorterDuff$Mode.SRC_OVER; // static android.graphics.PorterDuff$Mode
        return v0;
        v0 = v0;
        v0 = v0;
        v0 = v14;
        return v0;
        return v0;
        v0 = 0;
        return v0;
        v0 = exception;
        v0 = result;
        v0 = v0;
        v0 = v0;
    }

    private void printGroupTree(androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup p0, int p1) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v0 = "";
        v1 = 0;
        if (v1 >= v7) goto L_0040;
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v0);
        v3 = "    ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v0 = result;
        v1 = v1 + 1;
        goto L_0012;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v0);
        v2 = "current group is :";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup.getGroupName -> java.lang.String
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup.getGroupName(v6);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = " rotation is ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        v2 = v6.mRotate; // float
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v2 = "VectorDrawableCompat";
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v2, v1);
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v0);
        v3 = "matrix is :";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        // virtual: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup.getLocalMatrix -> android.graphics.Matrix
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup.getLocalMatrix(v6);
        v3 = result;
        // virtual: android.graphics.Matrix.toString -> java.lang.String
        result = android.graphics.Matrix.toString(v3);
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        // static: android.util.Log.v -> int
        result = android.util.Log.v(v2, v1);
        v1 = 0;
        v2 = v6.mChildren; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v2);
        v2 = result;
        if (v1 >= v2) goto L_0126;
        v2 = v6.mChildren; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v1);
        v2 = result;
        v2 = (androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VObject) v0;
        v3 = (v2 instanceof androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) ? 1 : 0;
        if (v3 == null) goto L_0110;
        v3 = v2;
        v3 = (androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VGroup) v0;
        v4 = v7 + 1;
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.printGroupTree(v5, v3, v4);
        goto L_0120;
        v3 = v2;
        v3 = (androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath) v0;
        v4 = v7 + 1;
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath.printVPath(v3, v4);
        v1 = v1 + 1;
        goto L_00d6;
        return;
    }

    private void updateStateFromTypedArray(android.content.res.TypedArray p0, org.xmlpull.v1.XmlPullParser p1) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        v0 = v7.mVectorState; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState
        v1 = v0.mVPathRenderer; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer
        v2 = "tintMode";
        v3 = 6;
        v4 = -1;
        // static: androidx.core.content.res.TypedArrayUtils.getNamedInt -> int
        result = androidx.core.content.res.TypedArrayUtils.getNamedInt(v8, v9, v2, v3, v4);
        v2 = result;
        v3 = android.graphics.PorterDuff$Mode.SRC_IN; // static android.graphics.PorterDuff$Mode
        // static: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.parseTintModeCompat -> android.graphics.PorterDuff$Mode
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.parseTintModeCompat(v2, v3);
        v3 = result;
        v0.mTintMode = v3; // android.graphics.PorterDuff$Mode
        v3 = 1;
        // virtual: android.content.res.TypedArray.getColorStateList -> android.content.res.ColorStateList
        result = android.content.res.TypedArray.getColorStateList(v8, v3);
        v3 = result;
        if (v3 == null) goto L_004a;
        v0.mTint = v3; // android.content.res.ColorStateList
        v4 = 5;
        v5 = v0.mAutoMirrored; // boolean
        v6 = "autoMirrored";
        // static: androidx.core.content.res.TypedArrayUtils.getNamedBoolean -> boolean
        result = androidx.core.content.res.TypedArrayUtils.getNamedBoolean(v8, v9, v6, v4, v5);
        v4 = result;
        v0.mAutoMirrored = v4; // boolean
        v4 = 7;
        v5 = v1.mViewportWidth; // float
        v6 = "viewportWidth";
        // static: androidx.core.content.res.TypedArrayUtils.getNamedFloat -> float
        result = androidx.core.content.res.TypedArrayUtils.getNamedFloat(v8, v9, v6, v4, v5);
        v4 = result;
        v1.mViewportWidth = v4; // float
        v4 = 8;
        v5 = v1.mViewportHeight; // float
        v6 = "viewportHeight";
        // static: androidx.core.content.res.TypedArrayUtils.getNamedFloat -> float
        result = androidx.core.content.res.TypedArrayUtils.getNamedFloat(v8, v9, v6, v4, v5);
        v4 = result;
        v1.mViewportHeight = v4; // float
        v4 = v1.mViewportWidth; // float
        v5 = 0;
        v4 = cmpg-float(v4, v5);
        if (v4 <= 0) goto L_01ce;
        v4 = v1.mViewportHeight; // float
        v4 = cmpg-float(v4, v5);
        if (v4 <= 0) goto L_0196;
        v4 = 3;
        v6 = v1.mBaseWidth; // float
        // virtual: android.content.res.TypedArray.getDimension -> float
        result = android.content.res.TypedArray.getDimension(v8, v4, v6);
        v4 = result;
        v1.mBaseWidth = v4; // float
        v4 = 2;
        v6 = v1.mBaseHeight; // float
        // virtual: android.content.res.TypedArray.getDimension -> float
        result = android.content.res.TypedArray.getDimension(v8, v4, v6);
        v4 = result;
        v1.mBaseHeight = v4; // float
        v4 = v1.mBaseWidth; // float
        v4 = cmpg-float(v4, v5);
        if (v4 <= 0) goto L_015e;
        v4 = v1.mBaseHeight; // float
        v4 = cmpg-float(v4, v5);
        if (v4 <= 0) goto L_0126;
        v4 = 4;
        // virtual: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer.getAlpha -> float
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer.getAlpha(v1);
        v5 = result;
        v6 = "alpha";
        // static: androidx.core.content.res.TypedArrayUtils.getNamedFloat -> float
        result = androidx.core.content.res.TypedArrayUtils.getNamedFloat(v8, v9, v6, v4, v5);
        v4 = result;
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer.setAlpha(v1, v4);
        v5 = 0;
        // virtual: android.content.res.TypedArray.getString -> java.lang.String
        result = android.content.res.TypedArray.getString(v8, v5);
        v5 = result;
        if (v5 == null) goto L_0124;
        v1.mRootName = v5; // java.lang.String
        v6 = v1.mVGTargetsMap; // androidx.collection.ArrayMap
        // virtual: androidx.collection.ArrayMap.put -> java.lang.Object
        result = androidx.collection.ArrayMap.put(v6, v5, v1);
        return;
        v4 = new org.xmlpull.v1.XmlPullParserException();
        v5 = new java.lang.StringBuilder();
        v5 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v5);
        // virtual: android.content.res.TypedArray.getPositionDescription -> java.lang.String
        result = android.content.res.TypedArray.getPositionDescription(v8);
        v6 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        v6 = "<vector> tag requires height > 0";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v5);
        v5 = result;
        v4 = /* new org.xmlpull.v1.XmlPullParserException(v5); */ org.xmlpull.v1.XmlPullParserException.<init>(v4, v5);
        throw v4;
        v4 = new org.xmlpull.v1.XmlPullParserException();
        v5 = new java.lang.StringBuilder();
        v5 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v5);
        // virtual: android.content.res.TypedArray.getPositionDescription -> java.lang.String
        result = android.content.res.TypedArray.getPositionDescription(v8);
        v6 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        v6 = "<vector> tag requires width > 0";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v5);
        v5 = result;
        v4 = /* new org.xmlpull.v1.XmlPullParserException(v5); */ org.xmlpull.v1.XmlPullParserException.<init>(v4, v5);
        throw v4;
        v4 = new org.xmlpull.v1.XmlPullParserException();
        v5 = new java.lang.StringBuilder();
        v5 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v5);
        // virtual: android.content.res.TypedArray.getPositionDescription -> java.lang.String
        result = android.content.res.TypedArray.getPositionDescription(v8);
        v6 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        v6 = "<vector> tag requires viewportHeight > 0";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v5);
        v5 = result;
        v4 = /* new org.xmlpull.v1.XmlPullParserException(v5); */ org.xmlpull.v1.XmlPullParserException.<init>(v4, v5);
        throw v4;
        v4 = new org.xmlpull.v1.XmlPullParserException();
        v5 = new java.lang.StringBuilder();
        v5 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v5);
        // virtual: android.content.res.TypedArray.getPositionDescription -> java.lang.String
        result = android.content.res.TypedArray.getPositionDescription(v8);
        v6 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        v6 = "<vector> tag requires viewportWidth > 0";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v5);
        v5 = result;
        v4 = /* new org.xmlpull.v1.XmlPullParserException(v5); */ org.xmlpull.v1.XmlPullParserException.<init>(v4, v5);
        throw v4;
    }

    public void method_35811() {
        v0 = this;
        v1 = v6;
        androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.applyTheme(v0, v1);
        return;
    }

    public void method_35812() {
        v1 = this;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0016;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        // static: androidx.core.graphics.drawable.DrawableCompat.canApplyTheme -> boolean
        result = androidx.core.graphics.drawable.DrawableCompat.canApplyTheme(v0);
        v0 = 0;
        return v0;
    }

    public void method_35813() {
        v0 = this;
        androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.clearColorFilter(v0);
        return;
    }

    public void method_35817() {
        v12 = this;
        v13 = v18;
        v0 = v12.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001c;
        v0 = v12.mDelegateDrawable; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.draw(v0, v13);
        return;
        v0 = v12.mTmpBounds; // android.graphics.Rect
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.copyBounds(v12, v0);
        v0 = v12.mTmpBounds; // android.graphics.Rect
        // virtual: android.graphics.Rect.width -> int
        result = android.graphics.Rect.width(v0);
        v0 = result;
        if (v0 <= 0) goto L_01ca;
        v0 = v12.mTmpBounds; // android.graphics.Rect
        // virtual: android.graphics.Rect.height -> int
        result = android.graphics.Rect.height(v0);
        v0 = result;
        if (v0 > 0) goto L_004a;
        goto L_01ca;
        v0 = v12.mColorFilter; // android.graphics.ColorFilter
        if (v0 != null) goto L_0056;
        v0 = v12.mTintFilter; // android.graphics.PorterDuffColorFilter
        v1 = v12.mTmpMatrix; // android.graphics.Matrix
        android.graphics.Canvas.getMatrix(v13, v1);
        v1 = v12.mTmpMatrix; // android.graphics.Matrix
        v2 = v12.mTmpFloats; // float[]
        android.graphics.Matrix.getValues(v1, v2);
        v1 = v12.mTmpFloats; // float[]
        v2 = 0;
        v1 = v0[v1];
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v1);
        v1 = result;
        v3 = v12.mTmpFloats; // float[]
        v4 = 4;
        v3 = v0[v3];
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v3);
        v3 = result;
        v4 = v12.mTmpFloats; // float[]
        v5 = 1;
        v4 = v0[v4];
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v4);
        v4 = result;
        v5 = v12.mTmpFloats; // float[]
        v6 = 3;
        v5 = v0[v5];
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v5);
        v5 = result;
        v6 = 0;
        v7 = cmpl-float(v4, v6);
        if (v7 != null) goto L_00c8;
        v7 = cmpl-float(v5, v6);
        if (v7 == null) goto L_00d0;
        v1 = 1.0f; // 0x3f800000
        v3 = 1.0f; // 0x3f800000
        v7 = v12.mTmpBounds; // android.graphics.Rect
        // virtual: android.graphics.Rect.width -> int
        result = android.graphics.Rect.width(v7);
        v7 = result;
        v7 = (float) v7;
        v7 = v7 * v1;
        v7 = (int) v7;
        v8 = v12.mTmpBounds; // android.graphics.Rect
        // virtual: android.graphics.Rect.height -> int
        result = android.graphics.Rect.height(v8);
        v8 = result;
        v8 = (float) v8;
        v8 = v8 * v3;
        v8 = (int) v8;
        v9 = 2048;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v9, v7);
        v7 = result;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v9, v8);
        v8 = result;
        if (v7 <= 0) goto L_01c8;
        if (v8 > 0) goto L_0116;
        goto L_01c8;
        // virtual: android.graphics.Canvas.save -> int
        result = android.graphics.Canvas.save(v13);
        v9 = result;
        v10 = v12.mTmpBounds; // android.graphics.Rect
        v10 = v10.left; // int
        v10 = (float) v10;
        v11 = v12.mTmpBounds; // android.graphics.Rect
        v11 = v11.top; // int
        v11 = (float) v11;
        android.graphics.Canvas.translate(v13, v10, v11);
        // direct: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.needMirroring -> boolean
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.needMirroring(v12);
        v10 = result;
        if (v10 == null) goto L_0166;
        v11 = v12.mTmpBounds; // android.graphics.Rect
        // virtual: android.graphics.Rect.width -> int
        result = android.graphics.Rect.width(v11);
        v11 = result;
        v11 = (float) v11;
        android.graphics.Canvas.translate(v13, v11, v6);
        v6 = -1.0f; // 0xbf800000
        v11 = 1.0f; // 0x3f800000
        android.graphics.Canvas.scale(v13, v6, v11);
        v6 = v12.mTmpBounds; // android.graphics.Rect
        android.graphics.Rect.offsetTo(v6, v2, v2);
        v2 = v12.mVectorState; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState.createCachedBitmapIfNeeded(v2, v7, v8);
        v2 = v12.mAllowCaching; // boolean
        if (v2 != null) goto L_018e;
        v2 = v12.mVectorState; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState.updateCachedBitmap(v2, v7, v8);
        goto L_01b2;
        v2 = v12.mVectorState; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState
        // virtual: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState.canReuseCache -> boolean
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState.canReuseCache(v2);
        v2 = result;
        if (v2 != null) goto L_01b2;
        v2 = v12.mVectorState; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState.updateCachedBitmap(v2, v7, v8);
        v2 = v12.mVectorState; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState.updateCacheStates(v2);
        v2 = v12.mVectorState; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState
        v6 = v12.mTmpBounds; // android.graphics.Rect
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState.drawCachedBitmapWithRootAlpha(v2, v13, v0, v6);
        android.graphics.Canvas.restoreToCount(v13, v9);
        return;
        return;
        return;
    }

    public void method_35818() {
        v1 = this;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001a;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        // static: androidx.core.graphics.drawable.DrawableCompat.getAlpha -> int
        result = androidx.core.graphics.drawable.DrawableCompat.getAlpha(v0);
        v0 = result;
        return v0;
        v0 = v1.mVectorState; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState
        v0 = v0.mVPathRenderer; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer
        // virtual: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer.getRootAlpha -> int
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer.getRootAlpha(v0);
        v0 = result;
        return v0;
    }

    public void method_35820() {
        v2 = this;
        v0 = v2.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001a;
        v0 = v2.mDelegateDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getChangingConfigurations -> int
        result = android.graphics.drawable.Drawable.getChangingConfigurations(v0);
        v0 = result;
        return v0;
        // super: androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.getChangingConfigurations -> int
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.getChangingConfigurations(v2);
        v0 = result;
        v1 = v2.mVectorState; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState
        // virtual: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState.getChangingConfigurations -> int
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState.getChangingConfigurations(v1);
        v1 = result;
        v0 |= v1;
        return v0;
    }

    public void method_35821() {
        v1 = this;
        // super: androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.getColorFilter -> android.graphics.ColorFilter
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.getColorFilter(v1);
        v0 = result;
        return v0;
    }

    public void method_35822() {
        v2 = this;
        v0 = v2.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0030;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 24;
        if (v0 < v1) goto L_0030;
        v0 = new androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableDelegateState();
        v1 = v2.mDelegateDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getConstantState -> android.graphics.drawable.Drawable$ConstantState
        result = android.graphics.drawable.Drawable.getConstantState(v1);
        v1 = result;
        v0 = /* new androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableDelegateState(v1); */ androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableDelegateState.<init>(v0, v1);
        return v0;
        v0 = v2.mVectorState; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState
        // virtual: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.getChangingConfigurations -> int
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.getChangingConfigurations(v2);
        v1 = result;
        v0.mChangingConfigurations = v1; // int
        v0 = v2.mVectorState; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState
        return v0;
    }

    public void method_35823() {
        v1 = this;
        // super: androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.getCurrent -> android.graphics.drawable.Drawable
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.getCurrent(v1);
        v0 = result;
        return v0;
    }

    public void method_35824() {
        v1 = this;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001a;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getIntrinsicHeight -> int
        result = android.graphics.drawable.Drawable.getIntrinsicHeight(v0);
        v0 = result;
        return v0;
        v0 = v1.mVectorState; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState
        v0 = v0.mVPathRenderer; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer
        v0 = v0.mBaseHeight; // float
        v0 = (int) v0;
        return v0;
    }

    public void method_35825() {
        v1 = this;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001a;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getIntrinsicWidth -> int
        result = android.graphics.drawable.Drawable.getIntrinsicWidth(v0);
        v0 = result;
        return v0;
        v0 = v1.mVectorState; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState
        v0 = v0.mVPathRenderer; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer
        v0 = v0.mBaseWidth; // float
        v0 = (int) v0;
        return v0;
    }

    public void method_35826() {
        v1 = this;
        // super: androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.getMinimumHeight -> int
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.getMinimumHeight(v1);
        v0 = result;
        return v0;
    }

    public void method_35827() {
        v1 = this;
        // super: androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.getMinimumWidth -> int
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.getMinimumWidth(v1);
        v0 = result;
        return v0;
    }

    public void method_35828() {
        v1 = this;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001a;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getOpacity -> int
        result = android.graphics.drawable.Drawable.getOpacity(v0);
        v0 = result;
        return v0;
        v0 = -3;
        return v0;
    }

    public void method_35829() {
        v0 = this;
        v1 = v6;
        // super: androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.getPadding -> boolean
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.getPadding(v0, v1);
        v1 = result;
        return v1;
    }

    public void method_35830() {
        v7 = this;
        v0 = v7.mVectorState; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState
        if (v0 == null) goto L_00aa;
        v0 = v0.mVPathRenderer; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer
        if (v0 == null) goto L_00aa;
        v0 = v7.mVectorState; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState
        v0 = v0.mVPathRenderer; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer
        v0 = v0.mBaseWidth; // float
        v1 = 0;
        v0 = cmpl-float(v0, v1);
        if (v0 == null) goto L_00aa;
        v0 = v7.mVectorState; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState
        v0 = v0.mVPathRenderer; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer
        v0 = v0.mBaseHeight; // float
        v0 = cmpl-float(v0, v1);
        if (v0 == null) goto L_00aa;
        v0 = v7.mVectorState; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState
        v0 = v0.mVPathRenderer; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer
        v0 = v0.mViewportHeight; // float
        v0 = cmpl-float(v0, v1);
        if (v0 == null) goto L_00aa;
        v0 = v7.mVectorState; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState
        v0 = v0.mVPathRenderer; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer
        v0 = v0.mViewportWidth; // float
        v0 = cmpl-float(v0, v1);
        if (v0 != null) goto L_0068;
        goto L_00aa;
        v0 = v7.mVectorState; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState
        v0 = v0.mVPathRenderer; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer
        v0 = v0.mBaseWidth; // float
        v1 = v7.mVectorState; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState
        v1 = v1.mVPathRenderer; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer
        v1 = v1.mBaseHeight; // float
        v2 = v7.mVectorState; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState
        v2 = v2.mVPathRenderer; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer
        v2 = v2.mViewportWidth; // float
        v3 = v7.mVectorState; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState
        v3 = v3.mVPathRenderer; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer
        v3 = v3.mViewportHeight; // float
        v4 = v2 / v0;
        v5 = v3 / v1;
        // static: java.lang.Math.min -> float
        result = java.lang.Math.min(v4, v5);
        v6 = result;
        return v6;
        v0 = 1.0f; // 0x3f800000
        return v0;
    }

    public void method_35831() {
        v1 = this;
        // super: androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.getState -> int[]
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.getState(v1);
        v0 = result;
        return v0;
    }

     void method_35832() {
        v1 = this;
        v2 = v7;
        v0 = v1.mVectorState; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState
        v0 = v0.mVPathRenderer; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer
        v0 = v0.mVGTargetsMap; // androidx.collection.ArrayMap
        // virtual: androidx.collection.ArrayMap.get -> java.lang.Object
        result = androidx.collection.ArrayMap.get(v0, v2);
        v0 = result;
        return v0;
    }

    public void method_35833() {
        v1 = this;
        // super: androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.getTransparentRegion -> android.graphics.Region
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.getTransparentRegion(v1);
        v0 = result;
        return v0;
    }

    public void method_35834() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0024;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.inflate(v0, v2, v3, v4);
        return;
        v0 = 0;
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.inflate(v1, v2, v3, v4, v0);
        return;
    }

    public void method_35835() {
        v6 = this;
        v7 = v15;
        v8 = v16;
        v9 = v17;
        v10 = v18;
        v0 = v6.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0028;
        v0 = v6.mDelegateDrawable; // android.graphics.drawable.Drawable
        androidx.core.graphics.drawable.DrawableCompat.inflate(v0, v7, v8, v9, v10);
        return;
        v0 = v6.mVectorState; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState
        v1 = new androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer();
        v1 = /* new androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer(); */ androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer.<init>(v1);
        v0.mVPathRenderer = v1; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer
        v2 = androidx.vectordrawable.graphics.drawable.AndroidResources.STYLEABLE_VECTOR_DRAWABLE_TYPE_ARRAY; // static int[]
        // static: androidx.core.content.res.TypedArrayUtils.obtainAttributes -> android.content.res.TypedArray
        result = androidx.core.content.res.TypedArrayUtils.obtainAttributes(v7, v10, v9, v2);
        v2 = result;
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.updateStateFromTypedArray(v6, v2, v8);
        android.content.res.TypedArray.recycle(v2);
        // virtual: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.getChangingConfigurations -> int
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.getChangingConfigurations(v6);
        v3 = result;
        v0.mChangingConfigurations = v3; // int
        v3 = 1;
        v0.mCacheDirty = v3; // boolean
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.inflateInternal(v6, v7, v8, v9, v10);
        v3 = v6.mTintFilter; // android.graphics.PorterDuffColorFilter
        v4 = v0.mTint; // android.content.res.ColorStateList
        v5 = v0.mTintMode; // android.graphics.PorterDuff$Mode
        // virtual: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.updateTintFilter -> android.graphics.PorterDuffColorFilter
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.updateTintFilter(v6, v3, v4, v5);
        v3 = result;
        v6.mTintFilter = v3; // android.graphics.PorterDuffColorFilter
        return;
    }

    public void method_35837() {
        v1 = this;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0018;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.invalidateSelf(v0);
        return;
        androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.invalidateSelf(v1);
        return;
    }

    public void method_35838() {
        v1 = this;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001a;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        // static: androidx.core.graphics.drawable.DrawableCompat.isAutoMirrored -> boolean
        result = androidx.core.graphics.drawable.DrawableCompat.isAutoMirrored(v0);
        v0 = result;
        return v0;
        v0 = v1.mVectorState; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState
        v0 = v0.mAutoMirrored; // boolean
        return v0;
    }

    public void method_35839() {
        v1 = this;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001a;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.isStateful -> boolean
        result = android.graphics.drawable.Drawable.isStateful(v0);
        v0 = result;
        return v0;
        // super: androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.isStateful -> boolean
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.isStateful(v1);
        v0 = result;
        if (v0 != null) goto L_0060;
        v0 = v1.mVectorState; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState
        if (v0 == null) goto L_005c;
        // virtual: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState.isStateful -> boolean
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState.isStateful(v0);
        v0 = result;
        if (v0 != null) goto L_0060;
        v0 = v1.mVectorState; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState
        v0 = v0.mTint; // android.content.res.ColorStateList
        if (v0 == null) goto L_005c;
        v0 = v1.mVectorState; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState
        v0 = v0.mTint; // android.content.res.ColorStateList
        // virtual: android.content.res.ColorStateList.isStateful -> boolean
        result = android.content.res.ColorStateList.isStateful(v0);
        v0 = result;
        if (v0 == null) goto L_005c;
        goto L_0060;
        v0 = 0;
        goto L_0062;
        v0 = 1;
        return v0;
    }

    public void method_35840() {
        v0 = this;
        androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.jumpToCurrentState(v0);
        return;
    }

    public void method_35841() {
        v2 = this;
        v0 = v2.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0018;
        v0 = v2.mDelegateDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.mutate -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.Drawable.mutate(v0);
        return v2;
        v0 = v2.mMutated; // boolean
        if (v0 != null) goto L_0044;
        // super: androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.mutate -> android.graphics.drawable.Drawable
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.mutate(v2);
        v0 = result;
        if (v0 != v2) goto L_0044;
        v0 = new androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState();
        v1 = v2.mVectorState; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState
        v0 = /* new androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState(v1); */ androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState.<init>(v0, v1);
        v2.mVectorState = v0; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState
        v0 = 1;
        v2.mMutated = v0; // boolean
        return v2;
    }

    protected void method_35843() {
        v1 = this;
        v2 = v7;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001a;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.setBounds(v0, v2);
        return;
    }

    protected void method_35844() {
        v5 = this;
        v6 = v11;
        v0 = v5.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001e;
        v0 = v5.mDelegateDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.setState -> boolean
        result = android.graphics.drawable.Drawable.setState(v0, v6);
        v0 = result;
        return v0;
        v0 = 0;
        v1 = v5.mVectorState; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState
        v2 = v1.mTint; // android.content.res.ColorStateList
        if (v2 == null) goto L_0054;
        v2 = v1.mTintMode; // android.graphics.PorterDuff$Mode
        if (v2 == null) goto L_0054;
        v2 = v5.mTintFilter; // android.graphics.PorterDuffColorFilter
        v3 = v1.mTint; // android.content.res.ColorStateList
        v4 = v1.mTintMode; // android.graphics.PorterDuff$Mode
        // virtual: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.updateTintFilter -> android.graphics.PorterDuffColorFilter
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.updateTintFilter(v5, v2, v3, v4);
        v2 = result;
        v5.mTintFilter = v2; // android.graphics.PorterDuffColorFilter
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.invalidateSelf(v5);
        v0 = 1;
        // virtual: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState.isStateful -> boolean
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState.isStateful(v1);
        v2 = result;
        if (v2 == null) goto L_0074;
        // virtual: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState.onStateChanged -> boolean
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState.onStateChanged(v1, v6);
        v2 = result;
        if (v2 == null) goto L_0074;
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.invalidateSelf(v5);
        v0 = 1;
        return v0;
    }

    public void method_35847() {
        v1 = this;
        v2 = v9;
        v3 = v0;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0020;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.scheduleSelf(v0, v2, v3, v4);
        return;
        androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.scheduleSelf(v1, v2, v3, v4);
        return;
    }

     void method_35848() {
        v0 = this;
        v1 = v6;
        v0.mAllowCaching = v1; // boolean
        return;
    }

    public void method_35849() {
        v1 = this;
        v2 = v7;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001c;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.setAlpha(v0, v2);
        return;
        v0 = v1.mVectorState; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState
        v0 = v0.mVPathRenderer; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer
        // virtual: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer.getRootAlpha -> int
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer.getRootAlpha(v0);
        v0 = result;
        if (v0 == v2) goto L_0044;
        v0 = v1.mVectorState; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState
        v0 = v0.mVPathRenderer; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer.setRootAlpha(v0, v2);
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.invalidateSelf(v1);
        return;
    }

    public void method_35850() {
        v1 = this;
        v2 = v7;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001c;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        androidx.core.graphics.drawable.DrawableCompat.setAutoMirrored(v0, v2);
        return;
        v0 = v1.mVectorState; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState
        v0.mAutoMirrored = v2; // boolean
        return;
    }

    public void method_35853() {
        v0 = this;
        v1 = v6;
        androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.setChangingConfigurations(v0, v1);
        return;
    }

    public void method_35854() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.setColorFilter(v0, v1, v2);
        return;
    }

    public void method_35855() {
        v1 = this;
        v2 = v7;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001c;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.setColorFilter(v0, v2);
        return;
        v1.mColorFilter = v2; // android.graphics.ColorFilter
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.invalidateSelf(v1);
        return;
    }

    public void method_35856() {
        v0 = this;
        v1 = v6;
        androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.setFilterBitmap(v0, v1);
        return;
    }

    public void method_35857() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.setHotspot(v0, v1, v2);
        return;
    }

    public void method_35858() {
        v0 = this;
        v1 = v9;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.setHotspotBounds(v0, v1, v2, v3, v4);
        return;
    }

    public void method_35860() {
        v0 = this;
        v1 = v6;
        // super: androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.setState -> boolean
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.setState(v0, v1);
        v1 = result;
        return v1;
    }

    public void method_35861() {
        v1 = this;
        v2 = v7;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001c;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        androidx.core.graphics.drawable.DrawableCompat.setTint(v0, v2);
        return;
        // static: android.content.res.ColorStateList.valueOf -> android.content.res.ColorStateList
        result = android.content.res.ColorStateList.valueOf(v2);
        v0 = result;
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.setTintList(v1, v0);
        return;
    }

    public void method_35862() {
        v3 = this;
        v4 = v9;
        v0 = v3.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001c;
        v0 = v3.mDelegateDrawable; // android.graphics.drawable.Drawable
        androidx.core.graphics.drawable.DrawableCompat.setTintList(v0, v4);
        return;
        v0 = v3.mVectorState; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState
        v1 = v0.mTint; // android.content.res.ColorStateList
        if (v1 == v4) goto L_0046;
        v0.mTint = v4; // android.content.res.ColorStateList
        v1 = v3.mTintFilter; // android.graphics.PorterDuffColorFilter
        v2 = v0.mTintMode; // android.graphics.PorterDuff$Mode
        // virtual: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.updateTintFilter -> android.graphics.PorterDuffColorFilter
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.updateTintFilter(v3, v1, v4, v2);
        v1 = result;
        v3.mTintFilter = v1; // android.graphics.PorterDuffColorFilter
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.invalidateSelf(v3);
        return;
    }

    public void method_35863() {
        v3 = this;
        v4 = v9;
        v0 = v3.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001c;
        v0 = v3.mDelegateDrawable; // android.graphics.drawable.Drawable
        androidx.core.graphics.drawable.DrawableCompat.setTintMode(v0, v4);
        return;
        v0 = v3.mVectorState; // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState
        v1 = v0.mTintMode; // android.graphics.PorterDuff$Mode
        if (v1 == v4) goto L_0046;
        v0.mTintMode = v4; // android.graphics.PorterDuff$Mode
        v1 = v3.mTintFilter; // android.graphics.PorterDuffColorFilter
        v2 = v0.mTint; // android.content.res.ColorStateList
        // virtual: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.updateTintFilter -> android.graphics.PorterDuffColorFilter
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.updateTintFilter(v3, v1, v2, v4);
        v1 = result;
        v3.mTintFilter = v1; // android.graphics.PorterDuffColorFilter
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.invalidateSelf(v3);
        return;
    }

    public void method_35864() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0022;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.setVisible -> boolean
        result = android.graphics.drawable.Drawable.setVisible(v0, v2, v3);
        v0 = result;
        return v0;
        // super: androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.setVisible -> boolean
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.setVisible(v1, v2, v3);
        v0 = result;
        return v0;
    }

    public void method_35865() {
        v1 = this;
        v2 = v7;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_001c;
        v0 = v1.mDelegateDrawable; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.unscheduleSelf(v0, v2);
        return;
        androidx.vectordrawable.graphics.drawable.VectorDrawableCommon.unscheduleSelf(v1, v2);
        return;
    }

     void method_35867() {
        v2 = this;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        if (v4 == null) goto L_0038;
        if (v5 != null) goto L_001a;
        goto L_0038;
        // virtual: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.getState -> int[]
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.getState(v2);
        v0 = result;
        v1 = 0;
        // virtual: android.content.res.ColorStateList.getColorForState -> int
        result = android.content.res.ColorStateList.getColorForState(v4, v0, v1);
        v0 = result;
        v1 = new android.graphics.PorterDuffColorFilter();
        v1 = /* new android.graphics.PorterDuffColorFilter(v0, v5); */ android.graphics.PorterDuffColorFilter.<init>(v1, v0, v5);
        return v1;
        v0 = 0;
        return v0;
    }

}
