package androidx.recyclerview.widget;

// Decompiled from: Landroidx/recyclerview/widget/DefaultItemAnimator;
public class DefaultItemAnimator extends androidx.recyclerview.widget.SimpleItemAnimator {

    // --- Static Fields ---
    private static final boolean DEBUG;
    private static android.animation.TimeInterpolator sDefaultInterpolator;

    // --- Instance Fields ---
     java.util.ArrayList mAddAnimations;
     java.util.ArrayList mAdditionsList;
     java.util.ArrayList mChangeAnimations;
     java.util.ArrayList mChangesList;
     java.util.ArrayList mMoveAnimations;
     java.util.ArrayList mMovesList;
    private java.util.ArrayList mPendingAdditions;
    private java.util.ArrayList mPendingChanges;
    private java.util.ArrayList mPendingMoves;
    private java.util.ArrayList mPendingRemovals;
     java.util.ArrayList mRemoveAnimations;

    public void DefaultItemAnimator() {
        v1 = this;
        v1 = /* new androidx.recyclerview.widget.SimpleItemAnimator(); */ androidx.recyclerview.widget.SimpleItemAnimator.<init>(v1);
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1.mPendingRemovals = v0; // java.util.ArrayList
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1.mPendingAdditions = v0; // java.util.ArrayList
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1.mPendingMoves = v0; // java.util.ArrayList
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1.mPendingChanges = v0; // java.util.ArrayList
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1.mAdditionsList = v0; // java.util.ArrayList
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1.mMovesList = v0; // java.util.ArrayList
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1.mChangesList = v0; // java.util.ArrayList
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1.mAddAnimations = v0; // java.util.ArrayList
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1.mMoveAnimations = v0; // java.util.ArrayList
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1.mRemoveAnimations = v0; // java.util.ArrayList
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1.mChangeAnimations = v0; // java.util.ArrayList
        return;
    }

    private void animateRemoveImpl(androidx.recyclerview.widget.RecyclerView$ViewHolder p0) {
        v4 = this;
        v5 = p0;
        v0 = v5.itemView; // android.view.View
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v0);
        v1 = result;
        v2 = v4.mRemoveAnimations; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v2, v5);
        // virtual: androidx.recyclerview.widget.DefaultItemAnimator.getRemoveDuration -> long
        result = androidx.recyclerview.widget.DefaultItemAnimator.getRemoveDuration(v4);
        v2 = result;
        // virtual: android.view.ViewPropertyAnimator.setDuration -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setDuration(v1, v2, v3);
        v2 = result;
        v3 = 0;
        // virtual: android.view.ViewPropertyAnimator.alpha -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.alpha(v2, v3);
        v2 = result;
        v3 = new androidx.recyclerview.widget.DefaultItemAnimator$4();
        v3 = /* new androidx.recyclerview.widget.DefaultItemAnimator$4(v4, v5, v1, v0); */ androidx.recyclerview.widget.DefaultItemAnimator$4.<init>(v3, v4, v5, v1, v0);
        // virtual: android.view.ViewPropertyAnimator.setListener -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setListener(v2, v3);
        v2 = result;
        android.view.ViewPropertyAnimator.start(v2);
        return;
    }

    private void endChangeAnimation(java.util.List p0, androidx.recyclerview.widget.RecyclerView$ViewHolder p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v4);
        v0 = result;
        v0 = v0 + -1;
        if (v0 < 0) goto L_0050;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v4, v0);
        v1 = result;
        v1 = (androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo) v0;
        // direct: androidx.recyclerview.widget.DefaultItemAnimator.endChangeAnimationIfNecessary -> boolean
        result = androidx.recyclerview.widget.DefaultItemAnimator.endChangeAnimationIfNecessary(v3, v1, v5);
        v2 = result;
        if (v2 == null) goto L_004a;
        v2 = v1.oldHolder; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        if (v2 != null) goto L_004a;
        v2 = v1.newHolder; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        if (v2 != null) goto L_004a;
        // interface: java.util.List.remove -> boolean
        result = java.util.List.remove(v4, v1);
        v0 = v0 + -1;
        goto L_0018;
        return;
    }

    private void endChangeAnimationIfNecessary(androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo p0) {
        v1 = this;
        v2 = p0;
        v0 = v2.oldHolder; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        if (v0 == null) goto L_001a;
        v0 = v2.oldHolder; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        // direct: androidx.recyclerview.widget.DefaultItemAnimator.endChangeAnimationIfNecessary -> boolean
        result = androidx.recyclerview.widget.DefaultItemAnimator.endChangeAnimationIfNecessary(v1, v2, v0);
        v0 = v2.newHolder; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        if (v0 == null) goto L_002c;
        v0 = v2.newHolder; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        // direct: androidx.recyclerview.widget.DefaultItemAnimator.endChangeAnimationIfNecessary -> boolean
        result = androidx.recyclerview.widget.DefaultItemAnimator.endChangeAnimationIfNecessary(v1, v2, v0);
        return;
    }

    private boolean endChangeAnimationIfNecessary(androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo p0, androidx.recyclerview.widget.RecyclerView$ViewHolder p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v0 = 0;
        v1 = v4.newHolder; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        v2 = 0;
        if (v1 != v5) goto L_001e;
        v4.newHolder = v2; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        goto L_002c;
        v1 = v4.oldHolder; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        if (v1 != v5) goto L_005a;
        v4.oldHolder = v2; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        v0 = 1;
        v1 = v5.itemView; // android.view.View
        v2 = 1.0f; // 0x3f800000
        android.view.View.setAlpha(v1, v2);
        v1 = v5.itemView; // android.view.View
        v2 = 0;
        android.view.View.setTranslationX(v1, v2);
        v1 = v5.itemView; // android.view.View
        android.view.View.setTranslationY(v1, v2);
        androidx.recyclerview.widget.DefaultItemAnimator.dispatchChangeFinished(v3, v5, v0);
        v1 = 1;
        return v1;
        v1 = 0;
        return v1;
    }

    private void resetAnimation(androidx.recyclerview.widget.RecyclerView$ViewHolder p0) {
        v2 = this;
        v3 = p0;
        v0 = androidx.recyclerview.widget.DefaultItemAnimator.sDefaultInterpolator; // static android.animation.TimeInterpolator
        if (v0 != null) goto L_0026;
        v0 = new android.animation.ValueAnimator();
        v0 = /* new android.animation.ValueAnimator(); */ android.animation.ValueAnimator.<init>(v0);
        // virtual: android.animation.ValueAnimator.getInterpolator -> android.animation.TimeInterpolator
        result = android.animation.ValueAnimator.getInterpolator(v0);
        v0 = result;
        androidx.recyclerview.widget.DefaultItemAnimator.sDefaultInterpolator = v0; // static android.animation.TimeInterpolator
        v0 = v3.itemView; // android.view.View
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v0);
        v0 = result;
        v1 = androidx.recyclerview.widget.DefaultItemAnimator.sDefaultInterpolator; // static android.animation.TimeInterpolator
        // virtual: android.view.ViewPropertyAnimator.setInterpolator -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setInterpolator(v0, v1);
        androidx.recyclerview.widget.DefaultItemAnimator.endAnimation(v2, v3);
        return;
    }

    public void method_29044() {
        v2 = this;
        v3 = v8;
        androidx.recyclerview.widget.DefaultItemAnimator.resetAnimation(v2, v3);
        v0 = v3.itemView; // android.view.View
        v1 = 0;
        android.view.View.setAlpha(v0, v1);
        v0 = v2.mPendingAdditions; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v3);
        v0 = 1;
        return v0;
    }

     void method_29045() {
        v5 = this;
        v6 = v11;
        v0 = v6.itemView; // android.view.View
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v0);
        v1 = result;
        v2 = v5.mAddAnimations; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v2, v6);
        v2 = 1.0f; // 0x3f800000
        // virtual: android.view.ViewPropertyAnimator.alpha -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.alpha(v1, v2);
        v2 = result;
        // virtual: androidx.recyclerview.widget.DefaultItemAnimator.getAddDuration -> long
        result = androidx.recyclerview.widget.DefaultItemAnimator.getAddDuration(v5);
        v3 = result;
        // virtual: android.view.ViewPropertyAnimator.setDuration -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setDuration(v2, v3, v4);
        v2 = result;
        v3 = new androidx.recyclerview.widget.DefaultItemAnimator$5();
        v3 = /* new androidx.recyclerview.widget.DefaultItemAnimator$5(v5, v6, v0, v1); */ androidx.recyclerview.widget.DefaultItemAnimator$5.<init>(v3, v5, v6, v0, v1);
        // virtual: android.view.ViewPropertyAnimator.setListener -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setListener(v2, v3);
        v2 = result;
        android.view.ViewPropertyAnimator.start(v2);
        return;
    }

    public void method_29046() {
        v17 = this;
        v18 = v28;
        v19 = v29;
        v20 = v30;
        v21 = v31;
        v22 = v32;
        v23 = v33;
        v6 = v17;
        v14 = v18;
        v15 = v19;
        if (v14 != v15) goto L_004e;
        v0 = v17;
        v1 = v18;
        v2 = v20;
        v3 = v21;
        v4 = v22;
        v5 = v23;
        result = androidx.recyclerview.widget.DefaultItemAnimator.animateMove(v0, v1, v2, v3, v4, v5); // boolean
        v0 = result;
        return v0;
        v0 = v14.itemView; // android.view.View
        // virtual: android.view.View.getTranslationX -> float
        result = android.view.View.getTranslationX(v0);
        v0 = result;
        v1 = v14.itemView; // android.view.View
        // virtual: android.view.View.getTranslationY -> float
        result = android.view.View.getTranslationY(v1);
        v1 = result;
        v2 = v14.itemView; // android.view.View
        // virtual: android.view.View.getAlpha -> float
        result = android.view.View.getAlpha(v2);
        v2 = result;
        androidx.recyclerview.widget.DefaultItemAnimator.resetAnimation(v17, v18);
        v3 = v22 - v20;
        v3 = (float) v3;
        v3 -= v0;
        v3 = (int) v3;
        v4 = v23 - v21;
        v4 = (float) v4;
        v4 -= v1;
        v4 = (int) v4;
        v5 = v14.itemView; // android.view.View
        android.view.View.setTranslationX(v5, v0);
        v5 = v14.itemView; // android.view.View
        android.view.View.setTranslationY(v5, v1);
        v5 = v14.itemView; // android.view.View
        android.view.View.setAlpha(v5, v2);
        if (v15 == null) goto L_00dc;
        androidx.recyclerview.widget.DefaultItemAnimator.resetAnimation(v6, v15);
        v5 = v15.itemView; // android.view.View
        v7 = -v3;
        v7 = (float) v7;
        android.view.View.setTranslationX(v5, v7);
        v5 = v15.itemView; // android.view.View
        v7 = -v4;
        v7 = (float) v7;
        android.view.View.setTranslationY(v5, v7);
        v5 = v15.itemView; // android.view.View
        v7 = 0;
        android.view.View.setAlpha(v5, v7);
        v5 = v6.mPendingChanges; // java.util.ArrayList
        v13 = new androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo();
        v7 = v13;
        v8 = v18;
        v9 = v19;
        v10 = v20;
        v11 = v21;
        v12 = v22;
        v16 = v0;
        v0 = v13;
        v13 = v23;
        androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo.<init>(v7, v8, v9, v10, v11, v12, v13);
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v5, v0);
        v0 = 1;
        return v0;
    }

     void method_29047() {
        v8 = this;
        v9 = v14;
        v0 = v9.oldHolder; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        v1 = 0;
        if (v0 != null) goto L_0016;
        v2 = v1;
        goto L_001a;
        v2 = v0.itemView; // android.view.View
        v3 = v9.newHolder; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        if (v3 == null) goto L_0026;
        v1 = v3.itemView; // android.view.View
        v4 = 0;
        if (v2 == null) goto L_0096;
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v2);
        v5 = result;
        // virtual: androidx.recyclerview.widget.DefaultItemAnimator.getChangeDuration -> long
        result = androidx.recyclerview.widget.DefaultItemAnimator.getChangeDuration(v8);
        v6 = result;
        // virtual: android.view.ViewPropertyAnimator.setDuration -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setDuration(v5, v6, v7);
        v5 = result;
        v6 = v8.mChangeAnimations; // java.util.ArrayList
        v7 = v9.oldHolder; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v6, v7);
        v6 = v9.toX; // int
        v7 = v9.fromX; // int
        v6 -= v7;
        v6 = (float) v6;
        // virtual: android.view.ViewPropertyAnimator.translationX -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.translationX(v5, v6);
        v6 = v9.toY; // int
        v7 = v9.fromY; // int
        v6 -= v7;
        v6 = (float) v6;
        // virtual: android.view.ViewPropertyAnimator.translationY -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.translationY(v5, v6);
        // virtual: android.view.ViewPropertyAnimator.alpha -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.alpha(v5, v4);
        v6 = result;
        v7 = new androidx.recyclerview.widget.DefaultItemAnimator$7();
        v7 = /* new androidx.recyclerview.widget.DefaultItemAnimator$7(v8, v9, v5, v2); */ androidx.recyclerview.widget.DefaultItemAnimator$7.<init>(v7, v8, v9, v5, v2);
        // virtual: android.view.ViewPropertyAnimator.setListener -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setListener(v6, v7);
        v6 = result;
        android.view.ViewPropertyAnimator.start(v6);
        if (v1 == null) goto L_00f4;
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v1);
        v5 = result;
        v6 = v8.mChangeAnimations; // java.util.ArrayList
        v7 = v9.newHolder; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v6, v7);
        // virtual: android.view.ViewPropertyAnimator.translationX -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.translationX(v5, v4);
        v6 = result;
        // virtual: android.view.ViewPropertyAnimator.translationY -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.translationY(v6, v4);
        v4 = result;
        // virtual: androidx.recyclerview.widget.DefaultItemAnimator.getChangeDuration -> long
        result = androidx.recyclerview.widget.DefaultItemAnimator.getChangeDuration(v8);
        v6 = result;
        // virtual: android.view.ViewPropertyAnimator.setDuration -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setDuration(v4, v6, v7);
        v4 = result;
        v6 = 1.0f; // 0x3f800000
        // virtual: android.view.ViewPropertyAnimator.alpha -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.alpha(v4, v6);
        v4 = result;
        v6 = new androidx.recyclerview.widget.DefaultItemAnimator$8();
        v6 = /* new androidx.recyclerview.widget.DefaultItemAnimator$8(v8, v9, v5, v1); */ androidx.recyclerview.widget.DefaultItemAnimator$8.<init>(v6, v8, v9, v5, v1);
        // virtual: android.view.ViewPropertyAnimator.setListener -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setListener(v4, v6);
        v4 = result;
        android.view.ViewPropertyAnimator.start(v4);
        return;
    }

    public void method_29048() {
        v15 = this;
        v16 = v25;
        v17 = v26;
        v18 = v27;
        v19 = v28;
        v20 = v29;
        v6 = v16;
        v7 = v6.itemView; // android.view.View
        v0 = v6.itemView; // android.view.View
        // virtual: android.view.View.getTranslationX -> float
        result = android.view.View.getTranslationX(v0);
        v0 = result;
        v0 = (int) v0;
        v8 = v17 + v0;
        v0 = v6.itemView; // android.view.View
        // virtual: android.view.View.getTranslationY -> float
        result = android.view.View.getTranslationY(v0);
        v0 = result;
        v0 = (int) v0;
        v9 = v18 + v0;
        androidx.recyclerview.widget.DefaultItemAnimator.resetAnimation(v15, v16);
        v10 = v19 - v8;
        v11 = v20 - v9;
        if (v10 != null) goto L_0064;
        if (v11 != null) goto L_0064;
        androidx.recyclerview.widget.DefaultItemAnimator.dispatchMoveFinished(v15, v16);
        v0 = 0;
        return v0;
        if (v10 == null) goto L_0072;
        v0 = -v10;
        v0 = (float) v0;
        android.view.View.setTranslationX(v7, v0);
        if (v11 == null) goto L_0080;
        v0 = -v11;
        v0 = (float) v0;
        android.view.View.setTranslationY(v7, v0);
        v12 = v15;
        v13 = v12.mPendingMoves; // java.util.ArrayList
        v14 = new androidx.recyclerview.widget.DefaultItemAnimator$MoveInfo();
        v0 = v14;
        v1 = v16;
        v2 = v8;
        v3 = v9;
        v4 = v19;
        v5 = v20;
        androidx.recyclerview.widget.DefaultItemAnimator$MoveInfo.<init>(v0, v1, v2, v3, v4, v5);
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v13, v14);
        v0 = 1;
        return v0;
    }

     void method_29049() {
        v15 = this;
        v16 = v25;
        v17 = v26;
        v18 = v27;
        v19 = v28;
        v20 = v29;
        v7 = v16;
        v8 = v7.itemView; // android.view.View
        v9 = v19 - v17;
        v10 = v20 - v18;
        v0 = 0;
        if (v9 == null) goto L_003c;
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v8);
        v1 = result;
        // virtual: android.view.ViewPropertyAnimator.translationX -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.translationX(v1, v0);
        if (v10 == null) goto L_004e;
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v8);
        v1 = result;
        // virtual: android.view.ViewPropertyAnimator.translationY -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.translationY(v1, v0);
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v8);
        v11 = result;
        v12 = v15;
        v0 = v12.mMoveAnimations; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v7);
        // virtual: androidx.recyclerview.widget.DefaultItemAnimator.getMoveDuration -> long
        result = androidx.recyclerview.widget.DefaultItemAnimator.getMoveDuration(v15);
        v0 = result;
        // virtual: android.view.ViewPropertyAnimator.setDuration -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setDuration(v11, v0, v1);
        v13 = result;
        v14 = new androidx.recyclerview.widget.DefaultItemAnimator$6();
        v0 = v14;
        v1 = v15;
        v2 = v16;
        v3 = v9;
        v4 = v8;
        v5 = v10;
        v6 = v11;
        androidx.recyclerview.widget.DefaultItemAnimator$6.<init>(v0, v1, v2, v3, v4, v5, v6);
        // virtual: android.view.ViewPropertyAnimator.setListener -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setListener(v13, v14);
        v0 = result;
        android.view.ViewPropertyAnimator.start(v0);
        return;
    }

    public void method_29050() {
        v1 = this;
        v2 = v7;
        androidx.recyclerview.widget.DefaultItemAnimator.resetAnimation(v1, v2);
        v0 = v1.mPendingRemovals; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v2);
        v0 = 1;
        return v0;
    }

    public void method_29052() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        // interface: java.util.List.isEmpty -> boolean
        result = java.util.List.isEmpty(v3);
        v0 = result;
        if (v0 == null) goto L_002a;
        // super: androidx.recyclerview.widget.SimpleItemAnimator.canReuseUpdatedViewHolder -> boolean
        result = androidx.recyclerview.widget.SimpleItemAnimator.canReuseUpdatedViewHolder(v1, v2, v3);
        v0 = result;
        if (v0 == null) goto L_0026;
        goto L_002a;
        v0 = 0;
        goto L_002c;
        v0 = 1;
        return v0;
    }

     void method_29053() {
        v2 = this;
        v3 = v8;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v3);
        v0 = result;
        v0 = v0 + -1;
        if (v0 < 0) goto L_003c;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v3, v0);
        v1 = result;
        v1 = (androidx.recyclerview.widget.RecyclerView$ViewHolder) v0;
        v1 = v1.itemView; // android.view.View
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v1);
        v1 = result;
        android.view.ViewPropertyAnimator.cancel(v1);
        v0 = v0 + -1;
        goto L_0014;
        return;
    }

     void method_29059() {
        v1 = this;
        // virtual: androidx.recyclerview.widget.DefaultItemAnimator.isRunning -> boolean
        result = androidx.recyclerview.widget.DefaultItemAnimator.isRunning(v1);
        v0 = result;
        if (v0 != null) goto L_0016;
        androidx.recyclerview.widget.DefaultItemAnimator.dispatchAnimationsFinished(v1);
        return;
    }

    public void method_29064() {
        v8 = this;
        v9 = v14;
        v0 = v9.itemView; // android.view.View
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v0);
        v1 = result;
        android.view.ViewPropertyAnimator.cancel(v1);
        v1 = v8.mPendingMoves; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        v1 = v1 + -1;
        v2 = 0;
        if (v1 < 0) goto L_006a;
        v3 = v8.mPendingMoves; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v3, v1);
        v3 = result;
        v3 = (androidx.recyclerview.widget.DefaultItemAnimator$MoveInfo) v0;
        v4 = v3.holder; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        if (v4 != v9) goto L_0064;
        android.view.View.setTranslationY(v0, v2);
        android.view.View.setTranslationX(v0, v2);
        androidx.recyclerview.widget.DefaultItemAnimator.dispatchMoveFinished(v8, v9);
        v2 = v8.mPendingMoves; // java.util.ArrayList
        // virtual: java.util.ArrayList.remove -> java.lang.Object
        result = java.util.ArrayList.remove(v2, v1);
        v1 = v1 + -1;
        goto L_002a;
        v1 = v8.mPendingChanges; // java.util.ArrayList
        androidx.recyclerview.widget.DefaultItemAnimator.endChangeAnimation(v8, v1, v9);
        v1 = v8.mPendingRemovals; // java.util.ArrayList
        // virtual: java.util.ArrayList.remove -> boolean
        result = java.util.ArrayList.remove(v1, v9);
        v1 = result;
        v3 = 1.0f; // 0x3f800000
        if (v1 == null) goto L_0094;
        android.view.View.setAlpha(v0, v3);
        androidx.recyclerview.widget.DefaultItemAnimator.dispatchRemoveFinished(v8, v9);
        v1 = v8.mPendingAdditions; // java.util.ArrayList
        // virtual: java.util.ArrayList.remove -> boolean
        result = java.util.ArrayList.remove(v1, v9);
        v1 = result;
        if (v1 == null) goto L_00b0;
        android.view.View.setAlpha(v0, v3);
        androidx.recyclerview.widget.DefaultItemAnimator.dispatchAddFinished(v8, v9);
        v1 = v8.mChangesList; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        v1 = v1 + -1;
        if (v1 < 0) goto L_00f6;
        v4 = v8.mChangesList; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v4, v1);
        v4 = result;
        v4 = (java.util.ArrayList) v0;
        androidx.recyclerview.widget.DefaultItemAnimator.endChangeAnimation(v8, v4, v9);
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v4);
        v5 = result;
        if (v5 == null) goto L_00f0;
        v5 = v8.mChangesList; // java.util.ArrayList
        // virtual: java.util.ArrayList.remove -> java.lang.Object
        result = java.util.ArrayList.remove(v5, v1);
        v1 = v1 + -1;
        goto L_00c0;
        v1 = v8.mMovesList; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        v1 = v1 + -1;
        if (v1 < 0) goto L_017a;
        v4 = v8.mMovesList; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v4, v1);
        v4 = result;
        v4 = (java.util.ArrayList) v0;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v4);
        v5 = result;
        v5 = v5 + -1;
        if (v5 < 0) goto L_0174;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v4, v5);
        v6 = result;
        v6 = (androidx.recyclerview.widget.DefaultItemAnimator$MoveInfo) v0;
        v7 = v6.holder; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        if (v7 != v9) goto L_016e;
        android.view.View.setTranslationY(v0, v2);
        android.view.View.setTranslationX(v0, v2);
        androidx.recyclerview.widget.DefaultItemAnimator.dispatchMoveFinished(v8, v9);
        // virtual: java.util.ArrayList.remove -> java.lang.Object
        result = java.util.ArrayList.remove(v4, v5);
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v4);
        v7 = result;
        if (v7 == null) goto L_0174;
        v7 = v8.mMovesList; // java.util.ArrayList
        // virtual: java.util.ArrayList.remove -> java.lang.Object
        result = java.util.ArrayList.remove(v7, v1);
        goto L_0174;
        v5 = v5 + -1;
        goto L_0126;
        v1 = v1 + -1;
        goto L_0106;
        v1 = v8.mAdditionsList; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        v1 = v1 + -1;
        if (v1 < 0) goto L_01d2;
        v2 = v8.mAdditionsList; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v1);
        v2 = result;
        v2 = (java.util.ArrayList) v0;
        // virtual: java.util.ArrayList.remove -> boolean
        result = java.util.ArrayList.remove(v2, v9);
        v4 = result;
        if (v4 == null) goto L_01cc;
        android.view.View.setAlpha(v0, v3);
        androidx.recyclerview.widget.DefaultItemAnimator.dispatchAddFinished(v8, v9);
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v2);
        v4 = result;
        if (v4 == null) goto L_01cc;
        v4 = v8.mAdditionsList; // java.util.ArrayList
        // virtual: java.util.ArrayList.remove -> java.lang.Object
        result = java.util.ArrayList.remove(v4, v1);
        v1 = v1 + -1;
        goto L_018a;
        v1 = v8.mRemoveAnimations; // java.util.ArrayList
        // virtual: java.util.ArrayList.remove -> boolean
        result = java.util.ArrayList.remove(v1, v9);
        v1 = v8.mAddAnimations; // java.util.ArrayList
        // virtual: java.util.ArrayList.remove -> boolean
        result = java.util.ArrayList.remove(v1, v9);
        v1 = v8.mChangeAnimations; // java.util.ArrayList
        // virtual: java.util.ArrayList.remove -> boolean
        result = java.util.ArrayList.remove(v1, v9);
        v1 = v8.mMoveAnimations; // java.util.ArrayList
        // virtual: java.util.ArrayList.remove -> boolean
        result = java.util.ArrayList.remove(v1, v9);
        androidx.recyclerview.widget.DefaultItemAnimator.dispatchFinishedWhenDone(v8);
        return;
    }

    public void method_29065() {
        v11 = this;
        v0 = v11.mPendingMoves; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v1 = v0 + -1;
        v2 = 0;
        if (v1 < 0) goto L_0058;
        v3 = v11.mPendingMoves; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v3, v1);
        v3 = result;
        v3 = (androidx.recyclerview.widget.DefaultItemAnimator$MoveInfo) v0;
        v4 = v3.holder; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        v4 = v4.itemView; // android.view.View
        android.view.View.setTranslationY(v4, v2);
        android.view.View.setTranslationX(v4, v2);
        v2 = v3.holder; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        androidx.recyclerview.widget.DefaultItemAnimator.dispatchMoveFinished(v11, v2);
        v2 = v11.mPendingMoves; // java.util.ArrayList
        // virtual: java.util.ArrayList.remove -> java.lang.Object
        result = java.util.ArrayList.remove(v2, v1);
        v1 = v1 + -1;
        goto L_0014;
        v1 = v11.mPendingRemovals; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v0 = result;
        v1 = v0 + -1;
        if (v1 < 0) goto L_0092;
        v3 = v11.mPendingRemovals; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v3, v1);
        v3 = result;
        v3 = (androidx.recyclerview.widget.RecyclerView$ViewHolder) v0;
        androidx.recyclerview.widget.DefaultItemAnimator.dispatchRemoveFinished(v11, v3);
        v4 = v11.mPendingRemovals; // java.util.ArrayList
        // virtual: java.util.ArrayList.remove -> java.lang.Object
        result = java.util.ArrayList.remove(v4, v1);
        v1 = v1 + -1;
        goto L_0068;
        v1 = v11.mPendingAdditions; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v0 = result;
        v1 = v0 + -1;
        v3 = 1.0f; // 0x3f800000
        if (v1 < 0) goto L_00da;
        v4 = v11.mPendingAdditions; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v4, v1);
        v4 = result;
        v4 = (androidx.recyclerview.widget.RecyclerView$ViewHolder) v0;
        v5 = v4.itemView; // android.view.View
        android.view.View.setAlpha(v5, v3);
        androidx.recyclerview.widget.DefaultItemAnimator.dispatchAddFinished(v11, v4);
        v3 = v11.mPendingAdditions; // java.util.ArrayList
        // virtual: java.util.ArrayList.remove -> java.lang.Object
        result = java.util.ArrayList.remove(v3, v1);
        v1 = v1 + -1;
        goto L_00a2;
        v1 = v11.mPendingChanges; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v0 = result;
        v1 = v0 + -1;
        if (v1 < 0) goto L_010a;
        v4 = v11.mPendingChanges; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v4, v1);
        v4 = result;
        v4 = (androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo) v0;
        androidx.recyclerview.widget.DefaultItemAnimator.endChangeAnimationIfNecessary(v11, v4);
        v1 = v1 + -1;
        goto L_00ea;
        v1 = v11.mPendingChanges; // java.util.ArrayList
        java.util.ArrayList.clear(v1);
        // virtual: androidx.recyclerview.widget.DefaultItemAnimator.isRunning -> boolean
        result = androidx.recyclerview.widget.DefaultItemAnimator.isRunning(v11);
        v1 = result;
        if (v1 != null) goto L_0122;
        return;
        v1 = v11.mMovesList; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v1);
        v1 = result;
        v4 = v1 + -1;
        if (v4 < 0) goto L_01a8;
        v5 = v11.mMovesList; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v5, v4);
        v5 = result;
        v5 = (java.util.ArrayList) v0;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v5);
        v0 = result;
        v6 = v0 + -1;
        if (v6 < 0) goto L_01a2;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v5, v6);
        v7 = result;
        v7 = (androidx.recyclerview.widget.DefaultItemAnimator$MoveInfo) v0;
        v8 = v7.holder; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        v9 = v8.itemView; // android.view.View
        android.view.View.setTranslationY(v9, v2);
        android.view.View.setTranslationX(v9, v2);
        v10 = v7.holder; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        androidx.recyclerview.widget.DefaultItemAnimator.dispatchMoveFinished(v11, v10);
        // virtual: java.util.ArrayList.remove -> java.lang.Object
        result = java.util.ArrayList.remove(v5, v6);
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v5);
        v10 = result;
        if (v10 == null) goto L_019c;
        v10 = v11.mMovesList; // java.util.ArrayList
        // virtual: java.util.ArrayList.remove -> boolean
        result = java.util.ArrayList.remove(v10, v5);
        v6 = v6 + -1;
        goto L_0152;
        v4 = v4 + -1;
        goto L_0132;
        v2 = v11.mAdditionsList; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v2);
        v1 = result;
        v2 = v1 + -1;
        if (v2 < 0) goto L_0220;
        v4 = v11.mAdditionsList; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v4, v2);
        v4 = result;
        v4 = (java.util.ArrayList) v0;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v4);
        v0 = result;
        v5 = v0 + -1;
        if (v5 < 0) goto L_021a;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v4, v5);
        v6 = result;
        v6 = (androidx.recyclerview.widget.RecyclerView$ViewHolder) v0;
        v7 = v6.itemView; // android.view.View
        android.view.View.setAlpha(v7, v3);
        androidx.recyclerview.widget.DefaultItemAnimator.dispatchAddFinished(v11, v6);
        // virtual: java.util.ArrayList.remove -> java.lang.Object
        result = java.util.ArrayList.remove(v4, v5);
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v4);
        v8 = result;
        if (v8 == null) goto L_0214;
        v8 = v11.mAdditionsList; // java.util.ArrayList
        // virtual: java.util.ArrayList.remove -> boolean
        result = java.util.ArrayList.remove(v8, v4);
        v5 = v5 + -1;
        goto L_01d8;
        v2 = v2 + -1;
        goto L_01b8;
        v2 = v11.mChangesList; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v2);
        v1 = result;
        v2 = v1 + -1;
        if (v2 < 0) goto L_0288;
        v3 = v11.mChangesList; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v3, v2);
        v3 = result;
        v3 = (java.util.ArrayList) v0;
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v3);
        v0 = result;
        v4 = v0 + -1;
        if (v4 < 0) goto L_0282;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v3, v4);
        v5 = result;
        v5 = (androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo) v0;
        androidx.recyclerview.widget.DefaultItemAnimator.endChangeAnimationIfNecessary(v11, v5);
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v3);
        v5 = result;
        if (v5 == null) goto L_027c;
        v5 = v11.mChangesList; // java.util.ArrayList
        // virtual: java.util.ArrayList.remove -> boolean
        result = java.util.ArrayList.remove(v5, v3);
        v4 = v4 + -1;
        goto L_0250;
        v2 = v2 + -1;
        goto L_0230;
        v2 = v11.mRemoveAnimations; // java.util.ArrayList
        androidx.recyclerview.widget.DefaultItemAnimator.cancelAll(v11, v2);
        v2 = v11.mMoveAnimations; // java.util.ArrayList
        androidx.recyclerview.widget.DefaultItemAnimator.cancelAll(v11, v2);
        v2 = v11.mAddAnimations; // java.util.ArrayList
        androidx.recyclerview.widget.DefaultItemAnimator.cancelAll(v11, v2);
        v2 = v11.mChangeAnimations; // java.util.ArrayList
        androidx.recyclerview.widget.DefaultItemAnimator.cancelAll(v11, v2);
        androidx.recyclerview.widget.DefaultItemAnimator.dispatchAnimationsFinished(v11);
        return;
    }

    public void method_29073() {
        v1 = this;
        v0 = v1.mPendingAdditions; // java.util.ArrayList
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v0);
        v0 = result;
        if (v0 == null) goto L_00ba;
        v0 = v1.mPendingChanges; // java.util.ArrayList
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v0);
        v0 = result;
        if (v0 == null) goto L_00ba;
        v0 = v1.mPendingMoves; // java.util.ArrayList
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v0);
        v0 = result;
        if (v0 == null) goto L_00ba;
        v0 = v1.mPendingRemovals; // java.util.ArrayList
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v0);
        v0 = result;
        if (v0 == null) goto L_00ba;
        v0 = v1.mMoveAnimations; // java.util.ArrayList
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v0);
        v0 = result;
        if (v0 == null) goto L_00ba;
        v0 = v1.mRemoveAnimations; // java.util.ArrayList
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v0);
        v0 = result;
        if (v0 == null) goto L_00ba;
        v0 = v1.mAddAnimations; // java.util.ArrayList
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v0);
        v0 = result;
        if (v0 == null) goto L_00ba;
        v0 = v1.mChangeAnimations; // java.util.ArrayList
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v0);
        v0 = result;
        if (v0 == null) goto L_00ba;
        v0 = v1.mMovesList; // java.util.ArrayList
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v0);
        v0 = result;
        if (v0 == null) goto L_00ba;
        v0 = v1.mAdditionsList; // java.util.ArrayList
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v0);
        v0 = result;
        if (v0 == null) goto L_00ba;
        v0 = v1.mChangesList; // java.util.ArrayList
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v0);
        v0 = result;
        if (v0 != null) goto L_00b6;
        goto L_00ba;
        v0 = 0;
        goto L_00bc;
        v0 = 1;
        return v0;
    }

    public void method_29075() {
        v15 = this;
        v0 = v15.mPendingRemovals; // java.util.ArrayList
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v0);
        v0 = result;
        v0 = v0 ^ 1;
        v1 = v15.mPendingMoves; // java.util.ArrayList
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v1);
        v1 = result;
        v1 = v1 ^ 1;
        v2 = v15.mPendingChanges; // java.util.ArrayList
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v2);
        v2 = result;
        v2 = v2 ^ 1;
        v3 = v15.mPendingAdditions; // java.util.ArrayList
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v3);
        v3 = result;
        v3 = v3 ^ 1;
        if (v0 != null) goto L_0056;
        if (v1 != null) goto L_0056;
        if (v3 != null) goto L_0056;
        if (v2 != null) goto L_0056;
        return;
        v4 = v15.mPendingRemovals; // java.util.ArrayList
        // virtual: java.util.ArrayList.iterator -> java.util.Iterator
        result = java.util.ArrayList.iterator(v4);
        v4 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v4);
        v5 = result;
        if (v5 == null) goto L_0082;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v4);
        v5 = result;
        v5 = (androidx.recyclerview.widget.RecyclerView$ViewHolder) v0;
        androidx.recyclerview.widget.DefaultItemAnimator.animateRemoveImpl(v15, v5);
        goto L_0062;
        v4 = v15.mPendingRemovals; // java.util.ArrayList
        java.util.ArrayList.clear(v4);
        v4 = 0;
        if (v1 == null) goto L_00f2;
        v5 = new java.util.ArrayList();
        v5 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v5);
        v6 = v15.mPendingMoves; // java.util.ArrayList
        // virtual: java.util.ArrayList.addAll -> boolean
        result = java.util.ArrayList.addAll(v5, v6);
        v6 = v15.mMovesList; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v6, v5);
        v6 = v15.mPendingMoves; // java.util.ArrayList
        java.util.ArrayList.clear(v6);
        v6 = new androidx.recyclerview.widget.DefaultItemAnimator$1();
        v6 = /* new androidx.recyclerview.widget.DefaultItemAnimator$1(v15, v5); */ androidx.recyclerview.widget.DefaultItemAnimator$1.<init>(v6, v15, v5);
        if (v0 == null) goto L_00ec;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v5, v4);
        v7 = result;
        v7 = (androidx.recyclerview.widget.DefaultItemAnimator$MoveInfo) v0;
        v7 = v7.holder; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        v7 = v7.itemView; // android.view.View
        // virtual: androidx.recyclerview.widget.DefaultItemAnimator.getRemoveDuration -> long
        result = androidx.recyclerview.widget.DefaultItemAnimator.getRemoveDuration(v15);
        v8 = result;
        androidx.core.view.ViewCompat.postOnAnimationDelayed(v7, v6, v8, v9);
        goto L_00f2;
        java.lang.Runnable.run(v6);
        if (v2 == null) goto L_0156;
        v5 = new java.util.ArrayList();
        v5 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v5);
        v6 = v15.mPendingChanges; // java.util.ArrayList
        // virtual: java.util.ArrayList.addAll -> boolean
        result = java.util.ArrayList.addAll(v5, v6);
        v6 = v15.mChangesList; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v6, v5);
        v6 = v15.mPendingChanges; // java.util.ArrayList
        java.util.ArrayList.clear(v6);
        v6 = new androidx.recyclerview.widget.DefaultItemAnimator$2();
        v6 = /* new androidx.recyclerview.widget.DefaultItemAnimator$2(v15, v5); */ androidx.recyclerview.widget.DefaultItemAnimator$2.<init>(v6, v15, v5);
        if (v0 == null) goto L_0150;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v5, v4);
        v7 = result;
        v7 = (androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo) v0;
        v7 = v7.oldHolder; // androidx.recyclerview.widget.RecyclerView$ViewHolder
        v8 = v7.itemView; // android.view.View
        // virtual: androidx.recyclerview.widget.DefaultItemAnimator.getRemoveDuration -> long
        result = androidx.recyclerview.widget.DefaultItemAnimator.getRemoveDuration(v15);
        v9 = result;
        androidx.core.view.ViewCompat.postOnAnimationDelayed(v8, v6, v9, v10);
        goto L_0156;
        java.lang.Runnable.run(v6);
        if (v3 == null) goto L_01f2;
        v5 = new java.util.ArrayList();
        v5 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v5);
        v6 = v15.mPendingAdditions; // java.util.ArrayList
        // virtual: java.util.ArrayList.addAll -> boolean
        result = java.util.ArrayList.addAll(v5, v6);
        v6 = v15.mAdditionsList; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v6, v5);
        v6 = v15.mPendingAdditions; // java.util.ArrayList
        java.util.ArrayList.clear(v6);
        v6 = new androidx.recyclerview.widget.DefaultItemAnimator$3();
        v6 = /* new androidx.recyclerview.widget.DefaultItemAnimator$3(v15, v5); */ androidx.recyclerview.widget.DefaultItemAnimator$3.<init>(v6, v15, v5);
        if (v0 != null) goto L_01a2;
        if (v1 != null) goto L_01a2;
        if (v2 == null) goto L_019a;
        goto L_01a2;
        java.lang.Runnable.run(v6);
        goto L_01f2;
        v7 = 0L;
        if (v0 == null) goto L_01b4;
        // virtual: androidx.recyclerview.widget.DefaultItemAnimator.getRemoveDuration -> long
        result = androidx.recyclerview.widget.DefaultItemAnimator.getRemoveDuration(v15);
        v9 = result;
        goto L_01b6;
        v9 = v7;
        if (v1 == null) goto L_01c4;
        // virtual: androidx.recyclerview.widget.DefaultItemAnimator.getMoveDuration -> long
        result = androidx.recyclerview.widget.DefaultItemAnimator.getMoveDuration(v15);
        v11 = result;
        goto L_01c6;
        v11 = v7;
        if (v2 == null) goto L_01d2;
        // virtual: androidx.recyclerview.widget.DefaultItemAnimator.getChangeDuration -> long
        result = androidx.recyclerview.widget.DefaultItemAnimator.getChangeDuration(v15);
        v7 = result;
        // static: java.lang.Math.max -> long
        result = java.lang.Math.max(v11, v12, v7, v8);
        v13 = result;
        v13 += v9;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v5, v4);
        v4 = result;
        v4 = (androidx.recyclerview.widget.RecyclerView$ViewHolder) v0;
        v4 = v4.itemView; // android.view.View
        androidx.core.view.ViewCompat.postOnAnimationDelayed(v4, v6, v13, v14);
        return;
    }

}
