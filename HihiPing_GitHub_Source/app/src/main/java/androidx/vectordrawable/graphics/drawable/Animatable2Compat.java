package androidx.vectordrawable.graphics.drawable;

// Decompiled from: Landroidx/vectordrawable/graphics/drawable/Animatable2Compat;
public interface Animatable2Compat extends android.graphics.drawable.Animatable {


    public abstract void clearAnimationCallbacks();

    public abstract void registerAnimationCallback(androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback p0);

    public abstract boolean unregisterAnimationCallback(androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback p0);

}
