package androidx.appcompat.graphics.drawable;

// Decompiled from: Landroidx/appcompat/graphics/drawable/DrawableWrapper;
public class DrawableWrapper extends android.graphics.drawable.Drawable implements android.graphics.drawable.Drawable$Callback {


    // --- Instance Fields ---
    private android.graphics.drawable.Drawable mDrawable;

    public void DrawableWrapper(android.graphics.drawable.Drawable p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new android.graphics.drawable.Drawable(); */ android.graphics.drawable.Drawable.<init>(v0);
        androidx.appcompat.graphics.drawable.DrawableWrapper.setWrappedDrawable(v0, v1);
        return;
    }

    public void DrawableWrapper(androidx.core.app.NotificationCompat$Builder p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.draw(v0, v2);
        return;
    }

    public void addAction(androidx.core.app.NotificationCompat$Action p0) {
        v1 = this;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getChangingConfigurations -> int
        result = android.graphics.drawable.Drawable.getChangingConfigurations(v0);
        v0 = result;
        return v0;
    }

    public android.app.Notification build() {
        v1 = this;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getCurrent -> android.graphics.drawable.Drawable
        result = android.graphics.drawable.Drawable.getCurrent(v0);
        v0 = result;
        return v0;
    }

    public android.app.Notification buildInternal() {
        v1 = this;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getIntrinsicHeight -> int
        result = android.graphics.drawable.Drawable.getIntrinsicHeight(v0);
        v0 = result;
        return v0;
    }

    public android.app.Notification$Builder getBuilder() {
        v1 = this;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getIntrinsicWidth -> int
        result = android.graphics.drawable.Drawable.getIntrinsicWidth(v0);
        v0 = result;
        return v0;
    }

    public void removeSoundAndVibration(android.app.Notification p0) {
        v1 = this;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getMinimumHeight -> int
        result = android.graphics.drawable.Drawable.getMinimumHeight(v0);
        v0 = result;
        return v0;
    }

    static {
        v1 = v5;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getMinimumWidth -> int
        result = android.graphics.drawable.Drawable.getMinimumWidth(v0);
        v0 = result;
        return v0;
    }

    public void DrawableWrapper() {
        v1 = this;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getOpacity -> int
        result = android.graphics.drawable.Drawable.getOpacity(v0);
        v0 = result;
        return v0;
    }

    static {
        v1 = v6;
        v2 = v7;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getPadding -> boolean
        result = android.graphics.drawable.Drawable.getPadding(v0, v2);
        v0 = result;
        return v0;
    }

    public void DrawableWrapper() {
        v1 = this;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getState -> int[]
        result = android.graphics.drawable.Drawable.getState(v0);
        v0 = result;
        return v0;
    }

    public android.util.SparseArray buildActionExtrasMap(java.util.List p0) {
        v1 = this;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.getTransparentRegion -> android.graphics.Region
        result = android.graphics.drawable.Drawable.getTransparentRegion(v0);
        v0 = result;
        return v0;
    }

    public boolean ensureActionReflectionReadyLocked() {
        v1 = this;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        return v0;
    }

    public androidx.core.app.RemoteInput fromBundle(android.os.Bundle p0) {
        v0 = this;
        v1 = p0;
        androidx.appcompat.graphics.drawable.DrawableWrapper.invalidateSelf(v0);
        return;
    }

    public androidx.core.app.NotificationCompat$Action getAction(android.app.Notification p0, int p1) {
        v1 = this;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        // static: androidx.core.graphics.drawable.DrawableCompat.isAutoMirrored -> boolean
        result = androidx.core.graphics.drawable.DrawableCompat.isAutoMirrored(v0);
        v0 = result;
        return v0;
    }

    public int getActionCount(android.app.Notification p0) {
        v1 = this;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.isStateful -> boolean
        result = android.graphics.drawable.Drawable.isStateful(v0);
        v0 = result;
        return v0;
    }

    public androidx.core.app.NotificationCompat$Action getActionFromBundle(android.os.Bundle p0) {
        v1 = this;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        androidx.core.graphics.drawable.DrawableCompat.jumpToCurrentState(v0);
        return;
    }

    protected java.lang.Object[] getActionObjectsLocked(android.app.Notification p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.setBounds(v0, v2);
        return;
    }

    protected android.os.Bundle[] getBundleArrayFromBundle(android.os.Bundle p0, java.lang.String p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.setLevel -> boolean
        result = android.graphics.drawable.Drawable.setLevel(v0, v2);
        v0 = result;
        return v0;
    }

    public android.os.Bundle getBundleForAction(androidx.core.app.NotificationCompat$Action p0) {
        v0 = this;
        v1 = p0;
        v2 = v10;
        v3 = v0;
        androidx.appcompat.graphics.drawable.DrawableWrapper.scheduleSelf(v0, v2, v3, v4);
        return;
    }

    public androidx.core.app.NotificationCompat$Action readAction(int p0, java.lang.CharSequence p1, android.app.PendingIntent p2, android.os.Bundle p3) {
        v1 = this;
        v2 = p0;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.setAlpha(v0, v2);
        return;
    }

    public android.os.Bundle toBundle(androidx.core.app.RemoteInput p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        androidx.core.graphics.drawable.DrawableCompat.setAutoMirrored(v0, v2);
        return;
    }

    public android.os.Bundle[] toBundleArray(androidx.core.app.RemoteInput[] p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.setChangingConfigurations(v0, v2);
        return;
    }

    public android.os.Bundle writeActionAndGetExtras(android.app.Notification$Builder p0, androidx.core.app.NotificationCompat$Action p1) {
        v1 = this;
        v2 = p0;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.setColorFilter(v0, v2);
        return;
    }

    public void DrawableWrapper(androidx.core.app.NotificationCompatSideChannelService p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.setDither(v0, v2);
        return;
    }

    public void cancel(java.lang.String p0, int p1, java.lang.String p2) {
        v1 = this;
        v2 = p0;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        android.graphics.drawable.Drawable.setFilterBitmap(v0, v2);
        return;
    }

    public void cancelAll(java.lang.String p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        androidx.core.graphics.drawable.DrawableCompat.setHotspot(v0, v2, v3);
        return;
    }

    public long clearCallingIdentity() {
        v1 = this;
        v2 = v10;
        v3 = v11;
        v4 = v12;
        v5 = v13;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        androidx.core.graphics.drawable.DrawableCompat.setHotspotBounds(v0, v2, v3, v4, v5);
        return;
    }

    public int getCallingUid() {
        v1 = this;
        v2 = v7;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.setState -> boolean
        result = android.graphics.drawable.Drawable.setState(v0, v2);
        v0 = result;
        return v0;
    }

    public void notify(java.lang.String p0, int p1, java.lang.String p2, android.app.Notification p3) {
        v1 = this;
        v2 = p0;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        androidx.core.graphics.drawable.DrawableCompat.setTint(v0, v2);
        return;
    }

    public void restoreCallingIdentity(long p0) {
        v1 = this;
        v2 = p0;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        androidx.core.graphics.drawable.DrawableCompat.setTintList(v0, v2);
        return;
    }

    public void DrawableWrapper() {
        v1 = this;
        v2 = v7;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        androidx.core.graphics.drawable.DrawableCompat.setTintMode(v0, v2);
        return;
    }

    public void cancel(java.lang.String p0, int p1, java.lang.String p2) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        // super: android.graphics.drawable.Drawable.setVisible -> boolean
        result = android.graphics.drawable.Drawable.setVisible(v1, v2, v3);
        v0 = result;
        if (v0 != null) goto L_002e;
        v0 = v1.mDrawable; // android.graphics.drawable.Drawable
        // virtual: android.graphics.drawable.Drawable.setVisible -> boolean
        result = android.graphics.drawable.Drawable.setVisible(v0, v2, v3);
        v0 = result;
        if (v0 == null) goto L_002a;
        goto L_002e;
        v0 = 0;
        goto L_0030;
        v0 = 1;
        return v0;
    }

    public void cancelAll(java.lang.String p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mDrawable; // android.graphics.drawable.Drawable
        if (v0 == null) goto L_0018;
        v1 = 0;
        android.graphics.drawable.Drawable.setCallback(v0, v1);
        v2.mDrawable = v3; // android.graphics.drawable.Drawable
        if (v3 == null) goto L_0026;
        android.graphics.drawable.Drawable.setCallback(v3, v2);
        return;
    }

    public void checkPermission(int p0, java.lang.String p1) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        androidx.appcompat.graphics.drawable.DrawableWrapper.unscheduleSelf(v0, v2);
        return;
    }

}
