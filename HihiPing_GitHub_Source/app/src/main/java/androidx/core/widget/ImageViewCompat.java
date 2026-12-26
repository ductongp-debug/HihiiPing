package androidx.core.widget;

// Decompiled from: Landroidx/core/widget/ImageViewCompat;
public class ImageViewCompat {


    private void ImageViewCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static android.content.res.ColorStateList getImageTintList(android.widget.ImageView p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_001a;
        // virtual: android.widget.ImageView.getImageTintList -> android.content.res.ColorStateList
        result = android.widget.ImageView.getImageTintList(v2);
        v0 = result;
        return v0;
        v0 = (v2 instanceof androidx.core.widget.TintableImageSourceView) ? 1 : 0;
        if (v0 == null) goto L_0032;
        v0 = v2;
        v0 = (androidx.core.widget.TintableImageSourceView) v0;
        // interface: androidx.core.widget.TintableImageSourceView.getSupportImageTintList -> android.content.res.ColorStateList
        result = androidx.core.widget.TintableImageSourceView.getSupportImageTintList(v0);
        v0 = result;
        goto L_0034;
        v0 = 0;
        return v0;
    }

    public static android.graphics.PorterDuff$Mode getImageTintMode(android.widget.ImageView p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_001a;
        // virtual: android.widget.ImageView.getImageTintMode -> android.graphics.PorterDuff$Mode
        result = android.widget.ImageView.getImageTintMode(v2);
        v0 = result;
        return v0;
        v0 = (v2 instanceof androidx.core.widget.TintableImageSourceView) ? 1 : 0;
        if (v0 == null) goto L_0032;
        v0 = v2;
        v0 = (androidx.core.widget.TintableImageSourceView) v0;
        // interface: androidx.core.widget.TintableImageSourceView.getSupportImageTintMode -> android.graphics.PorterDuff$Mode
        result = androidx.core.widget.TintableImageSourceView.getSupportImageTintMode(v0);
        v0 = result;
        goto L_0034;
        v0 = 0;
        return v0;
    }

    public static void setImageTintList(android.widget.ImageView p0, android.content.res.ColorStateList p1) {
        v3 = p0;
        v4 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0072;
        android.widget.ImageView.setImageTintList(v3, v4);
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        if (v0 != v1) goto L_0086;
        // virtual: android.widget.ImageView.getDrawable -> android.graphics.drawable.Drawable
        result = android.widget.ImageView.getDrawable(v3);
        v0 = result;
        // virtual: android.widget.ImageView.getImageTintList -> android.content.res.ColorStateList
        result = android.widget.ImageView.getImageTintList(v3);
        v1 = result;
        if (v1 == null) goto L_0046;
        // virtual: android.widget.ImageView.getImageTintMode -> android.graphics.PorterDuff$Mode
        result = android.widget.ImageView.getImageTintMode(v3);
        v1 = result;
        if (v1 == null) goto L_0046;
        v1 = 1;
        goto L_0048;
        v1 = 0;
        if (v0 == null) goto L_0070;
        if (v1 == null) goto L_0070;
        // virtual: android.graphics.drawable.Drawable.isStateful -> boolean
        result = android.graphics.drawable.Drawable.isStateful(v0);
        v2 = result;
        if (v2 == null) goto L_006a;
        // virtual: android.widget.ImageView.getDrawableState -> int[]
        result = android.widget.ImageView.getDrawableState(v3);
        v2 = result;
        // virtual: android.graphics.drawable.Drawable.setState -> boolean
        result = android.graphics.drawable.Drawable.setState(v0, v2);
        android.widget.ImageView.setImageDrawable(v3, v0);
        goto L_0086;
        v0 = (v3 instanceof androidx.core.widget.TintableImageSourceView) ? 1 : 0;
        if (v0 == null) goto L_0086;
        v0 = v3;
        v0 = (androidx.core.widget.TintableImageSourceView) v0;
        androidx.core.widget.TintableImageSourceView.setSupportImageTintList(v0, v4);
        return;
    }

    public static void setImageTintMode(android.widget.ImageView p0, android.graphics.PorterDuff$Mode p1) {
        v3 = p0;
        v4 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0072;
        android.widget.ImageView.setImageTintMode(v3, v4);
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        if (v0 != v1) goto L_0086;
        // virtual: android.widget.ImageView.getDrawable -> android.graphics.drawable.Drawable
        result = android.widget.ImageView.getDrawable(v3);
        v0 = result;
        // virtual: android.widget.ImageView.getImageTintList -> android.content.res.ColorStateList
        result = android.widget.ImageView.getImageTintList(v3);
        v1 = result;
        if (v1 == null) goto L_0046;
        // virtual: android.widget.ImageView.getImageTintMode -> android.graphics.PorterDuff$Mode
        result = android.widget.ImageView.getImageTintMode(v3);
        v1 = result;
        if (v1 == null) goto L_0046;
        v1 = 1;
        goto L_0048;
        v1 = 0;
        if (v0 == null) goto L_0070;
        if (v1 == null) goto L_0070;
        // virtual: android.graphics.drawable.Drawable.isStateful -> boolean
        result = android.graphics.drawable.Drawable.isStateful(v0);
        v2 = result;
        if (v2 == null) goto L_006a;
        // virtual: android.widget.ImageView.getDrawableState -> int[]
        result = android.widget.ImageView.getDrawableState(v3);
        v2 = result;
        // virtual: android.graphics.drawable.Drawable.setState -> boolean
        result = android.graphics.drawable.Drawable.setState(v0, v2);
        android.widget.ImageView.setImageDrawable(v3, v0);
        goto L_0086;
        v0 = (v3 instanceof androidx.core.widget.TintableImageSourceView) ? 1 : 0;
        if (v0 == null) goto L_0086;
        v0 = v3;
        v0 = (androidx.core.widget.TintableImageSourceView) v0;
        androidx.core.widget.TintableImageSourceView.setSupportImageTintMode(v0, v4);
        return;
    }

}
