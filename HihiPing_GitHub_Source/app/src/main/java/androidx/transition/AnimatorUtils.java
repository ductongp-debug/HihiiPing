package androidx.transition;

// Decompiled from: Landroidx/transition/AnimatorUtils;
 class AnimatorUtils {


    private void AnimatorUtils() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    static void addPauseListener(android.animation.Animator p0, android.animation.AnimatorListenerAdapter p1) {
        v2 = p0;
        v3 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_001a;
        android.animation.Animator.addPauseListener(v2, v3);
        return;
    }

    static void pause(android.animation.Animator p0) {
        v5 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_0018;
        android.animation.Animator.pause(v5);
        goto L_0058;
        // virtual: android.animation.Animator.getListeners -> java.util.ArrayList
        result = android.animation.Animator.getListeners(v5);
        v0 = result;
        if (v0 == null) goto L_0058;
        v1 = 0;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v2 = result;
        if (v1 >= v2) goto L_0058;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v0, v1);
        v3 = result;
        v3 = (android.animation.Animator$AnimatorListener) v0;
        v4 = (v3 instanceof androidx.transition.AnimatorUtils$AnimatorPauseListenerCompat) ? 1 : 0;
        if (v4 == null) goto L_0052;
        v4 = v3;
        v4 = (androidx.transition.AnimatorUtils$AnimatorPauseListenerCompat) v0;
        androidx.transition.AnimatorUtils$AnimatorPauseListenerCompat.onAnimationPause(v4, v5);
        v1 = v1 + 1;
        goto L_002e;
        return;
    }

    static void resume(android.animation.Animator p0) {
        v5 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_0018;
        android.animation.Animator.resume(v5);
        goto L_0058;
        // virtual: android.animation.Animator.getListeners -> java.util.ArrayList
        result = android.animation.Animator.getListeners(v5);
        v0 = result;
        if (v0 == null) goto L_0058;
        v1 = 0;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v2 = result;
        if (v1 >= v2) goto L_0058;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v0, v1);
        v3 = result;
        v3 = (android.animation.Animator$AnimatorListener) v0;
        v4 = (v3 instanceof androidx.transition.AnimatorUtils$AnimatorPauseListenerCompat) ? 1 : 0;
        if (v4 == null) goto L_0052;
        v4 = v3;
        v4 = (androidx.transition.AnimatorUtils$AnimatorPauseListenerCompat) v0;
        androidx.transition.AnimatorUtils$AnimatorPauseListenerCompat.onAnimationResume(v4, v5);
        v1 = v1 + 1;
        goto L_002e;
        return;
    }

}
