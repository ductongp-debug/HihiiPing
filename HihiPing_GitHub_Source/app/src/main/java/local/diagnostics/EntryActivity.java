package local.diagnostics;

// Decompiled from: Llocal/diagnostics/EntryActivity;
public final class EntryActivity extends android.app.Activity {


    public void EntryActivity() {
        super();
        return;
    }

    protected void method_48213() {
        android.app.Activity.onCreate(this, v4);
        // static: local.diagnostics.CrashReporter.route -> boolean
        result = local.diagnostics.CrashReporter.route(this);
        v4 = result;
        if (v4 == null) goto L_0014;
        return;
        // virtual: local.diagnostics.EntryActivity.getApplication -> android.app.Application
        result = local.diagnostics.EntryActivity.getApplication(this);
        v4 = result;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v4);
        v4 = result;
        v0 = "runDeferredStartup";
        v1 = 0;
        v2 = new java.lang.Class[v1];
        // virtual: java.lang.Class.getMethod -> java.lang.reflect.Method
        result = java.lang.Class.getMethod(v4, v0, v2);
        v4 = result;
        // virtual: local.diagnostics.EntryActivity.getApplication -> android.app.Application
        result = local.diagnostics.EntryActivity.getApplication(this);
        v0 = result;
        v1 = new java.lang.Object[v1];
        // virtual: java.lang.reflect.Method.invoke -> java.lang.Object
        result = java.lang.reflect.Method.invoke(v4, v0, v1);
        v4 = new android.content.Intent();
        v4 = /* new android.content.Intent(); */ android.content.Intent.<init>(v4);
        v0 = "com.hihidev.dev.MainActivity";
        // virtual: android.content.Intent.setClassName -> android.content.Intent
        result = android.content.Intent.setClassName(v4, this, v0);
        local.diagnostics.EntryActivity.startActivity(this, v4);
        local.diagnostics.EntryActivity.finish(this);
        goto L_0094;
        v4 = exception;
        v0 = (v4 instanceof java.lang.reflect.InvocationTargetException) ? 1 : 0;
        if (v0 == null) goto L_0088;
        // virtual: java.lang.Throwable.getCause -> java.lang.Throwable
        result = java.lang.Throwable.getCause(v4);
        v0 = result;
        if (v0 == null) goto L_0088;
        // virtual: java.lang.Throwable.getCause -> java.lang.Throwable
        result = java.lang.Throwable.getCause(v4);
        v4 = result;
        local.diagnostics.CrashReporter.saveFailure(this, v4);
        android.app.Activity.finish(this);
        return;
    }

}
