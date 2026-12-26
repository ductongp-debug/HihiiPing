package androidx.core.app;

// Decompiled from: Landroidx/core/app/NotificationCompatJellybean;
 class NotificationCompatJellybean {

    // --- Static Fields ---
    static java.lang.String EXTRA_ALLOW_GENERATED_REPLIES;
    static java.lang.String EXTRA_DATA_ONLY_REMOTE_INPUTS;
    private static java.lang.String KEY_ACTION_INTENT;
    private static java.lang.String KEY_ALLOWED_DATA_TYPES;
    private static java.lang.String KEY_ALLOW_FREE_FORM_INPUT;
    private static java.lang.String KEY_CHOICES;
    private static java.lang.String KEY_DATA_ONLY_REMOTE_INPUTS;
    private static java.lang.String KEY_EXTRAS;
    private static java.lang.String KEY_ICON;
    private static java.lang.String KEY_LABEL;
    private static java.lang.String KEY_REMOTE_INPUTS;
    private static java.lang.String KEY_RESULT_KEY;
    private static java.lang.String KEY_SEMANTIC_ACTION;
    private static java.lang.String KEY_SHOWS_USER_INTERFACE;
    private static java.lang.String KEY_TITLE;
    public static java.lang.String TAG;
    private static java.lang.Class sActionClass;
    private static java.lang.reflect.Field sActionIconField;
    private static java.lang.reflect.Field sActionIntentField;
    private static java.lang.reflect.Field sActionTitleField;
    private static boolean sActionsAccessFailed;
    private static java.lang.reflect.Field sActionsField;
    private static final java.lang.Object sActionsLock;
    private static java.lang.reflect.Field sExtrasField;
    private static boolean sExtrasFieldAccessFailed;
    private static final java.lang.Object sExtrasLock;

    static {
        v0 = "android.support.allowGeneratedReplies";
        androidx.core.app.NotificationCompatJellybean.EXTRA_ALLOW_GENERATED_REPLIES = v0; // static java.lang.String
        v0 = "android.support.dataRemoteInputs";
        androidx.core.app.NotificationCompatJellybean.EXTRA_DATA_ONLY_REMOTE_INPUTS = v0; // static java.lang.String
        v0 = "actionIntent";
        androidx.core.app.NotificationCompatJellybean.KEY_ACTION_INTENT = v0; // static java.lang.String
        v0 = "allowedDataTypes";
        androidx.core.app.NotificationCompatJellybean.KEY_ALLOWED_DATA_TYPES = v0; // static java.lang.String
        v0 = "allowFreeFormInput";
        androidx.core.app.NotificationCompatJellybean.KEY_ALLOW_FREE_FORM_INPUT = v0; // static java.lang.String
        v0 = "choices";
        androidx.core.app.NotificationCompatJellybean.KEY_CHOICES = v0; // static java.lang.String
        v0 = "dataOnlyRemoteInputs";
        androidx.core.app.NotificationCompatJellybean.KEY_DATA_ONLY_REMOTE_INPUTS = v0; // static java.lang.String
        v0 = "extras";
        androidx.core.app.NotificationCompatJellybean.KEY_EXTRAS = v0; // static java.lang.String
        v0 = "icon";
        androidx.core.app.NotificationCompatJellybean.KEY_ICON = v0; // static java.lang.String
        v0 = "label";
        androidx.core.app.NotificationCompatJellybean.KEY_LABEL = v0; // static java.lang.String
        v0 = "remoteInputs";
        androidx.core.app.NotificationCompatJellybean.KEY_REMOTE_INPUTS = v0; // static java.lang.String
        v0 = "resultKey";
        androidx.core.app.NotificationCompatJellybean.KEY_RESULT_KEY = v0; // static java.lang.String
        v0 = "semanticAction";
        androidx.core.app.NotificationCompatJellybean.KEY_SEMANTIC_ACTION = v0; // static java.lang.String
        v0 = "showsUserInterface";
        androidx.core.app.NotificationCompatJellybean.KEY_SHOWS_USER_INTERFACE = v0; // static java.lang.String
        v0 = "title";
        androidx.core.app.NotificationCompatJellybean.KEY_TITLE = v0; // static java.lang.String
        v0 = "NotificationCompat";
        androidx.core.app.NotificationCompatJellybean.TAG = v0; // static java.lang.String
        v0 = new java.lang.Object();
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        androidx.core.app.NotificationCompatJellybean.sExtrasLock = v0; // static java.lang.Object
        v0 = new java.lang.Object();
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        androidx.core.app.NotificationCompatJellybean.sActionsLock = v0; // static java.lang.Object
        return;
    }

    private void NotificationCompatJellybean() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static android.util.SparseArray buildActionExtrasMap(java.util.List p0) {
        v5 = p0;
        v0 = 0;
        v1 = 0;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v5);
        v2 = result;
        if (v1 >= v2) goto L_0040;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v5, v1);
        v3 = result;
        v3 = (android.os.Bundle) v0;
        if (v3 == null) goto L_003a;
        if (v0 != null) goto L_0034;
        v4 = new android.util.SparseArray();
        v4 = /* new android.util.SparseArray(); */ android.util.SparseArray.<init>(v4);
        v0 = v4;
        android.util.SparseArray.put(v0, v1, v3);
        v1 = v1 + 1;
        goto L_0010;
        return v0;
    }

    private static boolean ensureActionReflectionReadyLocked() {
        v0 = "Unable to access notification actions";
        v1 = "NotificationCompat";
        v2 = androidx.core.app.NotificationCompatJellybean.sActionsAccessFailed; // static boolean
        if (v2 == null) goto L_0018;
        v0 = 0;
        return v0;
        v2 = 1;
        v3 = androidx.core.app.NotificationCompatJellybean.sActionsField; // static java.lang.reflect.Field
        if (v3 != null) goto L_00aa;
        v3 = "android.app.Notification$Action";
        // static: java.lang.Class.forName -> java.lang.Class
        result = java.lang.Class.forName(v3);
        v3 = result;
        androidx.core.app.NotificationCompatJellybean.sActionClass = v3; // static java.lang.Class
        v4 = "icon";
        // virtual: java.lang.Class.getDeclaredField -> java.lang.reflect.Field
        result = java.lang.Class.getDeclaredField(v3, v4);
        v3 = result;
        androidx.core.app.NotificationCompatJellybean.sActionIconField = v3; // static java.lang.reflect.Field
        v3 = androidx.core.app.NotificationCompatJellybean.sActionClass; // static java.lang.Class
        v4 = "title";
        // virtual: java.lang.Class.getDeclaredField -> java.lang.reflect.Field
        result = java.lang.Class.getDeclaredField(v3, v4);
        v3 = result;
        androidx.core.app.NotificationCompatJellybean.sActionTitleField = v3; // static java.lang.reflect.Field
        v3 = androidx.core.app.NotificationCompatJellybean.sActionClass; // static java.lang.Class
        v4 = "actionIntent";
        // virtual: java.lang.Class.getDeclaredField -> java.lang.reflect.Field
        result = java.lang.Class.getDeclaredField(v3, v4);
        v3 = result;
        androidx.core.app.NotificationCompatJellybean.sActionIntentField = v3; // static java.lang.reflect.Field
        v3 = android.app.Notification.class;
        v4 = "actions";
        // virtual: java.lang.Class.getDeclaredField -> java.lang.reflect.Field
        result = java.lang.Class.getDeclaredField(v3, v4);
        v3 = result;
        androidx.core.app.NotificationCompatJellybean.sActionsField = v3; // static java.lang.reflect.Field
        java.lang.reflect.Field.setAccessible(v3, v2);
        goto L_00aa;
        v3 = exception;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v0, v3);
        androidx.core.app.NotificationCompatJellybean.sActionsAccessFailed = v2; // static boolean
        goto L_00ac;
        v3 = exception;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v1, v0, v3);
        androidx.core.app.NotificationCompatJellybean.sActionsAccessFailed = v2; // static boolean
        v0 = androidx.core.app.NotificationCompatJellybean.sActionsAccessFailed; // static boolean
        v0 ^= v2;
        return v0;
    }

    private static androidx.core.app.RemoteInput fromBundle(android.os.Bundle p0) {
        v10 = p0;
        v0 = "allowedDataTypes";
        // virtual: android.os.Bundle.getStringArrayList -> java.util.ArrayList
        result = android.os.Bundle.getStringArrayList(v10, v0);
        v0 = result;
        v1 = new java.util.HashSet();
        v1 = /* new java.util.HashSet(); */ java.util.HashSet.<init>(v1);
        if (v0 == null) goto L_0048;
        // virtual: java.util.ArrayList.iterator -> java.util.Iterator
        result = java.util.ArrayList.iterator(v0);
        v2 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v2);
        v3 = result;
        if (v3 == null) goto L_0048;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v2);
        v3 = result;
        v3 = (java.lang.String) v0;
        // interface: java.util.Set.add -> boolean
        result = java.util.Set.add(v1, v3);
        goto L_0028;
        v9 = new androidx.core.app.RemoteInput();
        v2 = "resultKey";
        // virtual: android.os.Bundle.getString -> java.lang.String
        result = android.os.Bundle.getString(v10, v2);
        v3 = result;
        v2 = "label";
        // virtual: android.os.Bundle.getCharSequence -> java.lang.CharSequence
        result = android.os.Bundle.getCharSequence(v10, v2);
        v4 = result;
        v2 = "choices";
        // virtual: android.os.Bundle.getCharSequenceArray -> java.lang.CharSequence[]
        result = android.os.Bundle.getCharSequenceArray(v10, v2);
        v5 = result;
        v2 = "allowFreeFormInput";
        // virtual: android.os.Bundle.getBoolean -> boolean
        result = android.os.Bundle.getBoolean(v10, v2);
        v6 = result;
        v2 = "extras";
        // virtual: android.os.Bundle.getBundle -> android.os.Bundle
        result = android.os.Bundle.getBundle(v10, v2);
        v7 = result;
        v2 = v9;
        v8 = v1;
        androidx.core.app.RemoteInput.<init>(v2, v3, v4, v5, v6, v7, v8);
        return v9;
    }

    private static androidx.core.app.RemoteInput[] fromBundleArray(android.os.Bundle[] p0) {
        v3 = p0;
        if (v3 != null) goto L_000c;
        v0 = 0;
        return v0;
        v0 = v3.length;
        v0 = new androidx.core.app.RemoteInput[v0];
        v1 = 0;
        v2 = v3.length;
        if (v1 >= v2) goto L_0030;
        v2 = v0[v3];
        // static: androidx.core.app.NotificationCompatJellybean.fromBundle -> androidx.core.app.RemoteInput
        result = androidx.core.app.NotificationCompatJellybean.fromBundle(v2);
        v2 = result;
        v0[v0] = v2;
        v1 = v1 + 1;
        goto L_0014;
        return v0;
    }

    public static androidx.core.app.NotificationCompat$Action getAction(android.app.Notification p0, int p1) {
        v8 = p0;
        v9 = p1;
        v0 = androidx.core.app.NotificationCompatJellybean.sActionsLock; // static java.lang.Object
        synchronized (v0) {
        // static: androidx.core.app.NotificationCompatJellybean.getActionObjectsLocked -> java.lang.Object[]
        result = androidx.core.app.NotificationCompatJellybean.getActionObjectsLocked(v8);
        v1 = result;
        if (v1 == null) goto L_0084;
        v2 = v0[v1];
        v3 = 0;
        // static: androidx.core.app.NotificationCompatJellybean.getExtras -> android.os.Bundle
        result = androidx.core.app.NotificationCompatJellybean.getExtras(v8);
        v4 = result;
        if (v4 == null) goto L_004c;
        v5 = "android.support.actionExtras";
        // virtual: android.os.Bundle.getSparseParcelableArray -> android.util.SparseArray
        result = android.os.Bundle.getSparseParcelableArray(v4, v5);
        v5 = result;
        if (v5 == null) goto L_004c;
        // virtual: android.util.SparseArray.get -> java.lang.Object
        result = android.util.SparseArray.get(v5, v9);
        v6 = result;
        v6 = (android.os.Bundle) v0;
        v3 = v6;
        v5 = androidx.core.app.NotificationCompatJellybean.sActionIconField; // static java.lang.reflect.Field
        // virtual: java.lang.reflect.Field.getInt -> int
        result = java.lang.reflect.Field.getInt(v5, v2);
        v5 = result;
        v6 = androidx.core.app.NotificationCompatJellybean.sActionTitleField; // static java.lang.reflect.Field
        // virtual: java.lang.reflect.Field.get -> java.lang.Object
        result = java.lang.reflect.Field.get(v6, v2);
        v6 = result;
        v6 = (java.lang.CharSequence) v0;
        v7 = androidx.core.app.NotificationCompatJellybean.sActionIntentField; // static java.lang.reflect.Field
        // virtual: java.lang.reflect.Field.get -> java.lang.Object
        result = java.lang.reflect.Field.get(v7, v2);
        v7 = result;
        v7 = (android.app.PendingIntent) v0;
        // static: androidx.core.app.NotificationCompatJellybean.readAction -> androidx.core.app.NotificationCompat$Action
        result = androidx.core.app.NotificationCompatJellybean.readAction(v5, v6, v7, v3);
        v5 = result;
        } // end synchronized v0
        return v5;
        goto L_00a4;
        v1 = exception;
        goto L_00aa;
        v1 = exception;
        v2 = "NotificationCompat";
        v3 = "Unable to access notification actions";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v2, v3, v1);
        v2 = 1;
        androidx.core.app.NotificationCompatJellybean.sActionsAccessFailed = v2; // static boolean
        } // end synchronized v0
        v0 = 0;
        return v0;
        } // end synchronized v0
        throw v1;
    }

    public static int getActionCount(android.app.Notification p0) {
        v3 = p0;
        v0 = androidx.core.app.NotificationCompatJellybean.sActionsLock; // static java.lang.Object
        synchronized (v0) {
        // static: androidx.core.app.NotificationCompatJellybean.getActionObjectsLocked -> java.lang.Object[]
        result = androidx.core.app.NotificationCompatJellybean.getActionObjectsLocked(v3);
        v1 = result;
        if (v1 == null) goto L_001a;
        v2 = v1.length;
        goto L_001c;
        v2 = 0;
        } // end synchronized v0
        return v2;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    static androidx.core.app.NotificationCompat$Action getActionFromBundle(android.os.Bundle p0) {
        v14 = p0;
        v0 = "extras";
        // virtual: android.os.Bundle.getBundle -> android.os.Bundle
        result = android.os.Bundle.getBundle(v14, v0);
        v1 = result;
        v2 = 0;
        if (v1 == null) goto L_0028;
        v3 = 0;
        v4 = "android.support.allowGeneratedReplies";
        // virtual: android.os.Bundle.getBoolean -> boolean
        result = android.os.Bundle.getBoolean(v1, v4, v3);
        v2 = result;
        v13 = new androidx.core.app.NotificationCompat$Action();
        v3 = "icon";
        // virtual: android.os.Bundle.getInt -> int
        result = android.os.Bundle.getInt(v14, v3);
        v4 = result;
        v3 = "title";
        // virtual: android.os.Bundle.getCharSequence -> java.lang.CharSequence
        result = android.os.Bundle.getCharSequence(v14, v3);
        v5 = result;
        v3 = "actionIntent";
        // virtual: android.os.Bundle.getParcelable -> android.os.Parcelable
        result = android.os.Bundle.getParcelable(v14, v3);
        v3 = result;
        v6 = v3;
        v6 = (android.app.PendingIntent) v0;
        // virtual: android.os.Bundle.getBundle -> android.os.Bundle
        result = android.os.Bundle.getBundle(v14, v0);
        v7 = result;
        v0 = "remoteInputs";
        // static: androidx.core.app.NotificationCompatJellybean.getBundleArrayFromBundle -> android.os.Bundle[]
        result = androidx.core.app.NotificationCompatJellybean.getBundleArrayFromBundle(v14, v0);
        v0 = result;
        // static: androidx.core.app.NotificationCompatJellybean.fromBundleArray -> androidx.core.app.RemoteInput[]
        result = androidx.core.app.NotificationCompatJellybean.fromBundleArray(v0);
        v8 = result;
        v0 = "dataOnlyRemoteInputs";
        // static: androidx.core.app.NotificationCompatJellybean.getBundleArrayFromBundle -> android.os.Bundle[]
        result = androidx.core.app.NotificationCompatJellybean.getBundleArrayFromBundle(v14, v0);
        v0 = result;
        // static: androidx.core.app.NotificationCompatJellybean.fromBundleArray -> androidx.core.app.RemoteInput[]
        result = androidx.core.app.NotificationCompatJellybean.fromBundleArray(v0);
        v9 = result;
        v0 = "semanticAction";
        // virtual: android.os.Bundle.getInt -> int
        result = android.os.Bundle.getInt(v14, v0);
        v11 = result;
        v0 = "showsUserInterface";
        // virtual: android.os.Bundle.getBoolean -> boolean
        result = android.os.Bundle.getBoolean(v14, v0);
        v12 = result;
        v3 = v13;
        v10 = v2;
        androidx.core.app.NotificationCompat$Action.<init>(v3, v4, v5, v6, v7, v8, v9, v10, v11, v12);
        return v13;
    }

    private static java.lang.Object[] getActionObjectsLocked(android.app.Notification p0) {
        v5 = p0;
        v0 = androidx.core.app.NotificationCompatJellybean.sActionsLock; // static java.lang.Object
        synchronized (v0) {
        // static: androidx.core.app.NotificationCompatJellybean.ensureActionReflectionReadyLocked -> boolean
        result = androidx.core.app.NotificationCompatJellybean.ensureActionReflectionReadyLocked();
        v1 = result;
        v2 = 0;
        if (v1 != null) goto L_001c;
        } // end synchronized v0
        return v2;
        v1 = androidx.core.app.NotificationCompatJellybean.sActionsField; // static java.lang.reflect.Field
        // virtual: java.lang.reflect.Field.get -> java.lang.Object
        result = java.lang.reflect.Field.get(v1, v5);
        v1 = result;
        v1 = (java.lang.Object[]) v0;
        v1 = (java.lang.Object[]) v0;
        } // end synchronized v0
        return v1;
        v1 = exception;
        v3 = "NotificationCompat";
        v4 = "Unable to access notification actions";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v3, v4, v1);
        v3 = 1;
        androidx.core.app.NotificationCompatJellybean.sActionsAccessFailed = v3; // static boolean
        } // end synchronized v0
        return v2;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    private static android.os.Bundle[] getBundleArrayFromBundle(android.os.Bundle p0, java.lang.String p1) {
        v3 = p0;
        v4 = p1;
        // virtual: android.os.Bundle.getParcelableArray -> android.os.Parcelable[]
        result = android.os.Bundle.getParcelableArray(v3, v4);
        v0 = result;
        v1 = (v0 instanceof android.os.Bundle[]) ? 1 : 0;
        if (v1 != null) goto L_0038;
        if (v0 != null) goto L_001e;
        goto L_0038;
        v1 = v0.length;
        v2 = android.os.Bundle[].class;
        // static: java.util.Arrays.copyOf -> java.lang.Object[]
        result = java.util.Arrays.copyOf(v0, v1, v2);
        v1 = result;
        v1 = (android.os.Bundle[]) v0;
        android.os.Bundle.putParcelableArray(v3, v4, v1);
        return v1;
        v1 = v0;
        v1 = (android.os.Bundle[]) v0;
        v1 = (android.os.Bundle[]) v0;
        return v1;
    }

    static android.os.Bundle getBundleForAction(androidx.core.app.NotificationCompat$Action p0) {
        v4 = p0;
        v0 = new android.os.Bundle();
        v0 = /* new android.os.Bundle(); */ android.os.Bundle.<init>(v0);
        // virtual: androidx.core.app.NotificationCompat$Action.getIcon -> int
        result = androidx.core.app.NotificationCompat$Action.getIcon(v4);
        v1 = result;
        v2 = "icon";
        android.os.Bundle.putInt(v0, v2, v1);
        // virtual: androidx.core.app.NotificationCompat$Action.getTitle -> java.lang.CharSequence
        result = androidx.core.app.NotificationCompat$Action.getTitle(v4);
        v1 = result;
        v2 = "title";
        android.os.Bundle.putCharSequence(v0, v2, v1);
        // virtual: androidx.core.app.NotificationCompat$Action.getActionIntent -> android.app.PendingIntent
        result = androidx.core.app.NotificationCompat$Action.getActionIntent(v4);
        v1 = result;
        v2 = "actionIntent";
        android.os.Bundle.putParcelable(v0, v2, v1);
        // virtual: androidx.core.app.NotificationCompat$Action.getExtras -> android.os.Bundle
        result = androidx.core.app.NotificationCompat$Action.getExtras(v4);
        v1 = result;
        if (v1 == null) goto L_006a;
        v1 = new android.os.Bundle();
        // virtual: androidx.core.app.NotificationCompat$Action.getExtras -> android.os.Bundle
        result = androidx.core.app.NotificationCompat$Action.getExtras(v4);
        v2 = result;
        v1 = /* new android.os.Bundle(v2); */ android.os.Bundle.<init>(v1, v2);
        goto L_0074;
        v1 = new android.os.Bundle();
        v1 = /* new android.os.Bundle(); */ android.os.Bundle.<init>(v1);
        // virtual: androidx.core.app.NotificationCompat$Action.getAllowGeneratedReplies -> boolean
        result = androidx.core.app.NotificationCompat$Action.getAllowGeneratedReplies(v4);
        v2 = result;
        v3 = "android.support.allowGeneratedReplies";
        android.os.Bundle.putBoolean(v1, v3, v2);
        v2 = "extras";
        android.os.Bundle.putBundle(v0, v2, v1);
        // virtual: androidx.core.app.NotificationCompat$Action.getRemoteInputs -> androidx.core.app.RemoteInput[]
        result = androidx.core.app.NotificationCompat$Action.getRemoteInputs(v4);
        v2 = result;
        // static: androidx.core.app.NotificationCompatJellybean.toBundleArray -> android.os.Bundle[]
        result = androidx.core.app.NotificationCompatJellybean.toBundleArray(v2);
        v2 = result;
        v3 = "remoteInputs";
        android.os.Bundle.putParcelableArray(v0, v3, v2);
        // virtual: androidx.core.app.NotificationCompat$Action.getShowsUserInterface -> boolean
        result = androidx.core.app.NotificationCompat$Action.getShowsUserInterface(v4);
        v2 = result;
        v3 = "showsUserInterface";
        android.os.Bundle.putBoolean(v0, v3, v2);
        // virtual: androidx.core.app.NotificationCompat$Action.getSemanticAction -> int
        result = androidx.core.app.NotificationCompat$Action.getSemanticAction(v4);
        v2 = result;
        v3 = "semanticAction";
        android.os.Bundle.putInt(v0, v3, v2);
        return v0;
    }

    public static android.os.Bundle getExtras(android.app.Notification p0) {
        v6 = p0;
        v0 = androidx.core.app.NotificationCompatJellybean.sExtrasLock; // static java.lang.Object
        synchronized (v0) {
        v1 = androidx.core.app.NotificationCompatJellybean.sExtrasFieldAccessFailed; // static boolean
        v2 = 0;
        if (v1 == null) goto L_0018;
        } // end synchronized v0
        return v2;
        v1 = 1;
        v3 = androidx.core.app.NotificationCompatJellybean.sExtrasField; // static java.lang.reflect.Field
        if (v3 != null) goto L_0070;
        v3 = android.app.Notification.class;
        v4 = "extras";
        // virtual: java.lang.Class.getDeclaredField -> java.lang.reflect.Field
        result = java.lang.Class.getDeclaredField(v3, v4);
        v3 = result;
        v4 = android.os.Bundle.class;
        // virtual: java.lang.reflect.Field.getType -> java.lang.Class
        result = java.lang.reflect.Field.getType(v3);
        v5 = result;
        // virtual: java.lang.Class.isAssignableFrom -> boolean
        result = java.lang.Class.isAssignableFrom(v4, v5);
        v4 = result;
        if (v4 != null) goto L_0066;
        v4 = "NotificationCompat";
        v5 = "Notification.extras field is not of type Bundle";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v4, v5);
        androidx.core.app.NotificationCompatJellybean.sExtrasFieldAccessFailed = v1; // static boolean
        } // end synchronized v0
        return v2;
        java.lang.reflect.Field.setAccessible(v3, v1);
        androidx.core.app.NotificationCompatJellybean.sExtrasField = v3; // static java.lang.reflect.Field
        v3 = androidx.core.app.NotificationCompatJellybean.sExtrasField; // static java.lang.reflect.Field
        // virtual: java.lang.reflect.Field.get -> java.lang.Object
        result = java.lang.reflect.Field.get(v3, v6);
        v3 = result;
        v3 = (android.os.Bundle) v0;
        if (v3 != null) goto L_009a;
        v4 = new android.os.Bundle();
        v4 = /* new android.os.Bundle(); */ android.os.Bundle.<init>(v4);
        v3 = v4;
        v4 = androidx.core.app.NotificationCompatJellybean.sExtrasField; // static java.lang.reflect.Field
        java.lang.reflect.Field.set(v4, v6, v3);
        } // end synchronized v0
        return v3;
        v3 = exception;
        v4 = "NotificationCompat";
        v5 = "Unable to access notification extras";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v4, v5, v3);
        goto L_00ca;
        v3 = exception;
        v4 = "NotificationCompat";
        v5 = "Unable to access notification extras";
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v4, v5, v3);
        androidx.core.app.NotificationCompatJellybean.sExtrasFieldAccessFailed = v1; // static boolean
        } // end synchronized v0
        return v2;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    public static androidx.core.app.NotificationCompat$Action readAction(int p0, java.lang.CharSequence p1, android.app.PendingIntent p2, android.os.Bundle p3) {
        v15 = p0;
        v16 = p1;
        v17 = p2;
        v18 = p3;
        v10 = v18;
        v0 = 0;
        v1 = 0;
        v2 = 0;
        if (v10 == null) goto L_0064;
        v3 = "android.support.remoteInputs";
        // static: androidx.core.app.NotificationCompatJellybean.getBundleArrayFromBundle -> android.os.Bundle[]
        result = androidx.core.app.NotificationCompatJellybean.getBundleArrayFromBundle(v10, v3);
        v3 = result;
        // static: androidx.core.app.NotificationCompatJellybean.fromBundleArray -> androidx.core.app.RemoteInput[]
        result = androidx.core.app.NotificationCompatJellybean.fromBundleArray(v3);
        v0 = result;
        v3 = "android.support.dataRemoteInputs";
        // static: androidx.core.app.NotificationCompatJellybean.getBundleArrayFromBundle -> android.os.Bundle[]
        result = androidx.core.app.NotificationCompatJellybean.getBundleArrayFromBundle(v10, v3);
        v3 = result;
        // static: androidx.core.app.NotificationCompatJellybean.fromBundleArray -> androidx.core.app.RemoteInput[]
        result = androidx.core.app.NotificationCompatJellybean.fromBundleArray(v3);
        v1 = result;
        v3 = "android.support.allowGeneratedReplies";
        // virtual: android.os.Bundle.getBoolean -> boolean
        result = android.os.Bundle.getBoolean(v10, v3);
        v2 = result;
        v11 = v0;
        v12 = v1;
        v13 = v2;
        goto L_006a;
        v11 = v0;
        v12 = v1;
        v13 = v2;
        v14 = new androidx.core.app.NotificationCompat$Action();
        v8 = 0;
        v9 = 1;
        v0 = v14;
        v1 = v15;
        v2 = v16;
        v3 = v17;
        v4 = v18;
        v5 = v11;
        v6 = v12;
        v7 = v13;
        androidx.core.app.NotificationCompat$Action.<init>(v0, v1, v2, v3, v4, v5, v6, v7, v8, v9);
        return v14;
    }

    private static android.os.Bundle toBundle(androidx.core.app.RemoteInput p0) {
        v5 = p0;
        v0 = new android.os.Bundle();
        v0 = /* new android.os.Bundle(); */ android.os.Bundle.<init>(v0);
        // virtual: androidx.core.app.RemoteInput.getResultKey -> java.lang.String
        result = androidx.core.app.RemoteInput.getResultKey(v5);
        v1 = result;
        v2 = "resultKey";
        android.os.Bundle.putString(v0, v2, v1);
        // virtual: androidx.core.app.RemoteInput.getLabel -> java.lang.CharSequence
        result = androidx.core.app.RemoteInput.getLabel(v5);
        v1 = result;
        v2 = "label";
        android.os.Bundle.putCharSequence(v0, v2, v1);
        // virtual: androidx.core.app.RemoteInput.getChoices -> java.lang.CharSequence[]
        result = androidx.core.app.RemoteInput.getChoices(v5);
        v1 = result;
        v2 = "choices";
        android.os.Bundle.putCharSequenceArray(v0, v2, v1);
        // virtual: androidx.core.app.RemoteInput.getAllowFreeFormInput -> boolean
        result = androidx.core.app.RemoteInput.getAllowFreeFormInput(v5);
        v1 = result;
        v2 = "allowFreeFormInput";
        android.os.Bundle.putBoolean(v0, v2, v1);
        // virtual: androidx.core.app.RemoteInput.getExtras -> android.os.Bundle
        result = androidx.core.app.RemoteInput.getExtras(v5);
        v1 = result;
        v2 = "extras";
        android.os.Bundle.putBundle(v0, v2, v1);
        // virtual: androidx.core.app.RemoteInput.getAllowedDataTypes -> java.util.Set
        result = androidx.core.app.RemoteInput.getAllowedDataTypes(v5);
        v1 = result;
        if (v1 == null) goto L_00d0;
        // interface: java.util.Set.isEmpty -> boolean
        result = java.util.Set.isEmpty(v1);
        v2 = result;
        if (v2 != null) goto L_00d0;
        v2 = new java.util.ArrayList();
        // interface: java.util.Set.size -> int
        result = java.util.Set.size(v1);
        v3 = result;
        v2 = /* new java.util.ArrayList(v3); */ java.util.ArrayList.<init>(v2, v3);
        // interface: java.util.Set.iterator -> java.util.Iterator
        result = java.util.Set.iterator(v1);
        v3 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v3);
        v4 = result;
        if (v4 == null) goto L_00c4;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v3);
        v4 = result;
        v4 = (java.lang.String) v0;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v2, v4);
        goto L_00a4;
        v3 = "allowedDataTypes";
        android.os.Bundle.putStringArrayList(v0, v3, v2);
        return v0;
    }

    private static android.os.Bundle[] toBundleArray(androidx.core.app.RemoteInput[] p0) {
        v3 = p0;
        if (v3 != null) goto L_000c;
        v0 = 0;
        return v0;
        v0 = v3.length;
        v0 = new android.os.Bundle[v0];
        v1 = 0;
        v2 = v3.length;
        if (v1 >= v2) goto L_0030;
        v2 = v0[v3];
        // static: androidx.core.app.NotificationCompatJellybean.toBundle -> android.os.Bundle
        result = androidx.core.app.NotificationCompatJellybean.toBundle(v2);
        v2 = result;
        v0[v0] = v2;
        v1 = v1 + 1;
        goto L_0014;
        return v0;
    }

    public static android.os.Bundle writeActionAndGetExtras(android.app.Notification$Builder p0, androidx.core.app.NotificationCompat$Action p1) {
        v3 = p0;
        v4 = p1;
        // virtual: androidx.core.app.NotificationCompat$Action.getIcon -> int
        result = androidx.core.app.NotificationCompat$Action.getIcon(v4);
        v0 = result;
        // virtual: androidx.core.app.NotificationCompat$Action.getTitle -> java.lang.CharSequence
        result = androidx.core.app.NotificationCompat$Action.getTitle(v4);
        v1 = result;
        // virtual: androidx.core.app.NotificationCompat$Action.getActionIntent -> android.app.PendingIntent
        result = androidx.core.app.NotificationCompat$Action.getActionIntent(v4);
        v2 = result;
        // virtual: android.app.Notification$Builder.addAction -> android.app.Notification$Builder
        result = android.app.Notification$Builder.addAction(v3, v0, v1, v2);
        v0 = new android.os.Bundle();
        // virtual: androidx.core.app.NotificationCompat$Action.getExtras -> android.os.Bundle
        result = androidx.core.app.NotificationCompat$Action.getExtras(v4);
        v1 = result;
        v0 = /* new android.os.Bundle(v1); */ android.os.Bundle.<init>(v0, v1);
        // virtual: androidx.core.app.NotificationCompat$Action.getRemoteInputs -> androidx.core.app.RemoteInput[]
        result = androidx.core.app.NotificationCompat$Action.getRemoteInputs(v4);
        v1 = result;
        if (v1 == null) goto L_0062;
        // virtual: androidx.core.app.NotificationCompat$Action.getRemoteInputs -> androidx.core.app.RemoteInput[]
        result = androidx.core.app.NotificationCompat$Action.getRemoteInputs(v4);
        v1 = result;
        // static: androidx.core.app.NotificationCompatJellybean.toBundleArray -> android.os.Bundle[]
        result = androidx.core.app.NotificationCompatJellybean.toBundleArray(v1);
        v1 = result;
        v2 = "android.support.remoteInputs";
        android.os.Bundle.putParcelableArray(v0, v2, v1);
        // virtual: androidx.core.app.NotificationCompat$Action.getDataOnlyRemoteInputs -> androidx.core.app.RemoteInput[]
        result = androidx.core.app.NotificationCompat$Action.getDataOnlyRemoteInputs(v4);
        v1 = result;
        if (v1 == null) goto L_008c;
        // virtual: androidx.core.app.NotificationCompat$Action.getDataOnlyRemoteInputs -> androidx.core.app.RemoteInput[]
        result = androidx.core.app.NotificationCompat$Action.getDataOnlyRemoteInputs(v4);
        v1 = result;
        // static: androidx.core.app.NotificationCompatJellybean.toBundleArray -> android.os.Bundle[]
        result = androidx.core.app.NotificationCompatJellybean.toBundleArray(v1);
        v1 = result;
        v2 = "android.support.dataRemoteInputs";
        android.os.Bundle.putParcelableArray(v0, v2, v1);
        // virtual: androidx.core.app.NotificationCompat$Action.getAllowGeneratedReplies -> boolean
        result = androidx.core.app.NotificationCompat$Action.getAllowGeneratedReplies(v4);
        v1 = result;
        v2 = "android.support.allowGeneratedReplies";
        android.os.Bundle.putBoolean(v0, v2, v1);
        return v0;
    }

}
