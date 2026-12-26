package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/AppCompatRatingBar;
public class AppCompatRatingBar extends android.widget.RatingBar {


    // --- Instance Fields ---
    private final androidx.appcompat.widget.AppCompatProgressBarHelper mAppCompatProgressBarHelper;

    public void AppCompatRatingBar(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new androidx.appcompat.widget.AppCompatRatingBar(v2, v0); */ androidx.appcompat.widget.AppCompatRatingBar.<init>(v1, v2, v0);
        return;
    }

    public void AppCompatRatingBar(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = androidx.appcompat.R$attr.ratingBarStyle; // static int
        v1 = /* new androidx.appcompat.widget.AppCompatRatingBar(v2, v3, v0); */ androidx.appcompat.widget.AppCompatRatingBar.<init>(v1, v2, v3, v0);
        return;
    }

    public void AppCompatRatingBar(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v1 = /* new android.widget.RatingBar(v2, v3, v4); */ android.widget.RatingBar.<init>(v1, v2, v3, v4);
        v0 = new androidx.appcompat.widget.AppCompatProgressBarHelper();
        v0 = /* new androidx.appcompat.widget.AppCompatProgressBarHelper(v1); */ androidx.appcompat.widget.AppCompatProgressBarHelper.<init>(v0, v1);
        v1.mAppCompatProgressBarHelper = v0; // androidx.appcompat.widget.AppCompatProgressBarHelper
        androidx.appcompat.widget.AppCompatProgressBarHelper.loadFromAttributes(v0, v3, v4);
        return;
    }

    protected java.util.List getFragments() {
        v4 = this;
        v5 = v11;
        v6 = v12;
        synchronized (v4) {
        android.widget.RatingBar.onMeasure(v4, v5, v6);
        v0 = v4.mAppCompatProgressBarHelper; // androidx.appcompat.widget.AppCompatProgressBarHelper
        // virtual: androidx.appcompat.widget.AppCompatProgressBarHelper.getSampleTime -> android.graphics.Bitmap
        result = androidx.appcompat.widget.AppCompatProgressBarHelper.getSampleTime(v0);
        v0 = result;
        if (v0 == null) goto L_0050;
        // virtual: android.graphics.Bitmap.getWidth -> int
        result = android.graphics.Bitmap.getWidth(v0);
        v1 = result;
        // virtual: androidx.appcompat.widget.AppCompatRatingBar.getNumStars -> int
        result = androidx.appcompat.widget.AppCompatRatingBar.getNumStars(v4);
        v2 = result;
        v1 = v1 * v2;
        v2 = 0;
        // static: android.view.View.resolveSizeAndState -> int
        result = android.view.View.resolveSizeAndState(v1, v5, v2);
        v2 = result;
        // virtual: androidx.appcompat.widget.AppCompatRatingBar.getMeasuredHeight -> int
        result = androidx.appcompat.widget.AppCompatRatingBar.getMeasuredHeight(v4);
        v3 = result;
        androidx.appcompat.widget.AppCompatRatingBar.setMeasuredDimension(v4, v2, v3);
        } // end synchronized v4
        return;
        v5 = exception;
        } // end synchronized v4
        throw v5;
    }

}
