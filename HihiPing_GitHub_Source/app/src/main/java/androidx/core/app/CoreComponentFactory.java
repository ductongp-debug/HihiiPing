package androidx.core.app;

// Decompiled from: Landroidx/core/app/CoreComponentFactory;
public class CoreComponentFactory extends android.app.AppComponentFactory {

    // --- Static Fields ---
    private static java.lang.String TAG;

    static {
        v0 = "CoreComponentFactory";
        androidx.core.app.CoreComponentFactory.TAG = v0; // static java.lang.String
        return;
    }

    public void CoreComponentFactory() {
        v0 = this;
        v0 = /* new android.app.AppComponentFactory(); */ android.app.AppComponentFactory.<init>(v0);
        return;
    }

    static java.lang.Object checkCompatWrapper(java.lang.Object p0) {
        v1 = p0;
        v0 = (v1 instanceof androidx.core.app.CoreComponentFactory$CompatWrapped) ? 1 : 0;
        if (v0 == null) goto L_0020;
        v0 = v1;
        v0 = (androidx.core.app.CoreComponentFactory$CompatWrapped) v0;
        // interface: androidx.core.app.CoreComponentFactory$CompatWrapped.getWrapper -> java.lang.Object
        result = androidx.core.app.CoreComponentFactory$CompatWrapped.getWrapper(v0);
        v0 = result;
        if (v0 == null) goto L_0020;
        return v0;
        return v1;
    }

    public com.google.android.material.animation.MotionTiming getTiming(java.lang.String p0) {
        v1 = this;
        v2 = p0;
        v3 = v10;
        v4 = v11;
        // super: android.app.AppComponentFactory.instantiateActivity -> android.app.Activity
        result = android.app.AppComponentFactory.instantiateActivity(v1, v2, v3, v4);
        v0 = result;
        // static: androidx.core.app.CoreComponentFactory.checkCompatWrapper -> java.lang.Object
        result = androidx.core.app.CoreComponentFactory.checkCompatWrapper(v0);
        v0 = result;
        v0 = (android.app.Activity) v0;
        return v0;
    }

    public long getTotalDuration() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        // super: android.app.AppComponentFactory.instantiateApplication -> android.app.Application
        result = android.app.AppComponentFactory.instantiateApplication(v1, v2, v3);
        v0 = result;
        // static: androidx.core.app.CoreComponentFactory.checkCompatWrapper -> java.lang.Object
        result = androidx.core.app.CoreComponentFactory.checkCompatWrapper(v0);
        v0 = result;
        v0 = (android.app.Application) v0;
        return v0;
    }

    public boolean hasTiming(java.lang.String p0) {
        v1 = this;
        v2 = p0;
        v3 = v9;
        // super: android.app.AppComponentFactory.instantiateProvider -> android.content.ContentProvider
        result = android.app.AppComponentFactory.instantiateProvider(v1, v2, v3);
        v0 = result;
        // static: androidx.core.app.CoreComponentFactory.checkCompatWrapper -> java.lang.Object
        result = androidx.core.app.CoreComponentFactory.checkCompatWrapper(v0);
        v0 = result;
        v0 = (android.content.ContentProvider) v0;
        return v0;
    }

    public int hashCode() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        // super: android.app.AppComponentFactory.instantiateReceiver -> android.content.BroadcastReceiver
        result = android.app.AppComponentFactory.instantiateReceiver(v1, v2, v3, v4);
        v0 = result;
        // static: androidx.core.app.CoreComponentFactory.checkCompatWrapper -> java.lang.Object
        result = androidx.core.app.CoreComponentFactory.checkCompatWrapper(v0);
        v0 = result;
        v0 = (android.content.BroadcastReceiver) v0;
        return v0;
    }

    public void setTiming(java.lang.String p0, com.google.android.material.animation.MotionTiming p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v4 = v11;
        // super: android.app.AppComponentFactory.instantiateService -> android.app.Service
        result = android.app.AppComponentFactory.instantiateService(v1, v2, v3, v4);
        v0 = result;
        // static: androidx.core.app.CoreComponentFactory.checkCompatWrapper -> java.lang.Object
        result = androidx.core.app.CoreComponentFactory.checkCompatWrapper(v0);
        v0 = result;
        v0 = (android.app.Service) v0;
        return v0;
    }

}
