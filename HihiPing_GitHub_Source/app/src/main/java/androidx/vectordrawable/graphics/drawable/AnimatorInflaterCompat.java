package androidx.vectordrawable.graphics.drawable;

// Decompiled from: Landroidx/vectordrawable/graphics/drawable/AnimatorInflaterCompat;
public class AnimatorInflaterCompat {

    // --- Static Fields ---
    private static final boolean DBG_ANIMATOR_INFLATER;
    private static final int MAX_NUM_POINTS;
    private static java.lang.String TAG;
    private static final int TOGETHER;
    private static final int VALUE_TYPE_COLOR;
    private static final int VALUE_TYPE_FLOAT;
    private static final int VALUE_TYPE_INT;
    private static final int VALUE_TYPE_PATH;
    private static final int VALUE_TYPE_UNDEFINED;

    static {
        v0 = "AnimatorInflater";
        androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.TAG = v0; // static java.lang.String
        return;
    }

    private void AnimatorInflaterCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    private static android.animation.Animator createAnimatorFromXml(android.content.Context p0, android.content.res.Resources p1, android.content.res.Resources$Theme p2, org.xmlpull.v1.XmlPullParser p3, float p4) {
        v8 = p0;
        v9 = p1;
        v10 = p2;
        v11 = p3;
        v12 = p4;
        // static: android.util.Xml.asAttributeSet -> android.util.AttributeSet
        result = android.util.Xml.asAttributeSet(v11);
        v4 = result;
        v5 = 0;
        v6 = 0;
        v0 = v8;
        v1 = v9;
        v2 = v10;
        v3 = v11;
        v7 = v12;
        result = androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.createAnimatorFromXml(v0, v1, v2, v3, v4, v5, v6, v7); // android.animation.Animator
        v0 = result;
        return v0;
    }

    private static android.animation.Animator createAnimatorFromXml(android.content.Context p0, android.content.res.Resources p1, android.content.res.Resources$Theme p2, org.xmlpull.v1.XmlPullParser p3, android.util.AttributeSet p4, android.animation.AnimatorSet p5, int p6, float p7) {
        v20 = p0;
        v21 = p1;
        v22 = p2;
        v23 = p3;
        v24 = p4;
        v25 = p5;
        v26 = p6;
        v27 = p7;
        v8 = v21;
        v9 = v22;
        v10 = v23;
        v11 = v25;
        v0 = 0;
        v1 = 0;
        result = org.xmlpull.v1.XmlPullParser.getDepth(v23); // int
        v12 = result;
        v7 = v0;
        v13 = v1;
        result = org.xmlpull.v1.XmlPullParser.next(v23); // int
        v0 = result;
        v14 = v0;
        v1 = 3;
        if (v0 != v1) goto L_0066;
        result = org.xmlpull.v1.XmlPullParser.getDepth(v23); // int
        v0 = result;
        if (v0 <= v12) goto L_005e;
        goto L_0066;
        v1 = v20;
        goto L_0224;
        v0 = 1;
        if (v14 == v0) goto L_0220;
        v0 = 2;
        if (v14 == v0) goto L_0074;
        goto L_0040;
        result = org.xmlpull.v1.XmlPullParser.getName(v23); // java.lang.String
        v15 = result;
        v16 = 0;
        v0 = "objectAnimator";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v15, v0);
        v0 = result;
        if (v0 == null) goto L_00bc;
        v0 = v20;
        v1 = v21;
        v2 = v22;
        v3 = v24;
        v4 = v27;
        v5 = v23;
        result = androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.loadObjectAnimator(v0, v1, v2, v3, v4, v5); // android.animation.ObjectAnimator
        v0 = result;
        v1 = v20;
        v7 = v0;
        goto L_01c2;
        v0 = "animator";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v15, v0);
        v0 = result;
        if (v0 == null) goto L_00fa;
        v4 = 0;
        v0 = v20;
        v1 = v21;
        v2 = v22;
        v3 = v24;
        v5 = v27;
        v6 = v23;
        result = androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.loadAnimator(v0, v1, v2, v3, v4, v5, v6); // android.animation.ValueAnimator
        v0 = result;
        v1 = v20;
        v7 = v0;
        goto L_01c2;
        v0 = "set";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v15, v0);
        v0 = result;
        if (v0 == null) goto L_0178;
        v0 = new android.animation.AnimatorSet();
        v0 = /* new android.animation.AnimatorSet(); */ android.animation.AnimatorSet.<init>(v0);
        v17 = v0;
        v0 = androidx.vectordrawable.graphics.drawable.AndroidResources.STYLEABLE_ANIMATOR_SET; // static int[]
        v7 = v24;
        // static: androidx.core.content.res.TypedArrayUtils.obtainAttributes -> android.content.res.TypedArray
        result = androidx.core.content.res.TypedArrayUtils.obtainAttributes(v8, v9, v7, v0);
        v6 = result;
        v0 = "ordering";
        v1 = 0;
        // static: androidx.core.content.res.TypedArrayUtils.getNamedInt -> int
        result = androidx.core.content.res.TypedArrayUtils.getNamedInt(v6, v10, v0, v1, v1);
        v18 = result;
        v5 = v17;
        v5 = (android.animation.AnimatorSet) v0;
        v0 = v20;
        v1 = v21;
        v2 = v22;
        v3 = v23;
        v4 = v24;
        v19 = v6;
        v6 = v18;
        v7 = v27;
        result = androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.createAnimatorFromXml(v0, v1, v2, v3, v4, v5, v6, v7); // android.animation.Animator
        android.content.res.TypedArray.recycle(v19);
        v1 = v20;
        v7 = v17;
        goto L_01c2;
        v0 = "propertyValuesHolder";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v15, v0);
        v0 = result;
        if (v0 == null) goto L_01e4;
        result = android.util.Xml.asAttributeSet(v23); // android.util.AttributeSet
        v0 = result;
        v1 = v20;
        // static: androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.loadValues -> android.animation.PropertyValuesHolder[]
        result = androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.loadValues(v1, v8, v9, v10, v0);
        v0 = result;
        if (v0 == null) goto L_01bc;
        if (v7 == null) goto L_01bc;
        v2 = (v7 instanceof android.animation.ValueAnimator) ? 1 : 0;
        if (v2 == null) goto L_01bc;
        v2 = v7;
        v2 = (android.animation.ValueAnimator) v0;
        android.animation.ValueAnimator.setValues(v2, v0);
        v16 = 1;
        if (v11 == null) goto L_01e0;
        if (v16 != null) goto L_01e0;
        if (v13 != null) goto L_01da;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v13 = v0;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v13, v7);
        goto L_0040;
        v1 = v20;
        v0 = new java.lang.RuntimeException();
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v3 = "Unknown animator name: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        result = org.xmlpull.v1.XmlPullParser.getName(v23); // java.lang.String
        v3 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        v0 = /* new java.lang.RuntimeException(v2); */ java.lang.RuntimeException.<init>(v0, v2);
        throw v0;
        v1 = v20;
        if (v11 == null) goto L_0278;
        if (v13 == null) goto L_0278;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v13);
        v0 = result;
        v0 = new android.animation.Animator[v0];
        v2 = 0;
        // virtual: java.util.ArrayList.iterator -> java.util.Iterator
        result = java.util.ArrayList.iterator(v13);
        v3 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v3);
        v4 = result;
        if (v4 == null) goto L_0266;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v3);
        v4 = result;
        v4 = (android.animation.Animator) v0;
        v5 = v2 + 1;
        v0[v0] = v4;
        v2 = v5;
        goto L_0242;
        if (v26 != null) goto L_0272;
        android.animation.AnimatorSet.playTogether(v11, v0);
        goto L_0278;
        android.animation.AnimatorSet.playSequentially(v11, v0);
        return v7;
    }

    private static android.animation.Keyframe createNewKeyframe(android.animation.Keyframe p0, float p1) {
        v2 = p0;
        v3 = p1;
        // virtual: android.animation.Keyframe.getType -> java.lang.Class
        result = android.animation.Keyframe.getType(v2);
        v0 = result;
        v1 = java.lang.Float.TYPE; // static java.lang.Class
        if (v0 != v1) goto L_0022;
        // static: android.animation.Keyframe.ofFloat -> android.animation.Keyframe
        result = android.animation.Keyframe.ofFloat(v3);
        v0 = result;
        goto L_0044;
        // virtual: android.animation.Keyframe.getType -> java.lang.Class
        result = android.animation.Keyframe.getType(v2);
        v0 = result;
        v1 = java.lang.Integer.TYPE; // static java.lang.Class
        if (v0 != v1) goto L_003c;
        // static: android.animation.Keyframe.ofInt -> android.animation.Keyframe
        result = android.animation.Keyframe.ofInt(v3);
        v0 = result;
        goto L_0044;
        // static: android.animation.Keyframe.ofObject -> android.animation.Keyframe
        result = android.animation.Keyframe.ofObject(v3);
        v0 = result;
        return v0;
    }

    private static void distributeKeyframes(android.animation.Keyframe[] p0, float p1, int p2, int p3) {
        v5 = p0;
        v6 = p1;
        v7 = p2;
        v8 = p3;
        v0 = v8 - v7;
        v0 = v0 + 2;
        v1 = (float) v0;
        v1 = v6 / v1;
        v2 = v7;
        if (v2 > v8) goto L_0046;
        v3 = v0[v5];
        v4 = v2 + -1;
        v4 = v0[v5];
        // virtual: android.animation.Keyframe.getFraction -> float
        result = android.animation.Keyframe.getFraction(v4);
        v4 = result;
        v4 += v1;
        android.animation.Keyframe.setFraction(v3, v4);
        v2 = v2 + 1;
        goto L_0020;
        return;
    }

    private static void dumpKeyframes(java.lang.Object[] p0, java.lang.String p1) {
        v8 = p0;
        v9 = p1;
        if (v8 == null) goto L_00d6;
        v0 = v8.length;
        if (v0 != null) goto L_0016;
        goto L_00d6;
        v0 = "AnimatorInflater";
        // static: android.util.Log.d -> int
        result = android.util.Log.d(v0, v9);
        v1 = v8.length;
        v2 = 0;
        if (v2 >= v1) goto L_00d4;
        v3 = v0[v8];
        v3 = (android.animation.Keyframe) v0;
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        v5 = "Keyframe ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v2);
        v5 = ": fraction ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: android.animation.Keyframe.getFraction -> float
        result = android.animation.Keyframe.getFraction(v3);
        v5 = result;
        v6 = 0;
        v7 = "null";
        v5 = cmpg-float(v5, v6);
        if (v5 >= 0) goto L_0076;
        v5 = v7;
        goto L_0086;
        // virtual: android.animation.Keyframe.getFraction -> float
        result = android.animation.Keyframe.getFraction(v3);
        v5 = result;
        // static: java.lang.Float.valueOf -> java.lang.Float
        result = java.lang.Float.valueOf(v5);
        v5 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        v5 = ", ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        v5 = ", value : ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v5);
        // virtual: android.animation.Keyframe.hasValue -> boolean
        result = android.animation.Keyframe.hasValue(v3);
        v5 = result;
        if (v5 == null) goto L_00b8;
        // virtual: android.animation.Keyframe.getValue -> java.lang.Object
        result = android.animation.Keyframe.getValue(v3);
        v7 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v7);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v4 = result;
        // static: android.util.Log.d -> int
        result = android.util.Log.d(v0, v4);
        v2 = v2 + 1;
        goto L_0026;
        return;
        return;
    }

    private static android.animation.PropertyValuesHolder getPVH(android.content.res.TypedArray p0, int p1, int p2, int p3, java.lang.String p4) {
        v22 = p0;
        v23 = p1;
        v24 = p2;
        v25 = p3;
        v26 = p4;
        v0 = v22;
        v1 = v24;
        v2 = v25;
        v3 = v26;
        // virtual: android.content.res.TypedArray.peekValue -> android.util.TypedValue
        result = android.content.res.TypedArray.peekValue(v0, v1);
        v4 = result;
        if (v4 == null) goto L_0034;
        v7 = 1;
        goto L_0036;
        v7 = 0;
        if (v7 == null) goto L_0040;
        v8 = v4.type; // int
        goto L_0042;
        v8 = 0;
        // virtual: android.content.res.TypedArray.peekValue -> android.util.TypedValue
        result = android.content.res.TypedArray.peekValue(v0, v2);
        v9 = result;
        if (v9 == null) goto L_0052;
        v10 = 1;
        goto L_0054;
        v10 = 0;
        if (v10 == null) goto L_005e;
        v11 = v9.type; // int
        goto L_0060;
        v11 = 0;
        v12 = 4;
        v13 = v23;
        if (v13 != v12) goto L_0092;
        if (v7 == null) goto L_007a;
        // static: androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.isColorType -> boolean
        result = androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.isColorType(v8);
        v12 = result;
        if (v12 != null) goto L_008a;
        if (v10 == null) goto L_008e;
        // static: androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.isColorType -> boolean
        result = androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.isColorType(v11);
        v12 = result;
        if (v12 == null) goto L_008e;
        v12 = 3;
        goto L_0094;
        v12 = 0;
        goto L_0094;
        v12 = v13;
        if (v12 != null) goto L_009c;
        v13 = 1;
        goto L_009e;
        v13 = 0;
        v14 = 0;
        v15 = 2;
        if (v12 != v15) goto L_01f6;
        // virtual: android.content.res.TypedArray.getString -> java.lang.String
        result = android.content.res.TypedArray.getString(v0, v1);
        v5 = result;
        // virtual: android.content.res.TypedArray.getString -> java.lang.String
        result = android.content.res.TypedArray.getString(v0, v2);
        v6 = result;
        // static: androidx.core.graphics.PathParser.createNodesFromPathData -> androidx.core.graphics.PathParser$PathDataNode[]
        result = androidx.core.graphics.PathParser.createNodesFromPathData(v5);
        v15 = result;
        v18 = v4;
        // static: androidx.core.graphics.PathParser.createNodesFromPathData -> androidx.core.graphics.PathParser$PathDataNode[]
        result = androidx.core.graphics.PathParser.createNodesFromPathData(v6);
        v4 = result;
        if (v15 != null) goto L_00e8;
        if (v4 == null) goto L_00d8;
        goto L_00e8;
        v19 = v9;
        v20 = v11;
        v21 = v14;
        goto L_01e6;
        if (v15 == null) goto L_01b6;
        v19 = new androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat$PathDataEvaluator();
        androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat$PathDataEvaluator.<init>(v19);
        v20 = v19;
        if (v4 == null) goto L_018e;
        // static: androidx.core.graphics.PathParser.canMorph -> boolean
        result = androidx.core.graphics.PathParser.canMorph(v15, v4);
        v19 = result;
        if (v19 == null) goto L_013c;
        v19 = v9;
        v9 = 2;
        v9 = new java.lang.Object[v9];
        v17 = 0;
        v0[v9] = v15;
        v16 = 1;
        v0[v9] = v4;
        v21 = v14;
        v14 = v20;
        // static: android.animation.PropertyValuesHolder.ofObject -> android.animation.PropertyValuesHolder
        result = android.animation.PropertyValuesHolder.ofObject(v3, v14, v9);
        v9 = result;
        v14 = v9;
        v20 = v11;
        goto L_01b4;
        v19 = v9;
        v21 = v14;
        v14 = v20;
        v9 = new android.view.InflateException();
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        v20 = v11;
        v11 = " Can't morph from ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v11);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v5);
        v11 = " to ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v11);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v6);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v2);
        v2 = result;
        v9 = /* new android.view.InflateException(v2); */ android.view.InflateException.<init>(v9, v2);
        throw v9;
        v19 = v9;
        v21 = v14;
        v14 = v20;
        v20 = v11;
        v2 = 1;
        v2 = new java.lang.Object[v2];
        v9 = 0;
        v0[v2] = v15;
        // static: android.animation.PropertyValuesHolder.ofObject -> android.animation.PropertyValuesHolder
        result = android.animation.PropertyValuesHolder.ofObject(v3, v14, v2);
        v2 = result;
        v14 = v2;
        goto L_01ea;
        v19 = v9;
        v20 = v11;
        v21 = v14;
        if (v4 == null) goto L_01e6;
        v2 = new androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat$PathDataEvaluator();
        v2 = /* new androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat$PathDataEvaluator(); */ androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat$PathDataEvaluator.<init>(v2);
        v9 = 1;
        v9 = new java.lang.Object[v9];
        v11 = 0;
        v0[v9] = v4;
        // static: android.animation.PropertyValuesHolder.ofObject -> android.animation.PropertyValuesHolder
        result = android.animation.PropertyValuesHolder.ofObject(v3, v2, v9);
        v14 = result;
        goto L_01ea;
        v14 = v21;
        v11 = v25;
        v9 = v20;
        goto L_03e0;
        v18 = v4;
        v19 = v9;
        v20 = v11;
        v21 = v14;
        v2 = 0;
        v4 = 3;
        if (v12 != v4) goto L_0216;
        // static: androidx.vectordrawable.graphics.drawable.ArgbEvaluator.getInstance -> androidx.vectordrawable.graphics.drawable.ArgbEvaluator
        result = androidx.vectordrawable.graphics.drawable.ArgbEvaluator.getInstance();
        v2 = result;
        v4 = 5;
        v5 = 0;
        if (v13 == null) goto L_02d4;
        if (v7 == null) goto L_029c;
        if (v8 != v4) goto L_0230;
        // virtual: android.content.res.TypedArray.getDimension -> float
        result = android.content.res.TypedArray.getDimension(v0, v1, v5);
        v6 = result;
        goto L_0238;
        // virtual: android.content.res.TypedArray.getFloat -> float
        result = android.content.res.TypedArray.getFloat(v0, v1, v5);
        v6 = result;
        if (v10 == null) goto L_027c;
        v9 = v20;
        if (v9 != v4) goto L_0252;
        v11 = v25;
        // virtual: android.content.res.TypedArray.getDimension -> float
        result = android.content.res.TypedArray.getDimension(v0, v11, v5);
        v4 = result;
        goto L_025e;
        v11 = v25;
        // virtual: android.content.res.TypedArray.getFloat -> float
        result = android.content.res.TypedArray.getFloat(v0, v11, v5);
        v4 = result;
        v5 = 2;
        v5 = new float[v5];
        v14 = 0;
        v0[v5] = v6;
        v15 = 1;
        v0[v5] = v4;
        // static: android.animation.PropertyValuesHolder.ofFloat -> android.animation.PropertyValuesHolder
        result = android.animation.PropertyValuesHolder.ofFloat(v3, v5);
        v5 = result;
        v14 = v5;
        goto L_02d0;
        v11 = v25;
        v9 = v20;
        v14 = 0;
        v15 = 1;
        v4 = new float[v15];
        v0[v4] = v6;
        // static: android.animation.PropertyValuesHolder.ofFloat -> android.animation.PropertyValuesHolder
        result = android.animation.PropertyValuesHolder.ofFloat(v3, v4);
        v4 = result;
        v14 = v4;
        goto L_02d0;
        v11 = v25;
        v9 = v20;
        if (v9 != v4) goto L_02b2;
        // virtual: android.content.res.TypedArray.getDimension -> float
        result = android.content.res.TypedArray.getDimension(v0, v11, v5);
        v4 = result;
        goto L_02ba;
        // virtual: android.content.res.TypedArray.getFloat -> float
        result = android.content.res.TypedArray.getFloat(v0, v11, v5);
        v4 = result;
        v5 = 1;
        v5 = new float[v5];
        v6 = 0;
        v0[v5] = v4;
        // static: android.animation.PropertyValuesHolder.ofFloat -> android.animation.PropertyValuesHolder
        result = android.animation.PropertyValuesHolder.ofFloat(v3, v5);
        v5 = result;
        v14 = v5;
        goto L_03d2;
        v11 = v25;
        v9 = v20;
        if (v7 == null) goto L_0380;
        if (v8 != v4) goto L_02f0;
        // virtual: android.content.res.TypedArray.getDimension -> float
        result = android.content.res.TypedArray.getDimension(v0, v1, v5);
        v6 = result;
        v6 = (int) v6;
        goto L_0316;
        // static: androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.isColorType -> boolean
        result = androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.isColorType(v8);
        v6 = result;
        if (v6 == null) goto L_030a;
        v6 = 0;
        // virtual: android.content.res.TypedArray.getColor -> int
        result = android.content.res.TypedArray.getColor(v0, v1, v6);
        v14 = result;
        v6 = v14;
        goto L_0316;
        v6 = 0;
        // virtual: android.content.res.TypedArray.getInt -> int
        result = android.content.res.TypedArray.getInt(v0, v1, v6);
        v14 = result;
        v6 = v14;
        if (v10 == null) goto L_036a;
        if (v9 != v4) goto L_032e;
        // virtual: android.content.res.TypedArray.getDimension -> float
        result = android.content.res.TypedArray.getDimension(v0, v11, v5);
        v4 = result;
        v4 = (int) v4;
        v5 = v4;
        v4 = 0;
        goto L_0350;
        // static: androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.isColorType -> boolean
        result = androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.isColorType(v9);
        v4 = result;
        if (v4 == null) goto L_0346;
        v4 = 0;
        // virtual: android.content.res.TypedArray.getColor -> int
        result = android.content.res.TypedArray.getColor(v0, v11, v4);
        v5 = result;
        goto L_0350;
        v4 = 0;
        // virtual: android.content.res.TypedArray.getInt -> int
        result = android.content.res.TypedArray.getInt(v0, v11, v4);
        v5 = result;
        v14 = 2;
        v14 = new int[v14];
        v0[v14] = v6;
        v15 = 1;
        v0[v14] = v5;
        // static: android.animation.PropertyValuesHolder.ofInt -> android.animation.PropertyValuesHolder
        result = android.animation.PropertyValuesHolder.ofInt(v3, v14);
        v14 = result;
        goto L_03d2;
        v4 = 0;
        v15 = 1;
        v5 = new int[v15];
        v0[v5] = v6;
        // static: android.animation.PropertyValuesHolder.ofInt -> android.animation.PropertyValuesHolder
        result = android.animation.PropertyValuesHolder.ofInt(v3, v5);
        v14 = result;
        goto L_03d2;
        if (v10 == null) goto L_03ce;
        if (v9 != v4) goto L_0398;
        // virtual: android.content.res.TypedArray.getDimension -> float
        result = android.content.res.TypedArray.getDimension(v0, v11, v5);
        v4 = result;
        v4 = (int) v4;
        v5 = v4;
        v4 = 0;
        goto L_03ba;
        // static: androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.isColorType -> boolean
        result = androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.isColorType(v9);
        v4 = result;
        if (v4 == null) goto L_03b0;
        v4 = 0;
        // virtual: android.content.res.TypedArray.getColor -> int
        result = android.content.res.TypedArray.getColor(v0, v11, v4);
        v5 = result;
        goto L_03ba;
        v4 = 0;
        // virtual: android.content.res.TypedArray.getInt -> int
        result = android.content.res.TypedArray.getInt(v0, v11, v4);
        v5 = result;
        v6 = 1;
        v6 = new int[v6];
        v0[v6] = v5;
        // static: android.animation.PropertyValuesHolder.ofInt -> android.animation.PropertyValuesHolder
        result = android.animation.PropertyValuesHolder.ofInt(v3, v6);
        v14 = result;
        goto L_03d2;
        v14 = v21;
        if (v14 == null) goto L_03e0;
        if (v2 == null) goto L_03e0;
        android.animation.PropertyValuesHolder.setEvaluator(v14, v2);
        return v14;
    }

    private static int inferValueTypeFromValues(android.content.res.TypedArray p0, int p1, int p2) {
        v7 = p0;
        v8 = p1;
        v9 = p2;
        // virtual: android.content.res.TypedArray.peekValue -> android.util.TypedValue
        result = android.content.res.TypedArray.peekValue(v7, v8);
        v0 = result;
        v1 = 1;
        v2 = 0;
        if (v0 == null) goto L_0020;
        v3 = 1;
        goto L_0022;
        v3 = 0;
        if (v3 == null) goto L_002c;
        v4 = v0.type; // int
        goto L_002e;
        v4 = 0;
        // virtual: android.content.res.TypedArray.peekValue -> android.util.TypedValue
        result = android.content.res.TypedArray.peekValue(v7, v9);
        v5 = result;
        if (v5 == null) goto L_003c;
        goto L_003e;
        v1 = 0;
        if (v1 == null) goto L_0046;
        v2 = v5.type; // int
        if (v3 == null) goto L_0056;
        // static: androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.isColorType -> boolean
        result = androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.isColorType(v4);
        v6 = result;
        if (v6 != null) goto L_0066;
        if (v1 == null) goto L_006a;
        // static: androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.isColorType -> boolean
        result = androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.isColorType(v2);
        v6 = result;
        if (v6 == null) goto L_006a;
        v6 = 3;
        goto L_006c;
        v6 = 0;
        return v6;
    }

    private static int inferValueTypeOfKeyframe(android.content.res.Resources p0, android.content.res.Resources$Theme p1, android.util.AttributeSet p2, org.xmlpull.v1.XmlPullParser p3) {
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v7 = p3;
        v0 = androidx.vectordrawable.graphics.drawable.AndroidResources.STYLEABLE_KEYFRAME; // static int[]
        // static: androidx.core.content.res.TypedArrayUtils.obtainAttributes -> android.content.res.TypedArray
        result = androidx.core.content.res.TypedArrayUtils.obtainAttributes(v4, v5, v6, v0);
        v0 = result;
        v1 = "value";
        v2 = 0;
        // static: androidx.core.content.res.TypedArrayUtils.peekNamedValue -> android.util.TypedValue
        result = androidx.core.content.res.TypedArrayUtils.peekNamedValue(v0, v7, v1, v2);
        v1 = result;
        if (v1 == null) goto L_0032;
        v2 = 1;
        if (v2 == null) goto L_004a;
        v3 = v1.type; // int
        // static: androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.isColorType -> boolean
        result = androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.isColorType(v3);
        v3 = result;
        if (v3 == null) goto L_004a;
        v3 = 3;
        goto L_004c;
        v3 = 0;
        android.content.res.TypedArray.recycle(v0);
        return v3;
    }

    private static boolean isColorType(int p0) {
        v1 = p0;
        v0 = 28;
        if (v1 < v0) goto L_0018;
        v0 = 31;
        if (v1 > v0) goto L_0018;
        v0 = 1;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    public static android.animation.Animator loadAnimator(android.content.Context p0, int p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 24;
        if (v0 < v1) goto L_001e;
        // static: android.animation.AnimatorInflater.loadAnimator -> android.animation.Animator
        result = android.animation.AnimatorInflater.loadAnimator(v2, v3);
        v0 = result;
        goto L_0036;
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v2);
        v0 = result;
        // virtual: android.content.Context.getTheme -> android.content.res.Resources$Theme
        result = android.content.Context.getTheme(v2);
        v1 = result;
        // static: androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.loadAnimator -> android.animation.Animator
        result = androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.loadAnimator(v2, v0, v1, v3);
        v0 = result;
        return v0;
    }

    public static android.animation.Animator loadAnimator(android.content.Context p0, android.content.res.Resources p1, android.content.res.Resources$Theme p2, int p3) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v4 = p3;
        v0 = 1.0f; // 0x3f800000
        // static: androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.loadAnimator -> android.animation.Animator
        result = androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.loadAnimator(v1, v2, v3, v4, v0);
        v0 = result;
        return v0;
    }

    public static android.animation.Animator loadAnimator(android.content.Context p0, android.content.res.Resources p1, android.content.res.Resources$Theme p2, int p3, float p4) {
        v5 = p0;
        v6 = p1;
        v7 = p2;
        v8 = p3;
        v9 = p4;
        v0 = "Can't load animation resource ID #0x";
        v1 = 0;
        // virtual: android.content.res.Resources.getAnimation -> android.content.res.XmlResourceParser
        result = android.content.res.Resources.getAnimation(v6, v8);
        v2 = result;
        v1 = v2;
        // static: androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.createAnimatorFromXml -> android.animation.Animator
        result = androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.createAnimatorFromXml(v5, v6, v7, v1, v9);
        v0 = result;
        if (v1 == null) goto L_003a;
        android.content.res.XmlResourceParser.close(v1);
        return v0;
        v0 = exception;
        goto L_00bc;
        v2 = exception;
        v3 = new android.content.res.Resources$NotFoundException();
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v0);
        // static: java.lang.Integer.toHexString -> java.lang.String
        result = java.lang.Integer.toHexString(v8);
        v0 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v0);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v0 = result;
        v3 = /* new android.content.res.Resources$NotFoundException(v0); */ android.content.res.Resources$NotFoundException.<init>(v3, v0);
        v0 = v3;
        // virtual: android.content.res.Resources$NotFoundException.initCause -> java.lang.Throwable
        result = android.content.res.Resources$NotFoundException.initCause(v0, v2);
        throw v0;
        v2 = exception;
        v3 = new android.content.res.Resources$NotFoundException();
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v0);
        // static: java.lang.Integer.toHexString -> java.lang.String
        result = java.lang.Integer.toHexString(v8);
        v0 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v0);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v0 = result;
        v3 = /* new android.content.res.Resources$NotFoundException(v0); */ android.content.res.Resources$NotFoundException.<init>(v3, v0);
        v0 = v3;
        // virtual: android.content.res.Resources$NotFoundException.initCause -> java.lang.Throwable
        result = android.content.res.Resources$NotFoundException.initCause(v0, v2);
        throw v0;
        if (v1 == null) goto L_00c6;
        android.content.res.XmlResourceParser.close(v1);
        throw v0;
    }

    private static android.animation.ValueAnimator loadAnimator(android.content.Context p0, android.content.res.Resources p1, android.content.res.Resources$Theme p2, android.util.AttributeSet p3, android.animation.ValueAnimator p4, float p5, org.xmlpull.v1.XmlPullParser p6) {
        v4 = p0;
        v5 = p1;
        v6 = p2;
        v7 = p3;
        v8 = p4;
        v9 = p5;
        v10 = p6;
        v0 = androidx.vectordrawable.graphics.drawable.AndroidResources.STYLEABLE_ANIMATOR; // static int[]
        // static: androidx.core.content.res.TypedArrayUtils.obtainAttributes -> android.content.res.TypedArray
        result = androidx.core.content.res.TypedArrayUtils.obtainAttributes(v5, v6, v7, v0);
        v0 = result;
        v1 = androidx.vectordrawable.graphics.drawable.AndroidResources.STYLEABLE_PROPERTY_ANIMATOR; // static int[]
        // static: androidx.core.content.res.TypedArrayUtils.obtainAttributes -> android.content.res.TypedArray
        result = androidx.core.content.res.TypedArrayUtils.obtainAttributes(v5, v6, v7, v1);
        v1 = result;
        if (v8 != null) goto L_0044;
        v2 = new android.animation.ValueAnimator();
        v2 = /* new android.animation.ValueAnimator(); */ android.animation.ValueAnimator.<init>(v2);
        v8 = v2;
        androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.parseAnimatorFromTypeArray(v8, v0, v1, v9, v10);
        v2 = "interpolator";
        v3 = 0;
        // static: androidx.core.content.res.TypedArrayUtils.getNamedResourceId -> int
        result = androidx.core.content.res.TypedArrayUtils.getNamedResourceId(v0, v10, v2, v3, v3);
        v2 = result;
        if (v2 <= 0) goto L_006c;
        // static: androidx.vectordrawable.graphics.drawable.AnimationUtilsCompat.loadInterpolator -> android.view.animation.Interpolator
        result = androidx.vectordrawable.graphics.drawable.AnimationUtilsCompat.loadInterpolator(v4, v2);
        v3 = result;
        android.animation.ValueAnimator.setInterpolator(v8, v3);
        android.content.res.TypedArray.recycle(v0);
        if (v1 == null) goto L_007c;
        android.content.res.TypedArray.recycle(v1);
        return v8;
    }

    private static android.animation.Keyframe loadKeyframe(android.content.Context p0, android.content.res.Resources p1, android.content.res.Resources$Theme p2, android.util.AttributeSet p3, int p4, org.xmlpull.v1.XmlPullParser p5) {
        v9 = p0;
        v10 = p1;
        v11 = p2;
        v12 = p3;
        v13 = p4;
        v14 = p5;
        v0 = androidx.vectordrawable.graphics.drawable.AndroidResources.STYLEABLE_KEYFRAME; // static int[]
        // static: androidx.core.content.res.TypedArrayUtils.obtainAttributes -> android.content.res.TypedArray
        result = androidx.core.content.res.TypedArrayUtils.obtainAttributes(v10, v11, v12, v0);
        v0 = result;
        v1 = 0;
        v2 = "fraction";
        v3 = 3;
        v4 = -1.0f; // 0xbf800000
        // static: androidx.core.content.res.TypedArrayUtils.getNamedFloat -> float
        result = androidx.core.content.res.TypedArrayUtils.getNamedFloat(v0, v14, v2, v3, v4);
        v2 = result;
        v3 = "value";
        v4 = 0;
        // static: androidx.core.content.res.TypedArrayUtils.peekNamedValue -> android.util.TypedValue
        result = androidx.core.content.res.TypedArrayUtils.peekNamedValue(v0, v14, v3, v4);
        v5 = result;
        v6 = 1;
        if (v5 == null) goto L_0054;
        v7 = 1;
        goto L_0056;
        v7 = 0;
        v8 = 4;
        if (v13 != v8) goto L_0076;
        if (v7 == null) goto L_0074;
        v8 = v5.type; // int
        // static: androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.isColorType -> boolean
        result = androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.isColorType(v8);
        v8 = result;
        if (v8 == null) goto L_0074;
        v13 = 3;
        goto L_0076;
        v13 = 0;
        if (v7 == null) goto L_00aa;
        switch (v13) { /* packed/sparse-switch */ }
        goto L_00a8;
        // static: androidx.core.content.res.TypedArrayUtils.getNamedInt -> int
        result = androidx.core.content.res.TypedArrayUtils.getNamedInt(v0, v14, v3, v4, v4);
        v3 = result;
        // static: android.animation.Keyframe.ofInt -> android.animation.Keyframe
        result = android.animation.Keyframe.ofInt(v2, v3);
        v1 = result;
        goto L_00a8;
        v8 = 0;
        // static: androidx.core.content.res.TypedArrayUtils.getNamedFloat -> float
        result = androidx.core.content.res.TypedArrayUtils.getNamedFloat(v0, v14, v3, v4, v8);
        v3 = result;
        // static: android.animation.Keyframe.ofFloat -> android.animation.Keyframe
        result = android.animation.Keyframe.ofFloat(v2, v3);
        v1 = result;
        goto L_00c2;
        if (v13 != null) goto L_00b8;
        // static: android.animation.Keyframe.ofFloat -> android.animation.Keyframe
        result = android.animation.Keyframe.ofFloat(v2);
        v3 = result;
        goto L_00c0;
        // static: android.animation.Keyframe.ofInt -> android.animation.Keyframe
        result = android.animation.Keyframe.ofInt(v2);
        v3 = result;
        v1 = v3;
        v3 = "interpolator";
        // static: androidx.core.content.res.TypedArrayUtils.getNamedResourceId -> int
        result = androidx.core.content.res.TypedArrayUtils.getNamedResourceId(v0, v14, v3, v6, v4);
        v3 = result;
        if (v3 <= 0) goto L_00e2;
        // static: androidx.vectordrawable.graphics.drawable.AnimationUtilsCompat.loadInterpolator -> android.view.animation.Interpolator
        result = androidx.vectordrawable.graphics.drawable.AnimationUtilsCompat.loadInterpolator(v9, v3);
        v4 = result;
        android.animation.Keyframe.setInterpolator(v1, v4);
        android.content.res.TypedArray.recycle(v0);
        return v1;
        v0 = v0;
        v0 = exception;
        v0 = v0;
        v0 = v4;
    }

    private static android.animation.ObjectAnimator loadObjectAnimator(android.content.Context p0, android.content.res.Resources p1, android.content.res.Resources$Theme p2, android.util.AttributeSet p3, float p4, org.xmlpull.v1.XmlPullParser p5) {
        v8 = p0;
        v9 = p1;
        v10 = p2;
        v11 = p3;
        v12 = p4;
        v13 = p5;
        v0 = new android.animation.ObjectAnimator();
        v0 = /* new android.animation.ObjectAnimator(); */ android.animation.ObjectAnimator.<init>(v0);
        v1 = v8;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        v5 = v0;
        v6 = v12;
        v7 = v13;
        result = androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.loadAnimator(v1, v2, v3, v4, v5, v6, v7); // android.animation.ValueAnimator
        return v0;
    }

    private static android.animation.PropertyValuesHolder loadPvh(android.content.Context p0, android.content.res.Resources p1, android.content.res.Resources$Theme p2, org.xmlpull.v1.XmlPullParser p3, java.lang.String p4, int p5) {
        v20 = p0;
        v21 = p1;
        v22 = p2;
        v23 = p3;
        v24 = p4;
        v25 = p5;
        v0 = 0;
        v1 = 0;
        v2 = v1;
        v1 = v25;
        result = org.xmlpull.v1.XmlPullParser.next(v23); // int
        v3 = result;
        v4 = v3;
        v5 = 3;
        if (v3 == v5) goto L_00d4;
        v3 = 1;
        if (v4 == v3) goto L_00d4;
        result = org.xmlpull.v1.XmlPullParser.getName(v23); // java.lang.String
        v3 = result;
        v5 = "keyframe";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v3, v5);
        v5 = result;
        if (v5 == null) goto L_00c6;
        v5 = 4;
        if (v1 != v5) goto L_0076;
        result = android.util.Xml.asAttributeSet(v23); // android.util.AttributeSet
        v5 = result;
        v12 = v21;
        v13 = v22;
        v14 = v23;
        // static: androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.inferValueTypeOfKeyframe -> int
        result = androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.inferValueTypeOfKeyframe(v12, v13, v5, v14);
        v1 = result;
        goto L_0082;
        v12 = v21;
        v13 = v22;
        v14 = v23;
        result = android.util.Xml.asAttributeSet(v23); // android.util.AttributeSet
        v9 = result;
        v6 = v20;
        v7 = v21;
        v8 = v22;
        v10 = v1;
        v11 = v23;
        result = androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.loadKeyframe(v6, v7, v8, v9, v10, v11); // android.animation.Keyframe
        v5 = result;
        if (v5 == null) goto L_00be;
        if (v2 != null) goto L_00b8;
        v6 = new java.util.ArrayList();
        v6 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v6);
        v2 = v6;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v2, v5);
        result = org.xmlpull.v1.XmlPullParser.next(v23); // int
        goto L_00d2;
        v12 = v21;
        v13 = v22;
        v14 = v23;
        goto L_0022;
        v12 = v21;
        v13 = v22;
        v14 = v23;
        if (v2 == null) goto L_02d4;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v2);
        v3 = result;
        v6 = v3;
        if (v3 <= 0) goto L_02c2;
        v3 = 0;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v3);
        v7 = result;
        v7 = (android.animation.Keyframe) v0;
        v8 = v6 + -1;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v8);
        v8 = result;
        v8 = (android.animation.Keyframe) v0;
        // virtual: android.animation.Keyframe.getFraction -> float
        result = android.animation.Keyframe.getFraction(v8);
        v9 = result;
        v10 = 1.0f; // 0x3f800000
        v11 = 0;
        v15 = cmpg-float(v9, v10);
        if (v15 >= 0) goto L_0150;
        v15 = cmpg-float(v9, v11);
        if (v15 >= 0) goto L_0136;
        android.animation.Keyframe.setFraction(v8, v10);
        goto L_0150;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v2);
        v15 = result;
        // static: androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.createNewKeyframe -> android.animation.Keyframe
        result = androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.createNewKeyframe(v8, v10);
        v5 = result;
        java.util.ArrayList.add(v2, v15, v5);
        v6 = v6 + 1;
        // virtual: android.animation.Keyframe.getFraction -> float
        result = android.animation.Keyframe.getFraction(v7);
        v5 = result;
        v15 = cmpl-float(v5, v11);
        if (v15 == null) goto L_0182;
        v15 = cmpg-float(v5, v11);
        if (v15 >= 0) goto L_0170;
        android.animation.Keyframe.setFraction(v7, v11);
        goto L_0182;
        // static: androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.createNewKeyframe -> android.animation.Keyframe
        result = androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.createNewKeyframe(v7, v11);
        v15 = result;
        java.util.ArrayList.add(v2, v3, v15);
        v6 = v6 + 1;
        v3 = new android.animation.Keyframe[v6];
        // virtual: java.util.ArrayList.toArray -> java.lang.Object[]
        result = java.util.ArrayList.toArray(v2, v3);
        v15 = 0;
        if (v15 >= v6) goto L_0294;
        v10 = v0[v3];
        // virtual: android.animation.Keyframe.getFraction -> float
        result = android.animation.Keyframe.getFraction(v10);
        v17 = result;
        v17 = cmpg-float(v17, v11);
        if (v17 >= 0) goto L_026a;
        if (v15 != null) goto L_01c2;
        android.animation.Keyframe.setFraction(v10, v11);
        v19 = v0;
        v16 = v2;
        v18 = v4;
        v17 = 0;
        goto L_027a;
        v11 = v6 + -1;
        if (v15 != v11) goto L_01e6;
        v11 = 1.0f; // 0x3f800000
        android.animation.Keyframe.setFraction(v10, v11);
        v19 = v0;
        v16 = v2;
        v18 = v4;
        v17 = 0;
        goto L_027a;
        v11 = 1.0f; // 0x3f800000
        v16 = v15;
        v18 = v15;
        v11 = v16;
        v16 = v11 + 1;
        v19 = v0;
        v0 = v16;
        v16 = v2;
        v2 = v18;
        v18 = v4;
        v4 = v6 + -1;
        if (v0 >= v4) goto L_023c;
        v4 = v0[v3];
        // virtual: android.animation.Keyframe.getFraction -> float
        result = android.animation.Keyframe.getFraction(v4);
        v4 = result;
        v17 = 0;
        v4 = cmpl-float(v4, v17);
        if (v4 < 0) goto L_0230;
        goto L_0240;
        v2 = v0;
        v0 = v0 + 1;
        v4 = v18;
        goto L_020a;
        v17 = 0;
        v0 = v2 + 1;
        v0 = v0[v3];
        // virtual: android.animation.Keyframe.getFraction -> float
        result = android.animation.Keyframe.getFraction(v0);
        v0 = result;
        v4 = v11 + -1;
        v4 = v0[v3];
        // virtual: android.animation.Keyframe.getFraction -> float
        result = android.animation.Keyframe.getFraction(v4);
        v4 = result;
        v0 -= v4;
        androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.distributeKeyframes(v3, v0, v11, v2);
        goto L_027a;
        v19 = v0;
        v16 = v2;
        v18 = v4;
        v17 = 0;
        v15 = v15 + 1;
        v2 = v16;
        v4 = v18;
        v0 = v19;
        v10 = 1.0f; // 0x3f800000
        v11 = 0;
        goto L_018e;
        v19 = v0;
        v16 = v2;
        v18 = v4;
        v0 = v24;
        // static: android.animation.PropertyValuesHolder.ofKeyframe -> android.animation.PropertyValuesHolder
        result = android.animation.PropertyValuesHolder.ofKeyframe(v0, v3);
        v2 = result;
        v4 = 3;
        if (v1 != v4) goto L_02e8;
        // static: androidx.vectordrawable.graphics.drawable.ArgbEvaluator.getInstance -> androidx.vectordrawable.graphics.drawable.ArgbEvaluator
        result = androidx.vectordrawable.graphics.drawable.ArgbEvaluator.getInstance();
        v4 = result;
        android.animation.PropertyValuesHolder.setEvaluator(v2, v4);
        goto L_02e8;
        v19 = v0;
        v16 = v2;
        v18 = v4;
        v0 = v24;
        goto L_02e4;
        v19 = v0;
        v16 = v2;
        v18 = v4;
        v0 = v24;
        v2 = v19;
        return v2;
    }

    private static android.animation.PropertyValuesHolder[] loadValues(android.content.Context p0, android.content.res.Resources p1, android.content.res.Resources$Theme p2, org.xmlpull.v1.XmlPullParser p3, android.util.AttributeSet p4) {
        v17 = p0;
        v18 = p1;
        v19 = p2;
        v20 = p3;
        v21 = p4;
        v6 = v20;
        v0 = 0;
        v7 = v0;
        result = org.xmlpull.v1.XmlPullParser.getEventType(v20); // int
        v0 = result;
        v8 = v0;
        v1 = 3;
        if (v0 == v1) goto L_00fe;
        v9 = 1;
        if (v8 == v9) goto L_00fe;
        v0 = 2;
        if (v8 == v0) goto L_0040;
        result = org.xmlpull.v1.XmlPullParser.next(v20); // int
        goto L_001c;
        result = org.xmlpull.v1.XmlPullParser.getName(v20); // java.lang.String
        v10 = result;
        v2 = "propertyValuesHolder";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v10, v2);
        v2 = result;
        if (v2 == null) goto L_00e8;
        v2 = androidx.vectordrawable.graphics.drawable.AndroidResources.STYLEABLE_PROPERTY_VALUES_HOLDER; // static int[]
        v11 = v18;
        v12 = v19;
        v13 = v21;
        // static: androidx.core.content.res.TypedArrayUtils.obtainAttributes -> android.content.res.TypedArray
        result = androidx.core.content.res.TypedArrayUtils.obtainAttributes(v11, v12, v13, v2);
        v14 = result;
        v2 = "propertyName";
        // static: androidx.core.content.res.TypedArrayUtils.getNamedString -> java.lang.String
        result = androidx.core.content.res.TypedArrayUtils.getNamedString(v14, v6, v2, v1);
        v15 = result;
        v1 = 4;
        v2 = "valueType";
        // static: androidx.core.content.res.TypedArrayUtils.getNamedInt -> int
        result = androidx.core.content.res.TypedArrayUtils.getNamedInt(v14, v6, v2, v0, v1);
        v5 = result;
        v0 = v17;
        v1 = v18;
        v2 = v19;
        v3 = v20;
        v4 = v15;
        v16 = v5;
        result = androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.loadPvh(v0, v1, v2, v3, v4, v5); // android.animation.PropertyValuesHolder
        v0 = result;
        if (v0 != null) goto L_00c2;
        v1 = 0;
        v2 = v16;
        // static: androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.getPVH -> android.animation.PropertyValuesHolder
        result = androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.getPVH(v14, v2, v1, v9, v15);
        v0 = result;
        goto L_00c6;
        v2 = v16;
        if (v0 == null) goto L_00e0;
        if (v7 != null) goto L_00da;
        v1 = new java.util.ArrayList();
        v1 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v1);
        v7 = v1;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v7, v0);
        android.content.res.TypedArray.recycle(v14);
        goto L_00f4;
        v11 = v18;
        v12 = v19;
        v13 = v21;
        result = org.xmlpull.v1.XmlPullParser.next(v20); // int
        goto L_001c;
        v11 = v18;
        v12 = v19;
        v13 = v21;
        v0 = 0;
        if (v7 == null) goto L_0138;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v7);
        v1 = result;
        v0 = new android.animation.PropertyValuesHolder[v1];
        v2 = 0;
        if (v2 >= v1) goto L_0138;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v7, v2);
        v3 = result;
        v3 = (android.animation.PropertyValuesHolder) v0;
        v0[v0] = v3;
        v2 = v2 + 1;
        goto L_011e;
        return v0;
    }

    private static void parseAnimatorFromTypeArray(android.animation.ValueAnimator p0, android.content.res.TypedArray p1, android.content.res.TypedArray p2, float p3, org.xmlpull.v1.XmlPullParser p4) {
        v11 = p0;
        v12 = p1;
        v13 = p2;
        v14 = p3;
        v15 = p4;
        v0 = "duration";
        v1 = 1;
        v2 = 300;
        // static: androidx.core.content.res.TypedArrayUtils.getNamedInt -> int
        result = androidx.core.content.res.TypedArrayUtils.getNamedInt(v12, v15, v0, v1, v2);
        v0 = result;
        v2 = (long) v0;
        v0 = "startOffset";
        v4 = 2;
        v5 = 0;
        // static: androidx.core.content.res.TypedArrayUtils.getNamedInt -> int
        result = androidx.core.content.res.TypedArrayUtils.getNamedInt(v12, v15, v0, v4, v5);
        v0 = result;
        v6 = (long) v0;
        v0 = "valueType";
        v4 = 7;
        v8 = 4;
        // static: androidx.core.content.res.TypedArrayUtils.getNamedInt -> int
        result = androidx.core.content.res.TypedArrayUtils.getNamedInt(v12, v15, v0, v4, v8);
        v0 = result;
        v4 = "valueFrom";
        // static: androidx.core.content.res.TypedArrayUtils.hasAttribute -> boolean
        result = androidx.core.content.res.TypedArrayUtils.hasAttribute(v15, v4);
        v4 = result;
        if (v4 == null) goto L_00a2;
        v4 = "valueTo";
        // static: androidx.core.content.res.TypedArrayUtils.hasAttribute -> boolean
        result = androidx.core.content.res.TypedArrayUtils.hasAttribute(v15, v4);
        v4 = result;
        if (v4 == null) goto L_00a2;
        v4 = 6;
        v9 = 5;
        if (v0 != v8) goto L_0084;
        // static: androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.inferValueTypeFromValues -> int
        result = androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.inferValueTypeFromValues(v12, v9, v4);
        v0 = result;
        v10 = "";
        // static: androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.getPVH -> android.animation.PropertyValuesHolder
        result = androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.getPVH(v12, v0, v9, v4, v10);
        v4 = result;
        if (v4 == null) goto L_00a2;
        v9 = new android.animation.PropertyValuesHolder[v1];
        v0[v9] = v4;
        android.animation.ValueAnimator.setValues(v11, v9);
        // virtual: android.animation.ValueAnimator.setDuration -> android.animation.ValueAnimator
        result = android.animation.ValueAnimator.setDuration(v11, v2, v3);
        android.animation.ValueAnimator.setStartDelay(v11, v6, v7);
        v4 = 3;
        v9 = "repeatCount";
        // static: androidx.core.content.res.TypedArrayUtils.getNamedInt -> int
        result = androidx.core.content.res.TypedArrayUtils.getNamedInt(v12, v15, v9, v4, v5);
        v4 = result;
        android.animation.ValueAnimator.setRepeatCount(v11, v4);
        v4 = "repeatMode";
        // static: androidx.core.content.res.TypedArrayUtils.getNamedInt -> int
        result = androidx.core.content.res.TypedArrayUtils.getNamedInt(v12, v15, v4, v8, v1);
        v1 = result;
        android.animation.ValueAnimator.setRepeatMode(v11, v1);
        if (v13 == null) goto L_00e2;
        androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.setupObjectAnimator(v11, v13, v0, v14, v15);
        return;
    }

    private static void setupObjectAnimator(android.animation.ValueAnimator p0, android.content.res.TypedArray p1, int p2, float p3, org.xmlpull.v1.XmlPullParser p4) {
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v10 = p3;
        v11 = p4;
        v0 = v7;
        v0 = (android.animation.ObjectAnimator) v0;
        v1 = "pathData";
        v2 = 1;
        // static: androidx.core.content.res.TypedArrayUtils.getNamedString -> java.lang.String
        result = androidx.core.content.res.TypedArrayUtils.getNamedString(v8, v11, v1, v2);
        v1 = result;
        if (v1 == null) goto L_00b4;
        v2 = "propertyXName";
        v3 = 2;
        // static: androidx.core.content.res.TypedArrayUtils.getNamedString -> java.lang.String
        result = androidx.core.content.res.TypedArrayUtils.getNamedString(v8, v11, v2, v3);
        v2 = result;
        v4 = 3;
        v5 = "propertyYName";
        // static: androidx.core.content.res.TypedArrayUtils.getNamedString -> java.lang.String
        result = androidx.core.content.res.TypedArrayUtils.getNamedString(v8, v11, v5, v4);
        v4 = result;
        if (v9 == v3) goto L_0058;
        v3 = 4;
        if (v9 != v3) goto L_005a;
        v9 = 0;
        if (v2 != null) goto L_009c;
        if (v4 == null) goto L_0064;
        goto L_009c;
        v3 = new android.view.InflateException();
        v5 = new java.lang.StringBuilder();
        v5 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v5);
        // virtual: android.content.res.TypedArray.getPositionDescription -> java.lang.String
        result = android.content.res.TypedArray.getPositionDescription(v8);
        v6 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        v6 = " propertyXName or propertyYName is needed for PathData";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v5);
        v5 = result;
        v3 = /* new android.view.InflateException(v5); */ android.view.InflateException.<init>(v3, v5);
        throw v3;
        // static: androidx.core.graphics.PathParser.createPathFromPathData -> android.graphics.Path
        result = androidx.core.graphics.PathParser.createPathFromPathData(v1);
        v3 = result;
        v5 = 0.5f; // 0x3f000000
        v5 = v5 * v10;
        androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat.setupPathMotion(v3, v0, v5, v2, v4);
        goto L_00ca;
        v2 = 0;
        v3 = "propertyName";
        // static: androidx.core.content.res.TypedArrayUtils.getNamedString -> java.lang.String
        result = androidx.core.content.res.TypedArrayUtils.getNamedString(v8, v11, v3, v2);
        v2 = result;
        android.animation.ObjectAnimator.setPropertyName(v0, v2);
        return;
    }

    private static void setupPathMotion(android.graphics.Path p0, android.animation.ObjectAnimator p1, float p2, java.lang.String p3, java.lang.String p4) {
        v20 = p0;
        v21 = p1;
        v22 = p2;
        v23 = p3;
        v24 = p4;
        v0 = v20;
        v1 = v21;
        v2 = v23;
        v3 = v24;
        v4 = new android.graphics.PathMeasure();
        v5 = 0;
        v4 = /* new android.graphics.PathMeasure(v0, v5); */ android.graphics.PathMeasure.<init>(v4, v0, v5);
        v6 = 0;
        v7 = new java.util.ArrayList();
        v7 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v7);
        v8 = 0;
        // static: java.lang.Float.valueOf -> java.lang.Float
        result = java.lang.Float.valueOf(v8);
        v8 = result;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v7, v8);
        // virtual: android.graphics.PathMeasure.getLength -> float
        result = android.graphics.PathMeasure.getLength(v4);
        v8 = result;
        v6 += v8;
        // static: java.lang.Float.valueOf -> java.lang.Float
        result = java.lang.Float.valueOf(v6);
        v9 = result;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v7, v9);
        // virtual: android.graphics.PathMeasure.nextContour -> boolean
        result = android.graphics.PathMeasure.nextContour(v4);
        v8 = result;
        if (v8 != null) goto L_01a2;
        v8 = new android.graphics.PathMeasure();
        v8 = /* new android.graphics.PathMeasure(v0, v5); */ android.graphics.PathMeasure.<init>(v8, v0, v5);
        v9 = 100;
        v10 = v6 / v22;
        v10 = (int) v10;
        v11 = 1;
        v10 += v11;
        // static: java.lang.Math.min -> int
        result = java.lang.Math.min(v9, v10);
        v9 = result;
        v10 = new float[v9];
        v12 = new float[v9];
        v13 = 2;
        v14 = new float[v13];
        v15 = 0;
        v13 = v9 + -1;
        v13 = (float) v13;
        v13 = v6 / v13;
        v17 = 0;
        v18 = 0;
        v11 = v18;
        if (v11 >= v9) goto L_0138;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v7, v15);
        v19 = result;
        v3 = (java.lang.Float) v1;
        result = java.lang.Float.floatValue(v19); // float
        v19 = result;
        v5 = v17 - v19;
        v0 = 0;
        // virtual: android.graphics.PathMeasure.getPosTan -> boolean
        result = android.graphics.PathMeasure.getPosTan(v8, v5, v14, v0);
        v0 = 0;
        v5 = v0[v14];
        v0[v10] = v5;
        v0 = 1;
        v5 = v0[v14];
        v0[v12] = v5;
        v17 = v17 + v13;
        v0 = v15 + 1;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v7);
        v5 = result;
        if (v0 >= v5) goto L_012c;
        v0 = v15 + 1;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v7, v0);
        v0 = result;
        v0 = (java.lang.Float) v0;
        // virtual: java.lang.Float.floatValue -> float
        result = java.lang.Float.floatValue(v0);
        v0 = result;
        v0 = cmpl-float(v17, v0);
        if (v0 <= 0) goto L_012c;
        v15 = v15 + 1;
        // virtual: android.graphics.PathMeasure.nextContour -> boolean
        result = android.graphics.PathMeasure.nextContour(v8);
        v11 = v11 + 1;
        v5 = 0;
        v0 = v20;
        goto L_00b6;
        v0 = 0;
        v5 = 0;
        if (v2 == null) goto L_0148;
        // static: android.animation.PropertyValuesHolder.ofFloat -> android.animation.PropertyValuesHolder
        result = android.animation.PropertyValuesHolder.ofFloat(v2, v10);
        v0 = result;
        if (v3 == null) goto L_0154;
        // static: android.animation.PropertyValuesHolder.ofFloat -> android.animation.PropertyValuesHolder
        result = android.animation.PropertyValuesHolder.ofFloat(v3, v12);
        v5 = result;
        if (v0 != null) goto L_016e;
        v11 = 1;
        v11 = new android.animation.PropertyValuesHolder[v11];
        v18 = 0;
        v0[v11] = v5;
        android.animation.ObjectAnimator.setValues(v1, v11);
        goto L_01a0;
        v11 = 1;
        v18 = 0;
        if (v5 != null) goto L_0188;
        v11 = new android.animation.PropertyValuesHolder[v11];
        v0[v11] = v0;
        android.animation.ObjectAnimator.setValues(v1, v11);
        goto L_01a0;
        v11 = 2;
        v11 = new android.animation.PropertyValuesHolder[v11];
        v0[v11] = v0;
        v16 = 1;
        v0[v11] = v5;
        android.animation.ObjectAnimator.setValues(v1, v11);
        return;
        v18 = 0;
        v5 = 0;
        v0 = v20;
        goto L_004c;
    }

}
