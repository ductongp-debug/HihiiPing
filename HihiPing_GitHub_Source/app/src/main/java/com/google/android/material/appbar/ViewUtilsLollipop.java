package com.google.android.material.appbar;

// Decompiled from: Lcom/google/android/material/appbar/ViewUtilsLollipop;
 class ViewUtilsLollipop {

    // --- Static Fields ---
    private static final int[] STATE_LIST_ANIM_ATTRS;

    static {
        v0 = 1;
        v0 = new int[v0];
        v1 = 0;
        v2 = 16843848;
        v0[v0] = v2;
        com.google.android.material.appbar.ViewUtilsLollipop.STATE_LIST_ANIM_ATTRS = v0; // static int[]
        return;
    }

     void ViewUtilsLollipop() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    static void setBoundsViewOutlineProvider(android.view.View p0) {
        v1 = p0;
        v0 = android.view.ViewOutlineProvider.BOUNDS; // static android.view.ViewOutlineProvider
        android.view.View.setOutlineProvider(v1, v0);
        return;
    }

    static void setDefaultAppBarLayoutStateListAnimator(android.view.View p0, float p1) {
        v11 = p0;
        v12 = p1;
        // virtual: android.view.View.getResources -> android.content.res.Resources
        result = android.view.View.getResources(v11);
        v0 = result;
        v1 = com.google.android.material.R$integer.app_bar_elevation_anim_duration; // static int
        // virtual: android.content.res.Resources.getInteger -> int
        result = android.content.res.Resources.getInteger(v0, v1);
        v0 = result;
        v1 = new android.animation.StateListAnimator();
        v1 = /* new android.animation.StateListAnimator(); */ android.animation.StateListAnimator.<init>(v1);
        v2 = 3;
        v2 = new int[v2];
        v3 = 0;
        v4 = 16842766;
        v0[v2] = v4;
        v5 = com.google.android.material.R$attr.state_liftable; // static int
        v6 = 1;
        v0[v2] = v5;
        v5 = com.google.android.material.R$attr.state_lifted; // static int
        v5 = -v5;
        v7 = 2;
        v0[v2] = v5;
        v5 = new float[v6];
        v7 = 0;
        v0[v5] = v7;
        v8 = "elevation";
        // static: android.animation.ObjectAnimator.ofFloat -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.ofFloat(v11, v8, v5);
        v5 = result;
        v9 = (long) v0;
        // virtual: android.animation.ObjectAnimator.setDuration -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.setDuration(v5, v9, v10);
        v5 = result;
        android.animation.StateListAnimator.addState(v1, v2, v5);
        v2 = new int[v6];
        v0[v2] = v4;
        v4 = new float[v6];
        v0[v4] = v12;
        // static: android.animation.ObjectAnimator.ofFloat -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.ofFloat(v11, v8, v4);
        v4 = result;
        v9 = (long) v0;
        // virtual: android.animation.ObjectAnimator.setDuration -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.setDuration(v4, v9, v10);
        v4 = result;
        android.animation.StateListAnimator.addState(v1, v2, v4);
        v2 = new int[v3];
        v4 = new float[v6];
        v0[v4] = v7;
        // static: android.animation.ObjectAnimator.ofFloat -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.ofFloat(v11, v8, v4);
        v3 = result;
        v4 = 0L;
        // virtual: android.animation.ObjectAnimator.setDuration -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.setDuration(v3, v4, v5);
        v3 = result;
        android.animation.StateListAnimator.addState(v1, v2, v3);
        android.view.View.setStateListAnimator(v11, v1);
        return;
    }

    static void setStateListAnimatorFromAttrs(android.view.View p0, android.util.AttributeSet p1, int p2, int p3) {
        v8 = p0;
        v9 = p1;
        v10 = p2;
        v11 = p3;
        // virtual: android.view.View.getContext -> android.content.Context
        result = android.view.View.getContext(v8);
        v6 = result;
        v2 = com.google.android.material.appbar.ViewUtilsLollipop.STATE_LIST_ANIM_ATTRS; // static int[]
        v7 = 0;
        v5 = new int[v7];
        v0 = v6;
        v1 = v9;
        v3 = v10;
        v4 = v11;
        result = com.google.android.material.internal.ThemeEnforcement.obtainStyledAttributes(v0, v1, v2, v3, v4, v5); // android.content.res.TypedArray
        v0 = result;
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v0, v7);
        v1 = result;
        if (v1 == null) goto L_0056;
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v0, v7, v7);
        v1 = result;
        // static: android.animation.AnimatorInflater.loadStateListAnimator -> android.animation.StateListAnimator
        result = android.animation.AnimatorInflater.loadStateListAnimator(v6, v1);
        v1 = result;
        android.view.View.setStateListAnimator(v8, v1);
        android.content.res.TypedArray.recycle(v0);
        return;
        v1 = exception;
        android.content.res.TypedArray.recycle(v0);
        throw v1;
    }

}
