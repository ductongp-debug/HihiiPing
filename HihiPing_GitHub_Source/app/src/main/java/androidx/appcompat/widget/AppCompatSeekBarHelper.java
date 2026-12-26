package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/AppCompatSeekBarHelper;
 class AppCompatSeekBarHelper extends androidx.appcompat.widget.AppCompatProgressBarHelper {


    // --- Instance Fields ---
    private boolean mHasTickMarkTint;
    private boolean mHasTickMarkTintMode;
    private android.graphics.drawable.Drawable mTickMark;
    private android.content.res.ColorStateList mTickMarkTintList;
    private android.graphics.PorterDuff$Mode mTickMarkTintMode;
    private final android.widget.SeekBar mView;

     void AppCompatSeekBarHelper(android.widget.SeekBar p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new androidx.appcompat.widget.AppCompatProgressBarHelper(v2); */ androidx.appcompat.widget.AppCompatProgressBarHelper.<init>(v1, v2);
        v0 = 0;
        v1.mTickMarkTintList = v0; // android.content.res.ColorStateList
        v1.mTickMarkTintMode = v0; // android.graphics.PorterDuff$Mode
        v0 = 0;
        v1.mHasTickMarkTint = v0; // boolean
        v1.mHasTickMarkTintMode = v0; // boolean
        v1.mView = v2; // android.widget.SeekBar
        return;
    }

    private void applyTickMarkTint() {
        v2 = this;
        v0 = v2.mTickMark; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_007e;
        v1 = v2.mHasTickMarkTint; // boolean
        if (v1 != null) goto L_001c;
        v1 = v2.mHasTickMarkTintMode; // boolean
        if (v1 == null) goto L_007e;
        // virtual: android.graphics.drawable.Drawable.mutate -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.Drawable.mutate(v0);
        v0 = result;
        // static: androidx.core.graphics.drawable.DrawableCompat.wrap -> android.graphics.drawable.Drawable
        result = androidx.core.graphics.drawable.DrawableCompat.wrap(v0);
        v0 = result;
        v2.mTickMark = v0; // android.graphics.drawable.Drawable
        v1 = v2.mHasTickMarkTint; // boolean
        if (v1 == null) goto L_0042;
        v1 = v2.mTickMarkTintList; // android.content.res.ColorStateList
        androidx.core.graphics.drawable.DrawableCompat.setTintList(v0, v1);
        v0 = v2.mHasTickMarkTintMode; // boolean
        if (v0 == null) goto L_0058;
        v0 = v2.mTickMark; // android.graphics.drawable.Drawable
        v1 = v2.mTickMarkTintMode; // android.graphics.PorterDuff$Mode
        androidx.core.graphics.drawable.DrawableCompat.setTintMode(v0, v1);
        v0 = v2.mTickMark; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.isStateful -> boolean
        result = android.graphics.drawable.Drawable.isStateful(v0);
        v0 = result;
        if (v0 == null) goto L_007e;
        v0 = v2.mTickMark; // android.graphics.drawable.Drawable
        v1 = v2.mView; // android.widget.SeekBar
        // virtual: android.widget.SeekBar.getDrawableState -> int[]
        result = android.widget.SeekBar.getDrawableState(v1);
        v1 = result;
        // virtual: android.graphics.drawable.Drawable.setState -> boolean
        result = android.graphics.drawable.Drawable.setState(v0, v1);
        return;
    }

     android.os.Parcelable saveState() {
        v9 = this;
        v10 = v15;
        v0 = v9.mTickMark; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_00dc;
        v0 = v9.mView; // android.widget.SeekBar
        // virtual: android.widget.SeekBar.getMax -> int
        result = android.widget.SeekBar.getMax(v0);
        v0 = result;
        v1 = 1;
        if (v0 <= v1) goto L_00dc;
        v2 = v9.mTickMark; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getIntrinsicWidth -> int
        result = android.graphics.drawable.Drawable.getIntrinsicWidth(v2);
        v2 = result;
        v3 = v9.mTickMark; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getIntrinsicHeight -> int
        result = android.graphics.drawable.Drawable.getIntrinsicHeight(v3);
        v3 = result;
        if (v2 < 0) goto L_0044;
        v4 = v2 / 2;
        goto L_0046;
        v4 = 1;
        if (v3 < 0) goto L_004e;
        v1 = v3 / 2;
        v5 = v9.mTickMark; // android.graphics.drawable.Drawable
        v6 = -v4;
        v7 = -v1;
        android.graphics.drawable.Drawable.setBounds(v5, v6, v7, v4, v1);
        v5 = v9.mView; // android.widget.SeekBar
        // virtual: android.widget.SeekBar.getWidth -> int
        result = android.widget.SeekBar.getWidth(v5);
        v5 = result;
        v6 = v9.mView; // android.widget.SeekBar
        // virtual: android.widget.SeekBar.getPaddingLeft -> int
        result = android.widget.SeekBar.getPaddingLeft(v6);
        v6 = result;
        v5 -= v6;
        v6 = v9.mView; // android.widget.SeekBar
        // virtual: android.widget.SeekBar.getPaddingRight -> int
        result = android.widget.SeekBar.getPaddingRight(v6);
        v6 = result;
        v5 -= v6;
        v5 = (float) v5;
        v6 = (float) v0;
        v5 /= v6;
        // virtual: android.graphics.Canvas.save -> int
        result = android.graphics.Canvas.save(v10);
        v6 = result;
        v7 = v9.mView; // android.widget.SeekBar
        // virtual: android.widget.SeekBar.getPaddingLeft -> int
        result = android.widget.SeekBar.getPaddingLeft(v7);
        v7 = result;
        v7 = (float) v7;
        v8 = v9.mView; // android.widget.SeekBar
        // virtual: android.widget.SeekBar.getHeight -> int
        result = android.widget.SeekBar.getHeight(v8);
        v8 = result;
        v8 = v8 / 2;
        v8 = (float) v8;
        android.graphics.Canvas.translate(v10, v7, v8);
        v7 = 0;
        if (v7 > v0) goto L_00d6;
        v8 = v9.mTickMark; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.draw(v8, v10);
        v8 = 0;
        android.graphics.Canvas.translate(v10, v5, v8);
        v7 = v7 + 1;
        goto L_00ba;
        android.graphics.Canvas.restoreToCount(v10, v6);
        return;
    }

     void setPrimaryItem(android.view.ViewGroup p0, int p1, java.lang.Object p2) {
        v2 = this;
        v0 = v2.mTickMark; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_003a;
        // virtual: android.graphics.drawable.Drawable.isStateful -> boolean
        result = android.graphics.drawable.Drawable.isStateful(v0);
        v1 = result;
        if (v1 == null) goto L_003a;
        v1 = v2.mView; // android.widget.SeekBar
        // virtual: android.widget.SeekBar.getDrawableState -> int[]
        result = android.widget.SeekBar.getDrawableState(v1);
        v1 = result;
        // virtual: android.graphics.drawable.Drawable.setState -> boolean
        result = android.graphics.drawable.Drawable.setState(v0, v1);
        v1 = result;
        if (v1 == null) goto L_003a;
        v1 = v2.mView; // android.widget.SeekBar
        android.widget.SeekBar.invalidateDrawable(v1, v0);
        return;
    }

     void startUpdate(android.view.ViewGroup p0) {
        v1 = this;
        v0 = v1.mTickMark; // android.graphics.drawable.Drawable
        return v0;
    }

     void AppCompatSeekBarHelper() {
        v1 = this;
        v0 = v1.mTickMarkTintList; // android.content.res.ColorStateList
        return v0;
    }

     androidx.fragment.app.FragmentState createFromParcel(android.os.Parcel p0) {
        v1 = this;
        v0 = v1.mTickMarkTintMode; // android.graphics.PorterDuff$Mode
        return v0;
    }

     java.lang.Object createFromParcel(android.os.Parcel p0) {
        v1 = this;
        v0 = v1.mTickMark; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0012;
        android.graphics.drawable.Drawable.jumpToCurrentState(v0);
        return;
    }

     androidx.fragment.app.FragmentState[] newArray(int p0) {
        v6 = this;
        v7 = p0;
        v8 = v14;
        androidx.appcompat.widget.AppCompatProgressBarHelper.loadFromAttributes(v6, v7, v8);
        v0 = v6.mView; // android.widget.SeekBar
        // virtual: android.widget.SeekBar.getContext -> android.content.Context
        result = android.widget.SeekBar.getContext(v0);
        v0 = result;
        v1 = androidx.appcompat.R$styleable.AppCompatSeekBar; // static int[]
        v2 = 0;
        // static: androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes -> androidx.appcompat.widget.TintTypedArray
        result = androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(v0, v7, v1, v8, v2);
        v0 = result;
        v1 = androidx.appcompat.R$styleable.AppCompatSeekBar_android_thumb; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDrawableIfKnown -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.TintTypedArray.getDrawableIfKnown(v0, v1);
        v1 = result;
        if (v1 == null) goto L_0046;
        v2 = v6.mView; // android.widget.SeekBar
        android.widget.SeekBar.setThumb(v2, v1);
        v2 = androidx.appcompat.R$styleable.AppCompatSeekBar_tickMark; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.TintTypedArray.getDrawable(v0, v2);
        v2 = result;
        androidx.appcompat.widget.AppCompatSeekBarHelper.setTickMark(v6, v2);
        v3 = androidx.appcompat.R$styleable.AppCompatSeekBar_tickMarkTintMode; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v0, v3);
        v3 = result;
        v4 = 1;
        if (v3 == null) goto L_008c;
        v3 = androidx.appcompat.R$styleable.AppCompatSeekBar_tickMarkTintMode; // static int
        v5 = -1;
        // virtual: androidx.appcompat.widget.TintTypedArray.getInt -> int
        result = androidx.appcompat.widget.TintTypedArray.getInt(v0, v3, v5);
        v3 = result;
        v5 = v6.mTickMarkTintMode; // android.graphics.PorterDuff$Mode
        // static: androidx.appcompat.widget.DrawableUtils.parseTintMode -> android.graphics.PorterDuff$Mode
        result = androidx.appcompat.widget.DrawableUtils.parseTintMode(v3, v5);
        v3 = result;
        v6.mTickMarkTintMode = v3; // android.graphics.PorterDuff$Mode
        v6.mHasTickMarkTintMode = v4; // boolean
        v3 = androidx.appcompat.R$styleable.AppCompatSeekBar_tickMarkTint; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.hasValue -> boolean
        result = androidx.appcompat.widget.TintTypedArray.hasValue(v0, v3);
        v3 = result;
        if (v3 == null) goto L_00b0;
        v3 = androidx.appcompat.R$styleable.AppCompatSeekBar_tickMarkTint; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.widget.TintTypedArray.getColorStateList(v0, v3);
        v3 = result;
        v6.mTickMarkTintList = v3; // android.content.res.ColorStateList
        v6.mHasTickMarkTint = v4; // boolean
        androidx.appcompat.widget.TintTypedArray.recycle(v0);
        androidx.appcompat.widget.AppCompatSeekBarHelper.applyTickMarkTint(v6);
        return;
    }

     java.lang.Object[] newArray(int p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mTickMark; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0018;
        v1 = 0;
        android.graphics.drawable.Drawable.setCallback(v0, v1);
        v2.mTickMark = v3; // android.graphics.drawable.Drawable
        if (v3 == null) goto L_0060;
        v0 = v2.mView; // android.widget.SeekBar
        android.graphics.drawable.Drawable.setCallback(v3, v0);
        v0 = v2.mView; // android.widget.SeekBar
        // static: androidx.core.view.ViewCompat.getLayoutDirection -> int
        result = androidx.core.view.ViewCompat.getLayoutDirection(v0);
        v0 = result;
        // static: androidx.core.graphics.drawable.DrawableCompat.setLayoutDirection -> boolean
        result = androidx.core.graphics.drawable.DrawableCompat.setLayoutDirection(v3, v0);
        // virtual: android.graphics.drawable.Drawable.isStateful -> boolean
        result = android.graphics.drawable.Drawable.isStateful(v3);
        v0 = result;
        if (v0 == null) goto L_005a;
        v0 = v2.mView; // android.widget.SeekBar
        // virtual: android.widget.SeekBar.getDrawableState -> int[]
        result = android.widget.SeekBar.getDrawableState(v0);
        v0 = result;
        // virtual: android.graphics.drawable.Drawable.setState -> boolean
        result = android.graphics.drawable.Drawable.setState(v3, v0);
        androidx.appcompat.widget.AppCompatSeekBarHelper.applyTickMarkTint(v2);
        v0 = v2.mView; // android.widget.SeekBar
        android.widget.SeekBar.invalidate(v0);
        return;
    }

    static {
        v1 = v6;
        v2 = v7;
        v1.mTickMarkTintList = v2; // android.content.res.ColorStateList
        v0 = 1;
        v1.mHasTickMarkTint = v0; // boolean
        androidx.appcompat.widget.AppCompatSeekBarHelper.applyTickMarkTint(v1);
        return;
    }

     void AppCompatSeekBarHelper(android.os.Parcel p0) {
        v1 = this;
        v2 = p0;
        v1.mTickMarkTintMode = v2; // android.graphics.PorterDuff$Mode
        v0 = 1;
        v1.mHasTickMarkTintMode = v0; // boolean
        androidx.appcompat.widget.AppCompatSeekBarHelper.applyTickMarkTint(v1);
        return;
    }

}
