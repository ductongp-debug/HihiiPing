package androidx.transition;

// Decompiled from: Landroidx/transition/TransitionInflater;
public class TransitionInflater {

    // --- Static Fields ---
    private static final androidx.collection.ArrayMap CONSTRUCTORS;
    private static final java.lang.Class[] CONSTRUCTOR_SIGNATURE;

    // --- Instance Fields ---
    private final android.content.Context mContext;

    static {
        v0 = 2;
        v0 = new java.lang.Class[v0];
        v1 = 0;
        v2 = android.content.Context.class;
        v0[v0] = v2;
        v1 = 1;
        v2 = android.util.AttributeSet.class;
        v0[v0] = v2;
        androidx.transition.TransitionInflater.CONSTRUCTOR_SIGNATURE = v0; // static java.lang.Class[]
        v0 = new androidx.collection.ArrayMap();
        v0 = /* new androidx.collection.ArrayMap(); */ androidx.collection.ArrayMap.<init>(v0);
        androidx.transition.TransitionInflater.CONSTRUCTORS = v0; // static androidx.collection.ArrayMap
        return;
    }

    private void TransitionInflater(android.content.Context p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.mContext = v1; // android.content.Context
        return;
    }

    private java.lang.Object createCustom(android.util.AttributeSet p0, java.lang.Class p1, java.lang.String p2) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        v10 = p2;
        v0 = "class";
        v1 = 0;
        // interface: android.util.AttributeSet.getAttributeValue -> java.lang.String
        result = android.util.AttributeSet.getAttributeValue(v8, v1, v0);
        v0 = result;
        if (v0 == null) goto L_00e0;
        v1 = androidx.transition.TransitionInflater.CONSTRUCTORS; // static androidx.collection.ArrayMap
        synchronized (v1) {
        // virtual: androidx.collection.ArrayMap.get -> java.lang.Object
        result = androidx.collection.ArrayMap.get(v1, v0);
        v2 = result;
        v2 = (java.lang.reflect.Constructor) v0;
        v3 = 1;
        if (v2 != null) goto L_0076;
        v4 = v7.mContext; // android.content.Context
        // virtual: android.content.Context.getClassLoader -> java.lang.ClassLoader
        result = android.content.Context.getClassLoader(v4);
        v4 = result;
        // virtual: java.lang.ClassLoader.loadClass -> java.lang.Class
        result = java.lang.ClassLoader.loadClass(v4, v0);
        v4 = result;
        // virtual: java.lang.Class.asSubclass -> java.lang.Class
        result = java.lang.Class.asSubclass(v4, v9);
        v4 = result;
        if (v4 == null) goto L_0076;
        v5 = androidx.transition.TransitionInflater.CONSTRUCTOR_SIGNATURE; // static java.lang.Class[]
        // virtual: java.lang.Class.getConstructor -> java.lang.reflect.Constructor
        result = java.lang.Class.getConstructor(v4, v5);
        v5 = result;
        v2 = v5;
        java.lang.reflect.Constructor.setAccessible(v2, v3);
        // virtual: androidx.collection.ArrayMap.put -> java.lang.Object
        result = androidx.collection.ArrayMap.put(v1, v0, v2);
        v4 = 2;
        v4 = new java.lang.Object[v4];
        v5 = 0;
        v6 = v7.mContext; // android.content.Context
        v0[v4] = v6;
        v0[v4] = v8;
        // virtual: java.lang.reflect.Constructor.newInstance -> java.lang.Object
        result = java.lang.reflect.Constructor.newInstance(v2, v4);
        v3 = result;
        } // end synchronized v1
        return v3;
        v2 = exception;
        } // end synchronized v1
        throw v2;
        v1 = exception;
        v2 = new android.view.InflateException();
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        v4 = "Could not instantiate ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v9);
        v4 = " class ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v0);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v3 = result;
        v2 = /* new android.view.InflateException(v3, v1); */ android.view.InflateException.<init>(v2, v3, v1);
        throw v2;
        v1 = new android.view.InflateException();
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v10);
        v3 = " tag must have a 'class' attribute";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        v1 = /* new android.view.InflateException(v2); */ android.view.InflateException.<init>(v1, v2);
        throw v1;
    }

    private androidx.transition.Transition createTransitionFromXml(org.xmlpull.v1.XmlPullParser p0, android.util.AttributeSet p1, androidx.transition.Transition p2) {
        v8 = this;
        v9 = p0;
        v10 = p1;
        v11 = p2;
        v0 = 0;
        // interface: org.xmlpull.v1.XmlPullParser.getDepth -> int
        result = org.xmlpull.v1.XmlPullParser.getDepth(v9);
        v1 = result;
        v2 = (v11 instanceof androidx.transition.TransitionSet) ? 1 : 0;
        if (v2 == null) goto L_002a;
        v2 = v11;
        v2 = (androidx.transition.TransitionSet) v0;
        goto L_002c;
        v2 = 0;
        // interface: org.xmlpull.v1.XmlPullParser.next -> int
        result = org.xmlpull.v1.XmlPullParser.next(v9);
        v3 = result;
        v4 = v3;
        v5 = 3;
        if (v3 != v5) goto L_0048;
        // interface: org.xmlpull.v1.XmlPullParser.getDepth -> int
        result = org.xmlpull.v1.XmlPullParser.getDepth(v9);
        v3 = result;
        if (v3 <= v1) goto L_0350;
        v3 = 1;
        if (v4 == v3) goto L_0350;
        v3 = 2;
        if (v4 == v3) goto L_0056;
        goto L_002c;
        // interface: org.xmlpull.v1.XmlPullParser.getName -> java.lang.String
        result = org.xmlpull.v1.XmlPullParser.getName(v9);
        v3 = result;
        v5 = "fade";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v5, v3);
        v5 = result;
        if (v5 == null) goto L_0084;
        v5 = new androidx.transition.Fade();
        v6 = v8.mContext; // android.content.Context
        v5 = /* new androidx.transition.Fade(v6, v10); */ androidx.transition.Fade.<init>(v5, v6, v10);
        v0 = v5;
        goto L_02c6;
        v5 = "changeBounds";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v5, v3);
        v5 = result;
        if (v5 == null) goto L_00aa;
        v5 = new androidx.transition.ChangeBounds();
        v6 = v8.mContext; // android.content.Context
        v5 = /* new androidx.transition.ChangeBounds(v6, v10); */ androidx.transition.ChangeBounds.<init>(v5, v6, v10);
        v0 = v5;
        goto L_02c6;
        v5 = "slide";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v5, v3);
        v5 = result;
        if (v5 == null) goto L_00d0;
        v5 = new androidx.transition.Slide();
        v6 = v8.mContext; // android.content.Context
        v5 = /* new androidx.transition.Slide(v6, v10); */ androidx.transition.Slide.<init>(v5, v6, v10);
        v0 = v5;
        goto L_02c6;
        v5 = "explode";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v5, v3);
        v5 = result;
        if (v5 == null) goto L_00f6;
        v5 = new androidx.transition.Explode();
        v6 = v8.mContext; // android.content.Context
        v5 = /* new androidx.transition.Explode(v6, v10); */ androidx.transition.Explode.<init>(v5, v6, v10);
        v0 = v5;
        goto L_02c6;
        v5 = "changeImageTransform";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v5, v3);
        v5 = result;
        if (v5 == null) goto L_011c;
        v5 = new androidx.transition.ChangeImageTransform();
        v6 = v8.mContext; // android.content.Context
        v5 = /* new androidx.transition.ChangeImageTransform(v6, v10); */ androidx.transition.ChangeImageTransform.<init>(v5, v6, v10);
        v0 = v5;
        goto L_02c6;
        v5 = "changeTransform";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v5, v3);
        v5 = result;
        if (v5 == null) goto L_0142;
        v5 = new androidx.transition.ChangeTransform();
        v6 = v8.mContext; // android.content.Context
        v5 = /* new androidx.transition.ChangeTransform(v6, v10); */ androidx.transition.ChangeTransform.<init>(v5, v6, v10);
        v0 = v5;
        goto L_02c6;
        v5 = "changeClipBounds";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v5, v3);
        v5 = result;
        if (v5 == null) goto L_0168;
        v5 = new androidx.transition.ChangeClipBounds();
        v6 = v8.mContext; // android.content.Context
        v5 = /* new androidx.transition.ChangeClipBounds(v6, v10); */ androidx.transition.ChangeClipBounds.<init>(v5, v6, v10);
        v0 = v5;
        goto L_02c6;
        v5 = "autoTransition";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v5, v3);
        v5 = result;
        if (v5 == null) goto L_018e;
        v5 = new androidx.transition.AutoTransition();
        v6 = v8.mContext; // android.content.Context
        v5 = /* new androidx.transition.AutoTransition(v6, v10); */ androidx.transition.AutoTransition.<init>(v5, v6, v10);
        v0 = v5;
        goto L_02c6;
        v5 = "changeScroll";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v5, v3);
        v5 = result;
        if (v5 == null) goto L_01b4;
        v5 = new androidx.transition.ChangeScroll();
        v6 = v8.mContext; // android.content.Context
        v5 = /* new androidx.transition.ChangeScroll(v6, v10); */ androidx.transition.ChangeScroll.<init>(v5, v6, v10);
        v0 = v5;
        goto L_02c6;
        v5 = "transitionSet";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v5, v3);
        v5 = result;
        if (v5 == null) goto L_01da;
        v5 = new androidx.transition.TransitionSet();
        v6 = v8.mContext; // android.content.Context
        v5 = /* new androidx.transition.TransitionSet(v6, v10); */ androidx.transition.TransitionSet.<init>(v5, v6, v10);
        v0 = v5;
        goto L_02c6;
        v5 = "transition";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v5, v3);
        v6 = result;
        if (v6 == null) goto L_0202;
        v6 = androidx.transition.Transition.class;
        // direct: androidx.transition.TransitionInflater.createCustom -> java.lang.Object
        result = androidx.transition.TransitionInflater.createCustom(v8, v10, v6, v5);
        v5 = result;
        v0 = v5;
        v0 = (androidx.transition.Transition) v0;
        goto L_02c6;
        v5 = "targets";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v5, v3);
        v5 = result;
        if (v5 == null) goto L_021e;
        androidx.transition.TransitionInflater.getTargetIds(v8, v9, v10, v11);
        goto L_02c6;
        v5 = "arcMotion";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v5, v3);
        v5 = result;
        if (v5 == null) goto L_025c;
        if (v11 == null) goto L_024a;
        v5 = new androidx.transition.ArcMotion();
        v6 = v8.mContext; // android.content.Context
        v5 = /* new androidx.transition.ArcMotion(v6, v10); */ androidx.transition.ArcMotion.<init>(v5, v6, v10);
        androidx.transition.Transition.setPathMotion(v11, v5);
        goto L_02c6;
        v5 = new java.lang.RuntimeException();
        v6 = "Invalid use of arcMotion element";
        v5 = /* new java.lang.RuntimeException(v6); */ java.lang.RuntimeException.<init>(v5, v6);
        throw v5;
        v5 = "pathMotion";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v5, v3);
        v6 = result;
        if (v6 == null) goto L_029c;
        if (v11 == null) goto L_028a;
        v6 = androidx.transition.PathMotion.class;
        // direct: androidx.transition.TransitionInflater.createCustom -> java.lang.Object
        result = androidx.transition.TransitionInflater.createCustom(v8, v10, v6, v5);
        v5 = result;
        v5 = (androidx.transition.PathMotion) v0;
        androidx.transition.Transition.setPathMotion(v11, v5);
        goto L_02c6;
        v5 = new java.lang.RuntimeException();
        v6 = "Invalid use of pathMotion element";
        v5 = /* new java.lang.RuntimeException(v6); */ java.lang.RuntimeException.<init>(v5, v6);
        throw v5;
        v5 = "patternPathMotion";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v5, v3);
        v5 = result;
        if (v5 == null) goto L_0318;
        if (v11 == null) goto L_0306;
        v5 = new androidx.transition.PatternPathMotion();
        v6 = v8.mContext; // android.content.Context
        v5 = /* new androidx.transition.PatternPathMotion(v6, v10); */ androidx.transition.PatternPathMotion.<init>(v5, v6, v10);
        androidx.transition.Transition.setPathMotion(v11, v5);
        if (v0 == null) goto L_0302;
        // interface: org.xmlpull.v1.XmlPullParser.isEmptyElementTag -> boolean
        result = org.xmlpull.v1.XmlPullParser.isEmptyElementTag(v9);
        v5 = result;
        if (v5 != null) goto L_02dc;
        // direct: androidx.transition.TransitionInflater.createTransitionFromXml -> androidx.transition.Transition
        result = androidx.transition.TransitionInflater.createTransitionFromXml(v8, v9, v10, v0);
        if (v2 == null) goto L_02ea;
        // virtual: androidx.transition.TransitionSet.addTransition -> androidx.transition.TransitionSet
        result = androidx.transition.TransitionSet.addTransition(v2, v0);
        v0 = 0;
        goto L_0302;
        if (v11 != null) goto L_02f0;
        goto L_0302;
        v5 = new android.view.InflateException();
        v6 = "Could not add transition to another transition.";
        v5 = /* new android.view.InflateException(v6); */ android.view.InflateException.<init>(v5, v6);
        throw v5;
        goto L_002c;
        v5 = new java.lang.RuntimeException();
        v6 = "Invalid use of patternPathMotion element";
        v5 = /* new java.lang.RuntimeException(v6); */ java.lang.RuntimeException.<init>(v5, v6);
        throw v5;
        v5 = new java.lang.RuntimeException();
        v6 = new java.lang.StringBuilder();
        v6 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v6);
        v7 = "Unknown scene name: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v7);
        // interface: org.xmlpull.v1.XmlPullParser.getName -> java.lang.String
        result = org.xmlpull.v1.XmlPullParser.getName(v9);
        v7 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v7);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v6);
        v6 = result;
        v5 = /* new java.lang.RuntimeException(v6); */ java.lang.RuntimeException.<init>(v5, v6);
        throw v5;
        return v0;
    }

    private androidx.transition.TransitionManager createTransitionManagerFromXml(org.xmlpull.v1.XmlPullParser p0, android.util.AttributeSet p1, android.view.ViewGroup p2) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        v10 = p2;
        // interface: org.xmlpull.v1.XmlPullParser.getDepth -> int
        result = org.xmlpull.v1.XmlPullParser.getDepth(v8);
        v0 = result;
        v1 = 0;
        // interface: org.xmlpull.v1.XmlPullParser.next -> int
        result = org.xmlpull.v1.XmlPullParser.next(v8);
        v2 = result;
        v3 = v2;
        v4 = 3;
        if (v2 != v4) goto L_0036;
        // interface: org.xmlpull.v1.XmlPullParser.getDepth -> int
        result = org.xmlpull.v1.XmlPullParser.getDepth(v8);
        v2 = result;
        if (v2 <= v0) goto L_00c2;
        v2 = 1;
        if (v3 == v2) goto L_00c2;
        v2 = 2;
        if (v3 == v2) goto L_0044;
        goto L_001a;
        // interface: org.xmlpull.v1.XmlPullParser.getName -> java.lang.String
        result = org.xmlpull.v1.XmlPullParser.getName(v8);
        v2 = result;
        v4 = "transitionManager";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v2, v4);
        v4 = result;
        if (v4 == null) goto L_006c;
        v4 = new androidx.transition.TransitionManager();
        v4 = /* new androidx.transition.TransitionManager(); */ androidx.transition.TransitionManager.<init>(v4);
        v1 = v4;
        goto L_0088;
        v4 = "transition";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v2, v4);
        v4 = result;
        if (v4 == null) goto L_008a;
        if (v1 == null) goto L_008a;
        androidx.transition.TransitionInflater.loadTransition(v7, v9, v8, v10, v1);
        goto L_001a;
        v4 = new java.lang.RuntimeException();
        v5 = new java.lang.StringBuilder();
        v5 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v5);
        v6 = "Unknown scene name: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // interface: org.xmlpull.v1.XmlPullParser.getName -> java.lang.String
        result = org.xmlpull.v1.XmlPullParser.getName(v8);
        v6 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v5);
        v5 = result;
        v4 = /* new java.lang.RuntimeException(v5); */ java.lang.RuntimeException.<init>(v4, v5);
        throw v4;
        return v1;
    }

    public static androidx.transition.TransitionInflater from(android.content.Context p0) {
        v1 = p0;
        v0 = new androidx.transition.TransitionInflater();
        v0 = /* new androidx.transition.TransitionInflater(v1); */ androidx.transition.TransitionInflater.<init>(v0, v1);
        return v0;
    }

    private void getTargetIds(org.xmlpull.v1.XmlPullParser p0, android.util.AttributeSet p1, androidx.transition.Transition p2) {
        v11 = this;
        v12 = p0;
        v13 = p1;
        v14 = p2;
        // interface: org.xmlpull.v1.XmlPullParser.getDepth -> int
        result = org.xmlpull.v1.XmlPullParser.getDepth(v12);
        v0 = result;
        // interface: org.xmlpull.v1.XmlPullParser.next -> int
        result = org.xmlpull.v1.XmlPullParser.next(v12);
        v1 = result;
        v2 = v1;
        v3 = 3;
        if (v1 != v3) goto L_0034;
        // interface: org.xmlpull.v1.XmlPullParser.getDepth -> int
        result = org.xmlpull.v1.XmlPullParser.getDepth(v12);
        v1 = result;
        if (v1 <= v0) goto L_01a4;
        v1 = 1;
        if (v2 == v1) goto L_01a4;
        v4 = 2;
        if (v2 == v4) goto L_0042;
        goto L_0018;
        // interface: org.xmlpull.v1.XmlPullParser.getName -> java.lang.String
        result = org.xmlpull.v1.XmlPullParser.getName(v12);
        v5 = result;
        v6 = "target";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v5, v6);
        v6 = result;
        if (v6 == null) goto L_016c;
        v6 = v11.mContext; // android.content.Context
        v7 = androidx.transition.Styleable.TRANSITION_TARGET; // static int[]
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v6, v13, v7);
        v6 = result;
        v7 = "targetId";
        v8 = 0;
        // static: androidx.core.content.res.TypedArrayUtils.getNamedResourceId -> int
        result = androidx.core.content.res.TypedArrayUtils.getNamedResourceId(v6, v12, v7, v1, v8);
        v7 = result;
        if (v7 == null) goto L_0088;
        // virtual: androidx.transition.Transition.addTarget -> androidx.transition.Transition
        result = androidx.transition.Transition.addTarget(v14, v7);
        goto L_0128;
        v9 = "excludeId";
        // static: androidx.core.content.res.TypedArrayUtils.getNamedResourceId -> int
        result = androidx.core.content.res.TypedArrayUtils.getNamedResourceId(v6, v12, v9, v4, v8);
        v4 = result;
        v7 = v4;
        if (v4 == null) goto L_00a4;
        // virtual: androidx.transition.Transition.excludeTarget -> androidx.transition.Transition
        result = androidx.transition.Transition.excludeTarget(v14, v7, v1);
        goto L_0128;
        v4 = 4;
        v9 = "targetName";
        // static: androidx.core.content.res.TypedArrayUtils.getNamedString -> java.lang.String
        result = androidx.core.content.res.TypedArrayUtils.getNamedString(v6, v12, v9, v4);
        v4 = result;
        v9 = v4;
        if (v4 == null) goto L_00c2;
        // virtual: androidx.transition.Transition.addTarget -> androidx.transition.Transition
        result = androidx.transition.Transition.addTarget(v14, v9);
        goto L_0128;
        v4 = 5;
        v10 = "excludeName";
        // static: androidx.core.content.res.TypedArrayUtils.getNamedString -> java.lang.String
        result = androidx.core.content.res.TypedArrayUtils.getNamedString(v6, v12, v10, v4);
        v4 = result;
        v9 = v4;
        if (v4 == null) goto L_00e0;
        // virtual: androidx.transition.Transition.excludeTarget -> androidx.transition.Transition
        result = androidx.transition.Transition.excludeTarget(v14, v9, v1);
        goto L_0128;
        v4 = "excludeClass";
        // static: androidx.core.content.res.TypedArrayUtils.getNamedString -> java.lang.String
        result = androidx.core.content.res.TypedArrayUtils.getNamedString(v6, v12, v4, v3);
        v3 = result;
        if (v3 == null) goto L_0104;
        // static: java.lang.Class.forName -> java.lang.Class
        result = java.lang.Class.forName(v3);
        v4 = result;
        // virtual: androidx.transition.Transition.excludeTarget -> androidx.transition.Transition
        result = androidx.transition.Transition.excludeTarget(v14, v4, v1);
        goto L_0126;
        v1 = "targetClass";
        // static: androidx.core.content.res.TypedArrayUtils.getNamedString -> java.lang.String
        result = androidx.core.content.res.TypedArrayUtils.getNamedString(v6, v12, v1, v8);
        v1 = result;
        v3 = v1;
        if (v1 == null) goto L_0126;
        // static: java.lang.Class.forName -> java.lang.Class
        result = java.lang.Class.forName(v3);
        v1 = result;
        // virtual: androidx.transition.Transition.addTarget -> androidx.transition.Transition
        result = androidx.transition.Transition.addTarget(v14, v1);
        android.content.res.TypedArray.recycle(v6);
        goto L_0018;
        v1 = exception;
        android.content.res.TypedArray.recycle(v6);
        v4 = new java.lang.RuntimeException();
        v8 = new java.lang.StringBuilder();
        v8 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v8);
        v10 = "Could not create ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v10);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v8);
        v8 = result;
        v4 = /* new java.lang.RuntimeException(v8, v1); */ java.lang.RuntimeException.<init>(v4, v8, v1);
        throw v4;
        v1 = new java.lang.RuntimeException();
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        v4 = "Unknown scene name: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // interface: org.xmlpull.v1.XmlPullParser.getName -> java.lang.String
        result = org.xmlpull.v1.XmlPullParser.getName(v12);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v3 = result;
        v1 = /* new java.lang.RuntimeException(v3); */ java.lang.RuntimeException.<init>(v1, v3);
        throw v1;
        return;
    }

    private void loadTransition(android.util.AttributeSet p0, org.xmlpull.v1.XmlPullParser p1, android.view.ViewGroup p2, androidx.transition.TransitionManager p3) {
        v10 = this;
        v11 = p0;
        v12 = p1;
        v13 = p2;
        v14 = p3;
        v0 = v10.mContext; // android.content.Context
        v1 = androidx.transition.Styleable.TRANSITION_MANAGER; // static int[]
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v0, v11, v1);
        v0 = result;
        v1 = "transition";
        v2 = 2;
        v3 = -1;
        // static: androidx.core.content.res.TypedArrayUtils.getNamedResourceId -> int
        result = androidx.core.content.res.TypedArrayUtils.getNamedResourceId(v0, v12, v1, v2, v3);
        v1 = result;
        v2 = "fromScene";
        v4 = 0;
        // static: androidx.core.content.res.TypedArrayUtils.getNamedResourceId -> int
        result = androidx.core.content.res.TypedArrayUtils.getNamedResourceId(v0, v12, v2, v4, v3);
        v2 = result;
        v4 = 0;
        if (v2 >= 0) goto L_0050;
        v5 = v4;
        goto L_005c;
        v5 = v10.mContext; // android.content.Context
        // static: androidx.transition.Scene.getSceneForLayout -> androidx.transition.Scene
        result = androidx.transition.Scene.getSceneForLayout(v13, v2, v5);
        v5 = result;
        v6 = 1;
        v7 = "toScene";
        // static: androidx.core.content.res.TypedArrayUtils.getNamedResourceId -> int
        result = androidx.core.content.res.TypedArrayUtils.getNamedResourceId(v0, v12, v7, v6, v3);
        v3 = result;
        if (v3 >= 0) goto L_0072;
        goto L_007e;
        v4 = v10.mContext; // android.content.Context
        // static: androidx.transition.Scene.getSceneForLayout -> androidx.transition.Scene
        result = androidx.transition.Scene.getSceneForLayout(v13, v3, v4);
        v4 = result;
        if (v1 < 0) goto L_00d6;
        // virtual: androidx.transition.TransitionInflater.inflateTransition -> androidx.transition.Transition
        result = androidx.transition.TransitionInflater.inflateTransition(v10, v1);
        v6 = result;
        if (v6 == null) goto L_00d6;
        if (v4 == null) goto L_00a6;
        if (v5 != null) goto L_009e;
        androidx.transition.TransitionManager.setTransition(v14, v4, v6);
        goto L_00d6;
        androidx.transition.TransitionManager.setTransition(v14, v5, v4, v6);
        goto L_00d6;
        v7 = new java.lang.RuntimeException();
        v8 = new java.lang.StringBuilder();
        v8 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v8);
        v9 = "No toScene for transition ID ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v9);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v8, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v8);
        v8 = result;
        v7 = /* new java.lang.RuntimeException(v8); */ java.lang.RuntimeException.<init>(v7, v8);
        throw v7;
        android.content.res.TypedArray.recycle(v0);
        return;
    }

    public void method_34606() {
        v5 = this;
        v6 = v11;
        v0 = v5.mContext; // android.content.Context
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v0);
        v0 = result;
        // virtual: android.content.res.Resources.getXml -> android.content.res.XmlResourceParser
        result = android.content.res.Resources.getXml(v0, v6);
        v0 = result;
        // static: android.util.Xml.asAttributeSet -> android.util.AttributeSet
        result = android.util.Xml.asAttributeSet(v0);
        v1 = result;
        v2 = 0;
        // direct: androidx.transition.TransitionInflater.createTransitionFromXml -> androidx.transition.Transition
        result = androidx.transition.TransitionInflater.createTransitionFromXml(v5, v0, v1, v2);
        v1 = result;
        android.content.res.XmlResourceParser.close(v0);
        return v1;
        v1 = exception;
        goto L_0098;
        v1 = exception;
        v2 = new android.view.InflateException();
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        // interface: android.content.res.XmlResourceParser.getPositionDescription -> java.lang.String
        result = android.content.res.XmlResourceParser.getPositionDescription(v0);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        v4 = ": ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.io.IOException.getMessage -> java.lang.String
        result = java.io.IOException.getMessage(v1);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v3 = result;
        v2 = /* new android.view.InflateException(v3, v1); */ android.view.InflateException.<init>(v2, v3, v1);
        throw v2;
        v1 = exception;
        v2 = new android.view.InflateException();
        // virtual: org.xmlpull.v1.XmlPullParserException.getMessage -> java.lang.String
        result = org.xmlpull.v1.XmlPullParserException.getMessage(v1);
        v3 = result;
        v2 = /* new android.view.InflateException(v3, v1); */ android.view.InflateException.<init>(v2, v3, v1);
        throw v2;
        android.content.res.XmlResourceParser.close(v0);
        throw v1;
    }

    public void method_34607() {
        v5 = this;
        v6 = v12;
        v7 = v13;
        v0 = v5.mContext; // android.content.Context
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v0);
        v0 = result;
        // virtual: android.content.res.Resources.getXml -> android.content.res.XmlResourceParser
        result = android.content.res.Resources.getXml(v0, v6);
        v0 = result;
        // static: android.util.Xml.asAttributeSet -> android.util.AttributeSet
        result = android.util.Xml.asAttributeSet(v0);
        v1 = result;
        // direct: androidx.transition.TransitionInflater.createTransitionManagerFromXml -> androidx.transition.TransitionManager
        result = androidx.transition.TransitionInflater.createTransitionManagerFromXml(v5, v0, v1, v7);
        v1 = result;
        android.content.res.XmlResourceParser.close(v0);
        return v1;
        v1 = exception;
        goto L_00aa;
        v1 = exception;
        v2 = new android.view.InflateException();
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        // interface: android.content.res.XmlResourceParser.getPositionDescription -> java.lang.String
        result = android.content.res.XmlResourceParser.getPositionDescription(v0);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        v4 = ": ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.io.IOException.getMessage -> java.lang.String
        result = java.io.IOException.getMessage(v1);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v3 = result;
        v2 = /* new android.view.InflateException(v3); */ android.view.InflateException.<init>(v2, v3);
        // virtual: android.view.InflateException.initCause -> java.lang.Throwable
        result = android.view.InflateException.initCause(v2, v1);
        throw v2;
        v1 = exception;
        v2 = new android.view.InflateException();
        // virtual: org.xmlpull.v1.XmlPullParserException.getMessage -> java.lang.String
        result = org.xmlpull.v1.XmlPullParserException.getMessage(v1);
        v3 = result;
        v2 = /* new android.view.InflateException(v3); */ android.view.InflateException.<init>(v2, v3);
        // virtual: android.view.InflateException.initCause -> java.lang.Throwable
        result = android.view.InflateException.initCause(v2, v1);
        throw v2;
        android.content.res.XmlResourceParser.close(v0);
        throw v1;
    }

}
