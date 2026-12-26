package androidx.appcompat.graphics.drawable;

// Decompiled from: Landroidx/appcompat/graphics/drawable/AnimatedStateListDrawableCompat;
public class AnimatedStateListDrawableCompat extends androidx.appcompat.graphics.drawable.StateListDrawable {

    // --- Static Fields ---
    private static java.lang.String ELEMENT_ITEM;
    private static java.lang.String ELEMENT_TRANSITION;
    private static java.lang.String ITEM_MISSING_DRAWABLE_ERROR;
    private static final java.lang.String LOGTAG;
    private static java.lang.String TRANSITION_MISSING_DRAWABLE_ERROR;
    private static java.lang.String TRANSITION_MISSING_FROM_TO_ID;

    // --- Instance Fields ---
    private boolean mMutated;
    private androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState mState;
    private androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$Transition mTransition;
    private int mTransitionFromIndex;
    private int mTransitionToIndex;

    static {
        v0 = "item";
        androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.ELEMENT_ITEM = v0; // static java.lang.String
        v0 = "transition";
        androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.ELEMENT_TRANSITION = v0; // static java.lang.String
        v0 = ": <item> tag requires a 'drawable' attribute or child tag defining a drawable";
        androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.ITEM_MISSING_DRAWABLE_ERROR = v0; // static java.lang.String
        v0 = ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable";
        androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.TRANSITION_MISSING_DRAWABLE_ERROR = v0; // static java.lang.String
        v0 = ": <transition> tag requires 'fromId' & 'toId' attributes";
        androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.TRANSITION_MISSING_FROM_TO_ID = v0; // static java.lang.String
        v0 = androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.class;
        // virtual: java.lang.Class.getSimpleName -> java.lang.String
        result = java.lang.Class.getSimpleName(v0);
        v0 = result;
        androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.LOGTAG = v0; // static java.lang.String
        return;
    }

    public void AnimatedStateListDrawableCompat() {
        v1 = this;
        v0 = 0;
        v1 = /* new androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat(v0, v0); */ androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.<init>(v1, v0, v0);
        return;
    }

     void AnimatedStateListDrawableCompat(androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState p0, android.content.res.Resources p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v0 = 0;
        v2 = /* new androidx.appcompat.graphics.drawable.StateListDrawable(v0); */ androidx.appcompat.graphics.drawable.StateListDrawable.<init>(v2, v0);
        v0 = -1;
        v2.mTransitionToIndex = v0; // int
        v2.mTransitionFromIndex = v0; // int
        v0 = new androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState();
        v0 = /* new androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState(v3, v2, v4); */ androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState.<init>(v0, v3, v2, v4);
        androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.setConstantState(v2, v0);
        // virtual: androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.getState -> int[]
        result = androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.getState(v2);
        v1 = result;
        // virtual: androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.onStateChange -> boolean
        result = androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.onStateChange(v2, v1);
        androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.jumpToCurrentState(v2);
        return;
    }

    public static androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat create(android.content.Context p0, int p1, android.content.res.Resources$Theme p2) {
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v0 = "parser error";
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v7);
        v1 = result;
        // virtual: android.content.res.Resources.getXml -> android.content.res.XmlResourceParser
        result = android.content.res.Resources.getXml(v1, v8);
        v2 = result;
        // static: android.util.Xml.asAttributeSet -> android.util.AttributeSet
        result = android.util.Xml.asAttributeSet(v2);
        v3 = result;
        // interface: org.xmlpull.v1.XmlPullParser.next -> int
        result = org.xmlpull.v1.XmlPullParser.next(v2);
        v4 = result;
        v5 = v4;
        v6 = 2;
        if (v4 == v6) goto L_0042;
        v4 = 1;
        if (v5 == v4) goto L_0042;
        goto L_002a;
        if (v5 != v6) goto L_0050;
        // static: androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.createFromXmlInner -> androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat
        result = androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.createFromXmlInner(v7, v1, v2, v3, v9);
        v0 = result;
        return v0;
        v4 = new org.xmlpull.v1.XmlPullParserException();
        v6 = "No start tag found";
        v4 = /* new org.xmlpull.v1.XmlPullParserException(v6); */ org.xmlpull.v1.XmlPullParserException.<init>(v4, v6);
        throw v4;
        v1 = exception;
        v2 = androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.LOGTAG; // static java.lang.String
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v2, v0, v1);
        goto L_007e;
        v1 = exception;
        v2 = androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.LOGTAG; // static java.lang.String
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v2, v0, v1);
        v0 = 0;
        return v0;
    }

    public static androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat createFromXmlInner(android.content.Context p0, android.content.res.Resources p1, org.xmlpull.v1.XmlPullParser p2, android.util.AttributeSet p3, android.content.res.Resources$Theme p4) {
        v8 = p0;
        v9 = p1;
        v10 = p2;
        v11 = p3;
        v12 = p4;
        // interface: org.xmlpull.v1.XmlPullParser.getName -> java.lang.String
        result = org.xmlpull.v1.XmlPullParser.getName(v10);
        v0 = result;
        v1 = "animated-selector";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v0, v1);
        v1 = result;
        if (v1 == null) goto L_004c;
        v1 = new androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat();
        v1 = /* new androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat(); */ androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.<init>(v1);
        v2 = v1;
        v3 = v8;
        v4 = v9;
        v5 = v10;
        v6 = v11;
        v7 = v12;
        androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.inflate(v2, v3, v4, v5, v6, v7);
        return v1;
        v1 = new org.xmlpull.v1.XmlPullParserException();
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        // interface: org.xmlpull.v1.XmlPullParser.getPositionDescription -> java.lang.String
        result = org.xmlpull.v1.XmlPullParser.getPositionDescription(v10);
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        v3 = ": invalid animated-selector tag ";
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

    private void inflateChildElements(android.content.Context p0, android.content.res.Resources p1, org.xmlpull.v1.XmlPullParser p2, android.util.AttributeSet p3, android.content.res.Resources$Theme p4) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v10 = p3;
        v11 = p4;
        // interface: org.xmlpull.v1.XmlPullParser.getDepth -> int
        result = org.xmlpull.v1.XmlPullParser.getDepth(v9);
        v0 = result;
        v1 = 1;
        v0 += v1;
        // interface: org.xmlpull.v1.XmlPullParser.next -> int
        result = org.xmlpull.v1.XmlPullParser.next(v9);
        v2 = result;
        v3 = v2;
        if (v2 == v1) goto L_0098;
        // interface: org.xmlpull.v1.XmlPullParser.getDepth -> int
        result = org.xmlpull.v1.XmlPullParser.getDepth(v9);
        v2 = result;
        v4 = v2;
        if (v2 >= v0) goto L_0046;
        v2 = 3;
        if (v3 == v2) goto L_0098;
        v2 = 2;
        if (v3 == v2) goto L_004e;
        goto L_0024;
        if (v4 <= v0) goto L_0054;
        goto L_0024;
        // interface: org.xmlpull.v1.XmlPullParser.getName -> java.lang.String
        result = org.xmlpull.v1.XmlPullParser.getName(v9);
        v2 = result;
        v5 = "item";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v2, v5);
        v2 = result;
        if (v2 == null) goto L_0076;
        result = androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.parseItem(v6, v7, v8, v9, v10, v11); // int
        goto L_0024;
        // interface: org.xmlpull.v1.XmlPullParser.getName -> java.lang.String
        result = org.xmlpull.v1.XmlPullParser.getName(v9);
        v2 = result;
        v5 = "transition";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v2, v5);
        v2 = result;
        if (v2 == null) goto L_0024;
        result = androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.parseTransition(v6, v7, v8, v9, v10, v11); // int
        goto L_0024;
        return;
    }

    private void init() {
        v1 = this;
        // virtual: androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.getState -> int[]
        result = androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.getState(v1);
        v0 = result;
        // virtual: androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.onStateChange -> boolean
        result = androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.onStateChange(v1, v0);
        return;
    }

    private int parseItem(android.content.Context p0, android.content.res.Resources p1, org.xmlpull.v1.XmlPullParser p2, android.util.AttributeSet p3, android.content.res.Resources$Theme p4) {
        v10 = this;
        v11 = p0;
        v12 = p1;
        v13 = p2;
        v14 = p3;
        v15 = p4;
        v0 = androidx.appcompat.R$styleable.AnimatedStateListDrawableItem; // static int[]
        // static: androidx.core.content.res.TypedArrayUtils.obtainAttributes -> android.content.res.TypedArray
        result = androidx.core.content.res.TypedArrayUtils.obtainAttributes(v12, v15, v14, v0);
        v0 = result;
        v1 = androidx.appcompat.R$styleable.AnimatedStateListDrawableItem_android_id; // static int
        v2 = 0;
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v0, v1, v2);
        v1 = result;
        v2 = 0;
        v3 = androidx.appcompat.R$styleable.AnimatedStateListDrawableItem_android_drawable; // static int
        v4 = -1;
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v0, v3, v4);
        v3 = result;
        if (v3 <= 0) goto L_004e;
        // static: androidx.appcompat.content.res.AppCompatResources.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.content.res.AppCompatResources.getDrawable(v11, v3);
        v2 = result;
        android.content.res.TypedArray.recycle(v0);
        // virtual: androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.extractStateSet -> int[]
        result = androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.extractStateSet(v10, v14);
        v4 = result;
        v5 = ": <item> tag requires a 'drawable' attribute or child tag defining a drawable";
        if (v2 != null) goto L_00f4;
        // interface: org.xmlpull.v1.XmlPullParser.next -> int
        result = org.xmlpull.v1.XmlPullParser.next(v13);
        v6 = result;
        v7 = v6;
        v8 = 4;
        if (v6 != v8) goto L_0078;
        goto L_0066;
        v6 = 2;
        if (v7 != v6) goto L_00c2;
        // interface: org.xmlpull.v1.XmlPullParser.getName -> java.lang.String
        result = org.xmlpull.v1.XmlPullParser.getName(v13);
        v6 = result;
        v8 = "vector";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v6, v8);
        v6 = result;
        if (v6 == null) goto L_00a2;
        // static: androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.createFromXmlInner -> androidx.vectordrawable.graphics.drawable.VectorDrawableCompat
        result = androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.createFromXmlInner(v12, v13, v14, v15);
        v2 = result;
        goto L_00f4;
        v6 = android.os.Build$VERSION.SDK_INT; // static int
        v8 = 21;
        if (v6 < v8) goto L_00b8;
        // static: android.graphics.drawable.Drawable.createFromXmlInner -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.Drawable.createFromXmlInner(v12, v13, v14, v15);
        v2 = result;
        goto L_00f4;
        // static: android.graphics.drawable.Drawable.createFromXmlInner -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.Drawable.createFromXmlInner(v12, v13, v14);
        v2 = result;
        goto L_00f4;
        v6 = new org.xmlpull.v1.XmlPullParserException();
        v8 = new java.lang.StringBuilder();
        v8 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v8);
        // interface: org.xmlpull.v1.XmlPullParser.getPositionDescription -> java.lang.String
        result = org.xmlpull.v1.XmlPullParser.getPositionDescription(v13);
        v9 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v9);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v5);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v8);
        v5 = result;
        v6 = /* new org.xmlpull.v1.XmlPullParserException(v5); */ org.xmlpull.v1.XmlPullParserException.<init>(v6, v5);
        throw v6;
        if (v2 == null) goto L_0106;
        v5 = v10.mState; // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState
        // virtual: androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState.addStateSet -> int
        result = androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState.addStateSet(v5, v4, v2, v1);
        v5 = result;
        return v5;
        v6 = new org.xmlpull.v1.XmlPullParserException();
        v7 = new java.lang.StringBuilder();
        v7 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v7);
        // interface: org.xmlpull.v1.XmlPullParser.getPositionDescription -> java.lang.String
        result = org.xmlpull.v1.XmlPullParser.getPositionDescription(v13);
        v8 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v7, v8);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v7, v5);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v7);
        v5 = result;
        v6 = /* new org.xmlpull.v1.XmlPullParserException(v5); */ org.xmlpull.v1.XmlPullParserException.<init>(v6, v5);
        throw v6;
    }

    private int parseTransition(android.content.Context p0, android.content.res.Resources p1, org.xmlpull.v1.XmlPullParser p2, android.util.AttributeSet p3, android.content.res.Resources$Theme p4) {
        v15 = this;
        v16 = p0;
        v17 = p1;
        v18 = p2;
        v19 = p3;
        v20 = p4;
        v0 = androidx.appcompat.R$styleable.AnimatedStateListDrawableTransition; // static int[]
        v1 = v17;
        v2 = v19;
        v3 = v20;
        // static: androidx.core.content.res.TypedArrayUtils.obtainAttributes -> android.content.res.TypedArray
        result = androidx.core.content.res.TypedArrayUtils.obtainAttributes(v1, v3, v2, v0);
        v0 = result;
        v4 = androidx.appcompat.R$styleable.AnimatedStateListDrawableTransition_android_fromId; // static int
        v5 = -1;
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v0, v4, v5);
        v4 = result;
        v6 = androidx.appcompat.R$styleable.AnimatedStateListDrawableTransition_android_toId; // static int
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v0, v6, v5);
        v6 = result;
        v7 = 0;
        v8 = androidx.appcompat.R$styleable.AnimatedStateListDrawableTransition_android_drawable; // static int
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v0, v8, v5);
        v8 = result;
        if (v8 <= 0) goto L_006a;
        v9 = v16;
        // static: androidx.appcompat.content.res.AppCompatResources.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.content.res.AppCompatResources.getDrawable(v9, v8);
        v7 = result;
        goto L_006e;
        v9 = v16;
        v10 = androidx.appcompat.R$styleable.AnimatedStateListDrawableTransition_android_reversible; // static int
        v11 = 0;
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v0, v10, v11);
        v10 = result;
        android.content.res.TypedArray.recycle(v0);
        v11 = ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable";
        if (v7 != null) goto L_011a;
        result = org.xmlpull.v1.XmlPullParser.next(v18); // int
        v12 = result;
        v13 = v12;
        v14 = 4;
        if (v12 != v14) goto L_009e;
        goto L_008c;
        v12 = 2;
        if (v13 != v12) goto L_00e8;
        result = org.xmlpull.v1.XmlPullParser.getName(v18); // java.lang.String
        v12 = result;
        v14 = "animated-vector";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v12, v14);
        v12 = result;
        if (v12 == null) goto L_00c8;
        result = androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat.createFromXmlInner(v16, v17, v18, v19, v20); // androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat
        v7 = result;
        goto L_011a;
        v12 = android.os.Build$VERSION.SDK_INT; // static int
        v14 = 21;
        if (v12 < v14) goto L_00de;
        result = android.graphics.drawable.Drawable.createFromXmlInner(v17, v18, v19, v20); // android.graphics.drawable.Drawable
        v7 = result;
        goto L_011a;
        result = android.graphics.drawable.Drawable.createFromXmlInner(v17, v18, v19); // android.graphics.drawable.Drawable
        v7 = result;
        goto L_011a;
        v5 = new org.xmlpull.v1.XmlPullParserException();
        v12 = new java.lang.StringBuilder();
        v12 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v12);
        result = org.xmlpull.v1.XmlPullParser.getPositionDescription(v18); // java.lang.String
        v14 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v12, v14);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v12, v11);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v12);
        v11 = result;
        v5 = /* new org.xmlpull.v1.XmlPullParserException(v11); */ org.xmlpull.v1.XmlPullParserException.<init>(v5, v11);
        throw v5;
        if (v7 == null) goto L_0170;
        if (v4 == v5) goto L_0136;
        if (v6 == v5) goto L_0136;
        v5 = v15;
        v11 = v5.mState; // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState
        // virtual: androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState.addTransition -> int
        result = androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState.addTransition(v11, v4, v6, v7, v10);
        v11 = result;
        return v11;
        v5 = v15;
        v11 = new org.xmlpull.v1.XmlPullParserException();
        v12 = new java.lang.StringBuilder();
        v12 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v12);
        result = org.xmlpull.v1.XmlPullParser.getPositionDescription(v18); // java.lang.String
        v13 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v12, v13);
        v13 = ": <transition> tag requires 'fromId' & 'toId' attributes";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v12, v13);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v12);
        v12 = result;
        v11 = /* new org.xmlpull.v1.XmlPullParserException(v12); */ org.xmlpull.v1.XmlPullParserException.<init>(v11, v12);
        throw v11;
        v5 = v15;
        v12 = new org.xmlpull.v1.XmlPullParserException();
        v13 = new java.lang.StringBuilder();
        v13 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v13);
        result = org.xmlpull.v1.XmlPullParser.getPositionDescription(v18); // java.lang.String
        v14 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v13, v14);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v13, v11);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v13);
        v11 = result;
        v12 = /* new org.xmlpull.v1.XmlPullParserException(v11); */ org.xmlpull.v1.XmlPullParserException.<init>(v12, v11);
        throw v12;
    }

    private boolean selectTransition(int p0) {
        v12 = this;
        v13 = p0;
        v0 = v12.mTransition; // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$Transition
        v1 = 1;
        if (v0 == null) goto L_0050;
        v2 = v12.mTransitionToIndex; // int
        if (v13 != v2) goto L_001c;
        return v1;
        v2 = v12.mTransitionFromIndex; // int
        if (v13 != v2) goto L_0044;
        // virtual: androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$Transition.canReverse -> boolean
        result = androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$Transition.canReverse(v0);
        v2 = result;
        if (v2 == null) goto L_0044;
        androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$Transition.reverse(v0);
        v2 = v12.mTransitionFromIndex; // int
        v12.mTransitionToIndex = v2; // int
        v12.mTransitionFromIndex = v13; // int
        return v1;
        v2 = v12.mTransitionToIndex; // int
        androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$Transition.stop(v0);
        goto L_0058;
        // virtual: androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.getCurrentIndex -> int
        result = androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.getCurrentIndex(v12);
        v2 = result;
        v3 = 0;
        v12.mTransition = v3; // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$Transition
        v3 = -1;
        v12.mTransitionFromIndex = v3; // int
        v12.mTransitionToIndex = v3; // int
        v3 = v12.mState; // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState
        // virtual: androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState.getKeyframeIdAt -> int
        result = androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState.getKeyframeIdAt(v3, v2);
        v4 = result;
        // virtual: androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState.getKeyframeIdAt -> int
        result = androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState.getKeyframeIdAt(v3, v13);
        v5 = result;
        v6 = 0;
        if (v5 == null) goto L_0118;
        if (v4 != null) goto L_0088;
        goto L_0118;
        // virtual: androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState.indexOfTransition -> int
        result = androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState.indexOfTransition(v3, v4, v5);
        v7 = result;
        if (v7 >= 0) goto L_0096;
        return v6;
        // virtual: androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState.transitionHasReversibleFlag -> boolean
        result = androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState.transitionHasReversibleFlag(v3, v4, v5);
        v8 = result;
        // virtual: androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.selectDrawable -> boolean
        result = androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.selectDrawable(v12, v7);
        // virtual: androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.getCurrent -> android.graphics.drawable.Drawable
        result = androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.getCurrent(v12);
        v9 = result;
        v10 = (v9 instanceof android.graphics.drawable.AnimationDrawable) ? 1 : 0;
        if (v10 == null) goto L_00d0;
        // virtual: androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState.isTransitionReversed -> boolean
        result = androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState.isTransitionReversed(v3, v4, v5);
        v6 = result;
        v10 = new androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimationDrawableTransition();
        v11 = v9;
        v11 = (android.graphics.drawable.AnimationDrawable) v0;
        v10 = /* new androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimationDrawableTransition(v11, v6, v8); */ androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimationDrawableTransition.<init>(v10, v11, v6, v8);
        v6 = v10;
        goto L_0102;
        v10 = (v9 instanceof androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) ? 1 : 0;
        if (v10 == null) goto L_00ea;
        v6 = new androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedVectorDrawableTransition();
        v10 = v9;
        v10 = (androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat) v0;
        v6 = /* new androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedVectorDrawableTransition(v10); */ androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedVectorDrawableTransition.<init>(v6, v10);
        goto L_0102;
        v10 = (v9 instanceof android.graphics.drawable.Animatable) ? 1 : 0;
        if (v10 == null) goto L_0116;
        v6 = new androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatableTransition();
        v10 = v9;
        v10 = (android.graphics.drawable.Animatable) v0;
        v6 = /* new androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatableTransition(v10); */ androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatableTransition.<init>(v6, v10);
        androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$Transition.start(v6);
        v12.mTransition = v6; // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$Transition
        v12.mTransitionFromIndex = v2; // int
        v12.mTransitionToIndex = v13; // int
        return v1;
        return v6;
        return v6;
    }

    private void updateStateFromTypedArray(android.content.res.TypedArray p0) {
        v3 = this;
        v4 = p0;
        v0 = v3.mState; // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 21;
        if (v1 < v2) goto L_002a;
        v1 = v0.mChangingConfigurations; // int
        // virtual: android.content.res.TypedArray.getChangingConfigurations -> int
        result = android.content.res.TypedArray.getChangingConfigurations(v4);
        v2 = result;
        v1 |= v2;
        v0.mChangingConfigurations = v1; // int
        v1 = androidx.appcompat.R$styleable.AnimatedStateListDrawableCompat_android_variablePadding; // static int
        v2 = v0.mVariablePadding; // boolean
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v4, v1, v2);
        v1 = result;
        androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState.setVariablePadding(v0, v1);
        v1 = androidx.appcompat.R$styleable.AnimatedStateListDrawableCompat_android_constantSize; // static int
        v2 = v0.mConstantSize; // boolean
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v4, v1, v2);
        v1 = result;
        androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState.setConstantSize(v0, v1);
        v1 = androidx.appcompat.R$styleable.AnimatedStateListDrawableCompat_android_enterFadeDuration; // static int
        v2 = v0.mEnterFadeDuration; // int
        // virtual: android.content.res.TypedArray.getInt -> int
        result = android.content.res.TypedArray.getInt(v4, v1, v2);
        v1 = result;
        androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState.setEnterFadeDuration(v0, v1);
        v1 = androidx.appcompat.R$styleable.AnimatedStateListDrawableCompat_android_exitFadeDuration; // static int
        v2 = v0.mExitFadeDuration; // int
        // virtual: android.content.res.TypedArray.getInt -> int
        result = android.content.res.TypedArray.getInt(v4, v1, v2);
        v1 = result;
        androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState.setExitFadeDuration(v0, v1);
        v1 = androidx.appcompat.R$styleable.AnimatedStateListDrawableCompat_android_dither; // static int
        v2 = v0.mDither; // boolean
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v4, v1, v2);
        v1 = result;
        androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.setDither(v3, v1);
        return;
    }

    public int getIcon() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        androidx.appcompat.graphics.drawable.StateListDrawable.addState(v0, v1, v2);
        return;
    }

    public androidx.core.app.RemoteInput[] getRemoteInputs() {
        v2 = this;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        if (v4 == null) goto L_002e;
        v0 = v2.mState; // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState
        // virtual: androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState.addStateSet -> int
        result = androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState.addStateSet(v0, v3, v4, v5);
        // virtual: androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.getState -> int[]
        result = androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.getState(v2);
        v0 = result;
        // virtual: androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.onStateChange -> boolean
        result = androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.onStateChange(v2, v0);
        return;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "Drawable must not be null";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public int getSemanticAction() {
        v2 = this;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v6 = v14;
        if (v5 == null) goto L_0024;
        v0 = v2.mState; // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState
        // virtual: androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState.addTransition -> int
        result = androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState.addTransition(v0, v3, v4, v5, v6);
        return;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "Transition drawable must not be null";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    public boolean getShowsUserInterface() {
        v0 = this;
        v1 = v6;
        androidx.appcompat.graphics.drawable.StateListDrawable.applyTheme(v0, v1);
        return;
    }

    public java.lang.CharSequence getTitle() {
        v1 = this;
        // super: androidx.appcompat.graphics.drawable.StateListDrawable.canApplyTheme -> boolean
        result = androidx.appcompat.graphics.drawable.StateListDrawable.canApplyTheme(v1);
        v0 = result;
        return v0;
    }

     void AnimatedStateListDrawableCompat() {
        v1 = this;
        androidx.appcompat.graphics.drawable.StateListDrawable.clearMutated(v1);
        v0 = 0;
        v1.mMutated = v0; // boolean
        return;
    }

     void AnimatedStateListDrawableCompat(androidx.core.app.NotificationCompat$Builder p0) {
        v3 = this;
        v0 = new androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState();
        v1 = v3.mState; // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState
        v2 = 0;
        v0 = /* new androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState(v1, v3, v2); */ androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState.<init>(v0, v1, v3, v2);
        return v0;
    }

     void apply(androidx.core.app.NotificationBuilderWithBuilderAccessor p0) {
        v1 = this;
        // virtual: androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.cloneConstantState -> androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState
        result = androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.cloneConstantState(v1);
        v0 = result;
        return v0;
    }

     androidx.core.app.NotificationCompat$BigPictureStyle bigLargeIcon(android.graphics.Bitmap p0) {
        v1 = this;
        // virtual: androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.cloneConstantState -> androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState
        result = androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.cloneConstantState(v1);
        v0 = result;
        return v0;
    }

    public void setBuilder(androidx.core.app.NotificationCompat$Builder p0) {
        v0 = this;
        v1 = p0;
        androidx.appcompat.graphics.drawable.StateListDrawable.draw(v0, v1);
        return;
    }

    public void AnimatedStateListDrawableCompat() {
        v1 = this;
        // super: androidx.appcompat.graphics.drawable.StateListDrawable.getAlpha -> int
        result = androidx.appcompat.graphics.drawable.StateListDrawable.getAlpha(v1);
        v0 = result;
        return v0;
    }

    public void AnimatedStateListDrawableCompat(androidx.core.app.NotificationCompat$Builder p0) {
        v1 = this;
        // super: androidx.appcompat.graphics.drawable.StateListDrawable.getChangingConfigurations -> int
        result = androidx.appcompat.graphics.drawable.StateListDrawable.getChangingConfigurations(v1);
        v0 = result;
        return v0;
    }

    public void apply(androidx.core.app.NotificationBuilderWithBuilderAccessor p0) {
        v1 = this;
        // super: androidx.appcompat.graphics.drawable.StateListDrawable.getCurrent -> android.graphics.drawable.Drawable
        result = androidx.appcompat.graphics.drawable.StateListDrawable.getCurrent(v1);
        v0 = result;
        return v0;
    }

    public androidx.core.app.NotificationCompat$BigTextStyle setBigContentTitle(java.lang.CharSequence p0) {
        v0 = this;
        v1 = p0;
        androidx.appcompat.graphics.drawable.StateListDrawable.getHotspotBounds(v0, v1);
        return;
    }

    public void setBuilder(androidx.core.app.NotificationCompat$Builder p0) {
        v1 = this;
        // super: androidx.appcompat.graphics.drawable.StateListDrawable.getIntrinsicHeight -> int
        result = androidx.appcompat.graphics.drawable.StateListDrawable.getIntrinsicHeight(v1);
        v0 = result;
        return v0;
    }

    public androidx.core.app.NotificationCompat$BigTextStyle setSummaryText(java.lang.CharSequence p0) {
        v1 = this;
        // super: androidx.appcompat.graphics.drawable.StateListDrawable.getIntrinsicWidth -> int
        result = androidx.appcompat.graphics.drawable.StateListDrawable.getIntrinsicWidth(v1);
        v0 = result;
        return v0;
    }

    public void AnimatedStateListDrawableCompat(android.content.Context p0) {
        v1 = this;
        // super: androidx.appcompat.graphics.drawable.StateListDrawable.getMinimumHeight -> int
        result = androidx.appcompat.graphics.drawable.StateListDrawable.getMinimumHeight(v1);
        v0 = result;
        return v0;
    }

    public void AnimatedStateListDrawableCompat(android.content.Context p0, java.lang.String p1) {
        v1 = this;
        // super: androidx.appcompat.graphics.drawable.StateListDrawable.getMinimumWidth -> int
        result = androidx.appcompat.graphics.drawable.StateListDrawable.getMinimumWidth(v1);
        v0 = result;
        return v0;
    }

    public androidx.core.app.NotificationCompat$Builder addAction(int p0, java.lang.CharSequence p1, android.app.PendingIntent p2) {
        v1 = this;
        // super: androidx.appcompat.graphics.drawable.StateListDrawable.getOpacity -> int
        result = androidx.appcompat.graphics.drawable.StateListDrawable.getOpacity(v1);
        v0 = result;
        return v0;
    }

    public androidx.core.app.NotificationCompat$Builder addAction(androidx.core.app.NotificationCompat$Action p0) {
        v0 = this;
        v1 = p0;
        androidx.appcompat.graphics.drawable.StateListDrawable.getOutline(v0, v1);
        return;
    }

    public androidx.core.app.NotificationCompat$Builder addExtras(android.os.Bundle p0) {
        v0 = this;
        v1 = p0;
        // super: androidx.appcompat.graphics.drawable.StateListDrawable.getPadding -> boolean
        result = androidx.appcompat.graphics.drawable.StateListDrawable.getPadding(v0, v1);
        v1 = result;
        return v1;
    }

    public androidx.core.app.NotificationCompat$Builder addInvisibleAction(androidx.core.app.NotificationCompat$Action p0) {
        v3 = this;
        v4 = p0;
        v5 = v14;
        v6 = v15;
        v7 = v16;
        v8 = v17;
        v0 = androidx.appcompat.R$styleable.AnimatedStateListDrawableCompat; // static int[]
        // static: androidx.core.content.res.TypedArrayUtils.obtainAttributes -> android.content.res.TypedArray
        result = androidx.core.content.res.TypedArrayUtils.obtainAttributes(v5, v8, v7, v0);
        v0 = result;
        v1 = androidx.appcompat.R$styleable.AnimatedStateListDrawableCompat_android_visible; // static int
        v2 = 1;
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v0, v1, v2);
        v1 = result;
        // virtual: androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.setVisible -> boolean
        result = androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.setVisible(v3, v1, v2);
        androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.updateStateFromTypedArray(v3, v0);
        androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.updateDensity(v3, v5);
        android.content.res.TypedArray.recycle(v0);
        androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.inflateChildElements(v3, v4, v5, v6, v7, v8);
        androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.init(v3);
        return;
    }

    public androidx.core.app.NotificationCompat$Builder extend(androidx.core.app.NotificationCompat$Extender p0) {
        v0 = this;
        v1 = p0;
        androidx.appcompat.graphics.drawable.StateListDrawable.invalidateDrawable(v0, v1);
        return;
    }

    public android.widget.RemoteViews getBigContentView() {
        v1 = this;
        // super: androidx.appcompat.graphics.drawable.StateListDrawable.isAutoMirrored -> boolean
        result = androidx.appcompat.graphics.drawable.StateListDrawable.isAutoMirrored(v1);
        v0 = result;
        return v0;
    }

    public int getColor() {
        v1 = this;
        v0 = 1;
        return v0;
    }

    public android.widget.RemoteViews getContentView() {
        v1 = this;
        androidx.appcompat.graphics.drawable.StateListDrawable.jumpToCurrentState(v1);
        v0 = v1.mTransition; // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$Transition
        if (v0 == null) goto L_0032;
        androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$Transition.stop(v0);
        v0 = 0;
        v1.mTransition = v0; // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$Transition
        v0 = v1.mTransitionToIndex; // int
        // virtual: androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.selectDrawable -> boolean
        result = androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.selectDrawable(v1, v0);
        v0 = -1;
        v1.mTransitionToIndex = v0; // int
        v1.mTransitionFromIndex = v0; // int
        return;
    }

    public android.os.Bundle getExtras() {
        v1 = this;
        v0 = v1.mMutated; // boolean
        if (v0 != null) goto L_0028;
        // super: androidx.appcompat.graphics.drawable.StateListDrawable.mutate -> android.graphics.drawable.Drawable
        result = androidx.appcompat.graphics.drawable.StateListDrawable.mutate(v1);
        v0 = result;
        if (v0 != v1) goto L_0028;
        v0 = v1.mState; // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState
        androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState.mutate(v0);
        v0 = 1;
        v1.mMutated = v0; // boolean
        return v1;
    }

    public android.widget.RemoteViews getHeadsUpContentView() {
        v0 = this;
        v1 = v6;
        // super: androidx.appcompat.graphics.drawable.StateListDrawable.onLayoutDirectionChanged -> boolean
        result = androidx.appcompat.graphics.drawable.StateListDrawable.onLayoutDirectionChanged(v0, v1);
        v1 = result;
        return v1;
    }

    protected android.app.Notification getNotification() {
        v4 = this;
        v5 = v10;
        v0 = v4.mState; // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState
        // virtual: androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState.indexOfKeyframe -> int
        result = androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState.indexOfKeyframe(v0, v5);
        v0 = result;
        // virtual: androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.getCurrentIndex -> int
        result = androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.getCurrentIndex(v4);
        v1 = result;
        if (v0 == v1) goto L_003c;
        // direct: androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.selectTransition -> boolean
        result = androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.selectTransition(v4, v0);
        v1 = result;
        if (v1 != null) goto L_0038;
        // virtual: androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.selectDrawable -> boolean
        result = androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.selectDrawable(v4, v0);
        v1 = result;
        if (v1 == null) goto L_003c;
        v1 = 1;
        goto L_003e;
        v1 = 0;
        // virtual: androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.getCurrent -> android.graphics.drawable.Drawable
        result = androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.getCurrent(v4);
        v2 = result;
        if (v2 == null) goto L_0054;
        // virtual: android.graphics.drawable.Drawable.setState -> boolean
        result = android.graphics.drawable.Drawable.setState(v2, v5);
        v3 = result;
        v1 |= v3;
        return v1;
    }

    public java.lang.CharSequence limitCharSequenceLength(java.lang.CharSequence p0) {
        v0 = this;
        v1 = p0;
        v2 = v10;
        v3 = v0;
        androidx.appcompat.graphics.drawable.StateListDrawable.scheduleDrawable(v0, v1, v2, v3, v4);
        return;
    }

    public androidx.core.app.NotificationCompat$Builder setBadgeIconType(int p0) {
        v0 = this;
        v1 = p0;
        androidx.appcompat.graphics.drawable.StateListDrawable.setAlpha(v0, v1);
        return;
    }

    public androidx.core.app.NotificationCompat$Builder setCategory(java.lang.String p0) {
        v0 = this;
        v1 = p0;
        androidx.appcompat.graphics.drawable.StateListDrawable.setAutoMirrored(v0, v1);
        return;
    }

    public androidx.core.app.NotificationCompat$Builder setChannelId(java.lang.String p0) {
        v0 = this;
        v1 = p0;
        androidx.appcompat.graphics.drawable.StateListDrawable.setColorFilter(v0, v1);
        return;
    }

    protected androidx.core.app.NotificationCompat$Builder setColor(int p0) {
        v1 = this;
        v2 = p0;
        androidx.appcompat.graphics.drawable.StateListDrawable.setConstantState(v1, v2);
        v0 = (v2 instanceof androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState) ? 1 : 0;
        if (v0 == null) goto L_0020;
        v0 = v2;
        v0 = (androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState) v0;
        v1.mState = v0; // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$AnimatedStateListState
        return;
    }

    public androidx.core.app.NotificationCompat$Builder setColorized(boolean p0) {
        v0 = this;
        v1 = p0;
        androidx.appcompat.graphics.drawable.StateListDrawable.setDither(v0, v1);
        return;
    }

    public androidx.core.app.NotificationCompat$Builder setContent(android.widget.RemoteViews p0) {
        v0 = this;
        v1 = p0;
        androidx.appcompat.graphics.drawable.StateListDrawable.setEnterFadeDuration(v0, v1);
        return;
    }

    public androidx.core.app.NotificationCompat$Builder setContentInfo(java.lang.CharSequence p0) {
        v0 = this;
        v1 = p0;
        androidx.appcompat.graphics.drawable.StateListDrawable.setExitFadeDuration(v0, v1);
        return;
    }

    public androidx.core.app.NotificationCompat$Builder setContentIntent(android.app.PendingIntent p0) {
        v0 = this;
        v1 = p0;
        v2 = v8;
        androidx.appcompat.graphics.drawable.StateListDrawable.setHotspot(v0, v1, v2);
        return;
    }

    public androidx.core.app.NotificationCompat$Builder setContentText(java.lang.CharSequence p0) {
        v0 = this;
        v1 = p0;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        androidx.appcompat.graphics.drawable.StateListDrawable.setHotspotBounds(v0, v1, v2, v3, v4);
        return;
    }

    public androidx.core.app.NotificationCompat$Builder setContentTitle(java.lang.CharSequence p0) {
        v0 = this;
        v1 = p0;
        androidx.appcompat.graphics.drawable.StateListDrawable.setTintList(v0, v1);
        return;
    }

    public androidx.core.app.NotificationCompat$Builder setCustomBigContentView(android.widget.RemoteViews p0) {
        v0 = this;
        v1 = p0;
        androidx.appcompat.graphics.drawable.StateListDrawable.setTintMode(v0, v1);
        return;
    }

    public androidx.core.app.NotificationCompat$Builder setCustomContentView(android.widget.RemoteViews p0) {
        v2 = this;
        v3 = p0;
        v4 = v10;
        // super: androidx.appcompat.graphics.drawable.StateListDrawable.setVisible -> boolean
        result = androidx.appcompat.graphics.drawable.StateListDrawable.setVisible(v2, v3, v4);
        v0 = result;
        v1 = v2.mTransition; // androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$Transition
        if (v1 == null) goto L_0036;
        if (v0 != null) goto L_0024;
        if (v4 == null) goto L_0036;
        if (v3 == null) goto L_0030;
        androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$Transition.start(v1);
        goto L_0036;
        androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.jumpToCurrentState(v2);
        return v0;
    }

    public androidx.core.app.NotificationCompat$Builder setCustomHeadsUpContentView(android.widget.RemoteViews p0) {
        v0 = this;
        v1 = p0;
        v2 = v8;
        androidx.appcompat.graphics.drawable.StateListDrawable.unscheduleDrawable(v0, v1, v2);
        return;
    }

}
