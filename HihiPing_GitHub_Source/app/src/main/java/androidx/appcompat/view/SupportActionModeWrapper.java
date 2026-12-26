package androidx.appcompat.view;

// Decompiled from: Landroidx/appcompat/view/SupportActionModeWrapper;
public class SupportActionModeWrapper extends android.view.ActionMode {


    // --- Instance Fields ---
    final android.content.Context mContext;
    final androidx.appcompat.view.ActionMode mWrappedObject;

    public void SupportActionModeWrapper(android.content.Context p0, androidx.appcompat.view.ActionMode p1) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v0 = /* new android.view.ActionMode(); */ android.view.ActionMode.<init>(v0);
        v0.mContext = v1; // android.content.Context
        v0.mWrappedObject = v2; // androidx.appcompat.view.ActionMode
        return;
    }

    public void RGBToXYZ(int p0, int p1, int p2, double[] p3) {
        v1 = this;
        v0 = v1.mWrappedObject; // androidx.appcompat.view.ActionMode
        androidx.appcompat.view.ActionMode.finish(v0);
        return;
    }

    public int XYZToColor(double p0, double p1, double p2) {
        v1 = this;
        v0 = v1.mWrappedObject; // androidx.appcompat.view.ActionMode
        // virtual: androidx.appcompat.view.ActionMode.getCustomView -> android.view.View
        result = androidx.appcompat.view.ActionMode.getCustomView(v0);
        v0 = result;
        return v0;
    }

    public void XYZToLAB(double p0, double p1, double p2, double[] p3) {
        v2 = this;
        v0 = v2.mContext; // android.content.Context
        v1 = v2.mWrappedObject; // androidx.appcompat.view.ActionMode
        // virtual: androidx.appcompat.view.ActionMode.getMenu -> android.view.Menu
        result = androidx.appcompat.view.ActionMode.getMenu(v1);
        v1 = result;
        v1 = (androidx.core.internal.view.SupportMenu) v0;
        // static: androidx.appcompat.view.menu.MenuWrapperFactory.wrapSupportMenu -> android.view.Menu
        result = androidx.appcompat.view.menu.MenuWrapperFactory.wrapSupportMenu(v0, v1);
        v0 = result;
        return v0;
    }

    public int blendARGB(int p0, int p1, float p2) {
        v1 = this;
        v0 = v1.mWrappedObject; // androidx.appcompat.view.ActionMode
        // virtual: androidx.appcompat.view.ActionMode.getMenuInflater -> android.view.MenuInflater
        result = androidx.appcompat.view.ActionMode.getMenuInflater(v0);
        v0 = result;
        return v0;
    }

    public void blendHSL(float[] p0, float[] p1, float p2, float[] p3) {
        v1 = this;
        v0 = v1.mWrappedObject; // androidx.appcompat.view.ActionMode
        // virtual: androidx.appcompat.view.ActionMode.getSubtitle -> java.lang.CharSequence
        result = androidx.appcompat.view.ActionMode.getSubtitle(v0);
        v0 = result;
        return v0;
    }

    public void blendLAB(double[] p0, double[] p1, double p2, double[] p3) {
        v1 = this;
        v0 = v1.mWrappedObject; // androidx.appcompat.view.ActionMode
        // virtual: androidx.appcompat.view.ActionMode.getTag -> java.lang.Object
        result = androidx.appcompat.view.ActionMode.getTag(v0);
        v0 = result;
        return v0;
    }

    public double calculateContrast(int p0, int p1) {
        v1 = this;
        v0 = v1.mWrappedObject; // androidx.appcompat.view.ActionMode
        // virtual: androidx.appcompat.view.ActionMode.getTitle -> java.lang.CharSequence
        result = androidx.appcompat.view.ActionMode.getTitle(v0);
        v0 = result;
        return v0;
    }

    public double calculateLuminance(int p0) {
        v1 = this;
        v0 = v1.mWrappedObject; // androidx.appcompat.view.ActionMode
        // virtual: androidx.appcompat.view.ActionMode.getTitleOptionalHint -> boolean
        result = androidx.appcompat.view.ActionMode.getTitleOptionalHint(v0);
        v0 = result;
        return v0;
    }

    public int calculateMinimumAlpha(int p0, int p1, float p2) {
        v1 = this;
        v0 = v1.mWrappedObject; // androidx.appcompat.view.ActionMode
        androidx.appcompat.view.ActionMode.invalidate(v0);
        return;
    }

    public float circularInterpolate(float p0, float p1, float p2) {
        v1 = this;
        v0 = v1.mWrappedObject; // androidx.appcompat.view.ActionMode
        // virtual: androidx.appcompat.view.ActionMode.isTitleOptional -> boolean
        result = androidx.appcompat.view.ActionMode.isTitleOptional(v0);
        v0 = result;
        return v0;
    }

    public void colorToHSL(int p0, float[] p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mWrappedObject; // androidx.appcompat.view.ActionMode
        androidx.appcompat.view.ActionMode.setCustomView(v0, v2);
        return;
    }

    public void colorToLAB(int p0, double[] p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mWrappedObject; // androidx.appcompat.view.ActionMode
        androidx.appcompat.view.ActionMode.setSubtitle(v0, v2);
        return;
    }

    public void colorToXYZ(int p0, double[] p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mWrappedObject; // androidx.appcompat.view.ActionMode
        androidx.appcompat.view.ActionMode.setSubtitle(v0, v2);
        return;
    }

    public int compositeAlpha(int p0, int p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mWrappedObject; // androidx.appcompat.view.ActionMode
        androidx.appcompat.view.ActionMode.setTag(v0, v2);
        return;
    }

    public int compositeColors(int p0, int p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mWrappedObject; // androidx.appcompat.view.ActionMode
        androidx.appcompat.view.ActionMode.setTitle(v0, v2);
        return;
    }

    public android.graphics.Color compositeColors(android.graphics.Color p0, android.graphics.Color p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mWrappedObject; // androidx.appcompat.view.ActionMode
        androidx.appcompat.view.ActionMode.setTitle(v0, v2);
        return;
    }

    public int compositeComponent(int p0, int p1, int p2, int p3, int p4) {
        v1 = this;
        v2 = p0;
        v0 = v1.mWrappedObject; // androidx.appcompat.view.ActionMode
        androidx.appcompat.view.ActionMode.setTitleOptionalHint(v0, v2);
        return;
    }

}
