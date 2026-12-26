package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/SwitchCompat;
public class SwitchCompat extends android.widget.CompoundButton {

    // --- Static Fields ---
    private static java.lang.String ACCESSIBILITY_EVENT_CLASS_NAME;
    private static final int[] CHECKED_STATE_SET;
    private static final int MONOSPACE;
    private static final int SANS;
    private static final int SERIF;
    private static final int THUMB_ANIMATION_DURATION;
    private static final android.util.Property THUMB_POS;
    private static final int TOUCH_MODE_DOWN;
    private static final int TOUCH_MODE_DRAGGING;
    private static final int TOUCH_MODE_IDLE;

    // --- Instance Fields ---
    private boolean mHasThumbTint;
    private boolean mHasThumbTintMode;
    private boolean mHasTrackTint;
    private boolean mHasTrackTintMode;
    private int mMinFlingVelocity;
    private android.text.Layout mOffLayout;
    private android.text.Layout mOnLayout;
     android.animation.ObjectAnimator mPositionAnimator;
    private boolean mShowText;
    private boolean mSplitTrack;
    private int mSwitchBottom;
    private int mSwitchHeight;
    private int mSwitchLeft;
    private int mSwitchMinWidth;
    private int mSwitchPadding;
    private int mSwitchRight;
    private int mSwitchTop;
    private android.text.method.TransformationMethod mSwitchTransformationMethod;
    private int mSwitchWidth;
    private final android.graphics.Rect mTempRect;
    private android.content.res.ColorStateList mTextColors;
    private java.lang.CharSequence mTextOff;
    private java.lang.CharSequence mTextOn;
    private final android.text.TextPaint mTextPaint;
    private android.graphics.drawable.Drawable mThumbDrawable;
     float mThumbPosition;
    private int mThumbTextPadding;
    private android.content.res.ColorStateList mThumbTintList;
    private android.graphics.PorterDuff$Mode mThumbTintMode;
    private int mThumbWidth;
    private int mTouchMode;
    private int mTouchSlop;
    private float mTouchX;
    private float mTouchY;
    private android.graphics.drawable.Drawable mTrackDrawable;
    private android.content.res.ColorStateList mTrackTintList;
    private android.graphics.PorterDuff$Mode mTrackTintMode;
    private android.view.VelocityTracker mVelocityTracker;

    static {
        v0 = "android.widget.Switch";
        androidx.appcompat.widget.SwitchCompat.ACCESSIBILITY_EVENT_CLASS_NAME = v0; // static java.lang.String
        v0 = new androidx.appcompat.widget.SwitchCompat$1();
        v1 = java.lang.Float.class;
        v2 = "thumbPos";
        v0 = /* new androidx.appcompat.widget.SwitchCompat$1(v1, v2); */ androidx.appcompat.widget.SwitchCompat$1.<init>(v0, v1, v2);
        androidx.appcompat.widget.SwitchCompat.THUMB_POS = v0; // static android.util.Property
        v0 = 1;
        v0 = new int[v0];
        v1 = 0;
        v2 = 16842912;
        v0[v0] = v2;
        androidx.appcompat.widget.SwitchCompat.CHECKED_STATE_SET = v0; // static int[]
        return;
    }

    public void SwitchCompat(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new androidx.appcompat.widget.SwitchCompat(v2, v0); */ androidx.appcompat.widget.SwitchCompat.<init>(v1, v2, v0);
        return;
    }

    public void SwitchCompat(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = androidx.appcompat.R$attr.switchStyle; // static int
        v1 = /* new androidx.appcompat.widget.SwitchCompat(v2, v3, v0); */ androidx.appcompat.widget.SwitchCompat.<init>(v1, v2, v3, v0);
        return;
    }

    public void SwitchCompat(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        v10 = this;
        v11 = p0;
        v12 = p1;
        v13 = p2;
        v10 = /* new android.widget.CompoundButton(v11, v12, v13); */ android.widget.CompoundButton.<init>(v10, v11, v12, v13);
        v0 = 0;
        v10.mThumbTintList = v0; // android.content.res.ColorStateList
        v10.mThumbTintMode = v0; // android.graphics.PorterDuff$Mode
        v1 = 0;
        v10.mHasThumbTint = v1; // boolean
        v10.mHasThumbTintMode = v1; // boolean
        v10.mTrackTintList = v0; // android.content.res.ColorStateList
        v10.mTrackTintMode = v0; // android.graphics.PorterDuff$Mode
        v10.mHasTrackTint = v1; // boolean
        v10.mHasTrackTintMode = v1; // boolean
        // static: android.view.VelocityTracker.obtain -> android.view.VelocityTracker
        result = android.view.VelocityTracker.obtain();
        v2 = result;
        v10.mVelocityTracker = v2; // android.view.VelocityTracker
        v2 = new android.graphics.Rect();
        v2 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v2);
        v10.mTempRect = v2; // android.graphics.Rect
        v2 = new android.text.TextPaint();
        v3 = 1;
        v2 = /* new android.text.TextPaint(v3); */ android.text.TextPaint.<init>(v2, v3);
        v10.mTextPaint = v2; // android.text.TextPaint
        // virtual: androidx.appcompat.widget.SwitchCompat.getResources -> android.content.res.Resources
        result = androidx.appcompat.widget.SwitchCompat.getResources(v10);
        v4 = result;
        // virtual: android.content.res.Resources.getDisplayMetrics -> android.util.DisplayMetrics
        result = android.content.res.Resources.getDisplayMetrics(v4);
        v5 = result;
        v5 = v5.density; // float
        v2.density = v5; // float
        v2 = androidx.appcompat.R$styleable.SwitchCompat; // static int[]
        // static: androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes -> androidx.appcompat.widget.TintTypedArray
        result = androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(v11, v12, v2, v13, v1);
        v2 = result;
        v5 = androidx.appcompat.R$styleable.SwitchCompat_android_thumb; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.TintTypedArray.getDrawable(v2, v5);
        v5 = result;
        v10.mThumbDrawable = v5; // android.graphics.drawable.Drawable
        if (v5 == null) goto L_00a2;
        android.graphics.drawable.Drawable.setCallback(v5, v10);
        v5 = androidx.appcompat.R$styleable.SwitchCompat_track; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.TintTypedArray.getDrawable(v2, v5);
        v5 = result;
        v10.mTrackDrawable = v5; // android.graphics.drawable.Drawable
        if (v5 == null) goto L_00bc;
        android.graphics.drawable.Drawable.setCallback(v5, v10);
        v5 = androidx.appcompat.R$styleable.SwitchCompat_android_textOn; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getText -> java.lang.CharSequence
        result = androidx.appcompat.widget.TintTypedArray.getText(v2, v5);
        v5 = result;
        v10.mTextOn = v5; // java.lang.CharSequence
        v5 = androidx.appcompat.R$styleable.SwitchCompat_android_textOff; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getText -> java.lang.CharSequence
        result = androidx.appcompat.widget.TintTypedArray.getText(v2, v5);
        v5 = result;
        v10.mTextOff = v5; // java.lang.CharSequence
        v5 = androidx.appcompat.R$styleable.SwitchCompat_showText; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getBoolean -> boolean
        result = androidx.appcompat.widget.TintTypedArray.getBoolean(v2, v5, v3);
        v5 = result;
        v10.mShowText = v5; // boolean
        v5 = androidx.appcompat.R$styleable.SwitchCompat_thumbTextPadding; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDimensionPixelSize -> int
        result = androidx.appcompat.widget.TintTypedArray.getDimensionPixelSize(v2, v5, v1);
        v5 = result;
        v10.mThumbTextPadding = v5; // int
        v5 = androidx.appcompat.R$styleable.SwitchCompat_switchMinWidth; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDimensionPixelSize -> int
        result = androidx.appcompat.widget.TintTypedArray.getDimensionPixelSize(v2, v5, v1);
        v5 = result;
        v10.mSwitchMinWidth = v5; // int
        v5 = androidx.appcompat.R$styleable.SwitchCompat_switchPadding; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getDimensionPixelSize -> int
        result = androidx.appcompat.widget.TintTypedArray.getDimensionPixelSize(v2, v5, v1);
        v5 = result;
        v10.mSwitchPadding = v5; // int
        v5 = androidx.appcompat.R$styleable.SwitchCompat_splitTrack; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getBoolean -> boolean
        result = androidx.appcompat.widget.TintTypedArray.getBoolean(v2, v5, v1);
        v5 = result;
        v10.mSplitTrack = v5; // boolean
        v5 = androidx.appcompat.R$styleable.SwitchCompat_thumbTint; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.widget.TintTypedArray.getColorStateList(v2, v5);
        v5 = result;
        if (v5 == null) goto L_0144;
        v10.mThumbTintList = v5; // android.content.res.ColorStateList
        v10.mHasThumbTint = v3; // boolean
        v6 = androidx.appcompat.R$styleable.SwitchCompat_thumbTintMode; // static int
        v7 = -1;
        // virtual: androidx.appcompat.widget.TintTypedArray.getInt -> int
        result = androidx.appcompat.widget.TintTypedArray.getInt(v2, v6, v7);
        v6 = result;
        // static: androidx.appcompat.widget.DrawableUtils.parseTintMode -> android.graphics.PorterDuff$Mode
        result = androidx.appcompat.widget.DrawableUtils.parseTintMode(v6, v0);
        v6 = result;
        v8 = v10.mThumbTintMode; // android.graphics.PorterDuff$Mode
        if (v8 == v6) goto L_016a;
        v10.mThumbTintMode = v6; // android.graphics.PorterDuff$Mode
        v10.mHasThumbTintMode = v3; // boolean
        v8 = v10.mHasThumbTint; // boolean
        if (v8 != null) goto L_017a;
        v8 = v10.mHasThumbTintMode; // boolean
        if (v8 == null) goto L_0180;
        androidx.appcompat.widget.SwitchCompat.applyThumbTint(v10);
        v8 = androidx.appcompat.R$styleable.SwitchCompat_trackTint; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.widget.TintTypedArray.getColorStateList(v2, v8);
        v8 = result;
        if (v8 == null) goto L_0198;
        v10.mTrackTintList = v8; // android.content.res.ColorStateList
        v10.mHasTrackTint = v3; // boolean
        v9 = androidx.appcompat.R$styleable.SwitchCompat_trackTintMode; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getInt -> int
        result = androidx.appcompat.widget.TintTypedArray.getInt(v2, v9, v7);
        v7 = result;
        // static: androidx.appcompat.widget.DrawableUtils.parseTintMode -> android.graphics.PorterDuff$Mode
        result = androidx.appcompat.widget.DrawableUtils.parseTintMode(v7, v0);
        v0 = result;
        v7 = v10.mTrackTintMode; // android.graphics.PorterDuff$Mode
        if (v7 == v0) goto L_01bc;
        v10.mTrackTintMode = v0; // android.graphics.PorterDuff$Mode
        v10.mHasTrackTintMode = v3; // boolean
        v3 = v10.mHasTrackTint; // boolean
        if (v3 != null) goto L_01cc;
        v3 = v10.mHasTrackTintMode; // boolean
        if (v3 == null) goto L_01d2;
        androidx.appcompat.widget.SwitchCompat.applyTrackTint(v10);
        v3 = androidx.appcompat.R$styleable.SwitchCompat_switchTextAppearance; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getResourceId -> int
        result = androidx.appcompat.widget.TintTypedArray.getResourceId(v2, v3, v1);
        v1 = result;
        if (v1 == null) goto L_01e8;
        androidx.appcompat.widget.SwitchCompat.setSwitchTextAppearance(v10, v11, v1);
        androidx.appcompat.widget.TintTypedArray.recycle(v2);
        // static: android.view.ViewConfiguration.get -> android.view.ViewConfiguration
        result = android.view.ViewConfiguration.get(v11);
        v3 = result;
        // virtual: android.view.ViewConfiguration.getScaledTouchSlop -> int
        result = android.view.ViewConfiguration.getScaledTouchSlop(v3);
        v7 = result;
        v10.mTouchSlop = v7; // int
        // virtual: android.view.ViewConfiguration.getScaledMinimumFlingVelocity -> int
        result = android.view.ViewConfiguration.getScaledMinimumFlingVelocity(v3);
        v7 = result;
        v10.mMinFlingVelocity = v7; // int
        androidx.appcompat.widget.SwitchCompat.refreshDrawableState(v10);
        // virtual: androidx.appcompat.widget.SwitchCompat.isChecked -> boolean
        result = androidx.appcompat.widget.SwitchCompat.isChecked(v10);
        v7 = result;
        androidx.appcompat.widget.SwitchCompat.setChecked(v10, v7);
        return;
    }

    private void animateThumbToCheckedState(boolean p0) {
        v5 = this;
        v6 = p0;
        if (v6 == null) goto L_0012;
        v0 = 1.0f; // 0x3f800000
        goto L_0014;
        v0 = 0;
        v1 = androidx.appcompat.widget.SwitchCompat.THUMB_POS; // static android.util.Property
        v2 = 1;
        v3 = new float[v2];
        v4 = 0;
        v0[v3] = v0;
        // static: android.animation.ObjectAnimator.ofFloat -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.ofFloat(v5, v1, v3);
        v1 = result;
        v5.mPositionAnimator = v1; // android.animation.ObjectAnimator
        v3 = 250L;
        // virtual: android.animation.ObjectAnimator.setDuration -> android.animation.ObjectAnimator
        result = android.animation.ObjectAnimator.setDuration(v1, v3, v4);
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v3 = 18;
        if (v1 < v3) goto L_0050;
        v1 = v5.mPositionAnimator; // android.animation.ObjectAnimator
        android.animation.ObjectAnimator.setAutoCancel(v1, v2);
        v1 = v5.mPositionAnimator; // android.animation.ObjectAnimator
        android.animation.ObjectAnimator.start(v1);
        return;
    }

    private void applyThumbTint() {
        v2 = this;
        v0 = v2.mThumbDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0072;
        v1 = v2.mHasThumbTint; // boolean
        if (v1 != null) goto L_001c;
        v1 = v2.mHasThumbTintMode; // boolean
        if (v1 == null) goto L_0072;
        // virtual: android.graphics.drawable.Drawable.mutate -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.Drawable.mutate(v0);
        v0 = result;
        v2.mThumbDrawable = v0; // android.graphics.drawable.Drawable
        v1 = v2.mHasThumbTint; // boolean
        if (v1 == null) goto L_003a;
        v1 = v2.mThumbTintList; // android.content.res.ColorStateList
        androidx.core.graphics.drawable.DrawableCompat.setTintList(v0, v1);
        v0 = v2.mHasThumbTintMode; // boolean
        if (v0 == null) goto L_0050;
        v0 = v2.mThumbDrawable; // android.graphics.drawable.Drawable
        v1 = v2.mThumbTintMode; // android.graphics.PorterDuff$Mode
        androidx.core.graphics.drawable.DrawableCompat.setTintMode(v0, v1);
        v0 = v2.mThumbDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.isStateful -> boolean
        result = android.graphics.drawable.Drawable.isStateful(v0);
        v0 = result;
        if (v0 == null) goto L_0072;
        v0 = v2.mThumbDrawable; // android.graphics.drawable.Drawable
        // virtual: androidx.appcompat.widget.SwitchCompat.getDrawableState -> int[]
        result = androidx.appcompat.widget.SwitchCompat.getDrawableState(v2);
        v1 = result;
        // virtual: android.graphics.drawable.Drawable.setState -> boolean
        result = android.graphics.drawable.Drawable.setState(v0, v1);
        return;
    }

    private void applyTrackTint() {
        v2 = this;
        v0 = v2.mTrackDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0072;
        v1 = v2.mHasTrackTint; // boolean
        if (v1 != null) goto L_001c;
        v1 = v2.mHasTrackTintMode; // boolean
        if (v1 == null) goto L_0072;
        // virtual: android.graphics.drawable.Drawable.mutate -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.Drawable.mutate(v0);
        v0 = result;
        v2.mTrackDrawable = v0; // android.graphics.drawable.Drawable
        v1 = v2.mHasTrackTint; // boolean
        if (v1 == null) goto L_003a;
        v1 = v2.mTrackTintList; // android.content.res.ColorStateList
        androidx.core.graphics.drawable.DrawableCompat.setTintList(v0, v1);
        v0 = v2.mHasTrackTintMode; // boolean
        if (v0 == null) goto L_0050;
        v0 = v2.mTrackDrawable; // android.graphics.drawable.Drawable
        v1 = v2.mTrackTintMode; // android.graphics.PorterDuff$Mode
        androidx.core.graphics.drawable.DrawableCompat.setTintMode(v0, v1);
        v0 = v2.mTrackDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.isStateful -> boolean
        result = android.graphics.drawable.Drawable.isStateful(v0);
        v0 = result;
        if (v0 == null) goto L_0072;
        v0 = v2.mTrackDrawable; // android.graphics.drawable.Drawable
        // virtual: androidx.appcompat.widget.SwitchCompat.getDrawableState -> int[]
        result = androidx.appcompat.widget.SwitchCompat.getDrawableState(v2);
        v1 = result;
        // virtual: android.graphics.drawable.Drawable.setState -> boolean
        result = android.graphics.drawable.Drawable.setState(v0, v1);
        return;
    }

    private void cancelPositionAnimator() {
        v1 = this;
        v0 = v1.mPositionAnimator; // android.animation.ObjectAnimator
        if (v0 == null) goto L_0012;
        android.animation.ObjectAnimator.cancel(v0);
        return;
    }

    private void cancelSuperTouch(android.view.MotionEvent p0) {
        v2 = this;
        v3 = p0;
        // static: android.view.MotionEvent.obtain -> android.view.MotionEvent
        result = android.view.MotionEvent.obtain(v3);
        v0 = result;
        v1 = 3;
        android.view.MotionEvent.setAction(v0, v1);
        // super: android.widget.CompoundButton.onTouchEvent -> boolean
        result = android.widget.CompoundButton.onTouchEvent(v2, v0);
        android.view.MotionEvent.recycle(v0);
        return;
    }

    private static float constrain(float p0, float p1, float p2) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v0 = cmpg-float(v1, v2);
        if (v0 >= 0) goto L_0018;
        v0 = v2;
        goto L_0026;
        v0 = cmpl-float(v1, v3);
        if (v0 <= 0) goto L_0024;
        v0 = v3;
        goto L_0026;
        v0 = v1;
        return v0;
    }

    private boolean getTargetCheckedState() {
        v2 = this;
        v0 = v2.mThumbPosition; // float
        v1 = 0.5f; // 0x3f000000
        v0 = cmpl-float(v0, v1);
        if (v0 <= 0) goto L_0018;
        v0 = 1;
        goto L_001a;
        v0 = 0;
        return v0;
    }

    private int getThumbOffset() {
        v3 = this;
        // static: androidx.appcompat.widget.ViewUtils.isLayoutRtl -> boolean
        result = androidx.appcompat.widget.ViewUtils.isLayoutRtl(v3);
        v0 = result;
        if (v0 == null) goto L_001c;
        v0 = 1.0f; // 0x3f800000
        v1 = v3.mThumbPosition; // float
        v0 -= v1;
        goto L_0020;
        v0 = v3.mThumbPosition; // float
        // direct: androidx.appcompat.widget.SwitchCompat.getThumbScrollRange -> int
        result = androidx.appcompat.widget.SwitchCompat.getThumbScrollRange(v3);
        v1 = result;
        v1 = (float) v1;
        v1 = v1 * v0;
        v2 = 0.5f; // 0x3f000000
        v1 += v2;
        v1 = (int) v1;
        return v1;
    }

    private int getThumbScrollRange() {
        v4 = this;
        v0 = v4.mTrackDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0050;
        v1 = v4.mTempRect; // android.graphics.Rect
        // virtual: android.graphics.drawable.Drawable.getPadding -> boolean
        result = android.graphics.drawable.Drawable.getPadding(v0, v1);
        v0 = v4.mThumbDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0028;
        // static: androidx.appcompat.widget.DrawableUtils.getOpticalBounds -> android.graphics.Rect
        result = androidx.appcompat.widget.DrawableUtils.getOpticalBounds(v0);
        v0 = result;
        goto L_002c;
        v0 = androidx.appcompat.widget.DrawableUtils.INSETS_NONE; // static android.graphics.Rect
        v2 = v4.mSwitchWidth; // int
        v3 = v4.mThumbWidth; // int
        v2 -= v3;
        v3 = v1.left; // int
        v2 -= v3;
        v3 = v1.right; // int
        v2 -= v3;
        v3 = v0.left; // int
        v2 -= v3;
        v3 = v0.right; // int
        v2 -= v3;
        return v2;
        v0 = 0;
        return v0;
    }

    private boolean hitThumb(float p0, float p1) {
        v7 = this;
        v8 = p0;
        v9 = p1;
        v0 = v7.mThumbDrawable; // android.graphics.drawable.Drawable
        v1 = 0;
        if (v0 != null) goto L_0018;
        return v1;
        // direct: androidx.appcompat.widget.SwitchCompat.getThumbOffset -> int
        result = androidx.appcompat.widget.SwitchCompat.getThumbOffset(v7);
        v0 = result;
        v2 = v7.mThumbDrawable; // android.graphics.drawable.Drawable
        v3 = v7.mTempRect; // android.graphics.Rect
        // virtual: android.graphics.drawable.Drawable.getPadding -> boolean
        result = android.graphics.drawable.Drawable.getPadding(v2, v3);
        v2 = v7.mSwitchTop; // int
        v3 = v7.mTouchSlop; // int
        v2 -= v3;
        v4 = v7.mSwitchLeft; // int
        v4 += v0;
        v4 -= v3;
        v3 = v7.mThumbWidth; // int
        v3 += v4;
        v5 = v7.mTempRect; // android.graphics.Rect
        v5 = v5.left; // int
        v3 += v5;
        v5 = v7.mTempRect; // android.graphics.Rect
        v5 = v5.right; // int
        v3 += v5;
        v5 = v7.mTouchSlop; // int
        v3 += v5;
        v6 = v7.mSwitchBottom; // int
        v6 += v5;
        v5 = (float) v4;
        v5 = cmpl-float(v8, v5);
        if (v5 <= 0) goto L_0090;
        v5 = (float) v3;
        v5 = cmpg-float(v8, v5);
        if (v5 >= 0) goto L_0090;
        v5 = (float) v2;
        v5 = cmpl-float(v9, v5);
        if (v5 <= 0) goto L_0090;
        v5 = (float) v6;
        v5 = cmpg-float(v9, v5);
        if (v5 >= 0) goto L_0090;
        v1 = 1;
        return v1;
    }

    private android.text.Layout makeLayout(java.lang.CharSequence p0) {
        v10 = this;
        v11 = p0;
        v0 = v10.mSwitchTransformationMethod; // android.text.method.TransformationMethod
        if (v0 == null) goto L_001a;
        // interface: android.text.method.TransformationMethod.getTransformation -> java.lang.CharSequence
        result = android.text.method.TransformationMethod.getTransformation(v0, v11, v10);
        v0 = result;
        goto L_001c;
        v0 = v11;
        v9 = new android.text.StaticLayout();
        v3 = v10.mTextPaint; // android.text.TextPaint
        if (v0 == null) goto L_0040;
        // static: android.text.Layout.getDesiredWidth -> float
        result = android.text.Layout.getDesiredWidth(v0, v3);
        v1 = result;
        v1 = (double) v1;
        // static: java.lang.Math.ceil -> double
        result = java.lang.Math.ceil(v1, v2);
        v1 = result;
        v1 = (int) v1;
        v4 = v1;
        goto L_0044;
        v1 = 0;
        v4 = 0;
        v5 = android.text.Layout$Alignment.ALIGN_NORMAL; // static android.text.Layout$Alignment
        v6 = 1.0f; // 0x3f800000
        v7 = 0;
        v8 = 1;
        v1 = v9;
        v2 = v0;
        android.text.StaticLayout.<init>(v1, v2, v3, v4, v5, v6, v7, v8);
        return v9;
    }

    private void setSwitchTypefaceByIndex(int p0, int p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = 0;
        switch (v2) { /* packed/sparse-switch */ }
        goto L_0028;
        v0 = android.graphics.Typeface.MONOSPACE; // static android.graphics.Typeface
        goto L_0028;
        v0 = android.graphics.Typeface.SERIF; // static android.graphics.Typeface
        goto L_0028;
        v0 = android.graphics.Typeface.SANS_SERIF; // static android.graphics.Typeface
        androidx.appcompat.widget.SwitchCompat.setSwitchTypeface(v1, v0, v3);
        return;
        v1 = v0;
        v0 = result;
        v0 = v0;
        v0 = v0;
    }

    private void stopDrag(android.view.MotionEvent p0) {
        v7 = this;
        v8 = p0;
        v0 = 0;
        v7.mTouchMode = v0; // int
        // virtual: android.view.MotionEvent.getAction -> int
        result = android.view.MotionEvent.getAction(v8);
        v1 = result;
        v2 = 1;
        if (v1 != v2) goto L_002c;
        // virtual: androidx.appcompat.widget.SwitchCompat.isEnabled -> boolean
        result = androidx.appcompat.widget.SwitchCompat.isEnabled(v7);
        v1 = result;
        if (v1 == null) goto L_002c;
        v1 = 1;
        goto L_002e;
        v1 = 0;
        // virtual: androidx.appcompat.widget.SwitchCompat.isChecked -> boolean
        result = androidx.appcompat.widget.SwitchCompat.isChecked(v7);
        v3 = result;
        if (v1 == null) goto L_009a;
        v4 = v7.mVelocityTracker; // android.view.VelocityTracker
        v5 = 1000;
        android.view.VelocityTracker.computeCurrentVelocity(v4, v5);
        v4 = v7.mVelocityTracker; // android.view.VelocityTracker
        // virtual: android.view.VelocityTracker.getXVelocity -> float
        result = android.view.VelocityTracker.getXVelocity(v4);
        v4 = result;
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v4);
        v5 = result;
        v6 = v7.mMinFlingVelocity; // int
        v6 = (float) v6;
        v5 = cmpl-float(v5, v6);
        if (v5 <= 0) goto L_0090;
        // static: androidx.appcompat.widget.ViewUtils.isLayoutRtl -> boolean
        result = androidx.appcompat.widget.ViewUtils.isLayoutRtl(v7);
        v5 = result;
        v6 = 0;
        if (v5 == null) goto L_0082;
        v5 = cmpg-float(v4, v6);
        if (v5 >= 0) goto L_008c;
        goto L_008a;
        v5 = cmpl-float(v4, v6);
        if (v5 <= 0) goto L_008c;
        goto L_008e;
        v2 = 0;
        goto L_0098;
        // direct: androidx.appcompat.widget.SwitchCompat.getTargetCheckedState -> boolean
        result = androidx.appcompat.widget.SwitchCompat.getTargetCheckedState(v7);
        v2 = result;
        goto L_009c;
        v2 = v3;
        if (v2 == v3) goto L_00a6;
        androidx.appcompat.widget.SwitchCompat.playSoundEffect(v7, v0);
        androidx.appcompat.widget.SwitchCompat.setChecked(v7, v2);
        androidx.appcompat.widget.SwitchCompat.cancelSuperTouch(v7, v8);
        return;
    }

    public void dispatchContentChangedIfNecessary() {
        v13 = this;
        v14 = v19;
        v0 = v13.mTempRect; // android.graphics.Rect
        v1 = v13.mSwitchLeft; // int
        v2 = v13.mSwitchTop; // int
        v3 = v13.mSwitchRight; // int
        v4 = v13.mSwitchBottom; // int
        // direct: androidx.appcompat.widget.SwitchCompat.getThumbOffset -> int
        result = androidx.appcompat.widget.SwitchCompat.getThumbOffset(v13);
        v5 = result;
        v5 += v1;
        v6 = v13.mThumbDrawable; // android.graphics.drawable.Drawable
        if (v6 == null) goto L_0038;
        // static: androidx.appcompat.widget.DrawableUtils.getOpticalBounds -> android.graphics.Rect
        result = androidx.appcompat.widget.DrawableUtils.getOpticalBounds(v6);
        v6 = result;
        goto L_003c;
        v6 = androidx.appcompat.widget.DrawableUtils.INSETS_NONE; // static android.graphics.Rect
        v7 = v13.mTrackDrawable; // android.graphics.drawable.Drawable
        if (v7 == null) goto L_00c6;
        // virtual: android.graphics.drawable.Drawable.getPadding -> boolean
        result = android.graphics.drawable.Drawable.getPadding(v7, v0);
        v7 = v0.left; // int
        v5 += v7;
        v7 = v1;
        v8 = v2;
        v9 = v3;
        v10 = v4;
        if (v6 == null) goto L_00bc;
        v11 = v6.left; // int
        v12 = v0.left; // int
        if (v11 <= v12) goto L_0074;
        v11 = v6.left; // int
        v12 = v0.left; // int
        v11 -= v12;
        v7 += v11;
        v11 = v6.top; // int
        v12 = v0.top; // int
        if (v11 <= v12) goto L_008c;
        v11 = v6.top; // int
        v12 = v0.top; // int
        v11 -= v12;
        v8 += v11;
        v11 = v6.right; // int
        v12 = v0.right; // int
        if (v11 <= v12) goto L_00a4;
        v11 = v6.right; // int
        v12 = v0.right; // int
        v11 -= v12;
        v9 -= v11;
        v11 = v6.bottom; // int
        v12 = v0.bottom; // int
        if (v11 <= v12) goto L_00bc;
        v11 = v6.bottom; // int
        v12 = v0.bottom; // int
        v11 -= v12;
        v10 -= v11;
        v11 = v13.mTrackDrawable; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.setBounds(v11, v7, v8, v9, v10);
        v7 = v13.mThumbDrawable; // android.graphics.drawable.Drawable
        if (v7 == null) goto L_0104;
        // virtual: android.graphics.drawable.Drawable.getPadding -> boolean
        result = android.graphics.drawable.Drawable.getPadding(v7, v0);
        v7 = v0.left; // int
        v7 = v5 - v7;
        v8 = v13.mThumbWidth; // int
        v8 += v5;
        v9 = v0.right; // int
        v8 += v9;
        v9 = v13.mThumbDrawable; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.setBounds(v9, v7, v2, v8, v4);
        // virtual: androidx.appcompat.widget.SwitchCompat.getBackground -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.SwitchCompat.getBackground(v13);
        v9 = result;
        if (v9 == null) goto L_0104;
        androidx.core.graphics.drawable.DrawableCompat.setHotspotBounds(v9, v7, v2, v8, v4);
        android.widget.CompoundButton.draw(v13, v14);
        return;
    }

    public void dispatchFreezeSelfOnly(android.util.SparseArray p0) {
        v2 = this;
        v3 = p0;
        v4 = v10;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_001e;
        android.widget.CompoundButton.drawableHotspotChanged(v2, v3, v4);
        v0 = v2.mThumbDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_002c;
        androidx.core.graphics.drawable.DrawableCompat.setHotspot(v0, v3, v4);
        v0 = v2.mTrackDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_003a;
        androidx.core.graphics.drawable.DrawableCompat.setHotspot(v0, v3, v4);
        return;
    }

    protected void dispatchLayout() {
        v5 = this;
        android.widget.CompoundButton.drawableStateChanged(v5);
        // virtual: androidx.appcompat.widget.SwitchCompat.getDrawableState -> int[]
        result = androidx.appcompat.widget.SwitchCompat.getDrawableState(v5);
        v0 = result;
        v1 = 0;
        v2 = v5.mThumbDrawable; // android.graphics.drawable.Drawable
        if (v2 == null) goto L_0032;
        // virtual: android.graphics.drawable.Drawable.isStateful -> boolean
        result = android.graphics.drawable.Drawable.isStateful(v2);
        v3 = result;
        if (v3 == null) goto L_0032;
        // virtual: android.graphics.drawable.Drawable.setState -> boolean
        result = android.graphics.drawable.Drawable.setState(v2, v0);
        v3 = result;
        v1 |= v3;
        v3 = v5.mTrackDrawable; // android.graphics.drawable.Drawable
        if (v3 == null) goto L_0050;
        // virtual: android.graphics.drawable.Drawable.isStateful -> boolean
        result = android.graphics.drawable.Drawable.isStateful(v3);
        v4 = result;
        if (v4 == null) goto L_0050;
        // virtual: android.graphics.drawable.Drawable.setState -> boolean
        result = android.graphics.drawable.Drawable.setState(v3, v0);
        v4 = result;
        v1 |= v4;
        if (v1 == null) goto L_005a;
        androidx.appcompat.widget.SwitchCompat.invalidate(v5);
        return;
    }

    public void dispatchLayoutStep2() {
        v2 = this;
        // static: androidx.appcompat.widget.ViewUtils.isLayoutRtl -> boolean
        result = androidx.appcompat.widget.ViewUtils.isLayoutRtl(v2);
        v0 = result;
        if (v0 != null) goto L_001a;
        // super: android.widget.CompoundButton.getCompoundPaddingLeft -> int
        result = android.widget.CompoundButton.getCompoundPaddingLeft(v2);
        v0 = result;
        return v0;
        // super: android.widget.CompoundButton.getCompoundPaddingLeft -> int
        result = android.widget.CompoundButton.getCompoundPaddingLeft(v2);
        v0 = result;
        v1 = v2.mSwitchWidth; // int
        v0 += v1;
        // virtual: androidx.appcompat.widget.SwitchCompat.getText -> java.lang.CharSequence
        result = androidx.appcompat.widget.SwitchCompat.getText(v2);
        v1 = result;
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v1);
        v1 = result;
        if (v1 != null) goto L_0042;
        v1 = v2.mSwitchPadding; // int
        v0 += v1;
        return v0;
    }

    public void dispatchLayoutStep3() {
        v2 = this;
        // static: androidx.appcompat.widget.ViewUtils.isLayoutRtl -> boolean
        result = androidx.appcompat.widget.ViewUtils.isLayoutRtl(v2);
        v0 = result;
        if (v0 == null) goto L_001a;
        // super: android.widget.CompoundButton.getCompoundPaddingRight -> int
        result = android.widget.CompoundButton.getCompoundPaddingRight(v2);
        v0 = result;
        return v0;
        // super: android.widget.CompoundButton.getCompoundPaddingRight -> int
        result = android.widget.CompoundButton.getCompoundPaddingRight(v2);
        v0 = result;
        v1 = v2.mSwitchWidth; // int
        v0 += v1;
        // virtual: androidx.appcompat.widget.SwitchCompat.getText -> java.lang.CharSequence
        result = androidx.appcompat.widget.SwitchCompat.getText(v2);
        v1 = result;
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v1);
        v1 = result;
        if (v1 != null) goto L_0042;
        v1 = v2.mSwitchPadding; // int
        v0 += v1;
        return v0;
    }

    public void dispatchSaveInstanceState(android.util.SparseArray p0) {
        v1 = this;
        v0 = v1.mShowText; // boolean
        return v0;
    }

    public void dispatchThawSelfOnly(android.util.SparseArray p0) {
        v1 = this;
        v0 = v1.mSplitTrack; // boolean
        return v0;
    }

    public void draw(android.graphics.Canvas p0) {
        v1 = this;
        v0 = v1.mSwitchMinWidth; // int
        return v0;
    }

    public boolean drawChild(android.graphics.Canvas p0, android.view.View p1, long p2) {
        v1 = this;
        v0 = v1.mSwitchPadding; // int
        return v0;
    }

    public void ensureTopGlow() {
        v1 = this;
        v0 = v1.mTextOff; // java.lang.CharSequence
        return v0;
    }

    public java.lang.String exceptionLabel() {
        v1 = this;
        v0 = v1.mTextOn; // java.lang.CharSequence
        return v0;
    }

    public void fillRemainingScrollValues(androidx.recyclerview.widget.RecyclerView$State p0) {
        v1 = this;
        v0 = v1.mThumbDrawable; // android.graphics.drawable.Drawable
        return v0;
    }

    public androidx.recyclerview.widget.RecyclerView$ViewHolder findContainingViewHolder(android.view.View p0) {
        v1 = this;
        v0 = v1.mThumbTextPadding; // int
        return v0;
    }

    public void findMinMaxChildLayoutPositions(int[] p0) {
        v1 = this;
        v0 = v1.mThumbTintList; // android.content.res.ColorStateList
        return v0;
    }

    public androidx.recyclerview.widget.RecyclerView findNestedRecyclerView(android.view.View p0) {
        v1 = this;
        v0 = v1.mThumbTintMode; // android.graphics.PorterDuff$Mode
        return v0;
    }

    public android.view.View findNextViewToFocus() {
        v1 = this;
        v0 = v1.mTrackDrawable; // android.graphics.drawable.Drawable
        return v0;
    }

    public androidx.recyclerview.widget.RecyclerView$ViewHolder findViewHolderForAdapterPosition(int p0) {
        v1 = this;
        v0 = v1.mTrackTintList; // android.content.res.ColorStateList
        return v0;
    }

    public androidx.recyclerview.widget.RecyclerView$ViewHolder findViewHolderForItemId(long p0) {
        v1 = this;
        v0 = v1.mTrackTintMode; // android.graphics.PorterDuff$Mode
        return v0;
    }

    public android.view.ViewGroup$LayoutParams generateLayoutParams(android.util.AttributeSet p0) {
        v1 = this;
        android.widget.CompoundButton.jumpDrawablesToCurrentState(v1);
        v0 = v1.mThumbDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0018;
        android.graphics.drawable.Drawable.jumpToCurrentState(v0);
        v0 = v1.mTrackDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0026;
        android.graphics.drawable.Drawable.jumpToCurrentState(v0);
        v0 = v1.mPositionAnimator; // android.animation.ObjectAnimator
        if (v0 == null) goto L_004a;
        // virtual: android.animation.ObjectAnimator.isStarted -> boolean
        result = android.animation.ObjectAnimator.isStarted(v0);
        v0 = result;
        if (v0 == null) goto L_004a;
        v0 = v1.mPositionAnimator; // android.animation.ObjectAnimator
        android.animation.ObjectAnimator.end(v0);
        v0 = 0;
        v1.mPositionAnimator = v0; // android.animation.ObjectAnimator
        return;
    }

    protected int getAdapterPositionFor(androidx.recyclerview.widget.RecyclerView$ViewHolder p0) {
        v2 = this;
        v3 = p0;
        v0 = v3 + 1;
        // super: android.widget.CompoundButton.onCreateDrawableState -> int[]
        result = android.widget.CompoundButton.onCreateDrawableState(v2, v0);
        v0 = result;
        // virtual: androidx.appcompat.widget.SwitchCompat.isChecked -> boolean
        result = androidx.appcompat.widget.SwitchCompat.isChecked(v2);
        v1 = result;
        if (v1 == null) goto L_002a;
        v1 = androidx.appcompat.widget.SwitchCompat.CHECKED_STATE_SET; // static int[]
        // static: androidx.appcompat.widget.SwitchCompat.mergeDrawableStates -> int[]
        result = androidx.appcompat.widget.SwitchCompat.mergeDrawableStates(v0, v1);
        return v0;
    }

    protected int getBaseline() {
        v16 = this;
        v17 = v22;
        v0 = v16;
        v1 = v17;
        android.widget.CompoundButton.onDraw(v16, v17);
        v2 = v0.mTempRect; // android.graphics.Rect
        v3 = v0.mTrackDrawable; // android.graphics.drawable.Drawable
        if (v3 == null) goto L_002a;
        // virtual: android.graphics.drawable.Drawable.getPadding -> boolean
        result = android.graphics.drawable.Drawable.getPadding(v3, v2);
        goto L_0030;
        android.graphics.Rect.setEmpty(v2);
        v4 = v0.mSwitchTop; // int
        v5 = v0.mSwitchBottom; // int
        v6 = v2.top; // int
        v6 += v4;
        v7 = v2.bottom; // int
        v7 = v5 - v7;
        v8 = v0.mThumbDrawable; // android.graphics.drawable.Drawable
        if (v3 == null) goto L_00aa;
        v9 = v0.mSplitTrack; // boolean
        if (v9 == null) goto L_00a4;
        if (v8 == null) goto L_00a4;
        // static: androidx.appcompat.widget.DrawableUtils.getOpticalBounds -> android.graphics.Rect
        result = androidx.appcompat.widget.DrawableUtils.getOpticalBounds(v8);
        v9 = result;
        android.graphics.drawable.Drawable.copyBounds(v8, v2);
        v10 = v2.left; // int
        v11 = v9.left; // int
        v10 += v11;
        v2.left = v10; // int
        v10 = v2.right; // int
        v11 = v9.right; // int
        v10 -= v11;
        v2.right = v10; // int
        result = android.graphics.Canvas.save(v17); // int
        v10 = result;
        v11 = android.graphics.Region$Op.DIFFERENCE; // static android.graphics.Region$Op
        // virtual: android.graphics.Canvas.clipRect -> boolean
        result = android.graphics.Canvas.clipRect(v1, v2, v11);
        android.graphics.drawable.Drawable.draw(v3, v1);
        android.graphics.Canvas.restoreToCount(v1, v10);
        goto L_00aa;
        android.graphics.drawable.Drawable.draw(v3, v1);
        result = android.graphics.Canvas.save(v17); // int
        v9 = result;
        if (v8 == null) goto L_00bc;
        android.graphics.drawable.Drawable.draw(v8, v1);
        result = androidx.appcompat.widget.SwitchCompat.getTargetCheckedState(v16); // boolean
        v10 = result;
        if (v10 == null) goto L_00ce;
        v10 = v0.mOnLayout; // android.text.Layout
        goto L_00d2;
        v10 = v0.mOffLayout; // android.text.Layout
        if (v10 == null) goto L_015a;
        result = androidx.appcompat.widget.SwitchCompat.getDrawableState(v16); // int[]
        v11 = result;
        v12 = v0.mTextColors; // android.content.res.ColorStateList
        if (v12 == null) goto L_00fa;
        v13 = v0.mTextPaint; // android.text.TextPaint
        v14 = 0;
        // virtual: android.content.res.ColorStateList.getColorForState -> int
        result = android.content.res.ColorStateList.getColorForState(v12, v11, v14);
        v12 = result;
        android.text.TextPaint.setColor(v13, v12);
        v12 = v0.mTextPaint; // android.text.TextPaint
        v12.drawableState = v11; // int[]
        if (v8 == null) goto L_011a;
        // virtual: android.graphics.drawable.Drawable.getBounds -> android.graphics.Rect
        result = android.graphics.drawable.Drawable.getBounds(v8);
        v12 = result;
        v13 = v12.left; // int
        v14 = v12.right; // int
        v13 += v14;
        goto L_0122;
        result = androidx.appcompat.widget.SwitchCompat.getWidth(v16); // int
        v13 = result;
        v12 = v13 / 2;
        // virtual: android.text.Layout.getWidth -> int
        result = android.text.Layout.getWidth(v10);
        v14 = result;
        v14 = v14 / 2;
        v12 -= v14;
        v14 = v6 + v7;
        v14 = v14 / 2;
        // virtual: android.text.Layout.getHeight -> int
        result = android.text.Layout.getHeight(v10);
        v15 = result;
        v15 = v15 / 2;
        v14 -= v15;
        v15 = (float) v12;
        v0 = (float) v14;
        android.graphics.Canvas.translate(v1, v15, v0);
        android.text.Layout.draw(v10, v1);
        android.graphics.Canvas.restoreToCount(v1, v9);
        return;
    }

    public long getChangedHolderKey(androidx.recyclerview.widget.RecyclerView$ViewHolder p0) {
        v1 = this;
        v2 = p0;
        android.widget.CompoundButton.onInitializeAccessibilityEvent(v1, v2);
        v0 = "android.widget.Switch";
        android.view.accessibility.AccessibilityEvent.setClassName(v2, v0);
        return;
    }

    public int getChildAdapterPosition(android.view.View p0) {
        v4 = this;
        v5 = p0;
        android.widget.CompoundButton.onInitializeAccessibilityNodeInfo(v4, v5);
        v0 = "android.widget.Switch";
        android.view.accessibility.AccessibilityNodeInfo.setClassName(v5, v0);
        // virtual: androidx.appcompat.widget.SwitchCompat.isChecked -> boolean
        result = androidx.appcompat.widget.SwitchCompat.isChecked(v4);
        v0 = result;
        if (v0 == null) goto L_002c;
        v0 = v4.mTextOn; // java.lang.CharSequence
        goto L_0030;
        v0 = v4.mTextOff; // java.lang.CharSequence
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v0);
        v1 = result;
        if (v1 != null) goto L_007e;
        // virtual: android.view.accessibility.AccessibilityNodeInfo.getText -> java.lang.CharSequence
        result = android.view.accessibility.AccessibilityNodeInfo.getText(v5);
        v1 = result;
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v1);
        v2 = result;
        if (v2 == null) goto L_0058;
        android.view.accessibility.AccessibilityNodeInfo.setText(v5, v0);
        goto L_007e;
        v2 = new java.lang.StringBuilder();
        v2 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v1);
        v3 = 32;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v3);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v2, v0);
        android.view.accessibility.AccessibilityNodeInfo.setText(v5, v2);
        return;
    }

    protected android.view.View getChildAt(int p0) {
        v9 = this;
        v10 = p0;
        v11 = v20;
        v12 = v21;
        v13 = v22;
        v14 = v23;
        android.widget.CompoundButton.onLayout(v9, v10, v11, v12, v13, v14);
        v0 = 0;
        v1 = 0;
        v2 = v9.mThumbDrawable; // android.graphics.drawable.Drawable
        v3 = 0;
        if (v2 == null) goto L_0076;
        v2 = v9.mTempRect; // android.graphics.Rect
        v4 = v9.mTrackDrawable; // android.graphics.drawable.Drawable
        if (v4 == null) goto L_0040;
        // virtual: android.graphics.drawable.Drawable.getPadding -> boolean
        result = android.graphics.drawable.Drawable.getPadding(v4, v2);
        goto L_0046;
        android.graphics.Rect.setEmpty(v2);
        v4 = v9.mThumbDrawable; // android.graphics.drawable.Drawable
        // static: androidx.appcompat.widget.DrawableUtils.getOpticalBounds -> android.graphics.Rect
        result = androidx.appcompat.widget.DrawableUtils.getOpticalBounds(v4);
        v4 = result;
        v5 = v4.left; // int
        v6 = v2.left; // int
        v5 -= v6;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v3, v5);
        v0 = result;
        v5 = v4.right; // int
        v6 = v2.right; // int
        v5 -= v6;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v3, v5);
        v1 = result;
        // static: androidx.appcompat.widget.ViewUtils.isLayoutRtl -> boolean
        result = androidx.appcompat.widget.ViewUtils.isLayoutRtl(v9);
        v2 = result;
        if (v2 == null) goto L_0098;
        // virtual: androidx.appcompat.widget.SwitchCompat.getPaddingLeft -> int
        result = androidx.appcompat.widget.SwitchCompat.getPaddingLeft(v9);
        v2 = result;
        v2 += v0;
        v4 = v9.mSwitchWidth; // int
        v4 += v2;
        v4 -= v0;
        v4 -= v1;
        goto L_00ba;
        // virtual: androidx.appcompat.widget.SwitchCompat.getWidth -> int
        result = androidx.appcompat.widget.SwitchCompat.getWidth(v9);
        v2 = result;
        // virtual: androidx.appcompat.widget.SwitchCompat.getPaddingRight -> int
        result = androidx.appcompat.widget.SwitchCompat.getPaddingRight(v9);
        v4 = result;
        v2 -= v4;
        v4 = v2 - v1;
        v2 = v9.mSwitchWidth; // int
        v2 = v4 - v2;
        v2 += v0;
        v2 += v1;
        // virtual: androidx.appcompat.widget.SwitchCompat.getGravity -> int
        result = androidx.appcompat.widget.SwitchCompat.getGravity(v9);
        v5 = result;
        v5 = v5 & 112;
        switch (v5) { /* packed/sparse-switch */ }
        // virtual: androidx.appcompat.widget.SwitchCompat.getPaddingTop -> int
        result = androidx.appcompat.widget.SwitchCompat.getPaddingTop(v9);
        v3 = result;
        v5 = v9.mSwitchHeight; // int
        v6 = v3 + v5;
        goto L_0130;
        v5 = v3;
        // virtual: androidx.appcompat.widget.SwitchCompat.getHeight -> int
        result = androidx.appcompat.widget.SwitchCompat.getHeight(v9);
        v6 = result;
        // virtual: androidx.appcompat.widget.SwitchCompat.getPaddingBottom -> int
        result = androidx.appcompat.widget.SwitchCompat.getPaddingBottom(v9);
        v7 = result;
        v6 -= v7;
        v5 = v9.mSwitchHeight; // int
        v3 = v6 - v5;
        goto L_0130;
        v5 = v3;
        // virtual: androidx.appcompat.widget.SwitchCompat.getPaddingTop -> int
        result = androidx.appcompat.widget.SwitchCompat.getPaddingTop(v9);
        v6 = result;
        // virtual: androidx.appcompat.widget.SwitchCompat.getHeight -> int
        result = androidx.appcompat.widget.SwitchCompat.getHeight(v9);
        v7 = result;
        v6 += v7;
        // virtual: androidx.appcompat.widget.SwitchCompat.getPaddingBottom -> int
        result = androidx.appcompat.widget.SwitchCompat.getPaddingBottom(v9);
        v7 = result;
        v6 -= v7;
        v6 = v6 / 2;
        v7 = v9.mSwitchHeight; // int
        v8 = v7 / 2;
        v3 = v6 - v8;
        v6 = v3 + v7;
        v9.mSwitchLeft = v2; // int
        v9.mSwitchTop = v3; // int
        v9.mSwitchBottom = v6; // int
        v9.mSwitchRight = v4; // int
        return;
        v0 = v16;
        v0[v0] = v0;
        v0 = "str_786432";
    }

    public int getChildCount() {
        v11 = this;
        v12 = v18;
        v13 = v19;
        v0 = v11.mShowText; // boolean
        if (v0 == null) goto L_0044;
        v0 = v11.mOnLayout; // android.text.Layout
        if (v0 != null) goto L_002c;
        v0 = v11.mTextOn; // java.lang.CharSequence
        // direct: androidx.appcompat.widget.SwitchCompat.makeLayout -> android.text.Layout
        result = androidx.appcompat.widget.SwitchCompat.makeLayout(v11, v0);
        v0 = result;
        v11.mOnLayout = v0; // android.text.Layout
        v0 = v11.mOffLayout; // android.text.Layout
        if (v0 != null) goto L_0044;
        v0 = v11.mTextOff; // java.lang.CharSequence
        // direct: androidx.appcompat.widget.SwitchCompat.makeLayout -> android.text.Layout
        result = androidx.appcompat.widget.SwitchCompat.makeLayout(v11, v0);
        v0 = result;
        v11.mOffLayout = v0; // android.text.Layout
        v0 = v11.mTempRect; // android.graphics.Rect
        v1 = v11.mThumbDrawable; // android.graphics.drawable.Drawable
        if (v1 == null) goto L_007c;
        // virtual: android.graphics.drawable.Drawable.getPadding -> boolean
        result = android.graphics.drawable.Drawable.getPadding(v1, v0);
        v1 = v11.mThumbDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getIntrinsicWidth -> int
        result = android.graphics.drawable.Drawable.getIntrinsicWidth(v1);
        v1 = result;
        v2 = v0.left; // int
        v1 -= v2;
        v2 = v0.right; // int
        v1 -= v2;
        v2 = v11.mThumbDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getIntrinsicHeight -> int
        result = android.graphics.drawable.Drawable.getIntrinsicHeight(v2);
        v2 = result;
        goto L_0080;
        v1 = 0;
        v2 = 0;
        v3 = v11.mShowText; // boolean
        if (v3 == null) goto L_00b4;
        v3 = v11.mOnLayout; // android.text.Layout
        // virtual: android.text.Layout.getWidth -> int
        result = android.text.Layout.getWidth(v3);
        v3 = result;
        v4 = v11.mOffLayout; // android.text.Layout
        // virtual: android.text.Layout.getWidth -> int
        result = android.text.Layout.getWidth(v4);
        v4 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v3, v4);
        v3 = result;
        v4 = v11.mThumbTextPadding; // int
        v4 = v4 * 2;
        v3 += v4;
        goto L_00b6;
        v3 = 0;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v3, v1);
        v4 = result;
        v11.mThumbWidth = v4; // int
        v4 = v11.mTrackDrawable; // android.graphics.drawable.Drawable
        if (v4 == null) goto L_00de;
        // virtual: android.graphics.drawable.Drawable.getPadding -> boolean
        result = android.graphics.drawable.Drawable.getPadding(v4, v0);
        v4 = v11.mTrackDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getIntrinsicHeight -> int
        result = android.graphics.drawable.Drawable.getIntrinsicHeight(v4);
        v4 = result;
        goto L_00e6;
        android.graphics.Rect.setEmpty(v0);
        v4 = 0;
        v5 = v0.left; // int
        v6 = v0.right; // int
        v7 = v11.mThumbDrawable; // android.graphics.drawable.Drawable
        if (v7 == null) goto L_0116;
        // static: androidx.appcompat.widget.DrawableUtils.getOpticalBounds -> android.graphics.Rect
        result = androidx.appcompat.widget.DrawableUtils.getOpticalBounds(v7);
        v7 = result;
        v8 = v7.left; // int
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v5, v8);
        v5 = result;
        v8 = v7.right; // int
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v6, v8);
        v6 = result;
        v7 = v11.mSwitchMinWidth; // int
        v8 = v11.mThumbWidth; // int
        v8 = v8 * 2;
        v8 += v5;
        v8 += v6;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v7, v8);
        v7 = result;
        // static: java.lang.Math.max -> int
        result = java.lang.Math.max(v4, v2);
        v8 = result;
        v11.mSwitchWidth = v7; // int
        v11.mSwitchHeight = v8; // int
        android.widget.CompoundButton.onMeasure(v11, v12, v13);
        // virtual: androidx.appcompat.widget.SwitchCompat.getMeasuredHeight -> int
        result = androidx.appcompat.widget.SwitchCompat.getMeasuredHeight(v11);
        v9 = result;
        if (v9 >= v8) goto L_015e;
        // virtual: androidx.appcompat.widget.SwitchCompat.getMeasuredWidthAndState -> int
        result = androidx.appcompat.widget.SwitchCompat.getMeasuredWidthAndState(v11);
        v10 = result;
        androidx.appcompat.widget.SwitchCompat.setMeasuredDimension(v11, v10, v8);
        return;
    }

    public int getChildDrawingOrder(int p0, int p1) {
        v2 = this;
        v3 = p0;
        android.widget.CompoundButton.onPopulateAccessibilityEvent(v2, v3);
        // virtual: androidx.appcompat.widget.SwitchCompat.isChecked -> boolean
        result = androidx.appcompat.widget.SwitchCompat.isChecked(v2);
        v0 = result;
        if (v0 == null) goto L_0020;
        v0 = v2.mTextOn; // java.lang.CharSequence
        goto L_0024;
        v0 = v2.mTextOff; // java.lang.CharSequence
        if (v0 == null) goto L_0036;
        // virtual: android.view.accessibility.AccessibilityEvent.getText -> java.util.List
        result = android.view.accessibility.AccessibilityEvent.getText(v3);
        v1 = result;
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v1, v0);
        return;
    }

    public long getChildItemId(android.view.View p0) {
        v9 = this;
        v10 = p0;
        v0 = v9.mVelocityTracker; // android.view.VelocityTracker
        android.view.VelocityTracker.addMovement(v0, v10);
        // virtual: android.view.MotionEvent.getActionMasked -> int
        result = android.view.MotionEvent.getActionMasked(v10);
        v0 = result;
        v1 = 2;
        v2 = 1;
        switch (v0) { /* packed/sparse-switch */ }
        goto L_016c;
        v3 = v9.mTouchMode; // int
        switch (v3) { /* packed/sparse-switch */ }
        goto L_010e;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v10);
        v1 = result;
        // direct: androidx.appcompat.widget.SwitchCompat.getThumbScrollRange -> int
        result = androidx.appcompat.widget.SwitchCompat.getThumbScrollRange(v9);
        v3 = result;
        v4 = v9.mTouchX; // float
        v4 = v1 - v4;
        v5 = 1.0f; // 0x3f800000
        v6 = 0;
        if (v3 == null) goto L_005e;
        v7 = (float) v3;
        v7 = v4 / v7;
        goto L_0070;
        v7 = cmpl-float(v4, v6);
        if (v7 <= 0) goto L_006c;
        v7 = 1.0f; // 0x3f800000
        goto L_0070;
        v7 = -1.0f; // 0xbf800000
        // static: androidx.appcompat.widget.ViewUtils.isLayoutRtl -> boolean
        result = androidx.appcompat.widget.ViewUtils.isLayoutRtl(v9);
        v8 = result;
        if (v8 == null) goto L_007e;
        v7 = -v7;
        v8 = v9.mThumbPosition; // float
        v8 += v7;
        // static: androidx.appcompat.widget.SwitchCompat.constrain -> float
        result = androidx.appcompat.widget.SwitchCompat.constrain(v8, v6, v5);
        v5 = result;
        v6 = v9.mThumbPosition; // float
        v6 = cmpl-float(v5, v6);
        if (v6 == null) goto L_00a2;
        v9.mTouchX = v1; // float
        androidx.appcompat.widget.SwitchCompat.setThumbPosition(v9, v5);
        return v2;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v10);
        v3 = result;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v10);
        v4 = result;
        v5 = v9.mTouchX; // float
        v5 = v3 - v5;
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v5);
        v5 = result;
        v6 = v9.mTouchSlop; // int
        v6 = (float) v6;
        v5 = cmpl-float(v5, v6);
        if (v5 > 0) goto L_00f0;
        v5 = v9.mTouchY; // float
        v5 = v4 - v5;
        // static: java.lang.Math.abs -> float
        result = java.lang.Math.abs(v5);
        v5 = result;
        v6 = v9.mTouchSlop; // int
        v6 = (float) v6;
        v5 = cmpl-float(v5, v6);
        if (v5 <= 0) goto L_010e;
        v9.mTouchMode = v1; // int
        // virtual: androidx.appcompat.widget.SwitchCompat.getParent -> android.view.ViewParent
        result = androidx.appcompat.widget.SwitchCompat.getParent(v9);
        v1 = result;
        android.view.ViewParent.requestDisallowInterceptTouchEvent(v1, v2);
        v9.mTouchX = v3; // float
        v9.mTouchY = v4; // float
        return v2;
        goto L_016c;
        v3 = v9.mTouchMode; // int
        if (v3 != v1) goto L_0126;
        androidx.appcompat.widget.SwitchCompat.stopDrag(v9, v10);
        // super: android.widget.CompoundButton.onTouchEvent -> boolean
        result = android.widget.CompoundButton.onTouchEvent(v9, v10);
        return v2;
        v1 = 0;
        v9.mTouchMode = v1; // int
        v1 = v9.mVelocityTracker; // android.view.VelocityTracker
        android.view.VelocityTracker.clear(v1);
        goto L_016c;
        // virtual: android.view.MotionEvent.getX -> float
        result = android.view.MotionEvent.getX(v10);
        v1 = result;
        // virtual: android.view.MotionEvent.getY -> float
        result = android.view.MotionEvent.getY(v10);
        v3 = result;
        // virtual: androidx.appcompat.widget.SwitchCompat.isEnabled -> boolean
        result = androidx.appcompat.widget.SwitchCompat.isEnabled(v9);
        v4 = result;
        if (v4 == null) goto L_016c;
        // direct: androidx.appcompat.widget.SwitchCompat.hitThumb -> boolean
        result = androidx.appcompat.widget.SwitchCompat.hitThumb(v9, v1, v3);
        v4 = result;
        if (v4 == null) goto L_016c;
        v9.mTouchMode = v2; // int
        v9.mTouchX = v1; // float
        v9.mTouchY = v3; // float
        // super: android.widget.CompoundButton.onTouchEvent -> boolean
        result = android.widget.CompoundButton.onTouchEvent(v9, v10);
        v1 = result;
        return v1;
        v0 = v0;
        v0 = (byte) v0;
        // op_0x79
        v0 = v0;
        // op_0x79
        v0 = v0;
        // direct: android.accessibilityservice.AccessibilityServiceInfo.getCanRetrieveWindowContent -> boolean
        result = android.accessibilityservice.AccessibilityServiceInfo.getCanRetrieveWindowContent();
        v0 = v0;
    }

    public androidx.recyclerview.widget.RecyclerView$ViewHolder getChildViewHolderInt(android.view.View p0) {
        v1 = this;
        v2 = p0;
        android.widget.CompoundButton.setChecked(v1, v2);
        // virtual: androidx.appcompat.widget.SwitchCompat.isChecked -> boolean
        result = androidx.appcompat.widget.SwitchCompat.isChecked(v1);
        v2 = result;
        // virtual: androidx.appcompat.widget.SwitchCompat.getWindowToken -> android.os.IBinder
        result = androidx.appcompat.widget.SwitchCompat.getWindowToken(v1);
        v0 = result;
        if (v0 == null) goto L_0036;
        // static: androidx.core.view.ViewCompat.isLaidOut -> boolean
        result = androidx.core.view.ViewCompat.isLaidOut(v1);
        v0 = result;
        if (v0 == null) goto L_0036;
        androidx.appcompat.widget.SwitchCompat.animateThumbToCheckedState(v1, v2);
        goto L_004e;
        androidx.appcompat.widget.SwitchCompat.cancelPositionAnimator(v1);
        if (v2 == null) goto L_0046;
        v0 = 1.0f; // 0x3f800000
        goto L_0048;
        v0 = 0;
        androidx.appcompat.widget.SwitchCompat.setThumbPosition(v1, v0);
        return;
    }

    public boolean getClipToPadding() {
        v1 = this;
        v2 = v7;
        // static: androidx.core.widget.TextViewCompat.wrapCustomSelectionActionModeCallback -> android.view.ActionMode$Callback
        result = androidx.core.widget.TextViewCompat.wrapCustomSelectionActionModeCallback(v1, v2);
        v0 = result;
        android.widget.CompoundButton.setCustomSelectionActionModeCallback(v1, v0);
        return;
    }

    public android.content.Context getContext() {
        v1 = this;
        v2 = v7;
        v0 = v1.mShowText; // boolean
        if (v0 == v2) goto L_001a;
        v1.mShowText = v2; // boolean
        androidx.appcompat.widget.SwitchCompat.requestLayout(v1);
        return;
    }

    public void getDecoratedBoundsWithMargins(android.view.View p0, android.graphics.Rect p1) {
        v0 = this;
        v1 = p0;
        v0.mSplitTrack = v1; // boolean
        androidx.appcompat.widget.SwitchCompat.invalidate(v0);
        return;
    }

    public void getDecoratedBoundsWithMarginsInt(android.view.View p0, android.graphics.Rect p1) {
        v0 = this;
        v1 = p0;
        v0.mSwitchMinWidth = v1; // int
        androidx.appcompat.widget.SwitchCompat.requestLayout(v0);
        return;
    }

    public int getDeepestFocusedViewWithId(android.view.View p0) {
        v0 = this;
        v1 = p0;
        v0.mSwitchPadding = v1; // int
        androidx.appcompat.widget.SwitchCompat.requestLayout(v0);
        return;
    }

    public int getDescendantFocusability() {
        v8 = this;
        v9 = v15;
        v10 = v16;
        v0 = androidx.appcompat.R$styleable.TextAppearance; // static int[]
        // static: androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes -> androidx.appcompat.widget.TintTypedArray
        result = androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(v9, v10, v0);
        v0 = result;
        v1 = androidx.appcompat.R$styleable.TextAppearance_android_textColor; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.widget.TintTypedArray.getColorStateList(v0, v1);
        v1 = result;
        if (v1 == null) goto L_002e;
        v8.mTextColors = v1; // android.content.res.ColorStateList
        goto L_003a;
        // virtual: androidx.appcompat.widget.SwitchCompat.getTextColors -> android.content.res.ColorStateList
        result = androidx.appcompat.widget.SwitchCompat.getTextColors(v8);
        v2 = result;
        v8.mTextColors = v2; // android.content.res.ColorStateList
        v2 = androidx.appcompat.R$styleable.TextAppearance_android_textSize; // static int
        v3 = 0;
        // virtual: androidx.appcompat.widget.TintTypedArray.getDimensionPixelSize -> int
        result = androidx.appcompat.widget.TintTypedArray.getDimensionPixelSize(v0, v2, v3);
        v2 = result;
        if (v2 == null) goto L_0074;
        v4 = (float) v2;
        v5 = v8.mTextPaint; // android.text.TextPaint
        // virtual: android.text.TextPaint.getTextSize -> float
        result = android.text.TextPaint.getTextSize(v5);
        v5 = result;
        v4 = cmpl-float(v4, v5);
        if (v4 == null) goto L_0074;
        v4 = v8.mTextPaint; // android.text.TextPaint
        v5 = (float) v2;
        android.text.TextPaint.setTextSize(v4, v5);
        androidx.appcompat.widget.SwitchCompat.requestLayout(v8);
        v4 = androidx.appcompat.R$styleable.TextAppearance_android_typeface; // static int
        v5 = -1;
        // virtual: androidx.appcompat.widget.TintTypedArray.getInt -> int
        result = androidx.appcompat.widget.TintTypedArray.getInt(v0, v4, v5);
        v4 = result;
        v6 = androidx.appcompat.R$styleable.TextAppearance_android_textStyle; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getInt -> int
        result = androidx.appcompat.widget.TintTypedArray.getInt(v0, v6, v5);
        v5 = result;
        androidx.appcompat.widget.SwitchCompat.setSwitchTypefaceByIndex(v8, v4, v5);
        v6 = androidx.appcompat.R$styleable.TextAppearance_textAllCaps; // static int
        // virtual: androidx.appcompat.widget.TintTypedArray.getBoolean -> boolean
        result = androidx.appcompat.widget.TintTypedArray.getBoolean(v0, v6, v3);
        v3 = result;
        if (v3 == null) goto L_00bc;
        v6 = new androidx.appcompat.text.AllCapsTransformationMethod();
        // virtual: androidx.appcompat.widget.SwitchCompat.getContext -> android.content.Context
        result = androidx.appcompat.widget.SwitchCompat.getContext(v8);
        v7 = result;
        v6 = /* new androidx.appcompat.text.AllCapsTransformationMethod(v7); */ androidx.appcompat.text.AllCapsTransformationMethod.<init>(v6, v7);
        v8.mSwitchTransformationMethod = v6; // android.text.method.TransformationMethod
        goto L_00c2;
        v6 = 0;
        v8.mSwitchTransformationMethod = v6; // android.text.method.TransformationMethod
        androidx.appcompat.widget.TintTypedArray.recycle(v0);
        return;
    }

    public long getDrawingTime() {
        v1 = this;
        v2 = v7;
        v0 = v1.mTextPaint; // android.text.TextPaint
        // virtual: android.text.TextPaint.getTypeface -> android.graphics.Typeface
        result = android.text.TextPaint.getTypeface(v0);
        v0 = result;
        if (v0 == null) goto L_0030;
        v0 = v1.mTextPaint; // android.text.TextPaint
        // virtual: android.text.TextPaint.getTypeface -> android.graphics.Typeface
        result = android.text.TextPaint.getTypeface(v0);
        v0 = result;
        // virtual: android.graphics.Typeface.equals -> boolean
        result = android.graphics.Typeface.equals(v0, v2);
        v0 = result;
        if (v0 == null) goto L_0044;
        v0 = v1.mTextPaint; // android.text.TextPaint
        // virtual: android.text.TextPaint.getTypeface -> android.graphics.Typeface
        result = android.text.TextPaint.getTypeface(v0);
        v0 = result;
        if (v0 != null) goto L_005a;
        if (v2 == null) goto L_005a;
        v0 = v1.mTextPaint; // android.text.TextPaint
        // virtual: android.text.TextPaint.setTypeface -> android.graphics.Typeface
        result = android.text.TextPaint.setTypeface(v0, v2);
        androidx.appcompat.widget.SwitchCompat.requestLayout(v1);
        androidx.appcompat.widget.SwitchCompat.invalidate(v1);
        return;
    }

    public androidx.recyclerview.widget.RecyclerView$EdgeEffectFactory getEdgeEffectFactory() {
        v6 = this;
        v7 = v13;
        v8 = v14;
        v0 = 0;
        v1 = 0;
        if (v8 <= 0) goto L_0070;
        if (v7 != null) goto L_0022;
        // static: android.graphics.Typeface.defaultFromStyle -> android.graphics.Typeface
        result = android.graphics.Typeface.defaultFromStyle(v8);
        v7 = result;
        goto L_002a;
        // static: android.graphics.Typeface.create -> android.graphics.Typeface
        result = android.graphics.Typeface.create(v7, v8);
        v7 = result;
        androidx.appcompat.widget.SwitchCompat.setSwitchTypeface(v6, v7);
        if (v7 == null) goto L_003e;
        // virtual: android.graphics.Typeface.getStyle -> int
        result = android.graphics.Typeface.getStyle(v7);
        v2 = result;
        goto L_0040;
        v2 = 0;
        v3 = ~v2;
        v3 &= v8;
        v4 = v6.mTextPaint; // android.text.TextPaint
        v5 = v3 & 1;
        if (v5 == null) goto L_0052;
        v1 = 1;
        android.text.TextPaint.setFakeBoldText(v4, v1);
        v1 = v6.mTextPaint; // android.text.TextPaint
        v4 = v3 & 2;
        if (v4 == null) goto L_0068;
        v0 = -0.25f; // 0xbe800000
        android.text.TextPaint.setTextSkewX(v1, v0);
        goto L_008a;
        v2 = v6.mTextPaint; // android.text.TextPaint
        android.text.TextPaint.setFakeBoldText(v2, v1);
        v1 = v6.mTextPaint; // android.text.TextPaint
        android.text.TextPaint.setTextSkewX(v1, v0);
        androidx.appcompat.widget.SwitchCompat.setSwitchTypeface(v6, v7);
        return;
    }

    public java.lang.String getFullClassName(android.content.Context p0, java.lang.String p1) {
        v0 = this;
        v1 = p0;
        v0.mTextOff = v1; // java.lang.CharSequence
        androidx.appcompat.widget.SwitchCompat.requestLayout(v0);
        return;
    }

    public int getHeight() {
        v0 = this;
        v1 = v6;
        v0.mTextOn = v1; // java.lang.CharSequence
        androidx.appcompat.widget.SwitchCompat.requestLayout(v0);
        return;
    }

    public androidx.recyclerview.widget.RecyclerView$ItemAnimator getItemAnimator() {
        v2 = this;
        v3 = v8;
        v0 = v2.mThumbDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0018;
        v1 = 0;
        android.graphics.drawable.Drawable.setCallback(v0, v1);
        v2.mThumbDrawable = v3; // android.graphics.drawable.Drawable
        if (v3 == null) goto L_0026;
        android.graphics.drawable.Drawable.setCallback(v3, v2);
        androidx.appcompat.widget.SwitchCompat.requestLayout(v2);
        return;
    }

     android.graphics.Rect getItemDecorInsetsForChild(android.view.View p0) {
        v0 = this;
        v1 = p0;
        v0.mThumbPosition = v1; // float
        androidx.appcompat.widget.SwitchCompat.invalidate(v0);
        return;
    }

    public androidx.recyclerview.widget.RecyclerView$ItemDecoration getItemDecorationAt(int p0) {
        v1 = this;
        v2 = p0;
        // virtual: androidx.appcompat.widget.SwitchCompat.getContext -> android.content.Context
        result = androidx.appcompat.widget.SwitchCompat.getContext(v1);
        v0 = result;
        // static: androidx.appcompat.content.res.AppCompatResources.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.content.res.AppCompatResources.getDrawable(v0, v2);
        v0 = result;
        androidx.appcompat.widget.SwitchCompat.setThumbDrawable(v1, v0);
        return;
    }

    public int getItemDecorationCount() {
        v0 = this;
        v1 = v6;
        v0.mThumbTextPadding = v1; // int
        androidx.appcompat.widget.SwitchCompat.requestLayout(v0);
        return;
    }

    public androidx.recyclerview.widget.RecyclerView$LayoutManager getLayoutManager() {
        v1 = this;
        v2 = v7;
        v1.mThumbTintList = v2; // android.content.res.ColorStateList
        v0 = 1;
        v1.mHasThumbTint = v0; // boolean
        androidx.appcompat.widget.SwitchCompat.applyThumbTint(v1);
        return;
    }

    public int getMaxFlingVelocity() {
        v1 = this;
        v2 = v7;
        v1.mThumbTintMode = v2; // android.graphics.PorterDuff$Mode
        v0 = 1;
        v1.mHasThumbTintMode = v0; // boolean
        androidx.appcompat.widget.SwitchCompat.applyThumbTint(v1);
        return;
    }

    public int getMeasuredHeight() {
        v2 = this;
        v3 = v8;
        v0 = v2.mTrackDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0018;
        v1 = 0;
        android.graphics.drawable.Drawable.setCallback(v0, v1);
        v2.mTrackDrawable = v3; // android.graphics.drawable.Drawable
        if (v3 == null) goto L_0026;
        android.graphics.drawable.Drawable.setCallback(v3, v2);
        androidx.appcompat.widget.SwitchCompat.requestLayout(v2);
        return;
    }

    public int getMeasuredWidth() {
        v1 = this;
        v2 = v7;
        // virtual: androidx.appcompat.widget.SwitchCompat.getContext -> android.content.Context
        result = androidx.appcompat.widget.SwitchCompat.getContext(v1);
        v0 = result;
        // static: androidx.appcompat.content.res.AppCompatResources.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.content.res.AppCompatResources.getDrawable(v0, v2);
        v0 = result;
        androidx.appcompat.widget.SwitchCompat.setTrackDrawable(v1, v0);
        return;
    }

    public int getMinFlingVelocity() {
        v1 = this;
        v2 = v7;
        v1.mTrackTintList = v2; // android.content.res.ColorStateList
        v0 = 1;
        v1.mHasTrackTint = v0; // boolean
        androidx.appcompat.widget.SwitchCompat.applyTrackTint(v1);
        return;
    }

    public long getNanoTime() {
        v1 = this;
        v2 = v7;
        v1.mTrackTintMode = v2; // android.graphics.PorterDuff$Mode
        v0 = 1;
        v1.mHasTrackTintMode = v0; // boolean
        androidx.appcompat.widget.SwitchCompat.applyTrackTint(v1);
        return;
    }

    public int getOverScrollMode() {
        v1 = this;
        // virtual: androidx.appcompat.widget.SwitchCompat.isChecked -> boolean
        result = androidx.appcompat.widget.SwitchCompat.isChecked(v1);
        v0 = result;
        v0 = v0 ^ 1;
        androidx.appcompat.widget.SwitchCompat.setChecked(v1, v0);
        return;
    }

    protected int getPaddingBottom() {
        v1 = this;
        v2 = v7;
        // super: android.widget.CompoundButton.verifyDrawable -> boolean
        result = android.widget.CompoundButton.verifyDrawable(v1, v2);
        v0 = result;
        if (v0 != null) goto L_002a;
        v0 = v1.mThumbDrawable; // android.graphics.drawable.Drawable
        if (v2 == v0) goto L_002a;
        v0 = v1.mTrackDrawable; // android.graphics.drawable.Drawable
        if (v2 != v0) goto L_0026;
        goto L_002a;
        v0 = 0;
        goto L_002c;
        v0 = 1;
        return v0;
    }

}
