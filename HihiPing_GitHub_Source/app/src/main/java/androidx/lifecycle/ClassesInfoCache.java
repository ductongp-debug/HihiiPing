package androidx.lifecycle;

// Decompiled from: Landroidx/lifecycle/ClassesInfoCache;
 class ClassesInfoCache {

    // --- Static Fields ---
    private static final int CALL_TYPE_NO_ARG;
    private static final int CALL_TYPE_PROVIDER;
    private static final int CALL_TYPE_PROVIDER_WITH_EVENT;
    static androidx.lifecycle.ClassesInfoCache sInstance;

    // --- Instance Fields ---
    private final java.util.Map mCallbackMap;
    private final java.util.Map mHasLifecycleMethods;

    static {
        v0 = new androidx.lifecycle.ClassesInfoCache();
        v0 = /* new androidx.lifecycle.ClassesInfoCache(); */ androidx.lifecycle.ClassesInfoCache.<init>(v0);
        androidx.lifecycle.ClassesInfoCache.sInstance = v0; // static androidx.lifecycle.ClassesInfoCache
        return;
    }

     void ClassesInfoCache() {
        v1 = this;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = new java.util.HashMap();
        v0 = /* new java.util.HashMap(); */ java.util.HashMap.<init>(v0);
        v1.mCallbackMap = v0; // java.util.Map
        v0 = new java.util.HashMap();
        v0 = /* new java.util.HashMap(); */ java.util.HashMap.<init>(v0);
        v1.mHasLifecycleMethods = v0; // java.util.Map
        return;
    }

    private androidx.lifecycle.ClassesInfoCache$CallbackInfo createInfo(java.lang.Class p0, java.lang.reflect.Method[] p1) {
        v16 = this;
        v17 = p0;
        v18 = p1;
        v0 = v16;
        v1 = v17;
        result = java.lang.Class.getSuperclass(v17); // java.lang.Class
        v2 = result;
        v3 = new java.util.HashMap();
        v3 = /* new java.util.HashMap(); */ java.util.HashMap.<init>(v3);
        if (v2 == null) goto L_0040;
        // virtual: androidx.lifecycle.ClassesInfoCache.getInfo -> androidx.lifecycle.ClassesInfoCache$CallbackInfo
        result = androidx.lifecycle.ClassesInfoCache.getInfo(v0, v2);
        v4 = result;
        if (v4 == null) goto L_0040;
        v5 = v4.mHandlerToEvent; // java.util.Map
        java.util.Map.putAll(v3, v5);
        result = java.lang.Class.getInterfaces(v17); // java.lang.Class[]
        v4 = result;
        v5 = v4.length;
        v6 = 0;
        v7 = 0;
        if (v7 >= v5) goto L_00b0;
        v8 = v0[v4];
        // virtual: androidx.lifecycle.ClassesInfoCache.getInfo -> androidx.lifecycle.ClassesInfoCache$CallbackInfo
        result = androidx.lifecycle.ClassesInfoCache.getInfo(v0, v8);
        v9 = result;
        v9 = v9.mHandlerToEvent; // java.util.Map
        // interface: java.util.Map.entrySet -> java.util.Set
        result = java.util.Map.entrySet(v9);
        v9 = result;
        // interface: java.util.Set.iterator -> java.util.Iterator
        result = java.util.Set.iterator(v9);
        v9 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v9);
        v10 = result;
        if (v10 == null) goto L_00aa;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v9);
        v10 = result;
        v10 = (java.util.Map$Entry) v0;
        // interface: java.util.Map$Entry.getKey -> java.lang.Object
        result = java.util.Map$Entry.getKey(v10);
        v11 = result;
        v11 = (androidx.lifecycle.ClassesInfoCache$MethodReference) v0;
        // interface: java.util.Map$Entry.getValue -> java.lang.Object
        result = java.util.Map$Entry.getValue(v10);
        v12 = result;
        v12 = (androidx.lifecycle.Lifecycle$Event) v0;
        androidx.lifecycle.ClassesInfoCache.verifyAndPutHandler(v0, v3, v11, v12, v1);
        goto L_0072;
        v7 = v7 + 1;
        goto L_004e;
        if (v18 == null) goto L_00ba;
        v5 = v18;
        goto L_00c2;
        result = androidx.lifecycle.ClassesInfoCache.getDeclaredMethods(v16, v17); // java.lang.reflect.Method[]
        v5 = result;
        v7 = 0;
        v8 = v5.length;
        v9 = 0;
        if (v9 >= v8) goto L_01aa;
        v10 = v0[v5];
        v11 = androidx.lifecycle.OnLifecycleEvent.class;
        // virtual: java.lang.reflect.Method.getAnnotation -> java.lang.annotation.Annotation
        result = java.lang.reflect.Method.getAnnotation(v10, v11);
        v11 = result;
        v11 = (androidx.lifecycle.OnLifecycleEvent) v0;
        if (v11 != null) goto L_00e6;
        goto L_018e;
        v7 = 1;
        // virtual: java.lang.reflect.Method.getParameterTypes -> java.lang.Class[]
        result = java.lang.reflect.Method.getParameterTypes(v10);
        v12 = result;
        v13 = 0;
        v14 = v12.length;
        if (v14 <= 0) goto L_0122;
        v13 = 1;
        v14 = v0[v12];
        v15 = androidx.lifecycle.LifecycleOwner.class;
        // virtual: java.lang.Class.isAssignableFrom -> boolean
        result = java.lang.Class.isAssignableFrom(v14, v15);
        v14 = result;
        if (v14 == null) goto L_0110;
        goto L_0122;
        v6 = new java.lang.IllegalArgumentException();
        v8 = "invalid parameter type. Must be one and instanceof LifecycleOwner";
        v6 = /* new java.lang.IllegalArgumentException(v8); */ java.lang.IllegalArgumentException.<init>(v6, v8);
        throw v6;
        // interface: androidx.lifecycle.OnLifecycleEvent.value -> androidx.lifecycle.Lifecycle$Event
        result = androidx.lifecycle.OnLifecycleEvent.value(v11);
        v14 = result;
        v15 = v12.length;
        v6 = 1;
        if (v15 <= v6) goto L_0176;
        v13 = 2;
        v6 = v0[v12];
        v15 = androidx.lifecycle.Lifecycle$Event.class;
        // virtual: java.lang.Class.isAssignableFrom -> boolean
        result = java.lang.Class.isAssignableFrom(v6, v15);
        v6 = result;
        if (v6 == null) goto L_0164;
        v6 = androidx.lifecycle.Lifecycle$Event.ON_ANY; // static androidx.lifecycle.Lifecycle$Event
        if (v14 != v6) goto L_0152;
        goto L_0176;
        v6 = new java.lang.IllegalArgumentException();
        v8 = "Second arg is supported only for ON_ANY value";
        v6 = /* new java.lang.IllegalArgumentException(v8); */ java.lang.IllegalArgumentException.<init>(v6, v8);
        throw v6;
        v6 = new java.lang.IllegalArgumentException();
        v8 = "invalid parameter type. second arg must be an event";
        v6 = /* new java.lang.IllegalArgumentException(v8); */ java.lang.IllegalArgumentException.<init>(v6, v8);
        throw v6;
        v6 = v12.length;
        v15 = 2;
        if (v6 > v15) goto L_0198;
        v6 = new androidx.lifecycle.ClassesInfoCache$MethodReference();
        v6 = /* new androidx.lifecycle.ClassesInfoCache$MethodReference(v13, v10); */ androidx.lifecycle.ClassesInfoCache$MethodReference.<init>(v6, v13, v10);
        androidx.lifecycle.ClassesInfoCache.verifyAndPutHandler(v0, v3, v6, v14, v1);
        v9 = v9 + 1;
        v6 = 0;
        goto L_00c8;
        v6 = new java.lang.IllegalArgumentException();
        v8 = "cannot have more than 2 params";
        v6 = /* new java.lang.IllegalArgumentException(v8); */ java.lang.IllegalArgumentException.<init>(v6, v8);
        throw v6;
        v6 = new androidx.lifecycle.ClassesInfoCache$CallbackInfo();
        v6 = /* new androidx.lifecycle.ClassesInfoCache$CallbackInfo(v3); */ androidx.lifecycle.ClassesInfoCache$CallbackInfo.<init>(v6, v3);
        v8 = v0.mCallbackMap; // java.util.Map
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v8, v1, v6);
        v8 = v0.mHasLifecycleMethods; // java.util.Map
        // static: java.lang.Boolean.valueOf -> java.lang.Boolean
        result = java.lang.Boolean.valueOf(v7);
        v9 = result;
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v8, v1, v9);
        return v6;
    }

    private java.lang.reflect.Method[] getDeclaredMethods(java.lang.Class p0) {
        v3 = this;
        v4 = p0;
        // virtual: java.lang.Class.getDeclaredMethods -> java.lang.reflect.Method[]
        result = java.lang.Class.getDeclaredMethods(v4);
        v0 = result;
        return v0;
        v0 = exception;
        v1 = new java.lang.IllegalArgumentException();
        v2 = "The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.";
        v1 = /* new java.lang.IllegalArgumentException(v2, v0); */ java.lang.IllegalArgumentException.<init>(v1, v2, v0);
        throw v1;
    }

    private void verifyAndPutHandler(java.util.Map p0, androidx.lifecycle.ClassesInfoCache$MethodReference p1, androidx.lifecycle.Lifecycle$Event p2, java.lang.Class p3) {
        v5 = this;
        v6 = p0;
        v7 = p1;
        v8 = p2;
        v9 = p3;
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v6, v7);
        v0 = result;
        v0 = (androidx.lifecycle.Lifecycle$Event) v0;
        if (v0 == null) goto L_00b0;
        if (v8 != v0) goto L_002a;
        goto L_00b0;
        v1 = v7.mMethod; // java.lang.reflect.Method
        v2 = new java.lang.IllegalArgumentException();
        v3 = new java.lang.StringBuilder();
        v3 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v3);
        v4 = "Method ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.reflect.Method.getName -> java.lang.String
        result = java.lang.reflect.Method.getName(v1);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        v4 = " in ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.Class.getName -> java.lang.String
        result = java.lang.Class.getName(v9);
        v4 = result;
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        v4 = " already declared with different @OnLifecycleEvent value: previous";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        v4 = " value ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v0);
        v4 = ", new value ";
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v3, v8);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v3);
        v3 = result;
        v2 = /* new java.lang.IllegalArgumentException(v3); */ java.lang.IllegalArgumentException.<init>(v2, v3);
        throw v2;
        if (v0 != null) goto L_00ba;
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v6, v7, v8);
        return;
    }

     void method_27556() {
        v2 = this;
        v3 = v8;
        v0 = v2.mCallbackMap; // java.util.Map
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v0, v3);
        v0 = result;
        v0 = (androidx.lifecycle.ClassesInfoCache$CallbackInfo) v0;
        if (v0 == null) goto L_001e;
        return v0;
        v1 = 0;
        // direct: androidx.lifecycle.ClassesInfoCache.createInfo -> androidx.lifecycle.ClassesInfoCache$CallbackInfo
        result = androidx.lifecycle.ClassesInfoCache.createInfo(v2, v3, v1);
        v0 = result;
        return v0;
    }

     void method_27557() {
        v6 = this;
        v7 = v12;
        v0 = v6.mHasLifecycleMethods; // java.util.Map
        // interface: java.util.Map.containsKey -> boolean
        result = java.util.Map.containsKey(v0, v7);
        v0 = result;
        if (v0 == null) goto L_0032;
        v0 = v6.mHasLifecycleMethods; // java.util.Map
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v0, v7);
        v0 = result;
        v0 = (java.lang.Boolean) v0;
        // virtual: java.lang.Boolean.booleanValue -> boolean
        result = java.lang.Boolean.booleanValue(v0);
        v0 = result;
        return v0;
        // direct: androidx.lifecycle.ClassesInfoCache.getDeclaredMethods -> java.lang.reflect.Method[]
        result = androidx.lifecycle.ClassesInfoCache.getDeclaredMethods(v6, v7);
        v0 = result;
        v1 = v0.length;
        v2 = 0;
        v3 = 0;
        if (v3 >= v1) goto L_006c;
        v4 = v0[v0];
        v5 = androidx.lifecycle.OnLifecycleEvent.class;
        // virtual: java.lang.reflect.Method.getAnnotation -> java.lang.annotation.Annotation
        result = java.lang.reflect.Method.getAnnotation(v4, v5);
        v5 = result;
        v5 = (androidx.lifecycle.OnLifecycleEvent) v0;
        if (v5 == null) goto L_0066;
        // direct: androidx.lifecycle.ClassesInfoCache.createInfo -> androidx.lifecycle.ClassesInfoCache$CallbackInfo
        result = androidx.lifecycle.ClassesInfoCache.createInfo(v6, v7, v0);
        v1 = 1;
        return v1;
        v3 = v3 + 1;
        goto L_0040;
        v1 = v6.mHasLifecycleMethods; // java.util.Map
        // static: java.lang.Boolean.valueOf -> java.lang.Boolean
        result = java.lang.Boolean.valueOf(v2);
        v3 = result;
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v1, v7, v3);
        return v2;
    }

}
