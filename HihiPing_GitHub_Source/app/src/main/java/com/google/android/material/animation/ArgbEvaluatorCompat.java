package com.google.android.material.animation;

// Decompiled from: Lcom/google/android/material/animation/ArgbEvaluatorCompat;
public class ArgbEvaluatorCompat implements android.animation.TypeEvaluator {

    // --- Static Fields ---
    private static final com.google.android.material.animation.ArgbEvaluatorCompat instance;

    static {
        v0 = new com.google.android.material.animation.ArgbEvaluatorCompat();
        v0 = /* new com.google.android.material.animation.ArgbEvaluatorCompat(); */ com.google.android.material.animation.ArgbEvaluatorCompat.<init>(v0);
        com.google.android.material.animation.ArgbEvaluatorCompat.instance = v0; // static com.google.android.material.animation.ArgbEvaluatorCompat
        return;
    }

    public void ArgbEvaluatorCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static com.google.android.material.animation.ArgbEvaluatorCompat getInstance() {
        v0 = com.google.android.material.animation.ArgbEvaluatorCompat.instance; // static com.google.android.material.animation.ArgbEvaluatorCompat
        return v0;
    }

    public void method_36956() {
        v18 = this;
        v19 = v26;
        v20 = v27;
        v21 = v28;
        result = java.lang.Integer.intValue(v20); // int
        v0 = result;
        v1 = v0 >> 24;
        v1 = v1 & 255;
        v1 = (float) v1;
        v2 = 255.0f; // 0x437f0000
        v1 /= v2;
        v3 = v0 >> 16;
        v3 = v3 & 255;
        v3 = (float) v3;
        v3 /= v2;
        v4 = v0 >> 8;
        v4 = v4 & 255;
        v4 = (float) v4;
        v4 /= v2;
        v5 = v0 & 255;
        v5 = (float) v5;
        v5 /= v2;
        result = java.lang.Integer.intValue(v21); // int
        v6 = result;
        v7 = v6 >> 24;
        v7 = v7 & 255;
        v7 = (float) v7;
        v7 /= v2;
        v8 = v6 >> 16;
        v8 = v8 & 255;
        v8 = (float) v8;
        v8 /= v2;
        v9 = v6 >> 8;
        v9 = v9 & 255;
        v9 = (float) v9;
        v9 /= v2;
        v10 = v6 & 255;
        v10 = (float) v10;
        v10 /= v2;
        v11 = (double) v3;
        v13 = 4612136378390124954L;
        // static: java.lang.Math.pow -> double
        result = java.lang.Math.pow(v11, v12, v13, v14);
        v11 = result;
        v3 = (float) v11;
        v11 = (double) v4;
        // static: java.lang.Math.pow -> double
        result = java.lang.Math.pow(v11, v12, v13, v14);
        v11 = result;
        v4 = (float) v11;
        v11 = (double) v5;
        // static: java.lang.Math.pow -> double
        result = java.lang.Math.pow(v11, v12, v13, v14);
        v11 = result;
        v5 = (float) v11;
        v11 = (double) v8;
        // static: java.lang.Math.pow -> double
        result = java.lang.Math.pow(v11, v12, v13, v14);
        v11 = result;
        v8 = (float) v11;
        v11 = (double) v9;
        // static: java.lang.Math.pow -> double
        result = java.lang.Math.pow(v11, v12, v13, v14);
        v11 = result;
        v9 = (float) v11;
        v11 = (double) v10;
        // static: java.lang.Math.pow -> double
        result = java.lang.Math.pow(v11, v12, v13, v14);
        v11 = result;
        v10 = (float) v11;
        v11 = v7 - v1;
        v11 = v11 * v19;
        v11 += v1;
        v12 = v8 - v3;
        v12 = v12 * v19;
        v12 += v3;
        v13 = v9 - v4;
        v13 = v13 * v19;
        v13 += v4;
        v14 = v10 - v5;
        v14 = v14 * v19;
        v14 += v5;
        v11 = v11 * v2;
        v15 = v3;
        v2 = (double) v12;
        v16 = v0;
        v17 = v1;
        v0 = 4601859982876761367L;
        // static: java.lang.Math.pow -> double
        result = java.lang.Math.pow(v2, v3, v0, v1);
        v2 = result;
        v2 = (float) v2;
        v3 = 255.0f; // 0x437f0000
        v2 = v2 * v3;
        v12 = v4;
        v3 = (double) v13;
        // static: java.lang.Math.pow -> double
        result = java.lang.Math.pow(v3, v4, v0, v1);
        v3 = result;
        v3 = (float) v3;
        v4 = 255.0f; // 0x437f0000
        v3 = v3 * v4;
        v13 = v5;
        v4 = (double) v14;
        // static: java.lang.Math.pow -> double
        result = java.lang.Math.pow(v4, v5, v0, v1);
        v0 = result;
        v0 = (float) v0;
        v1 = 255.0f; // 0x437f0000
        v0 = v0 * v1;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v11);
        v1 = result;
        v1 = v1 << 24;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v2);
        v4 = result;
        v4 = v4 << 16;
        v1 |= v4;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v3);
        v4 = result;
        v4 = v4 << 8;
        v1 |= v4;
        // static: java.lang.Math.round -> int
        result = java.lang.Math.round(v0);
        v4 = result;
        v1 |= v4;
        // static: java.lang.Integer.valueOf -> java.lang.Integer
        result = java.lang.Integer.valueOf(v1);
        v1 = result;
        return v1;
    }

    public void method_36957() {
        v0 = this;
        v1 = v8;
        v2 = v9;
        v3 = v10;
        v2 = (java.lang.Integer) v0;
        v3 = (java.lang.Integer) v0;
        // virtual: com.google.android.material.animation.ArgbEvaluatorCompat.evaluate -> java.lang.Integer
        result = com.google.android.material.animation.ArgbEvaluatorCompat.evaluate(v0, v1, v2, v3);
        v1 = result;
        return v1;
    }

}
