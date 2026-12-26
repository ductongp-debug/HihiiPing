package androidx.lifecycle;

// Decompiled from: Landroidx/lifecycle/Lifecycling;
public class Lifecycling {

    // --- Static Fields ---
    private static final int GENERATED_CALLBACK;
    private static final int REFLECTIVE_CALLBACK;
    private static java.util.Map sCallbackCache;
    private static java.util.Map sClassToAdapters;

    static {
        v0 = new java.util.HashMap();
        v0 = /* new java.util.HashMap(); */ java.util.HashMap.<init>(v0);
        androidx.lifecycle.Lifecycling.sCallbackCache = v0; // static java.util.Map
        v0 = new java.util.HashMap();
        v0 = /* new java.util.HashMap(); */ java.util.HashMap.<init>(v0);
        androidx.lifecycle.Lifecycling.sClassToAdapters = v0; // static java.util.Map
        return;
    }

    private void Lifecycling() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    private static androidx.lifecycle.GeneratedAdapter createGeneratedAdapter(java.lang.reflect.Constructor p0, java.lang.Object p1) {
        v2 = p0;
        v3 = p1;
        v0 = 1;
        v0 = new java.lang.Object[v0];
        v1 = 0;
        v0[v0] = v3;
        // virtual: java.lang.reflect.Constructor.newInstance -> java.lang.Object
        result = java.lang.reflect.Constructor.newInstance(v2, v0);
        v0 = result;
        v0 = (androidx.lifecycle.GeneratedAdapter) v0;
        return v0;
        v0 = exception;
        v1 = new java.lang.RuntimeException();
        v1 = /* new java.lang.RuntimeException(v0); */ java.lang.RuntimeException.<init>(v1, v0);
        throw v1;
        v0 = exception;
        v1 = new java.lang.RuntimeException();
        v1 = /* new java.lang.RuntimeException(v0); */ java.lang.RuntimeException.<init>(v1, v0);
        throw v1;
        v0 = exception;
        v1 = new java.lang.RuntimeException();
        v1 = /* new java.lang.RuntimeException(v0); */ java.lang.RuntimeException.<init>(v1, v0);
        throw v1;
    }

    private static java.lang.reflect.Constructor generatedConstructor(java.lang.Class p0) {
        v8 = p0;
        // virtual: java.lang.Class.getPackage -> java.lang.Package
        result = java.lang.Class.getPackage(v8);
        v0 = result;
        // virtual: java.lang.Class.getCanonicalName -> java.lang.String
        result = java.lang.Class.getCanonicalName(v8);
        v1 = result;
        if (v0 == null) goto L_0022;
        // virtual: java.lang.Package.getName -> java.lang.String
        result = java.lang.Package.getName(v0);
        v2 = result;
        goto L_0026;
        v2 = "";
        // virtual: java.lang.String.isEmpty -> boolean
        result = java.lang.String.isEmpty(v2);
        v3 = result;
        v4 = 1;
        if (v3 == null) goto L_0038;
        v3 = v1;
        goto L_004a;
        // virtual: java.lang.String.length -> int
        result = java.lang.String.length(v2);
        v3 = result;
        v3 += v4;
        // virtual: java.lang.String.substring -> java.lang.String
        result = java.lang.String.substring(v1, v3);
        v3 = result;
        // static: androidx.lifecycle.Lifecycling.getAdapterName -> java.lang.String
        result = androidx.lifecycle.Lifecycling.getAdapterName(v3);
        v3 = result;
        // virtual: java.lang.String.isEmpty -> boolean
        result = java.lang.String.isEmpty(v2);
        v5 = result;
        if (v5 == null) goto L_0064;
        v5 = v3;
        goto L_008e;
        v5 = new java.lang.StringBuilder();
        v5 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v5);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v2);
        v6 = ".";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v6);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v5, v3);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v5);
        v5 = result;
        // static: java.lang.Class.forName -> java.lang.Class
        result = java.lang.Class.forName(v5);
        v5 = result;
        v6 = new java.lang.Class[v4];
        v7 = 0;
        v0[v6] = v8;
        // virtual: java.lang.Class.getDeclaredConstructor -> java.lang.reflect.Constructor
        result = java.lang.Class.getDeclaredConstructor(v5, v6);
        v6 = result;
        // virtual: java.lang.reflect.Constructor.isAccessible -> boolean
        result = java.lang.reflect.Constructor.isAccessible(v6);
        v7 = result;
        if (v7 != null) goto L_00ba;
        java.lang.reflect.Constructor.setAccessible(v6, v4);
        return v6;
        v0 = exception;
        v1 = new java.lang.RuntimeException();
        v1 = /* new java.lang.RuntimeException(v0); */ java.lang.RuntimeException.<init>(v1, v0);
        throw v1;
        v0 = exception;
        v1 = 0;
        return v1;
    }

    public static java.lang.String getAdapterName(java.lang.String p0) {
        v3 = p0;
        v0 = new java.lang.StringBuilder();
        v0 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v0);
        v1 = ".";
        v2 = "_";
        // virtual: java.lang.String.replace -> java.lang.String
        result = java.lang.String.replace(v3, v1, v2);
        v1 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        v1 = "_LifecycleAdapter";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v0, v1);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v0);
        v0 = result;
        return v0;
    }

    static androidx.lifecycle.GenericLifecycleObserver getCallback(java.lang.Object p0) {
        v6 = p0;
        v0 = (v6 instanceof androidx.lifecycle.FullLifecycleObserver) ? 1 : 0;
        if (v0 == null) goto L_001e;
        v0 = new androidx.lifecycle.FullLifecycleObserverAdapter();
        v1 = v6;
        v1 = (androidx.lifecycle.FullLifecycleObserver) v0;
        v0 = /* new androidx.lifecycle.FullLifecycleObserverAdapter(v1); */ androidx.lifecycle.FullLifecycleObserverAdapter.<init>(v0, v1);
        return v0;
        v0 = (v6 instanceof androidx.lifecycle.GenericLifecycleObserver) ? 1 : 0;
        if (v0 == null) goto L_002e;
        v0 = v6;
        v0 = (androidx.lifecycle.GenericLifecycleObserver) v0;
        return v0;
        // virtual: java.lang.Object.getClass -> java.lang.Class
        result = java.lang.Object.getClass(v6);
        v0 = result;
        // static: androidx.lifecycle.Lifecycling.getObserverConstructorType -> int
        result = androidx.lifecycle.Lifecycling.getObserverConstructorType(v0);
        v1 = result;
        v2 = 2;
        if (v1 != v2) goto L_00c8;
        v2 = androidx.lifecycle.Lifecycling.sClassToAdapters; // static java.util.Map
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v2, v0);
        v2 = result;
        v2 = (java.util.List) v0;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v2);
        v3 = result;
        v4 = 1;
        if (v3 != v4) goto L_0084;
        v3 = 0;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v2, v3);
        v3 = result;
        v3 = (java.lang.reflect.Constructor) v0;
        // static: androidx.lifecycle.Lifecycling.createGeneratedAdapter -> androidx.lifecycle.GeneratedAdapter
        result = androidx.lifecycle.Lifecycling.createGeneratedAdapter(v3, v6);
        v3 = result;
        v4 = new androidx.lifecycle.SingleGeneratedAdapterObserver();
        v4 = /* new androidx.lifecycle.SingleGeneratedAdapterObserver(v3); */ androidx.lifecycle.SingleGeneratedAdapterObserver.<init>(v4, v3);
        return v4;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v2);
        v3 = result;
        v3 = new androidx.lifecycle.GeneratedAdapter[v3];
        v4 = 0;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v2);
        v5 = result;
        if (v4 >= v5) goto L_00bc;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v2, v4);
        v5 = result;
        v5 = (java.lang.reflect.Constructor) v0;
        // static: androidx.lifecycle.Lifecycling.createGeneratedAdapter -> androidx.lifecycle.GeneratedAdapter
        result = androidx.lifecycle.Lifecycling.createGeneratedAdapter(v5, v6);
        v5 = result;
        v0[v3] = v5;
        v4 = v4 + 1;
        goto L_0092;
        v4 = new androidx.lifecycle.CompositeGeneratedAdaptersObserver();
        v4 = /* new androidx.lifecycle.CompositeGeneratedAdaptersObserver(v3); */ androidx.lifecycle.CompositeGeneratedAdaptersObserver.<init>(v4, v3);
        return v4;
        v2 = new androidx.lifecycle.ReflectiveGenericLifecycleObserver();
        v2 = /* new androidx.lifecycle.ReflectiveGenericLifecycleObserver(v6); */ androidx.lifecycle.ReflectiveGenericLifecycleObserver.<init>(v2, v6);
        return v2;
    }

    private static int getObserverConstructorType(java.lang.Class p0) {
        v3 = p0;
        v0 = androidx.lifecycle.Lifecycling.sCallbackCache; // static java.util.Map
        // interface: java.util.Map.containsKey -> boolean
        result = java.util.Map.containsKey(v0, v3);
        v0 = result;
        if (v0 == null) goto L_002e;
        v0 = androidx.lifecycle.Lifecycling.sCallbackCache; // static java.util.Map
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v0, v3);
        v0 = result;
        v0 = (java.lang.Integer) v0;
        // virtual: java.lang.Integer.intValue -> int
        result = java.lang.Integer.intValue(v0);
        v0 = result;
        return v0;
        // static: androidx.lifecycle.Lifecycling.resolveObserverCallbackType -> int
        result = androidx.lifecycle.Lifecycling.resolveObserverCallbackType(v3);
        v0 = result;
        v1 = androidx.lifecycle.Lifecycling.sCallbackCache; // static java.util.Map
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v0);
        v2 = result;
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v1, v3, v2);
        return v0;
    }

    private static boolean isLifecycleParent(java.lang.Class p0) {
        v1 = p0;
        if (v1 == null) goto L_001c;
        v0 = androidx.lifecycle.LifecycleObserver.class;
        // virtual: java.lang.Class.isAssignableFrom -> boolean
        result = java.lang.Class.isAssignableFrom(v0, v1);
        v0 = result;
        if (v0 == null) goto L_001c;
        v0 = 1;
        goto L_001e;
        v0 = 0;
        return v0;
    }

    private static int resolveObserverCallbackType(java.lang.Class p0) {
        v11 = p0;
        // virtual: java.lang.Class.getCanonicalName -> java.lang.String
        result = java.lang.Class.getCanonicalName(v11);
        v0 = result;
        v1 = 1;
        if (v0 != null) goto L_0014;
        return v1;
        // static: androidx.lifecycle.Lifecycling.generatedConstructor -> java.lang.reflect.Constructor
        result = androidx.lifecycle.Lifecycling.generatedConstructor(v11);
        v0 = result;
        v2 = 2;
        if (v0 == null) goto L_0036;
        v1 = androidx.lifecycle.Lifecycling.sClassToAdapters; // static java.util.Map
        // static: java.util.Collections.singletonList -> java.util.List
        result = java.util.Collections.singletonList(v0);
        v3 = result;
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v1, v11, v3);
        return v2;
        v3 = androidx.lifecycle.ClassesInfoCache.sInstance; // static androidx.lifecycle.ClassesInfoCache
        // virtual: androidx.lifecycle.ClassesInfoCache.hasLifecycleMethods -> boolean
        result = androidx.lifecycle.ClassesInfoCache.hasLifecycleMethods(v3, v11);
        v3 = result;
        if (v3 == null) goto L_0048;
        return v1;
        // virtual: java.lang.Class.getSuperclass -> java.lang.Class
        result = java.lang.Class.getSuperclass(v11);
        v4 = result;
        v5 = 0;
        // static: androidx.lifecycle.Lifecycling.isLifecycleParent -> boolean
        result = androidx.lifecycle.Lifecycling.isLifecycleParent(v4);
        v6 = result;
        if (v6 == null) goto L_0088;
        // static: androidx.lifecycle.Lifecycling.getObserverConstructorType -> int
        result = androidx.lifecycle.Lifecycling.getObserverConstructorType(v4);
        v6 = result;
        if (v6 != v1) goto L_006c;
        return v1;
        v6 = new java.util.ArrayList();
        v7 = androidx.lifecycle.Lifecycling.sClassToAdapters; // static java.util.Map
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v7, v4);
        v7 = result;
        v7 = (java.util.Collection) v0;
        v6 = /* new java.util.ArrayList(v7); */ java.util.ArrayList.<init>(v6, v7);
        v5 = v6;
        // virtual: java.lang.Class.getInterfaces -> java.lang.Class[]
        result = java.lang.Class.getInterfaces(v11);
        v6 = result;
        v7 = v6.length;
        v8 = 0;
        if (v8 >= v7) goto L_00e4;
        v9 = v0[v6];
        // static: androidx.lifecycle.Lifecycling.isLifecycleParent -> boolean
        result = androidx.lifecycle.Lifecycling.isLifecycleParent(v9);
        v10 = result;
        if (v10 != null) goto L_00aa;
        goto L_00de;
        // static: androidx.lifecycle.Lifecycling.getObserverConstructorType -> int
        result = androidx.lifecycle.Lifecycling.getObserverConstructorType(v9);
        v10 = result;
        if (v10 != v1) goto L_00b8;
        return v1;
        if (v5 != null) goto L_00c8;
        v10 = new java.util.ArrayList();
        v10 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v10);
        v5 = v10;
        v10 = androidx.lifecycle.Lifecycling.sClassToAdapters; // static java.util.Map
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v10, v9);
        v10 = result;
        v10 = (java.util.Collection) v0;
        // interface: java.util.List.addAll -> boolean
        result = java.util.List.addAll(v5, v10);
        v8 = v8 + 1;
        goto L_0094;
        if (v5 == null) goto L_00f4;
        v1 = androidx.lifecycle.Lifecycling.sClassToAdapters; // static java.util.Map
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v1, v11, v5);
        return v2;
        return v1;
    }

}
