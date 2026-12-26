package androidx.transition;

// Decompiled from: Landroidx/transition/AutoTransition;
public class AutoTransition extends androidx.transition.TransitionSet {


    public void AutoTransition() {
        v0 = this;
        v0 = /* new androidx.transition.TransitionSet(); */ androidx.transition.TransitionSet.<init>(v0);
        androidx.transition.AutoTransition.init(v0);
        return;
    }

    public void AutoTransition(android.content.Context p0, android.util.AttributeSet p1) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v0 = /* new androidx.transition.TransitionSet(v1, v2); */ androidx.transition.TransitionSet.<init>(v0, v1, v2);
        androidx.transition.AutoTransition.init(v0);
        return;
    }

    private void init() {
        v3 = this;
        v0 = 1;
        // virtual: androidx.transition.AutoTransition.setOrdering -> androidx.transition.TransitionSet
        result = androidx.transition.AutoTransition.setOrdering(v3, v0);
        v1 = new androidx.transition.Fade();
        v2 = 2;
        v1 = /* new androidx.transition.Fade(v2); */ androidx.transition.Fade.<init>(v1, v2);
        // virtual: androidx.transition.AutoTransition.addTransition -> androidx.transition.TransitionSet
        result = androidx.transition.AutoTransition.addTransition(v3, v1);
        v1 = result;
        v2 = new androidx.transition.ChangeBounds();
        v2 = /* new androidx.transition.ChangeBounds(); */ androidx.transition.ChangeBounds.<init>(v2);
        // virtual: androidx.transition.TransitionSet.addTransition -> androidx.transition.TransitionSet
        result = androidx.transition.TransitionSet.addTransition(v1, v2);
        v1 = result;
        v2 = new androidx.transition.Fade();
        v2 = /* new androidx.transition.Fade(v0); */ androidx.transition.Fade.<init>(v2, v0);
        // virtual: androidx.transition.TransitionSet.addTransition -> androidx.transition.TransitionSet
        result = androidx.transition.TransitionSet.addTransition(v1, v2);
        return;
    }

}
