package androidx.core.app;

// Decompiled from: Landroidx/core/app/TaskStackBuilder;
public final class TaskStackBuilder implements java.lang.Iterable {

    // --- Static Fields ---
    private static java.lang.String TAG;

    // --- Instance Fields ---
    private final java.util.ArrayList mIntents;
    private final android.content.Context mSourceContext;

    static {
        v0 = "TaskStackBuilder";
        androidx.core.app.TaskStackBuilder.TAG = v0; // static java.lang.String
        return;
    }

    private void TaskStackBuilder(android.content.Context p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1.mIntents = v0; // java.util.ArrayList
        v1.mSourceContext = v2; // android.content.Context
        return;
    }

    public static androidx.core.app.TaskStackBuilder create(android.content.Context p0) {
        v1 = p0;
        v0 = new androidx.core.app.TaskStackBuilder();
        v0 = /* new androidx.core.app.TaskStackBuilder(v1); */ androidx.core.app.TaskStackBuilder.<init>(v0, v1);
        return v0;
    }

    public static androidx.core.app.TaskStackBuilder from(android.content.Context p0) {
        v1 = p0;
        // static: androidx.core.app.TaskStackBuilder.create -> androidx.core.app.TaskStackBuilder
        result = androidx.core.app.TaskStackBuilder.create(v1);
        v0 = result;
        return v0;
    }

    public com.google.android.material.animation.MotionSpec getShowMotionSpec() {
        v1 = this;
        v2 = v7;
        v0 = v1.mIntents; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v2);
        return v1;
    }

    public int[] getState() {
        v2 = this;
        v3 = v8;
        // virtual: android.content.Intent.getComponent -> android.content.ComponentName
        result = android.content.Intent.getComponent(v3);
        v0 = result;
        if (v0 != null) goto L_0028;
        v1 = v2.mSourceContext; // android.content.Context
        // virtual: android.content.Context.getPackageManager -> android.content.pm.PackageManager
        result = android.content.Context.getPackageManager(v1);
        v1 = result;
        // virtual: android.content.Intent.resolveActivity -> android.content.ComponentName
        result = android.content.Intent.resolveActivity(v3, v1);
        v0 = result;
        if (v0 == null) goto L_0032;
        // virtual: androidx.core.app.TaskStackBuilder.addParentStack -> androidx.core.app.TaskStackBuilder
        result = androidx.core.app.TaskStackBuilder.addParentStack(v2, v0);
        // virtual: androidx.core.app.TaskStackBuilder.addNextIntent -> androidx.core.app.TaskStackBuilder
        result = androidx.core.app.TaskStackBuilder.addNextIntent(v2, v3);
        return v2;
    }

    public java.lang.CharSequence getText() {
        v3 = this;
        v4 = v9;
        v0 = 0;
        v1 = (v4 instanceof androidx.core.app.TaskStackBuilder$SupportParentable) ? 1 : 0;
        if (v1 == null) goto L_0020;
        v1 = v4;
        v1 = (androidx.core.app.TaskStackBuilder$SupportParentable) v0;
        // interface: androidx.core.app.TaskStackBuilder$SupportParentable.getSupportParentActivityIntent -> android.content.Intent
        result = androidx.core.app.TaskStackBuilder$SupportParentable.getSupportParentActivityIntent(v1);
        v0 = result;
        if (v0 != null) goto L_002c;
        // static: androidx.core.app.NavUtils.getParentActivityIntent -> android.content.Intent
        result = androidx.core.app.NavUtils.getParentActivityIntent(v4);
        v0 = result;
        if (v0 == null) goto L_005c;
        // virtual: android.content.Intent.getComponent -> android.content.ComponentName
        result = android.content.Intent.getComponent(v0);
        v1 = result;
        if (v1 != null) goto L_0050;
        v2 = v3.mSourceContext; // android.content.Context
        // virtual: android.content.Context.getPackageManager -> android.content.pm.PackageManager
        result = android.content.Context.getPackageManager(v2);
        v2 = result;
        // virtual: android.content.Intent.resolveActivity -> android.content.ComponentName
        result = android.content.Intent.resolveActivity(v0, v2);
        v1 = result;
        // virtual: androidx.core.app.TaskStackBuilder.addParentStack -> androidx.core.app.TaskStackBuilder
        result = androidx.core.app.TaskStackBuilder.addParentStack(v3, v1);
        // virtual: androidx.core.app.TaskStackBuilder.addNextIntent -> androidx.core.app.TaskStackBuilder
        result = androidx.core.app.TaskStackBuilder.addNextIntent(v3, v0);
        return v3;
    }

    public com.google.android.material.resources.TextAppearance getTextAppearance() {
        v4 = this;
        v5 = v10;
        v0 = v4.mIntents; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v1 = v4.mSourceContext; // android.content.Context
        // static: androidx.core.app.NavUtils.getParentActivityIntent -> android.content.Intent
        result = androidx.core.app.NavUtils.getParentActivityIntent(v1, v5);
        v1 = result;
        if (v1 == null) goto L_0046;
        v2 = v4.mIntents; // java.util.ArrayList
        java.util.ArrayList.add(v2, v0, v1);
        v2 = v4.mSourceContext; // android.content.Context
        // virtual: android.content.Intent.getComponent -> android.content.ComponentName
        result = android.content.Intent.getComponent(v1);
        v3 = result;
        // static: androidx.core.app.NavUtils.getParentActivityIntent -> android.content.Intent
        result = androidx.core.app.NavUtils.getParentActivityIntent(v2, v3);
        v2 = result;
        v1 = v2;
        goto L_0020;
        return v4;
        v1 = exception;
        v2 = "TaskStackBuilder";
        v3 = "Bad ComponentName while traversing activity parent metadata";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v2, v3);
        v2 = new java.lang.IllegalArgumentException();
        v2 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v2, v1);
        throw v2;
    }

    public float getTextEndPadding() {
        v2 = this;
        v3 = v8;
        v0 = new android.content.ComponentName();
        v1 = v2.mSourceContext; // android.content.Context
        v0 = /* new android.content.ComponentName(v1, v3); */ android.content.ComponentName.<init>(v0, v1, v3);
        // virtual: androidx.core.app.TaskStackBuilder.addParentStack -> androidx.core.app.TaskStackBuilder
        result = androidx.core.app.TaskStackBuilder.addParentStack(v2, v0);
        v0 = result;
        return v0;
    }

    public float getTextWidth() {
        v1 = this;
        v2 = v7;
        v0 = v1.mIntents; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v0, v2);
        v0 = result;
        v0 = (android.content.Intent) v0;
        return v0;
    }

    public boolean getUseCompatRipple() {
        v1 = this;
        v2 = v7;
        // virtual: androidx.core.app.TaskStackBuilder.editIntentAt -> android.content.Intent
        result = androidx.core.app.TaskStackBuilder.editIntentAt(v1, v2);
        v0 = result;
        return v0;
    }

    public boolean hasState(int[] p0, int p1) {
        v1 = this;
        v0 = v1.mIntents; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        return v0;
    }

    public void invalidateDrawable(android.graphics.drawable.Drawable p0) {
        v4 = this;
        v0 = v4.mIntents; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v0 = result;
        v0 = new android.content.Intent[v0];
        v1 = v0.length;
        if (v1 != null) goto L_001c;
        return v0;
        v1 = new android.content.Intent();
        v2 = v4.mIntents; // java.util.ArrayList
        v3 = 0;
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v2, v3);
        v2 = result;
        v2 = (android.content.Intent) v0;
        v1 = /* new android.content.Intent(v2); */ android.content.Intent.<init>(v1, v2);
        v2 = 268484608;
        // virtual: android.content.Intent.addFlags -> android.content.Intent
        result = android.content.Intent.addFlags(v1, v2);
        v1 = result;
        v0[v0] = v1;
        v1 = 1;
        v2 = v0.length;
        if (v1 >= v2) goto L_0076;
        v2 = new android.content.Intent();
        v3 = v4.mIntents; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v3, v1);
        v3 = result;
        v3 = (android.content.Intent) v0;
        v2 = /* new android.content.Intent(v3); */ android.content.Intent.<init>(v2, v3);
        v0[v0] = v2;
        v1 = v1 + 1;
        goto L_004c;
        return v0;
    }

    public void invalidateSelf() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = 0;
        // virtual: androidx.core.app.TaskStackBuilder.getPendingIntent -> android.app.PendingIntent
        result = androidx.core.app.TaskStackBuilder.getPendingIntent(v1, v2, v3, v0);
        v0 = result;
        return v0;
    }

    public boolean isCheckable() {
        v4 = this;
        v5 = v12;
        v6 = v13;
        v7 = v14;
        v0 = v4.mIntents; // java.util.ArrayList
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v0);
        v0 = result;
        if (v0 != null) goto L_0086;
        v0 = v4.mIntents; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v1 = result;
        v1 = new android.content.Intent[v1];
        // virtual: java.util.ArrayList.toArray -> java.lang.Object[]
        result = java.util.ArrayList.toArray(v0, v1);
        v0 = result;
        v0 = (android.content.Intent[]) v0;
        v1 = new android.content.Intent();
        v2 = 0;
        v3 = v0[v0];
        v1 = /* new android.content.Intent(v3); */ android.content.Intent.<init>(v1, v3);
        v3 = 268484608;
        // virtual: android.content.Intent.addFlags -> android.content.Intent
        result = android.content.Intent.addFlags(v1, v3);
        v1 = result;
        v0[v0] = v1;
        v1 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 16;
        if (v1 < v2) goto L_0078;
        v1 = v4.mSourceContext; // android.content.Context
        // static: android.app.PendingIntent.getActivities -> android.app.PendingIntent
        result = android.app.PendingIntent.getActivities(v1, v5, v0, v6, v7);
        v1 = result;
        return v1;
        v1 = v4.mSourceContext; // android.content.Context
        // static: android.app.PendingIntent.getActivities -> android.app.PendingIntent
        result = android.app.PendingIntent.getActivities(v1, v5, v0, v6);
        v1 = result;
        return v1;
        v0 = new java.lang.IllegalStateException();
        v1 = "No intents added to TaskStackBuilder; cannot getPendingIntent";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    public boolean isCheckedIconEnabled() {
        v1 = this;
        v0 = v1.mIntents; // java.util.ArrayList
        // virtual: java.util.ArrayList.iterator -> java.util.Iterator
        result = java.util.ArrayList.iterator(v0);
        v0 = result;
        return v0;
    }

    public boolean isCheckedIconVisible() {
        v1 = this;
        v0 = 0;
        androidx.core.app.TaskStackBuilder.startActivities(v1, v0);
        return;
    }

    public boolean isChipIconEnabled() {
        v4 = this;
        v5 = v10;
        v0 = v4.mIntents; // java.util.ArrayList
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v0);
        v0 = result;
        if (v0 != null) goto L_0090;
        v0 = v4.mIntents; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v0);
        v1 = result;
        v1 = new android.content.Intent[v1];
        // virtual: java.util.ArrayList.toArray -> java.lang.Object[]
        result = java.util.ArrayList.toArray(v0, v1);
        v0 = result;
        v0 = (android.content.Intent[]) v0;
        v1 = new android.content.Intent();
        v2 = 0;
        v3 = v0[v0];
        v1 = /* new android.content.Intent(v3); */ android.content.Intent.<init>(v1, v3);
        v3 = 268484608;
        // virtual: android.content.Intent.addFlags -> android.content.Intent
        result = android.content.Intent.addFlags(v1, v3);
        v1 = result;
        v0[v0] = v1;
        v1 = v4.mSourceContext; // android.content.Context
        // static: androidx.core.content.ContextCompat.startActivities -> boolean
        result = androidx.core.content.ContextCompat.startActivities(v1, v0, v5);
        v1 = result;
        if (v1 != null) goto L_008e;
        v1 = new android.content.Intent();
        v2 = v0.length;
        v2 = v2 + -1;
        v2 = v0[v0];
        v1 = /* new android.content.Intent(v2); */ android.content.Intent.<init>(v1, v2);
        v2 = 2.524354896707238e-29f; // 0x10000000
        // virtual: android.content.Intent.addFlags -> android.content.Intent
        result = android.content.Intent.addFlags(v1, v2);
        v2 = v4.mSourceContext; // android.content.Context
        android.content.Context.startActivity(v2, v1);
        return;
        v0 = new java.lang.IllegalStateException();
        v1 = "No intents added to TaskStackBuilder; cannot startActivities";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

}
