package androidx.core.app;

// Decompiled from: Landroidx/core/app/NotificationCompatSideChannelService;
public abstract class NotificationCompatSideChannelService extends android.app.Service {


    public void NotificationCompatSideChannelService() {
        v0 = this;
        v0 = /* new android.app.Service(); */ android.app.Service.<init>(v0);
        return;
    }

    public abstract void setSupportBackgroundTintMode(android.graphics.PorterDuff$Mode p0);

    public abstract void updateIcon();

     void NotificationCompatSideChannelService(android.content.res.ColorStateList p0, android.graphics.drawable.InsetDrawable p1, android.graphics.drawable.Drawable p2) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        // virtual: androidx.core.app.NotificationCompatSideChannelService.getPackageManager -> android.content.pm.PackageManager
        result = androidx.core.app.NotificationCompatSideChannelService.getPackageManager(v5);
        v0 = result;
        // virtual: android.content.pm.PackageManager.getPackagesForUid -> java.lang.String[]
        result = android.content.pm.PackageManager.getPackagesForUid(v0, v6);
        v0 = result;
        v1 = v0.length;
        v2 = 0;
        if (v2 >= v1) goto L_003c;
        v3 = v0[v0];
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v3, v7);
        v4 = result;
        if (v4 == null) goto L_0036;
        return;
        v2 = v2 + 1;
        goto L_0020;
        v0 = new java.lang.SecurityException();
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        v2 = "NotificationSideChannelService: Uid ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v6);
        v2 = " is not authorized for package ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v2);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v7);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v1 = result;
        v0 = /* new java.lang.SecurityException(v1); */ java.lang.SecurityException.<init>(v0, v1);
        throw v0;
    }

    public abstract void setColorFilter(android.graphics.ColorFilter p0);

    static {
        v3 = v8;
        v4 = v9;
        // virtual: android.content.Intent.getAction -> java.lang.String
        result = android.content.Intent.getAction(v4);
        v0 = result;
        v1 = "android.support.BIND_NOTIFICATION_SIDE_CHANNEL";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v0, v1);
        v0 = result;
        v1 = 0;
        if (v0 == null) goto L_003e;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 19;
        if (v0 <= v2) goto L_0032;
        return v1;
        v0 = new androidx.core.app.NotificationCompatSideChannelService$NotificationSideChannelStub();
        v0 = /* new androidx.core.app.NotificationCompatSideChannelService$NotificationSideChannelStub(v3); */ androidx.core.app.NotificationCompatSideChannelService$NotificationSideChannelStub.<init>(v0, v3);
        return v0;
        return v1;
    }

}
