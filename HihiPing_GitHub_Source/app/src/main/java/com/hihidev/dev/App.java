package com.hihidev.dev;

// Decompiled from: Lcom/hihidev/dev/App;
public class App extends android.app.Application {

    // --- Static Fields ---
    private static volatile boolean securityBootstrapComplete;
    private static volatile boolean securityBootstrapOk;

    // --- Instance Fields ---
    private boolean deferredStarted;

    static {
        v0 = 0;
        com.hihidev.dev.App.securityBootstrapComplete = v0; // static boolean
        com.hihidev.dev.App.securityBootstrapOk = v0; // static boolean
        return;
    }

    public void App() {
        super();
        return;
    }

    public static boolean isSecurityBootstrapComplete() {
        v0 = com.hihidev.dev.App.securityBootstrapComplete; // static boolean
        return v0;
    }

    public static boolean isSecurityBootstrapOk() {
        v0 = com.hihidev.dev.App.securityBootstrapOk; // static boolean
        return v0;
    }

    public static void setSecurityBootstrapOk(boolean p0) {
        com.hihidev.dev.App.securityBootstrapOk = p0; // static boolean
        v0 = 1;
        com.hihidev.dev.App.securityBootstrapComplete = v0; // static boolean
        return;
    }

    protected void method_43219() {
        android.app.Application.attachBaseContext(this, v1);
        return;
    }

    public void method_43222() {
        android.app.Application.onCreate(this);
        local.diagnostics.CrashReporter.install(this);
        local.diagnostics.CrashReporter.migrateResourceFix(this);
        return;
    }

    public void method_43223() {
        v0 = this.deferredStarted; // boolean
        if (v0 != null) goto L_0028;
        v0 = 1;
        this.deferredStarted = v0; // boolean
        noxid.fox.sckit.VMPPBridge.loadLibrary();
        cn.beingyi.sckit.shell.stringencryptionv3.NativeBridge.loadLibrary();
        v0 = 2;
        noxid.fox.sckit.VMPPBridge.i__V(v0, this);
        com.hihidev.dev.NativeBridge.initialize();
        return;
    }

}
