package androidx.core.graphics;

// Decompiled from: Landroidx/core/graphics/PathUtils;
public final class PathUtils {


    private void PathUtils() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static java.util.Collection flatten(android.graphics.Path p0) {
        v1 = p0;
        v0 = 0.5f; // 0x3f000000
        // static: androidx.core.graphics.PathUtils.flatten -> java.util.Collection
        result = androidx.core.graphics.PathUtils.flatten(v1, v0);
        v0 = result;
        return v0;
    }

    public static java.util.Collection flatten(android.graphics.Path p0, float p1) {
        v15 = p0;
        v16 = p1;
        result = android.graphics.Path.approximate(v15, v16); // float[]
        v0 = result;
        v1 = v0.length;
        v1 = v1 / 3;
        v2 = new java.util.ArrayList();
        v2 = /* new java.util.ArrayList(v1); */ java.util.ArrayList.<init>(v2, v1);
        v3 = 1;
        if (v3 >= v1) goto L_009c;
        v4 = v3 * 3;
        v5 = v3 + -1;
        v5 = v5 * 3;
        v6 = v0[v0];
        v7 = v4 + 1;
        v7 = v0[v0];
        v8 = v4 + 2;
        v8 = v0[v0];
        v9 = v0[v0];
        v10 = v5 + 1;
        v10 = v0[v0];
        v11 = v5 + 2;
        v11 = v0[v0];
        v12 = cmpl-float(v6, v9);
        if (v12 == null) goto L_0096;
        v12 = cmpl-float(v7, v10);
        if (v12 != null) goto L_0072;
        v12 = cmpl-float(v8, v11);
        if (v12 == null) goto L_0096;
        v12 = new androidx.core.graphics.PathSegment();
        v13 = new android.graphics.PointF();
        v13 = /* new android.graphics.PointF(v10, v11); */ android.graphics.PointF.<init>(v13, v10, v11);
        v14 = new android.graphics.PointF();
        v14 = /* new android.graphics.PointF(v7, v8); */ android.graphics.PointF.<init>(v14, v7, v8);
        v12 = /* new androidx.core.graphics.PathSegment(v13, v9, v14, v6); */ androidx.core.graphics.PathSegment.<init>(v12, v13, v9, v14, v6);
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v2, v12);
        v3 = v3 + 1;
        goto L_0022;
        return v2;
    }

}
