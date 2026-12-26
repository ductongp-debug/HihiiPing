package androidx.core.view;

// Decompiled from: Landroidx/core/view/VelocityTrackerCompat;
public final class VelocityTrackerCompat {


    private void VelocityTrackerCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static float getXVelocity(android.view.VelocityTracker p0, int p1) {
        v1 = p0;
        v2 = p1;
        // virtual: android.view.VelocityTracker.getXVelocity -> float
        result = android.view.VelocityTracker.getXVelocity(v1, v2);
        v0 = result;
        return v0;
    }

    public static float getYVelocity(android.view.VelocityTracker p0, int p1) {
        v1 = p0;
        v2 = p1;
        // virtual: android.view.VelocityTracker.getYVelocity -> float
        result = android.view.VelocityTracker.getYVelocity(v1, v2);
        v0 = result;
        return v0;
    }

}
