package androidx.core.app;

// Decompiled from: Landroidx/core/app/ActivityOptionsCompat;
public class ActivityOptionsCompat {

    // --- Static Fields ---
    public static java.lang.String EXTRA_USAGE_TIME_REPORT;
    public static java.lang.String EXTRA_USAGE_TIME_REPORT_PACKAGES;

    static {
        v0 = "android.activity.usage_time";
        androidx.core.app.ActivityOptionsCompat.EXTRA_USAGE_TIME_REPORT = v0; // static java.lang.String
        v0 = "android.usage_time_packages";
        androidx.core.app.ActivityOptionsCompat.EXTRA_USAGE_TIME_REPORT_PACKAGES = v0; // static java.lang.String
        return;
    }

    protected void ActivityOptionsCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static androidx.core.app.ActivityOptionsCompat makeBasic() {
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 < v1) goto L_0020;
        v0 = new androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl();
        // static: android.app.ActivityOptions.makeBasic -> android.app.ActivityOptions
        result = android.app.ActivityOptions.makeBasic();
        v1 = result;
        v0 = /* new androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl(v1); */ androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl.<init>(v0, v1);
        return v0;
        v0 = new androidx.core.app.ActivityOptionsCompat();
        v0 = /* new androidx.core.app.ActivityOptionsCompat(); */ androidx.core.app.ActivityOptionsCompat.<init>(v0);
        return v0;
    }

    public static androidx.core.app.ActivityOptionsCompat makeClipRevealAnimation(android.view.View p0, int p1, int p2, int p3, int p4) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v6 = p4;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 < v1) goto L_0034;
        v0 = new androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl();
        // static: android.app.ActivityOptions.makeClipRevealAnimation -> android.app.ActivityOptions
        result = android.app.ActivityOptions.makeClipRevealAnimation(v2, v3, v4, v5, v6);
        v1 = result;
        v0 = /* new androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl(v1); */ androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl.<init>(v0, v1);
        return v0;
        v0 = new androidx.core.app.ActivityOptionsCompat();
        v0 = /* new androidx.core.app.ActivityOptionsCompat(); */ androidx.core.app.ActivityOptionsCompat.<init>(v0);
        return v0;
    }

    public static androidx.core.app.ActivityOptionsCompat makeCustomAnimation(android.content.Context p0, int p1, int p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_002c;
        v0 = new androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl();
        // static: android.app.ActivityOptions.makeCustomAnimation -> android.app.ActivityOptions
        result = android.app.ActivityOptions.makeCustomAnimation(v2, v3, v4);
        v1 = result;
        v0 = /* new androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl(v1); */ androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl.<init>(v0, v1);
        return v0;
        v0 = new androidx.core.app.ActivityOptionsCompat();
        v0 = /* new androidx.core.app.ActivityOptionsCompat(); */ androidx.core.app.ActivityOptionsCompat.<init>(v0);
        return v0;
    }

    public static androidx.core.app.ActivityOptionsCompat makeScaleUpAnimation(android.view.View p0, int p1, int p2, int p3, int p4) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v6 = p4;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_0034;
        v0 = new androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl();
        // static: android.app.ActivityOptions.makeScaleUpAnimation -> android.app.ActivityOptions
        result = android.app.ActivityOptions.makeScaleUpAnimation(v2, v3, v4, v5, v6);
        v1 = result;
        v0 = /* new androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl(v1); */ androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl.<init>(v0, v1);
        return v0;
        v0 = new androidx.core.app.ActivityOptionsCompat();
        v0 = /* new androidx.core.app.ActivityOptionsCompat(); */ androidx.core.app.ActivityOptionsCompat.<init>(v0);
        return v0;
    }

    public static androidx.core.app.ActivityOptionsCompat makeSceneTransitionAnimation(android.app.Activity p0, android.view.View p1, java.lang.String p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_002c;
        v0 = new androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl();
        // static: android.app.ActivityOptions.makeSceneTransitionAnimation -> android.app.ActivityOptions
        result = android.app.ActivityOptions.makeSceneTransitionAnimation(v2, v3, v4);
        v1 = result;
        v0 = /* new androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl(v1); */ androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl.<init>(v0, v1);
        return v0;
        v0 = new androidx.core.app.ActivityOptionsCompat();
        v0 = /* new androidx.core.app.ActivityOptionsCompat(); */ androidx.core.app.ActivityOptionsCompat.<init>(v0);
        return v0;
    }

    public static androidx.core.app.ActivityOptionsCompat makeSceneTransitionAnimation(android.app.Activity p0, androidx.core.util.Pair[] p1) {
        v4 = p0;
        v5 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_005e;
        v0 = 0;
        if (v5 == null) goto L_004a;
        v1 = v5.length;
        v0 = new android.util.Pair[v1];
        v1 = 0;
        v2 = v5.length;
        if (v1 >= v2) goto L_004a;
        v2 = v0[v5];
        v2 = v2.first; // java.lang.Object
        v3 = v0[v5];
        v3 = v3.second; // java.lang.Object
        // static: android.util.Pair.create -> android.util.Pair
        result = android.util.Pair.create(v2, v3);
        v2 = result;
        v0[v0] = v2;
        v1 = v1 + 1;
        goto L_0022;
        v1 = new androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl();
        // static: android.app.ActivityOptions.makeSceneTransitionAnimation -> android.app.ActivityOptions
        result = android.app.ActivityOptions.makeSceneTransitionAnimation(v4, v0);
        v2 = result;
        v1 = /* new androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl(v2); */ androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl.<init>(v1, v2);
        return v1;
        v0 = new androidx.core.app.ActivityOptionsCompat();
        v0 = /* new androidx.core.app.ActivityOptionsCompat(); */ androidx.core.app.ActivityOptionsCompat.<init>(v0);
        return v0;
    }

    public static androidx.core.app.ActivityOptionsCompat makeTaskLaunchBehind() {
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0020;
        v0 = new androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl();
        // static: android.app.ActivityOptions.makeTaskLaunchBehind -> android.app.ActivityOptions
        result = android.app.ActivityOptions.makeTaskLaunchBehind();
        v1 = result;
        v0 = /* new androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl(v1); */ androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl.<init>(v0, v1);
        return v0;
        v0 = new androidx.core.app.ActivityOptionsCompat();
        v0 = /* new androidx.core.app.ActivityOptionsCompat(); */ androidx.core.app.ActivityOptionsCompat.<init>(v0);
        return v0;
    }

    public static androidx.core.app.ActivityOptionsCompat makeThumbnailScaleUpAnimation(android.view.View p0, android.graphics.Bitmap p1, int p2, int p3) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_0030;
        v0 = new androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl();
        // static: android.app.ActivityOptions.makeThumbnailScaleUpAnimation -> android.app.ActivityOptions
        result = android.app.ActivityOptions.makeThumbnailScaleUpAnimation(v2, v3, v4, v5);
        v1 = result;
        v0 = /* new androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl(v1); */ androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl.<init>(v0, v1);
        return v0;
        v0 = new androidx.core.app.ActivityOptionsCompat();
        v0 = /* new androidx.core.app.ActivityOptionsCompat(); */ androidx.core.app.ActivityOptionsCompat.<init>(v0);
        return v0;
    }

    public androidx.viewpager.widget.PagerAdapter getAdapter() {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public int getDescendantFocusability() {
        v0 = this;
        v1 = v6;
        return;
    }

    public int[] getDrawableState() {
        v0 = this;
        v1 = v6;
        return v0;
    }

    public int getHeight() {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public int getId() {
        v0 = this;
        v1 = v6;
        return;
    }

}

// --- Inner/Anonymous class: ActivityOptionsCompat$ActivityOptionsCompatImpl ---
// Decompiled from: Landroidx/core/app/ActivityOptionsCompat$ActivityOptionsCompatImpl;
 class ActivityOptionsCompat$ActivityOptionsCompatImpl extends androidx.core.app.ActivityOptionsCompat {


    // --- Instance Fields ---
    private final android.app.ActivityOptions mActivityOptions;

     void ActivityOptionsCompatImpl(android.app.ActivityOptions p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new androidx.core.app.ActivityOptionsCompat(); */ androidx.core.app.ActivityOptionsCompat.<init>(v0);
        v0.mActivityOptions = v1; // android.app.ActivityOptions
        return;
    }

    public boolean checkLayoutParams(android.view.ViewGroup$LayoutParams p0) {
        v2 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 24;
        if (v0 >= v1) goto L_0014;
        v0 = 0;
        return v0;
        v0 = v2.mActivityOptions; // android.app.ActivityOptions
        // virtual: android.app.ActivityOptions.getLaunchBounds -> android.graphics.Rect
        result = android.app.ActivityOptions.getLaunchBounds(v0);
        v0 = result;
        return v0;
    }

    public void clearOnPageChangeListeners() {
        v2 = this;
        v3 = v8;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 23;
        if (v0 < v1) goto L_001e;
        v0 = v2.mActivityOptions; // android.app.ActivityOptions
        android.app.ActivityOptions.requestUsageTimeReport(v0, v3);
        return;
    }

    public void completeScroll(boolean p0) {
        v2 = this;
        v3 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 24;
        if (v0 >= v1) goto L_0016;
        return v2;
        v0 = new androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl();
        v1 = v2.mActivityOptions; // android.app.ActivityOptions
        // virtual: android.app.ActivityOptions.setLaunchBounds -> android.app.ActivityOptions
        result = android.app.ActivityOptions.setLaunchBounds(v1, v3);
        v1 = result;
        v0 = /* new androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl(v1); */ androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl.<init>(v0, v1);
        return v0;
    }

    public void computeScroll() {
        v1 = this;
        v0 = v1.mActivityOptions; // android.app.ActivityOptions
        // virtual: android.app.ActivityOptions.toBundle -> android.os.Bundle
        result = android.app.ActivityOptions.toBundle(v0);
        v0 = result;
        return v0;
    }

    public void dataSetChanged() {
        v3 = this;
        v4 = v9;
        v0 = (v4 instanceof androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl) ? 1 : 0;
        if (v0 == null) goto L_0024;
        v0 = v4;
        v0 = (androidx.core.app.ActivityOptionsCompat$ActivityOptionsCompatImpl) v0;
        v1 = v3.mActivityOptions; // android.app.ActivityOptions
        v2 = v0.mActivityOptions; // android.app.ActivityOptions
        android.app.ActivityOptions.update(v1, v2);
        return;
    }

}
