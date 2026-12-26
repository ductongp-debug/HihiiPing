package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/DrawableUtils;
public class DrawableUtils {

    // --- Static Fields ---
    public static final android.graphics.Rect INSETS_NONE;
    private static java.lang.String TAG;
    private static java.lang.String VECTOR_DRAWABLE_CLAZZ_NAME;
    private static java.lang.Class sInsetsClazz;

    static {
        v0 = "DrawableUtils";
        androidx.appcompat.widget.DrawableUtils.TAG = v0; // static java.lang.String
        v0 = "android.graphics.drawable.VectorDrawable";
        androidx.appcompat.widget.DrawableUtils.VECTOR_DRAWABLE_CLAZZ_NAME = v0; // static java.lang.String
        v0 = new android.graphics.Rect();
        v0 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v0);
        androidx.appcompat.widget.DrawableUtils.INSETS_NONE = v0; // static android.graphics.Rect
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 18;
        if (v0 < v1) goto L_0044;
        v0 = "android.graphics.Insets";
        // static: java.lang.Class.forName -> java.lang.Class
        result = java.lang.Class.forName(v0);
        v0 = result;
        androidx.appcompat.widget.DrawableUtils.sInsetsClazz = v0; // static java.lang.Class
        goto L_0044;
        v0 = exception;
        return;
    }

    private void DrawableUtils() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static boolean canSafelyMutateDrawable(android.graphics.drawable.Drawable p0) {
        v8 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 15;
        v2 = 0;
        if (v0 >= v1) goto L_001c;
        v0 = (v8 instanceof android.graphics.drawable.InsetDrawable) ? 1 : 0;
        if (v0 == null) goto L_001c;
        return v2;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        if (v0 >= v1) goto L_002e;
        v0 = (v8 instanceof android.graphics.drawable.GradientDrawable) ? 1 : 0;
        if (v0 == null) goto L_002e;
        return v2;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 17;
        if (v0 >= v1) goto L_0044;
        v0 = (v8 instanceof android.graphics.drawable.LayerDrawable) ? 1 : 0;
        if (v0 == null) goto L_0044;
        return v2;
        v0 = (v8 instanceof android.graphics.drawable.DrawableContainer) ? 1 : 0;
        if (v0 == null) goto L_008c;
        // virtual: android.graphics.drawable.Drawable.getConstantState -> android.graphics.drawable.Drawable$ConstantState
        result = android.graphics.drawable.Drawable.getConstantState(v8);
        v0 = result;
        v1 = (v0 instanceof android.graphics.drawable.DrawableContainer$DrawableContainerState) ? 1 : 0;
        if (v1 == null) goto L_008a;
        v1 = v0;
        v1 = (android.graphics.drawable.DrawableContainer$DrawableContainerState) v0;
        // virtual: android.graphics.drawable.DrawableContainer$DrawableContainerState.getChildren -> android.graphics.drawable.Drawable[]
        result = android.graphics.drawable.DrawableContainer$DrawableContainerState.getChildren(v1);
        v3 = result;
        v4 = v3.length;
        v5 = 0;
        if (v5 >= v4) goto L_008a;
        v6 = v0[v3];
        // static: androidx.appcompat.widget.DrawableUtils.canSafelyMutateDrawable -> boolean
        result = androidx.appcompat.widget.DrawableUtils.canSafelyMutateDrawable(v6);
        v7 = result;
        if (v7 != null) goto L_0084;
        return v2;
        v5 = v5 + 1;
        goto L_006e;
        goto L_00ec;
        v0 = (v8 instanceof androidx.core.graphics.drawable.WrappedDrawable) ? 1 : 0;
        if (v0 == null) goto L_00ac;
        v0 = v8;
        v0 = (androidx.core.graphics.drawable.WrappedDrawable) v0;
        // interface: androidx.core.graphics.drawable.WrappedDrawable.getWrappedDrawable -> android.graphics.drawable.Drawable
        result = androidx.core.graphics.drawable.WrappedDrawable.getWrappedDrawable(v0);
        v0 = result;
        // static: androidx.appcompat.widget.DrawableUtils.canSafelyMutateDrawable -> boolean
        result = androidx.appcompat.widget.DrawableUtils.canSafelyMutateDrawable(v0);
        v0 = result;
        return v0;
        v0 = (v8 instanceof androidx.appcompat.graphics.drawable.DrawableWrapper) ? 1 : 0;
        if (v0 == null) goto L_00cc;
        v0 = v8;
        v0 = (androidx.appcompat.graphics.drawable.DrawableWrapper) v0;
        // virtual: androidx.appcompat.graphics.drawable.DrawableWrapper.getWrappedDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.graphics.drawable.DrawableWrapper.getWrappedDrawable(v0);
        v0 = result;
        // static: androidx.appcompat.widget.DrawableUtils.canSafelyMutateDrawable -> boolean
        result = androidx.appcompat.widget.DrawableUtils.canSafelyMutateDrawable(v0);
        v0 = result;
        return v0;
        v0 = (v8 instanceof android.graphics.drawable.ScaleDrawable) ? 1 : 0;
        if (v0 == null) goto L_00ec;
        v0 = v8;
        v0 = (android.graphics.drawable.ScaleDrawable) v0;
        // virtual: android.graphics.drawable.ScaleDrawable.getDrawable -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.ScaleDrawable.getDrawable(v0);
        v0 = result;
        // static: androidx.appcompat.widget.DrawableUtils.canSafelyMutateDrawable -> boolean
        result = androidx.appcompat.widget.DrawableUtils.canSafelyMutateDrawable(v0);
        v0 = result;
        return v0;
        v0 = 1;
        return v0;
    }

    static void fixDrawable(android.graphics.drawable.Drawable p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 != v1) goto L_0038;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v2);
        v0 = result;
        // virtual: java.lang.Class.getName -> java.lang.String
        result = java.lang.Class.getName(v0);
        v0 = result;
        v1 = "android.graphics.drawable.VectorDrawable";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v1, v0);
        v0 = result;
        if (v0 == null) goto L_0038;
        androidx.appcompat.widget.DrawableUtils.fixVectorDrawableTinting(v2);
        return;
    }

    private static void fixVectorDrawableTinting(android.graphics.drawable.Drawable p0) {
        v2 = p0;
        // virtual: android.graphics.drawable.Drawable.getState -> int[]
        result = android.graphics.drawable.Drawable.getState(v2);
        v0 = result;
        if (v0 == null) goto L_0024;
        v1 = v0.length;
        if (v1 != null) goto L_0018;
        goto L_0024;
        v1 = androidx.appcompat.widget.ThemeUtils.EMPTY_STATE_SET; // static int[]
        // virtual: android.graphics.drawable.Drawable.setState -> boolean
        result = android.graphics.drawable.Drawable.setState(v2, v1);
        goto L_002e;
        v1 = androidx.appcompat.widget.ThemeUtils.CHECKED_STATE_SET; // static int[]
        // virtual: android.graphics.drawable.Drawable.setState -> boolean
        result = android.graphics.drawable.Drawable.setState(v2, v1);
        // virtual: android.graphics.drawable.Drawable.setState -> boolean
        result = android.graphics.drawable.Drawable.setState(v2, v0);
        return;
    }

    public static android.graphics.Rect getOpticalBounds(android.graphics.drawable.Drawable p0) {
        v11 = p0;
        v0 = androidx.appcompat.widget.DrawableUtils.sInsetsClazz; // static java.lang.Class
        if (v0 == null) goto L_0134;
        // static: androidx.core.graphics.drawable.DrawableCompat.unwrap -> android.graphics.drawable.Drawable
        result = androidx.core.graphics.drawable.DrawableCompat.unwrap(v11);
        v0 = result;
        v11 = v0;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v11);
        v0 = result;
        v1 = "getOpticalInsets";
        v2 = 0;
        v3 = new java.lang.Class[v2];
        // virtual: java.lang.Class.getMethod -> java.lang.reflect.Method
        result = java.lang.Class.getMethod(v0, v1, v3);
        v0 = result;
        v1 = new java.lang.Object[v2];
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v0, v11, v1);
        v1 = result;
        if (v1 == null) goto L_011e;
        v3 = new android.graphics.Rect();
        v3 = /* new android.graphics.Rect(); */ android.graphics.Rect.<init>(v3);
        v4 = androidx.appcompat.widget.DrawableUtils.sInsetsClazz; // static java.lang.Class
        // virtual: java.lang.Class.getFields -> java.lang.reflect.Field[]
        result = java.lang.Class.getFields(v4);
        v4 = result;
        v5 = v4.length;
        v6 = 0;
        if (v6 >= v5) goto L_011c;
        v7 = v0[v4];
        // virtual: java.lang.reflect.Field.getName -> java.lang.String
        result = java.lang.reflect.Field.getName(v7);
        v8 = result;
        v9 = -1;
        // virtual: java.lang.String.hashCode -> int
        result = java.lang.String.hashCode(v8);
        v10 = result;
        switch (v10) { /* packed/sparse-switch */ }
        goto L_00d4;
        v10 = "right";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v8, v10);
        v8 = result;
        if (v8 == null) goto L_007c;
        v9 = 2;
        goto L_00d4;
        v10 = "left";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v8, v10);
        v8 = result;
        if (v8 == null) goto L_007c;
        v9 = 0;
        goto L_00d4;
        v10 = "top";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v8, v10);
        v8 = result;
        if (v8 == null) goto L_007c;
        v9 = 1;
        goto L_00d4;
        v10 = "bottom";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v8, v10);
        v8 = result;
        if (v8 == null) goto L_007c;
        v9 = 3;
        switch (v9) { /* packed/sparse-switch */ }
        goto L_0114;
        // virtual: java.lang.reflect.Field.getInt -> int
        result = java.lang.reflect.Field.getInt(v7, v1);
        v8 = result;
        v3.bottom = v8; // int
        goto L_0114;
        // virtual: java.lang.reflect.Field.getInt -> int
        result = java.lang.reflect.Field.getInt(v7, v1);
        v8 = result;
        v3.right = v8; // int
        goto L_0114;
        // virtual: java.lang.reflect.Field.getInt -> int
        result = java.lang.reflect.Field.getInt(v7, v1);
        v8 = result;
        v3.top = v8; // int
        goto L_0114;
        // virtual: java.lang.reflect.Field.getInt -> int
        result = java.lang.reflect.Field.getInt(v7, v1);
        v8 = result;
        v3.left = v8; // int
        v6 = v6 + 1;
        goto L_005c;
        return v3;
        goto L_0134;
        v0 = exception;
        v1 = "DrawableUtils";
        v2 = "Couldn't obtain the optical insets. Ignoring.";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v2);
        v0 = androidx.appcompat.widget.DrawableUtils.INSETS_NONE; // static android.graphics.Rect
        return v0;
        v0 = v0;
        switch (v154) { /* packed/sparse-switch */ }
        v0 = v0;
        v0 = v10;
        if (v0 == v0) goto L_-7a7e;
        android.animation.AnimatorSet.removeListener(v0, v1, v2, v3, v4, v5);
        v0 = "";
        return v0;
        v0 = v0;
        v0 = v0;
        v0 = 0L;
        v0 = 0;
        v0 = result;
        v0 = v0;
    }

    public static android.graphics.PorterDuff$Mode parseTintMode(int p0, android.graphics.PorterDuff$Mode p1) {
        v1 = p0;
        v2 = p1;
        switch (v1) { /* packed/sparse-switch */ }
        return v2;
        v0 = android.graphics.PorterDuff$Mode.ADD; // static android.graphics.PorterDuff$Mode
        return v0;
        v0 = android.graphics.PorterDuff$Mode.SCREEN; // static android.graphics.PorterDuff$Mode
        return v0;
        v0 = android.graphics.PorterDuff$Mode.MULTIPLY; // static android.graphics.PorterDuff$Mode
        return v0;
        v0 = android.graphics.PorterDuff$Mode.SRC_ATOP; // static android.graphics.PorterDuff$Mode
        return v0;
        v0 = android.graphics.PorterDuff$Mode.SRC_IN; // static android.graphics.PorterDuff$Mode
        return v0;
        v0 = android.graphics.PorterDuff$Mode.SRC_OVER; // static android.graphics.PorterDuff$Mode
        return v0;
        v0 = v0;
        v0 = v0;
        v0 = v14;
        return v0;
        return v0;
        v0 = 0;
        return v0;
        v0 = exception;
        v0 = result;
        v0 = v0;
        v0 = v0;
    }

}
