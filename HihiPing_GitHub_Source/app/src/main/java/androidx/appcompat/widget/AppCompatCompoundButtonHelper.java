package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/AppCompatCompoundButtonHelper;
 class AppCompatCompoundButtonHelper {


    // --- Instance Fields ---
    private android.content.res.ColorStateList mButtonTintList;
    private android.graphics.PorterDuff$Mode mButtonTintMode;
    private boolean mHasButtonTint;
    private boolean mHasButtonTintMode;
    private boolean mSkipNextApply;
    private final android.widget.CompoundButton mView;

     void AppCompatCompoundButtonHelper(android.widget.CompoundButton p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = 0;
        v1.mButtonTintList = v0; // android.content.res.ColorStateList
        v1.mButtonTintMode = v0; // android.graphics.PorterDuff$Mode
        v0 = 0;
        v1.mHasButtonTint = v0; // boolean
        v1.mHasButtonTintMode = v0; // boolean
        v1.mView = v2; // android.widget.CompoundButton
        return;
    }

     void markFragmentsCreated() {
        v2 = this;
        v0 = v2.mView; // android.widget.CompoundButton
        // static: androidx.core.widget.CompoundButtonCompat.getButtonDrawable -> android.graphics.drawable.Drawable
        result = androidx.core.widget.CompoundButtonCompat.getButtonDrawable(v0);
        v0 = result;
        if (v0 == null) goto L_0080;
        v1 = v2.mHasButtonTint; // boolean
        if (v1 != null) goto L_0024;
        v1 = v2.mHasButtonTintMode; // boolean
        if (v1 == null) goto L_0080;
        // static: androidx.core.graphics.drawable.DrawableCompat.wrap -> android.graphics.drawable.Drawable
        result = androidx.core.graphics.drawable.DrawableCompat.wrap(v0);
        v0 = result;
        // virtual: android.graphics.drawable.Drawable.mutate -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.Drawable.mutate(v0);
        v0 = result;
        v1 = v2.mHasButtonTint; // boolean
        if (v1 == null) goto L_0046;
        v1 = v2.mButtonTintList; // android.content.res.ColorStateList
        androidx.core.graphics.drawable.DrawableCompat.setTintList(v0, v1);
        v1 = v2.mHasButtonTintMode; // boolean
        if (v1 == null) goto L_0058;
        v1 = v2.mButtonTintMode; // android.graphics.PorterDuff$Mode
        androidx.core.graphics.drawable.DrawableCompat.setTintMode(v0, v1);
        // virtual: android.graphics.drawable.Drawable.isStateful -> boolean
        result = android.graphics.drawable.Drawable.isStateful(v0);
        v1 = result;
        if (v1 == null) goto L_0076;
        v1 = v2.mView; // android.widget.CompoundButton
        // virtual: android.widget.CompoundButton.getDrawableState -> int[]
        result = android.widget.CompoundButton.getDrawableState(v1);
        v1 = result;
        // virtual: android.graphics.drawable.Drawable.setState -> boolean
        result = android.graphics.drawable.Drawable.setState(v0, v1);
        v1 = v2.mView; // android.widget.CompoundButton
        android.widget.CompoundButton.setButtonDrawable(v1, v0);
        return;
    }

     boolean markState(androidx.fragment.app.FragmentManager p0, androidx.lifecycle.Lifecycle$State p1) {
        v2 = this;
        v3 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 17;
        if (v0 >= v1) goto L_002e;
        v0 = v2.mView; // android.widget.CompoundButton
        // static: androidx.core.widget.CompoundButtonCompat.getButtonDrawable -> android.graphics.drawable.Drawable
        result = androidx.core.widget.CompoundButtonCompat.getButtonDrawable(v0);
        v0 = result;
        if (v0 == null) goto L_002e;
        // virtual: android.graphics.drawable.Drawable.getIntrinsicWidth -> int
        result = android.graphics.drawable.Drawable.getIntrinsicWidth(v0);
        v1 = result;
        v3 += v1;
        return v3;
    }

     void onActivityResult(int p0, int p1, android.content.Intent p2) {
        v1 = this;
        v0 = v1.mButtonTintList; // android.content.res.ColorStateList
        return v0;
    }

     void onAttachFragment(androidx.fragment.app.Fragment p0) {
        v1 = this;
        v0 = v1.mButtonTintMode; // android.graphics.PorterDuff$Mode
        return v0;
    }

     void onBackPressed() {
        v4 = this;
        v5 = v11;
        v6 = v12;
        v0 = v4.mView; // android.widget.CompoundButton
        // virtual: android.widget.CompoundButton.getContext -> android.content.Context
        result = android.widget.CompoundButton.getContext(v0);
        v0 = result;
        v1 = androidx.appcompat.R$styleable.CompoundButton; // static int[]
        v2 = 0;
        // virtual: android.content.Context.obtainStyledAttributes -> android.content.res.TypedArray
        result = android.content.Context.obtainStyledAttributes(v0, v5, v1, v6, v2);
        v0 = result;
        v1 = androidx.appcompat.R$styleable.CompoundButton_android_button; // static int
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v0, v1);
        v1 = result;
        if (v1 == null) goto L_0060;
        v1 = androidx.appcompat.R$styleable.CompoundButton_android_button; // static int
        // virtual: android.content.res.TypedArray.getResourceId -> int
        result = android.content.res.TypedArray.getResourceId(v0, v1, v2);
        v1 = result;
        if (v1 == null) goto L_0060;
        v2 = v4.mView; // android.widget.CompoundButton
        // virtual: android.widget.CompoundButton.getContext -> android.content.Context
        result = android.widget.CompoundButton.getContext(v2);
        v3 = result;
        // static: androidx.appcompat.content.res.AppCompatResources.getDrawable -> android.graphics.drawable.Drawable
        result = androidx.appcompat.content.res.AppCompatResources.getDrawable(v3, v1);
        v3 = result;
        android.widget.CompoundButton.setButtonDrawable(v2, v3);
        v1 = androidx.appcompat.R$styleable.CompoundButton_buttonTint; // static int
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v0, v1);
        v1 = result;
        if (v1 == null) goto L_0086;
        v1 = v4.mView; // android.widget.CompoundButton
        v2 = androidx.appcompat.R$styleable.CompoundButton_buttonTint; // static int
        // virtual: android.content.res.TypedArray.getColorStateList -> android.content.res.ColorStateList
        result = android.content.res.TypedArray.getColorStateList(v0, v2);
        v2 = result;
        androidx.core.widget.CompoundButtonCompat.setButtonTintList(v1, v2);
        v1 = androidx.appcompat.R$styleable.CompoundButton_buttonTintMode; // static int
        // virtual: android.content.res.TypedArray.hasValue -> boolean
        result = android.content.res.TypedArray.hasValue(v0, v1);
        v1 = result;
        if (v1 == null) goto L_00b8;
        v1 = v4.mView; // android.widget.CompoundButton
        v2 = androidx.appcompat.R$styleable.CompoundButton_buttonTintMode; // static int
        v3 = -1;
        // virtual: android.content.res.TypedArray.getInt -> int
        result = android.content.res.TypedArray.getInt(v0, v2, v3);
        v2 = result;
        v3 = 0;
        // static: androidx.appcompat.widget.DrawableUtils.parseTintMode -> android.graphics.PorterDuff$Mode
        result = androidx.appcompat.widget.DrawableUtils.parseTintMode(v2, v3);
        v2 = result;
        androidx.core.widget.CompoundButtonCompat.setButtonTintMode(v1, v2);
        android.content.res.TypedArray.recycle(v0);
        return;
        v1 = exception;
        android.content.res.TypedArray.recycle(v0);
        throw v1;
    }

     void onConfigurationChanged(android.content.res.Configuration p0) {
        v1 = this;
        v0 = v1.mSkipNextApply; // boolean
        if (v0 == null) goto L_0014;
        v0 = 0;
        v1.mSkipNextApply = v0; // boolean
        return;
        v0 = 1;
        v1.mSkipNextApply = v0; // boolean
        androidx.appcompat.widget.AppCompatCompoundButtonHelper.applyButtonTint(v1);
        return;
    }

     void onCreate(android.os.Bundle p0) {
        v1 = this;
        v2 = p0;
        v1.mButtonTintList = v2; // android.content.res.ColorStateList
        v0 = 1;
        v1.mHasButtonTint = v0; // boolean
        androidx.appcompat.widget.AppCompatCompoundButtonHelper.applyButtonTint(v1);
        return;
    }

     void onCreateContextMenu(android.view.ContextMenu p0, android.view.View p1, android.view.ContextMenu$ContextMenuInfo p2) {
        v1 = this;
        v2 = p0;
        v1.mButtonTintMode = v2; // android.graphics.PorterDuff$Mode
        v0 = 1;
        v1.mHasButtonTintMode = v0; // boolean
        androidx.appcompat.widget.AppCompatCompoundButtonHelper.applyButtonTint(v1);
        return;
    }

}
