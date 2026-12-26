package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/TintTypedArray;
public class TintTypedArray {


    // --- Instance Fields ---
    private final android.content.Context mContext;
    private android.util.TypedValue mTypedValue;
    private final android.content.res.TypedArray mWrapped;

    private void TintTypedArray(android.content.Context p0, android.content.res.TypedArray p1) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.mContext = v1; // android.content.Context
        v0.mWrapped = v2; // android.content.res.TypedArray
        return;
    }

    public static androidx.appcompat.widget.TintTypedArray obtainStyledAttributes(android.content.Context p0, int p1, int[] p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = new androidx.appcompat.widget.TintTypedArray();
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v2, v3, v4);
        v1 = result;
        v0 = /* new androidx.appcompat.widget.TintTypedArray(v2, v1); */ androidx.appcompat.widget.TintTypedArray.<init>(v0, v2, v1);
        return v0;
    }

    public static androidx.appcompat.widget.TintTypedArray obtainStyledAttributes(android.content.Context p0, android.util.AttributeSet p1, int[] p2) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v0 = new androidx.appcompat.widget.TintTypedArray();
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v2, v3, v4);
        v1 = result;
        v0 = /* new androidx.appcompat.widget.TintTypedArray(v2, v1); */ androidx.appcompat.widget.TintTypedArray.<init>(v0, v2, v1);
        return v0;
    }

    public static androidx.appcompat.widget.TintTypedArray obtainStyledAttributes(android.content.Context p0, android.util.AttributeSet p1, int[] p2, int p3, int p4) {
        v2 = p0;
        v3 = p1;
        v4 = p2;
        v5 = p3;
        v6 = p4;
        v0 = new androidx.appcompat.widget.TintTypedArray();
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v2, v3, v4, v5, v6);
        v1 = result;
        v0 = /* new androidx.appcompat.widget.TintTypedArray(v2, v1); */ androidx.appcompat.widget.TintTypedArray.<init>(v0, v2, v1);
        return v0;
    }

    public void repositionShadowingViews() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mWrapped; // android.content.res.TypedArray
        // virtual: android.content.res.TypedArray.getBoolean -> boolean
        result = android.content.res.TypedArray.getBoolean(v0, v2, v3);
        v0 = result;
        return v0;
    }

    public void requestChildFocus(android.view.View p0, android.view.View p1) {
        v1 = this;
        v0 = v1.mWrapped; // android.content.res.TypedArray
        // virtual: android.content.res.TypedArray.getChangingConfigurations -> int
        result = android.content.res.TypedArray.getChangingConfigurations(v0);
        v0 = result;
        return v0;
    }

    public void requestChildOnScreen(android.view.View p0, android.view.View p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = v1.mWrapped; // android.content.res.TypedArray
        // virtual: android.content.res.TypedArray.getColor -> int
        result = android.content.res.TypedArray.getColor(v0, v2, v3);
        v0 = result;
        return v0;
    }

    public boolean requestChildRectangleOnScreen(android.view.View p0, android.graphics.Rect p1, boolean p2) {
        v2 = this;
        v3 = p0;
        v0 = v2.mWrapped; // android.content.res.TypedArray
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v0, v3);
        v0 = result;
        if (v0 == null) goto L_003c;
        v0 = v2.mWrapped; // android.content.res.TypedArray
        v1 = 0;
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v0, v3, v1);
        v0 = result;
        if (v0 == null) goto L_003c;
        v1 = v2.mContext; // android.content.Context
        // static: androidx.appcompat.content.res.AppCompatResources.getColorStateList -> android.content.res.ColorStateList
        result = androidx.appcompat.content.res.AppCompatResources.getColorStateList(v1, v0);
        v1 = result;
        if (v1 == null) goto L_003c;
        return v1;
        v0 = v2.mWrapped; // android.content.res.TypedArray
        // virtual: android.content.res.TypedArray.getColorStateList -> android.content.res.ColorStateList
        result = android.content.res.TypedArray.getColorStateList(v0, v3);
        v0 = result;
        return v0;
    }

    public void requestDisallowInterceptTouchEvent(boolean p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = v1.mWrapped; // android.content.res.TypedArray
        // virtual: android.content.res.TypedArray.getDimension -> float
        result = android.content.res.TypedArray.getDimension(v0, v2, v3);
        v0 = result;
        return v0;
    }

    public boolean requestFocus() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mWrapped; // android.content.res.TypedArray
        // virtual: android.content.res.TypedArray.getDimensionPixelOffset -> int
        result = android.content.res.TypedArray.getDimensionPixelOffset(v0, v2, v3);
        v0 = result;
        return v0;
    }

    public void requestLayout() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mWrapped; // android.content.res.TypedArray
        // virtual: android.content.res.TypedArray.getDimensionPixelSize -> int
        result = android.content.res.TypedArray.getDimensionPixelSize(v0, v2, v3);
        v0 = result;
        return v0;
    }

    public void resetFocusInfo() {
        v2 = this;
        v3 = v8;
        v0 = v2.mWrapped; // android.content.res.TypedArray
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v0, v3);
        v0 = result;
        if (v0 == null) goto L_0038;
        v0 = v2.mWrapped; // android.content.res.TypedArray
        v1 = 0;
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v0, v3, v1);
        v0 = result;
        if (v0 == null) goto L_0038;
        v1 = v2.mContext; // android.content.Context
        // static: androidx.appcompat.content.res.AppCompatResources.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.content.res.AppCompatResources.getDrawable(v1, v0);
        v1 = result;
        return v1;
        v0 = v2.mWrapped; // android.content.res.TypedArray
        // virtual: android.content.res.TypedArray.getDrawable -> android.graphics.drawable.Drawable
        result = android.content.res.TypedArray.getDrawable(v0, v3);
        v0 = result;
        return v0;
    }

    public void resetTouch() {
        v4 = this;
        v5 = v10;
        v0 = v4.mWrapped; // android.content.res.TypedArray
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v0, v5);
        v0 = result;
        if (v0 == null) goto L_0042;
        v0 = v4.mWrapped; // android.content.res.TypedArray
        v1 = 0;
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v0, v5, v1);
        v0 = result;
        if (v0 == null) goto L_0042;
        // static: androidx.appcompat.widget.AppCompatDrawableManager.get -> androidx.appcompat.widget.AppCompatDrawableManager
        result = androidx.appcompat.widget.AppCompatDrawableManager.get();
        v1 = result;
        v2 = v4.mContext; // android.content.Context
        v3 = 1;
        // virtual: androidx.appcompat.widget.AppCompatDrawableManager.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.widget.AppCompatDrawableManager.getDrawable(v1, v2, v0, v3);
        v1 = result;
        return v1;
        v0 = 0;
        return v0;
    }

    public void saveFocusInfo() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mWrapped; // android.content.res.TypedArray
        // virtual: android.content.res.TypedArray.getFloat -> float
        result = android.content.res.TypedArray.getFloat(v0, v2, v3);
        v0 = result;
        return v0;
    }

    public void saveOldPositions() {
        v3 = this;
        v4 = v11;
        v5 = v12;
        v6 = v13;
        v0 = v3.mWrapped; // android.content.res.TypedArray
        v1 = 0;
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v0, v4, v1);
        v0 = result;
        if (v0 != null) goto L_0026;
        v1 = 0;
        return v1;
        v1 = v3.mTypedValue; // android.util.TypedValue
        if (v1 != null) goto L_003c;
        v1 = new android.util.TypedValue();
        v1 = /* new android.util.TypedValue(); */ android.util.TypedValue.<init>(v1);
        v3.mTypedValue = v1; // android.util.TypedValue
        v1 = v3.mContext; // android.content.Context
        v2 = v3.mTypedValue; // android.util.TypedValue
        // static: androidx.core.content.res.ResourcesCompat.getFont -> android.graphics.Typeface
        result = androidx.core.content.res.ResourcesCompat.getFont(v1, v0, v2, v5, v6);
        v1 = result;
        return v1;
    }

    public void scrollBy(int p0, int p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = v12;
        v5 = v13;
        v0 = v1.mWrapped; // android.content.res.TypedArray
        // virtual: android.content.res.TypedArray.getFraction -> float
        result = android.content.res.TypedArray.getFraction(v0, v2, v3, v4, v5);
        v0 = result;
        return v0;
    }

    public boolean scrollByInternal(int p0, int p1, android.view.MotionEvent p2) {
        v1 = this;
        v2 = p0;
        v0 = v1.mWrapped; // android.content.res.TypedArray
        // virtual: android.content.res.TypedArray.getIndex -> int
        result = android.content.res.TypedArray.getIndex(v0, v2);
        v0 = result;
        return v0;
    }

    public void scrollStep(int p0, int p1, int[] p2) {
        v1 = this;
        v0 = v1.mWrapped; // android.content.res.TypedArray
        // virtual: android.content.res.TypedArray.getIndexCount -> int
        result = android.content.res.TypedArray.getIndexCount(v0);
        v0 = result;
        return v0;
    }

    public void scrollTo(int p0, int p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v0 = v1.mWrapped; // android.content.res.TypedArray
        // virtual: android.content.res.TypedArray.getInt -> int
        result = android.content.res.TypedArray.getInt(v0, v2, v3);
        v0 = result;
        return v0;
    }

    public void scrollToPosition(int p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = v1.mWrapped; // android.content.res.TypedArray
        // virtual: android.content.res.TypedArray.getInteger -> int
        result = android.content.res.TypedArray.getInteger(v0, v2, v3);
        v0 = result;
        return v0;
    }

    public void sendAccessibilityEventUnchecked(android.view.accessibility.AccessibilityEvent p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = v1.mWrapped; // android.content.res.TypedArray
        // virtual: android.content.res.TypedArray.getLayoutDimension -> int
        result = android.content.res.TypedArray.getLayoutDimension(v0, v2, v3);
        v0 = result;
        return v0;
    }

    public void setAccessibilityDelegateCompat(androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = v1.mWrapped; // android.content.res.TypedArray
        // virtual: android.content.res.TypedArray.getLayoutDimension -> int
        result = android.content.res.TypedArray.getLayoutDimension(v0, v2, v3);
        v0 = result;
        return v0;
    }

    public void setAdapter(androidx.recyclerview.widget.RecyclerView$Adapter p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mWrapped; // android.content.res.TypedArray
        // virtual: android.content.res.TypedArray.getNonResourceString -> java.lang.String
        result = android.content.res.TypedArray.getNonResourceString(v0, v2);
        v0 = result;
        return v0;
    }

    public void setAdapterInternal(androidx.recyclerview.widget.RecyclerView$Adapter p0, boolean p1, boolean p2) {
        v1 = this;
        v0 = v1.mWrapped; // android.content.res.TypedArray
        // virtual: android.content.res.TypedArray.getPositionDescription -> java.lang.String
        result = android.content.res.TypedArray.getPositionDescription(v0);
        v0 = result;
        return v0;
    }

    public void setChildDrawingOrderCallback(androidx.recyclerview.widget.RecyclerView$ChildDrawingOrderCallback p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = v1.mWrapped; // android.content.res.TypedArray
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v0, v2, v3);
        v0 = result;
        return v0;
    }

    public boolean setChildImportantForAccessibilityInternal(androidx.recyclerview.widget.RecyclerView$ViewHolder p0, int p1) {
        v1 = this;
        v0 = v1.mWrapped; // android.content.res.TypedArray
        // virtual: android.content.res.TypedArray.getResources -> android.content.res.Resources
        result = android.content.res.TypedArray.getResources(v0);
        v0 = result;
        return v0;
    }

    public void setChildrenDrawingOrderEnabled(boolean p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mWrapped; // android.content.res.TypedArray
        // virtual: android.content.res.TypedArray.getString -> java.lang.String
        result = android.content.res.TypedArray.getString(v0, v2);
        v0 = result;
        return v0;
    }

    public void setClipToPadding(boolean p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mWrapped; // android.content.res.TypedArray
        // virtual: android.content.res.TypedArray.getText -> java.lang.CharSequence
        result = android.content.res.TypedArray.getText(v0, v2);
        v0 = result;
        return v0;
    }

    public void setDescendantFocusability(int p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mWrapped; // android.content.res.TypedArray
        // virtual: android.content.res.TypedArray.getTextArray -> java.lang.CharSequence[]
        result = android.content.res.TypedArray.getTextArray(v0, v2);
        v0 = result;
        return v0;
    }

    public void setEdgeEffectFactory(androidx.recyclerview.widget.RecyclerView$EdgeEffectFactory p0) {
        v2 = this;
        v3 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0022;
        v0 = v2.mWrapped; // android.content.res.TypedArray
        // virtual: android.content.res.TypedArray.getType -> int
        result = android.content.res.TypedArray.getType(v0, v3);
        v0 = result;
        return v0;
        v0 = v2.mTypedValue; // android.util.TypedValue
        if (v0 != null) goto L_0038;
        v0 = new android.util.TypedValue();
        v0 = /* new android.util.TypedValue(); */ android.util.TypedValue.<init>(v0);
        v2.mTypedValue = v0; // android.util.TypedValue
        v0 = v2.mWrapped; // android.content.res.TypedArray
        v1 = v2.mTypedValue; // android.util.TypedValue
        // virtual: android.content.res.TypedArray.getValue -> boolean
        result = android.content.res.TypedArray.getValue(v0, v3, v1);
        v0 = v2.mTypedValue; // android.util.TypedValue
        v0 = v0.type; // int
        return v0;
    }

    public void setFocusableInTouchMode(boolean p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = v1.mWrapped; // android.content.res.TypedArray
        // virtual: android.content.res.TypedArray.getValue -> boolean
        result = android.content.res.TypedArray.getValue(v0, v2, v3);
        v0 = result;
        return v0;
    }

    public void setHasFixedSize(boolean p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mWrapped; // android.content.res.TypedArray
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v0, v2);
        v0 = result;
        return v0;
    }

    public void setItemAnimator(androidx.recyclerview.widget.RecyclerView$ItemAnimator p0) {
        v1 = this;
        v0 = v1.mWrapped; // android.content.res.TypedArray
        // virtual: android.content.res.TypedArray.length -> int
        result = android.content.res.TypedArray.length(v0);
        v0 = result;
        return v0;
    }

    public void setMeasuredDimension(int p0, int p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mWrapped; // android.content.res.TypedArray
        // virtual: android.content.res.TypedArray.peekValue -> android.util.TypedValue
        result = android.content.res.TypedArray.peekValue(v0, v2);
        v0 = result;
        return v0;
    }

    public void setNestedScrollingEnabled(boolean p0) {
        v1 = this;
        v0 = v1.mWrapped; // android.content.res.TypedArray
        android.content.res.TypedArray.recycle(v0);
        return;
    }

}
