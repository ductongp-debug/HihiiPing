package androidx.vectordrawable.graphics.drawable;

// Decompiled from: Landroidx/vectordrawable/graphics/drawable/AnimationUtilsCompat;
public class AnimationUtilsCompat {


    private void AnimationUtilsCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    private static android.view.animation.Interpolator createInterpolatorFromXml(android.content.Context p0, android.content.res.Resources p1, android.content.res.Resources$Theme p2, org.xmlpull.v1.XmlPullParser p3) {
        v8 = p0;
        v9 = p1;
        v10 = p2;
        v11 = p3;
        v0 = 0;
        // interface: org.xmlpull.v1.XmlPullParser.getDepth -> int
        result = org.xmlpull.v1.XmlPullParser.getDepth(v11);
        v1 = result;
        // interface: org.xmlpull.v1.XmlPullParser.next -> int
        result = org.xmlpull.v1.XmlPullParser.next(v11);
        v2 = result;
        v3 = v2;
        v4 = 3;
        if (v2 != v4) goto L_0036;
        // interface: org.xmlpull.v1.XmlPullParser.getDepth -> int
        result = org.xmlpull.v1.XmlPullParser.getDepth(v11);
        v2 = result;
        if (v2 <= v1) goto L_01d6;
        v2 = 1;
        if (v3 == v2) goto L_01d6;
        v2 = 2;
        if (v3 == v2) goto L_0044;
        goto L_001a;
        // static: android.util.Xml.asAttributeSet -> android.util.AttributeSet
        result = android.util.Xml.asAttributeSet(v11);
        v2 = result;
        // interface: org.xmlpull.v1.XmlPullParser.getName -> java.lang.String
        result = org.xmlpull.v1.XmlPullParser.getName(v11);
        v4 = result;
        v5 = "linearInterpolator";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v4, v5);
        v5 = result;
        if (v5 == null) goto L_0076;
        v5 = new android.view.animation.LinearInterpolator();
        v5 = /* new android.view.animation.LinearInterpolator(); */ android.view.animation.LinearInterpolator.<init>(v5);
        v0 = v5;
        goto L_019a;
        v5 = "accelerateInterpolator";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v4, v5);
        v5 = result;
        if (v5 == null) goto L_0098;
        v5 = new android.view.animation.AccelerateInterpolator();
        v5 = /* new android.view.animation.AccelerateInterpolator(v8, v2); */ android.view.animation.AccelerateInterpolator.<init>(v5, v8, v2);
        v0 = v5;
        goto L_019a;
        v5 = "decelerateInterpolator";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v4, v5);
        v5 = result;
        if (v5 == null) goto L_00ba;
        v5 = new android.view.animation.DecelerateInterpolator();
        v5 = /* new android.view.animation.DecelerateInterpolator(v8, v2); */ android.view.animation.DecelerateInterpolator.<init>(v5, v8, v2);
        v0 = v5;
        goto L_019a;
        v5 = "accelerateDecelerateInterpolator";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v4, v5);
        v5 = result;
        if (v5 == null) goto L_00dc;
        v5 = new android.view.animation.AccelerateDecelerateInterpolator();
        v5 = /* new android.view.animation.AccelerateDecelerateInterpolator(); */ android.view.animation.AccelerateDecelerateInterpolator.<init>(v5);
        v0 = v5;
        goto L_019a;
        v5 = "cycleInterpolator";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v4, v5);
        v5 = result;
        if (v5 == null) goto L_00fc;
        v5 = new android.view.animation.CycleInterpolator();
        v5 = /* new android.view.animation.CycleInterpolator(v8, v2); */ android.view.animation.CycleInterpolator.<init>(v5, v8, v2);
        v0 = v5;
        goto L_019a;
        v5 = "anticipateInterpolator";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v4, v5);
        v5 = result;
        if (v5 == null) goto L_011c;
        v5 = new android.view.animation.AnticipateInterpolator();
        v5 = /* new android.view.animation.AnticipateInterpolator(v8, v2); */ android.view.animation.AnticipateInterpolator.<init>(v5, v8, v2);
        v0 = v5;
        goto L_019a;
        v5 = "overshootInterpolator";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v4, v5);
        v5 = result;
        if (v5 == null) goto L_013c;
        v5 = new android.view.animation.OvershootInterpolator();
        v5 = /* new android.view.animation.OvershootInterpolator(v8, v2); */ android.view.animation.OvershootInterpolator.<init>(v5, v8, v2);
        v0 = v5;
        goto L_019a;
        v5 = "anticipateOvershootInterpolator";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v4, v5);
        v5 = result;
        if (v5 == null) goto L_015c;
        v5 = new android.view.animation.AnticipateOvershootInterpolator();
        v5 = /* new android.view.animation.AnticipateOvershootInterpolator(v8, v2); */ android.view.animation.AnticipateOvershootInterpolator.<init>(v5, v8, v2);
        v0 = v5;
        goto L_019a;
        v5 = "bounceInterpolator";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v4, v5);
        v5 = result;
        if (v5 == null) goto L_017c;
        v5 = new android.view.animation.BounceInterpolator();
        v5 = /* new android.view.animation.BounceInterpolator(); */ android.view.animation.BounceInterpolator.<init>(v5);
        v0 = v5;
        goto L_019a;
        v5 = "pathInterpolator";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v4, v5);
        v5 = result;
        if (v5 == null) goto L_019e;
        v5 = new androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat();
        v5 = /* new androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat(v8, v2, v11); */ androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat.<init>(v5, v8, v2, v11);
        v0 = v5;
        goto L_001a;
        v5 = new java.lang.RuntimeException();
        v6 = new java.lang.StringBuilder();
        v6 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v6);
        v7 = "Unknown interpolator name: ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v6, v7);
        // interface: org.xmlpull.v1.XmlPullParser.getName -> java.lang.String
        result = org.xmlpull.v1.XmlPullParser.getName(v11);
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

    public static android.view.animation.Interpolator loadInterpolator(android.content.Context p0, int p1) {
        v5 = p0;
        v6 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_001e;
        // static: android.view.animation.AnimationUtils.loadInterpolator -> android.view.animation.Interpolator
        result = android.view.animation.AnimationUtils.loadInterpolator(v5, v6);
        v0 = result;
        return v0;
        v0 = 0;
        v1 = 17563663;
        v2 = "Can't load animation resource ID #0x";
        if (v6 != v1) goto L_0054;
        v1 = new androidx.interpolator.view.animation.FastOutLinearInInterpolator();
        v1 = /* new androidx.interpolator.view.animation.FastOutLinearInInterpolator(); */ androidx.interpolator.view.animation.FastOutLinearInInterpolator.<init>(v1);
        if (v0 == null) goto L_0044;
        android.content.res.XmlResourceParser.close(v0);
        return v1;
        v1 = exception;
        goto L_0142;
        v1 = exception;
        goto L_00ca;
        v1 = exception;
        goto L_0106;
        v1 = 17563661;
        if (v6 != v1) goto L_0074;
        v1 = new androidx.interpolator.view.animation.FastOutSlowInInterpolator();
        v1 = /* new androidx.interpolator.view.animation.FastOutSlowInInterpolator(); */ androidx.interpolator.view.animation.FastOutSlowInInterpolator.<init>(v1);
        if (v0 == null) goto L_0072;
        android.content.res.XmlResourceParser.close(v0);
        return v1;
        v1 = 17563662;
        if (v6 != v1) goto L_0094;
        v1 = new androidx.interpolator.view.animation.LinearOutSlowInInterpolator();
        v1 = /* new androidx.interpolator.view.animation.LinearOutSlowInInterpolator(); */ androidx.interpolator.view.animation.LinearOutSlowInInterpolator.<init>(v1);
        if (v0 == null) goto L_0092;
        android.content.res.XmlResourceParser.close(v0);
        return v1;
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v5);
        v1 = result;
        // virtual: android.content.res.Resources.getAnimation -> android.content.res.XmlResourceParser
        result = android.content.res.Resources.getAnimation(v1, v6);
        v1 = result;
        v0 = v1;
        // virtual: android.content.Context.getResources -> android.content.res.Resources
        result = android.content.Context.getResources(v5);
        v1 = result;
        // virtual: android.content.Context.getTheme -> android.content.res.Resources$Theme
        result = android.content.Context.getTheme(v5);
        v3 = result;
        // static: androidx.vectordrawable.graphics.drawable.AnimationUtilsCompat.createInterpolatorFromXml -> android.view.animation.Interpolator
        result = androidx.vectordrawable.graphics.drawable.AnimationUtilsCompat.createInterpolatorFromXml(v5, v1, v3, v0);
        v1 = result;
        if (v0 == null) goto L_00c8;
        android.content.res.XmlResourceParser.close(v0);
        return v1;
        v3 = new android.content.res.Resources$NotFoundException();
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v2);
        // static: java.lang.Integer.toHexString -> java.lang.String
        result = java.lang.Integer.toHexString(v6);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v2 = result;
        v3 = /* new android.content.res.Resources$NotFoundException(v2); */ android.content.res.Resources$NotFoundException.<init>(v3, v2);
        v2 = v3;
        // virtual: android.content.res.Resources$NotFoundException.initCause -> java.lang.Throwable
        result = android.content.res.Resources$NotFoundException.initCause(v2, v1);
        throw v2;
        v3 = new android.content.res.Resources$NotFoundException();
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v2);
        // static: java.lang.Integer.toHexString -> java.lang.String
        result = java.lang.Integer.toHexString(v6);
        v2 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v2);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v2 = result;
        v3 = /* new android.content.res.Resources$NotFoundException(v2); */ android.content.res.Resources$NotFoundException.<init>(v3, v2);
        v2 = v3;
        // virtual: android.content.res.Resources$NotFoundException.initCause -> java.lang.Throwable
        result = android.content.res.Resources$NotFoundException.initCause(v2, v1);
        throw v2;
        if (v0 == null) goto L_014c;
        android.content.res.XmlResourceParser.close(v0);
        throw v1;
    }

}
