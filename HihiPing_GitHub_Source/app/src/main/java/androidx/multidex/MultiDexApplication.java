package androidx.multidex;

// Decompiled from: Landroidx/multidex/MultiDexApplication;
public class MultiDexApplication extends android.app.Application {


    public void MultiDexApplication() {
        v0 = this;
        v0 = /* new android.app.Application(); */ android.app.Application.<init>(v0);
        return;
    }

    protected void method_28447() {
        v0 = this;
        v1 = v6;
        android.app.Application.attachBaseContext(v0, v1);
        androidx.multidex.MultiDex.install(v0);
        return;
    }

}
