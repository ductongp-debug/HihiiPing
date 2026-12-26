package androidx.core.app;

// Decompiled from: Landroidx/core/app/AppComponentFactory;
public class AppComponentFactory extends android.app.AppComponentFactory {


    public void AppComponentFactory() {
        v0 = this;
        v0 = /* new android.app.AppComponentFactory(); */ android.app.AppComponentFactory.<init>(v0);
        return;
    }

    public final androidx.viewpager.widget.ViewPager$ItemInfo infoForAnyChild(android.view.View p0) {
        v1 = this;
        v2 = p0;
        v3 = v10;
        v4 = v11;
        // virtual: androidx.core.app.AppComponentFactory.instantiateActivityCompat -> android.app.Activity
        result = androidx.core.app.AppComponentFactory.instantiateActivityCompat(v1, v2, v3, v4);
        v0 = result;
        // static: androidx.core.app.CoreComponentFactory.checkCompatWrapper -> java.lang.Object
        result = androidx.core.app.CoreComponentFactory.checkCompatWrapper(v0);
        v0 = result;
        v0 = (android.app.Activity) v0;
        return v0;
    }

    public androidx.viewpager.widget.ViewPager$ItemInfo infoForChild(android.view.View p0) {
        v3 = this;
        v4 = p0;
        v5 = v12;
        v6 = v13;
        // virtual: java.lang.ClassLoader.loadClass -> java.lang.Class
        result = java.lang.ClassLoader.loadClass(v4, v5);
        v0 = result;
        v1 = 0;
        v2 = new java.lang.Class[v1];
        // virtual: java.lang.Class.getDeclaredConstructor -> java.lang.reflect.Constructor
        result = java.lang.Class.getDeclaredConstructor(v0, v2);
        v0 = result;
        v1 = new java.lang.Object[v1];
        // virtual: java.lang.reflect.Constructor.newInstance -> java.lang.Object
        result = java.lang.reflect.Constructor.newInstance(v0, v1);
        v0 = result;
        v0 = (android.app.Activity) v0;
        return v0;
        v0 = exception;
        goto L_003e;
        v0 = exception;
        v1 = new java.lang.RuntimeException();
        v2 = "Couldn't call constructor";
        v1 = /* new java.lang.RuntimeException(v2, v0); */ java.lang.RuntimeException.<init>(v1, v2, v0);
        throw v1;
    }

    public final androidx.viewpager.widget.ViewPager$ItemInfo infoForCurrentScrollPosition() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        // virtual: androidx.core.app.AppComponentFactory.instantiateApplicationCompat -> android.app.Application
        result = androidx.core.app.AppComponentFactory.instantiateApplicationCompat(v1, v2, v3);
        v0 = result;
        // static: androidx.core.app.CoreComponentFactory.checkCompatWrapper -> java.lang.Object
        result = androidx.core.app.CoreComponentFactory.checkCompatWrapper(v0);
        v0 = result;
        v0 = (android.app.Application) v0;
        return v0;
    }

    public androidx.viewpager.widget.ViewPager$ItemInfo infoForPosition(int p0) {
        v3 = this;
        v4 = p0;
        v5 = v11;
        // virtual: java.lang.ClassLoader.loadClass -> java.lang.Class
        result = java.lang.ClassLoader.loadClass(v4, v5);
        v0 = result;
        v1 = 0;
        v2 = new java.lang.Class[v1];
        // virtual: java.lang.Class.getDeclaredConstructor -> java.lang.reflect.Constructor
        result = java.lang.Class.getDeclaredConstructor(v0, v2);
        v0 = result;
        v1 = new java.lang.Object[v1];
        // virtual: java.lang.reflect.Constructor.newInstance -> java.lang.Object
        result = java.lang.reflect.Constructor.newInstance(v0, v1);
        v0 = result;
        v0 = (android.app.Application) v0;
        return v0;
        v0 = exception;
        goto L_003a;
        v0 = exception;
        v1 = new java.lang.RuntimeException();
        v2 = "Couldn't call constructor";
        v1 = /* new java.lang.RuntimeException(v2, v0); */ java.lang.RuntimeException.<init>(v1, v2, v0);
        throw v1;
    }

    public final void initViewPager() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        // virtual: androidx.core.app.AppComponentFactory.instantiateProviderCompat -> android.content.ContentProvider
        result = androidx.core.app.AppComponentFactory.instantiateProviderCompat(v1, v2, v3);
        v0 = result;
        // static: androidx.core.app.CoreComponentFactory.checkCompatWrapper -> java.lang.Object
        result = androidx.core.app.CoreComponentFactory.checkCompatWrapper(v0);
        v0 = result;
        v0 = (android.content.ContentProvider) v0;
        return v0;
    }

    public void invalidate() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        // virtual: java.lang.ClassLoader.loadClass -> java.lang.Class
        result = java.lang.ClassLoader.loadClass(v4, v5);
        v0 = result;
        v1 = 0;
        v2 = new java.lang.Class[v1];
        // virtual: java.lang.Class.getDeclaredConstructor -> java.lang.reflect.Constructor
        result = java.lang.Class.getDeclaredConstructor(v0, v2);
        v0 = result;
        v1 = new java.lang.Object[v1];
        // virtual: java.lang.reflect.Constructor.newInstance -> java.lang.Object
        result = java.lang.reflect.Constructor.newInstance(v0, v1);
        v0 = result;
        v0 = (android.content.ContentProvider) v0;
        return v0;
        v0 = exception;
        goto L_003a;
        v0 = exception;
        v1 = new java.lang.RuntimeException();
        v2 = "Couldn't call constructor";
        v1 = /* new java.lang.RuntimeException(v2, v0); */ java.lang.RuntimeException.<init>(v1, v2, v0);
        throw v1;
    }

    public final boolean isDecorView(android.view.View p0) {
        v1 = this;
        v2 = p0;
        v3 = v10;
        v4 = v11;
        // virtual: androidx.core.app.AppComponentFactory.instantiateReceiverCompat -> android.content.BroadcastReceiver
        result = androidx.core.app.AppComponentFactory.instantiateReceiverCompat(v1, v2, v3, v4);
        v0 = result;
        // static: androidx.core.app.CoreComponentFactory.checkCompatWrapper -> java.lang.Object
        result = androidx.core.app.CoreComponentFactory.checkCompatWrapper(v0);
        v0 = result;
        v0 = (android.content.BroadcastReceiver) v0;
        return v0;
    }

    public boolean isFakeDragging() {
        v3 = this;
        v4 = v11;
        v5 = v12;
        v6 = v13;
        // virtual: java.lang.ClassLoader.loadClass -> java.lang.Class
        result = java.lang.ClassLoader.loadClass(v4, v5);
        v0 = result;
        v1 = 0;
        v2 = new java.lang.Class[v1];
        // virtual: java.lang.Class.getDeclaredConstructor -> java.lang.reflect.Constructor
        result = java.lang.Class.getDeclaredConstructor(v0, v2);
        v0 = result;
        v1 = new java.lang.Object[v1];
        // virtual: java.lang.reflect.Constructor.newInstance -> java.lang.Object
        result = java.lang.reflect.Constructor.newInstance(v0, v1);
        v0 = result;
        v0 = (android.content.BroadcastReceiver) v0;
        return v0;
        v0 = exception;
        goto L_003e;
        v0 = exception;
        v1 = new java.lang.RuntimeException();
        v2 = "Couldn't call constructor";
        v1 = /* new java.lang.RuntimeException(v2, v0); */ java.lang.RuntimeException.<init>(v1, v2, v0);
        throw v1;
    }

    public final boolean isFocusable() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        // virtual: androidx.core.app.AppComponentFactory.instantiateServiceCompat -> android.app.Service
        result = androidx.core.app.AppComponentFactory.instantiateServiceCompat(v1, v2, v3, v4);
        v0 = result;
        // static: androidx.core.app.CoreComponentFactory.checkCompatWrapper -> java.lang.Object
        result = androidx.core.app.CoreComponentFactory.checkCompatWrapper(v0);
        v0 = result;
        v0 = (android.app.Service) v0;
        return v0;
    }

    public boolean isFocusableInTouchMode() {
        v3 = this;
        v4 = v11;
        v5 = v12;
        v6 = v13;
        // virtual: java.lang.ClassLoader.loadClass -> java.lang.Class
        result = java.lang.ClassLoader.loadClass(v4, v5);
        v0 = result;
        v1 = 0;
        v2 = new java.lang.Class[v1];
        // virtual: java.lang.Class.getDeclaredConstructor -> java.lang.reflect.Constructor
        result = java.lang.Class.getDeclaredConstructor(v0, v2);
        v0 = result;
        v1 = new java.lang.Object[v1];
        // virtual: java.lang.reflect.Constructor.newInstance -> java.lang.Object
        result = java.lang.reflect.Constructor.newInstance(v0, v1);
        v0 = result;
        v0 = (android.app.Service) v0;
        return v0;
        v0 = exception;
        goto L_003e;
        v0 = exception;
        v1 = new java.lang.RuntimeException();
        v2 = "Couldn't call constructor";
        v1 = /* new java.lang.RuntimeException(v2, v0); */ java.lang.RuntimeException.<init>(v1, v2, v0);
        throw v1;
    }

}
