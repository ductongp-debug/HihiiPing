package androidx.core.widget;

// Decompiled from: Landroidx/core/widget/ContentLoadingProgressBar;
public class ContentLoadingProgressBar extends android.widget.ProgressBar {

    // --- Static Fields ---
    private static final int MIN_DELAY;
    private static final int MIN_SHOW_TIME;

    // --- Instance Fields ---
    private final java.lang.Runnable mDelayedHide;
    private final java.lang.Runnable mDelayedShow;
     boolean mDismissed;
     boolean mPostedHide;
     boolean mPostedShow;
     long mStartTime;

    public void ContentLoadingProgressBar(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new androidx.core.widget.ContentLoadingProgressBar(v2, v0); */ androidx.core.widget.ContentLoadingProgressBar.<init>(v1, v2, v0);
        return;
    }

    public void ContentLoadingProgressBar(android.content.Context p0, android.util.AttributeSet p1) {
        v3 = this;
        v4 = p0;
        v5 = p1;
        v0 = 0;
        v3 = /* new android.widget.ProgressBar(v4, v5, v0); */ android.widget.ProgressBar.<init>(v3, v4, v5, v0);
        v1 = -1L;
        v3.mStartTime = v1; // long
        v3.mPostedHide = v0; // boolean
        v3.mPostedShow = v0; // boolean
        v3.mDismissed = v0; // boolean
        v0 = new androidx.core.widget.ContentLoadingProgressBar$1();
        v0 = /* new androidx.core.widget.ContentLoadingProgressBar$1(v3); */ androidx.core.widget.ContentLoadingProgressBar$1.<init>(v0, v3);
        v3.mDelayedHide = v0; // java.lang.Runnable
        v0 = new androidx.core.widget.ContentLoadingProgressBar$2();
        v0 = /* new androidx.core.widget.ContentLoadingProgressBar$2(v3); */ androidx.core.widget.ContentLoadingProgressBar$2.<init>(v0, v3);
        v3.mDelayedShow = v0; // java.lang.Runnable
        return;
    }

    private void removeCallbacks() {
        v1 = this;
        v0 = v1.mDelayedHide; // java.lang.Runnable
        // virtual: androidx.core.widget.ContentLoadingProgressBar.removeCallbacks -> boolean
        result = androidx.core.widget.ContentLoadingProgressBar.removeCallbacks(v1, v0);
        v0 = v1.mDelayedShow; // java.lang.Runnable
        // virtual: androidx.core.widget.ContentLoadingProgressBar.removeCallbacks -> boolean
        result = androidx.core.widget.ContentLoadingProgressBar.removeCallbacks(v1, v0);
        return;
    }

    public java.lang.Object remove(java.lang.Object p0) {
        v10 = this;
        synchronized (v10) {
        v0 = 1;
        v10.mDismissed = v0; // boolean
        v1 = v10.mDelayedShow; // java.lang.Runnable
        // virtual: androidx.core.widget.ContentLoadingProgressBar.removeCallbacks -> boolean
        result = androidx.core.widget.ContentLoadingProgressBar.removeCallbacks(v10, v1);
        v1 = 0;
        v10.mPostedShow = v1; // boolean
        // static: java.lang.System.currentTimeMillis -> long
        result = java.lang.System.currentTimeMillis();
        v1 = result;
        v3 = v10.mStartTime; // long
        v1 -= v3;
        v5 = 500L;
        v7 = cmp-long(v1, v5);
        if (v7 >= 0) goto L_005e;
        v7 = -1L;
        v9 = cmp-long(v3, v7);
        if (v9 != null) goto L_0044;
        goto L_005e;
        v3 = v10.mPostedHide; // boolean
        if (v3 != null) goto L_0068;
        v3 = v10.mDelayedHide; // java.lang.Runnable
        v5 -= v1;
        // virtual: androidx.core.widget.ContentLoadingProgressBar.postDelayed -> boolean
        result = androidx.core.widget.ContentLoadingProgressBar.postDelayed(v10, v3, v5, v6);
        v10.mPostedHide = v0; // boolean
        goto L_0068;
        v0 = 8;
        androidx.core.widget.ContentLoadingProgressBar.setVisibility(v10, v0);
        } // end synchronized v10
        return;
        v0 = exception;
        } // end synchronized v10
        throw v0;
    }

    public void ContentLoadingProgressBar() {
        v0 = this;
        android.widget.ProgressBar.onAttachedToWindow(v0);
        androidx.core.widget.ContentLoadingProgressBar.removeCallbacks(v0);
        return;
    }

    public boolean add(java.lang.Object p0) {
        v0 = this;
        android.widget.ProgressBar.onDetachedFromWindow(v0);
        androidx.core.widget.ContentLoadingProgressBar.removeCallbacks(v0);
        return;
    }

    public void clear() {
        v3 = this;
        synchronized (v3) {
        v0 = -1L;
        v3.mStartTime = v0; // long
        v0 = 0;
        v3.mDismissed = v0; // boolean
        v1 = v3.mDelayedHide; // java.lang.Runnable
        // virtual: androidx.core.widget.ContentLoadingProgressBar.removeCallbacks -> boolean
        result = androidx.core.widget.ContentLoadingProgressBar.removeCallbacks(v3, v1);
        v3.mPostedHide = v0; // boolean
        v0 = v3.mPostedShow; // boolean
        if (v0 != null) goto L_003e;
        v0 = v3.mDelayedShow; // java.lang.Runnable
        v1 = 500L;
        // virtual: androidx.core.widget.ContentLoadingProgressBar.postDelayed -> boolean
        result = androidx.core.widget.ContentLoadingProgressBar.postDelayed(v3, v0, v1, v2);
        v0 = 1;
        v3.mPostedShow = v0; // boolean
        } // end synchronized v3
        return;
        v0 = exception;
        } // end synchronized v3
        throw v0;
    }

}
