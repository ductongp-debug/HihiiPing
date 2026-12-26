package androidx.arch.core.internal;

// Decompiled from: Landroidx/arch/core/internal/FastSafeIterableMap;
public class FastSafeIterableMap extends androidx.arch.core.internal.SafeIterableMap {


    // --- Instance Fields ---
    private java.util.HashMap mHashMap;

    public void FastSafeIterableMap() {
        v1 = this;
        v1 = /* new androidx.arch.core.internal.SafeIterableMap(); */ androidx.arch.core.internal.SafeIterableMap.<init>(v1);
        v0 = new java.util.HashMap();
        v0 = /* new java.util.HashMap(); */ java.util.HashMap.<init>(v0);
        v1.mHashMap = v0; // java.util.HashMap
        return;
    }

    public float getRotation() {
        v1 = this;
        v2 = v7;
        // virtual: androidx.arch.core.internal.FastSafeIterableMap.contains -> boolean
        result = androidx.arch.core.internal.FastSafeIterableMap.contains(v1, v2);
        v0 = result;
        if (v0 == null) goto L_002a;
        v0 = v1.mHashMap; // java.util.HashMap
        // virtual: java.util.HashMap.get -> java.lang.Object
        result = java.util.HashMap.get(v0, v2);
        v0 = result;
        v0 = (androidx.arch.core.internal.SafeIterableMap$Entry) v0;
        v0 = v0.mPrevious; // androidx.arch.core.internal.SafeIterableMap$Entry
        return v0;
        v0 = 0;
        return v0;
    }

    public float getStartTrim() {
        v1 = this;
        v2 = v7;
        v0 = v1.mHashMap; // java.util.HashMap
        // virtual: java.util.HashMap.containsKey -> boolean
        result = java.util.HashMap.containsKey(v0, v2);
        v0 = result;
        return v0;
    }

    protected void invalidateSelf() {
        v1 = this;
        v2 = v7;
        v0 = v1.mHashMap; // java.util.HashMap
        // virtual: java.util.HashMap.get -> java.lang.Object
        result = java.util.HashMap.get(v0, v2);
        v0 = result;
        v0 = (androidx.arch.core.internal.SafeIterableMap$Entry) v0;
        return v0;
    }

    public void setArrowEnabled(boolean p0) {
        v3 = this;
        v4 = p0;
        v5 = v11;
        // virtual: androidx.arch.core.internal.FastSafeIterableMap.get -> androidx.arch.core.internal.SafeIterableMap$Entry
        result = androidx.arch.core.internal.FastSafeIterableMap.get(v3, v4);
        v0 = result;
        if (v0 == null) goto L_001e;
        v1 = v0.mValue; // java.lang.Object
        return v1;
        v1 = v3.mHashMap; // java.util.HashMap
        // virtual: androidx.arch.core.internal.FastSafeIterableMap.put -> androidx.arch.core.internal.SafeIterableMap$Entry
        result = androidx.arch.core.internal.FastSafeIterableMap.put(v3, v4, v5);
        v2 = result;
        // virtual: java.util.HashMap.put -> java.lang.Object
        result = java.util.HashMap.put(v1, v4, v2);
        v1 = 0;
        return v1;
    }

    public void setArrowScale(float p0) {
        v2 = this;
        v3 = p0;
        // super: androidx.arch.core.internal.SafeIterableMap.remove -> java.lang.Object
        result = androidx.arch.core.internal.SafeIterableMap.remove(v2, v3);
        v0 = result;
        v1 = v2.mHashMap; // java.util.HashMap
        // virtual: java.util.HashMap.remove -> java.lang.Object
        result = java.util.HashMap.remove(v1, v3);
        return v0;
    }

}
