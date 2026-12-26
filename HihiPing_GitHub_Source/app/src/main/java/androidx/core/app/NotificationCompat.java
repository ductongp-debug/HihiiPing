package androidx.core.app;

// Decompiled from: Landroidx/core/app/NotificationCompat;
public class NotificationCompat {

    // --- Static Fields ---
    public static final int BADGE_ICON_LARGE;
    public static final int BADGE_ICON_NONE;
    public static final int BADGE_ICON_SMALL;
    public static java.lang.String CATEGORY_ALARM;
    public static java.lang.String CATEGORY_CALL;
    public static java.lang.String CATEGORY_EMAIL;
    public static java.lang.String CATEGORY_ERROR;
    public static java.lang.String CATEGORY_EVENT;
    public static java.lang.String CATEGORY_MESSAGE;
    public static java.lang.String CATEGORY_PROGRESS;
    public static java.lang.String CATEGORY_PROMO;
    public static java.lang.String CATEGORY_RECOMMENDATION;
    public static java.lang.String CATEGORY_REMINDER;
    public static java.lang.String CATEGORY_SERVICE;
    public static java.lang.String CATEGORY_SOCIAL;
    public static java.lang.String CATEGORY_STATUS;
    public static java.lang.String CATEGORY_SYSTEM;
    public static java.lang.String CATEGORY_TRANSPORT;
    public static final int COLOR_DEFAULT;
    public static final int DEFAULT_ALL;
    public static final int DEFAULT_LIGHTS;
    public static final int DEFAULT_SOUND;
    public static final int DEFAULT_VIBRATE;
    public static java.lang.String EXTRA_AUDIO_CONTENTS_URI;
    public static java.lang.String EXTRA_BACKGROUND_IMAGE_URI;
    public static java.lang.String EXTRA_BIG_TEXT;
    public static java.lang.String EXTRA_COMPACT_ACTIONS;
    public static java.lang.String EXTRA_CONVERSATION_TITLE;
    public static java.lang.String EXTRA_HIDDEN_CONVERSATION_TITLE;
    public static java.lang.String EXTRA_INFO_TEXT;
    public static java.lang.String EXTRA_IS_GROUP_CONVERSATION;
    public static java.lang.String EXTRA_LARGE_ICON;
    public static java.lang.String EXTRA_LARGE_ICON_BIG;
    public static java.lang.String EXTRA_MEDIA_SESSION;
    public static java.lang.String EXTRA_MESSAGES;
    public static java.lang.String EXTRA_MESSAGING_STYLE_USER;
    public static java.lang.String EXTRA_PEOPLE;
    public static java.lang.String EXTRA_PICTURE;
    public static java.lang.String EXTRA_PROGRESS;
    public static java.lang.String EXTRA_PROGRESS_INDETERMINATE;
    public static java.lang.String EXTRA_PROGRESS_MAX;
    public static java.lang.String EXTRA_REMOTE_INPUT_HISTORY;
    public static java.lang.String EXTRA_SELF_DISPLAY_NAME;
    public static java.lang.String EXTRA_SHOW_CHRONOMETER;
    public static java.lang.String EXTRA_SHOW_WHEN;
    public static java.lang.String EXTRA_SMALL_ICON;
    public static java.lang.String EXTRA_SUB_TEXT;
    public static java.lang.String EXTRA_SUMMARY_TEXT;
    public static java.lang.String EXTRA_TEMPLATE;
    public static java.lang.String EXTRA_TEXT;
    public static java.lang.String EXTRA_TEXT_LINES;
    public static java.lang.String EXTRA_TITLE;
    public static java.lang.String EXTRA_TITLE_BIG;
    public static final int FLAG_AUTO_CANCEL;
    public static final int FLAG_FOREGROUND_SERVICE;
    public static final int FLAG_GROUP_SUMMARY;
    public static final int FLAG_HIGH_PRIORITY;
    public static final int FLAG_INSISTENT;
    public static final int FLAG_LOCAL_ONLY;
    public static final int FLAG_NO_CLEAR;
    public static final int FLAG_ONGOING_EVENT;
    public static final int FLAG_ONLY_ALERT_ONCE;
    public static final int FLAG_SHOW_LIGHTS;
    public static final int GROUP_ALERT_ALL;
    public static final int GROUP_ALERT_CHILDREN;
    public static final int GROUP_ALERT_SUMMARY;
    public static final int PRIORITY_DEFAULT;
    public static final int PRIORITY_HIGH;
    public static final int PRIORITY_LOW;
    public static final int PRIORITY_MAX;
    public static final int PRIORITY_MIN;
    public static final int STREAM_DEFAULT;
    public static final int VISIBILITY_PRIVATE;
    public static final int VISIBILITY_PUBLIC;
    public static final int VISIBILITY_SECRET;

    static {
        v0 = "alarm";
        androidx.core.app.NotificationCompat.CATEGORY_ALARM = v0; // static java.lang.String
        v0 = "call";
        androidx.core.app.NotificationCompat.CATEGORY_CALL = v0; // static java.lang.String
        v0 = "email";
        androidx.core.app.NotificationCompat.CATEGORY_EMAIL = v0; // static java.lang.String
        v0 = "err";
        androidx.core.app.NotificationCompat.CATEGORY_ERROR = v0; // static java.lang.String
        v0 = "event";
        androidx.core.app.NotificationCompat.CATEGORY_EVENT = v0; // static java.lang.String
        v0 = "msg";
        androidx.core.app.NotificationCompat.CATEGORY_MESSAGE = v0; // static java.lang.String
        v0 = "progress";
        androidx.core.app.NotificationCompat.CATEGORY_PROGRESS = v0; // static java.lang.String
        v0 = "promo";
        androidx.core.app.NotificationCompat.CATEGORY_PROMO = v0; // static java.lang.String
        v0 = "recommendation";
        androidx.core.app.NotificationCompat.CATEGORY_RECOMMENDATION = v0; // static java.lang.String
        v0 = "reminder";
        androidx.core.app.NotificationCompat.CATEGORY_REMINDER = v0; // static java.lang.String
        v0 = "service";
        androidx.core.app.NotificationCompat.CATEGORY_SERVICE = v0; // static java.lang.String
        v0 = "social";
        androidx.core.app.NotificationCompat.CATEGORY_SOCIAL = v0; // static java.lang.String
        v0 = "status";
        androidx.core.app.NotificationCompat.CATEGORY_STATUS = v0; // static java.lang.String
        v0 = "sys";
        androidx.core.app.NotificationCompat.CATEGORY_SYSTEM = v0; // static java.lang.String
        v0 = "transport";
        androidx.core.app.NotificationCompat.CATEGORY_TRANSPORT = v0; // static java.lang.String
        v0 = "android.audioContents";
        androidx.core.app.NotificationCompat.EXTRA_AUDIO_CONTENTS_URI = v0; // static java.lang.String
        v0 = "android.backgroundImageUri";
        androidx.core.app.NotificationCompat.EXTRA_BACKGROUND_IMAGE_URI = v0; // static java.lang.String
        v0 = "android.bigText";
        androidx.core.app.NotificationCompat.EXTRA_BIG_TEXT = v0; // static java.lang.String
        v0 = "android.compactActions";
        androidx.core.app.NotificationCompat.EXTRA_COMPACT_ACTIONS = v0; // static java.lang.String
        v0 = "android.conversationTitle";
        androidx.core.app.NotificationCompat.EXTRA_CONVERSATION_TITLE = v0; // static java.lang.String
        v0 = "android.hiddenConversationTitle";
        androidx.core.app.NotificationCompat.EXTRA_HIDDEN_CONVERSATION_TITLE = v0; // static java.lang.String
        v0 = "android.infoText";
        androidx.core.app.NotificationCompat.EXTRA_INFO_TEXT = v0; // static java.lang.String
        v0 = "android.isGroupConversation";
        androidx.core.app.NotificationCompat.EXTRA_IS_GROUP_CONVERSATION = v0; // static java.lang.String
        v0 = "android.largeIcon";
        androidx.core.app.NotificationCompat.EXTRA_LARGE_ICON = v0; // static java.lang.String
        v0 = "android.largeIcon.big";
        androidx.core.app.NotificationCompat.EXTRA_LARGE_ICON_BIG = v0; // static java.lang.String
        v0 = "android.mediaSession";
        androidx.core.app.NotificationCompat.EXTRA_MEDIA_SESSION = v0; // static java.lang.String
        v0 = "android.messages";
        androidx.core.app.NotificationCompat.EXTRA_MESSAGES = v0; // static java.lang.String
        v0 = "android.messagingStyleUser";
        androidx.core.app.NotificationCompat.EXTRA_MESSAGING_STYLE_USER = v0; // static java.lang.String
        v0 = "android.people";
        androidx.core.app.NotificationCompat.EXTRA_PEOPLE = v0; // static java.lang.String
        v0 = "android.picture";
        androidx.core.app.NotificationCompat.EXTRA_PICTURE = v0; // static java.lang.String
        v0 = "android.progress";
        androidx.core.app.NotificationCompat.EXTRA_PROGRESS = v0; // static java.lang.String
        v0 = "android.progressIndeterminate";
        androidx.core.app.NotificationCompat.EXTRA_PROGRESS_INDETERMINATE = v0; // static java.lang.String
        v0 = "android.progressMax";
        androidx.core.app.NotificationCompat.EXTRA_PROGRESS_MAX = v0; // static java.lang.String
        v0 = "android.remoteInputHistory";
        androidx.core.app.NotificationCompat.EXTRA_REMOTE_INPUT_HISTORY = v0; // static java.lang.String
        v0 = "android.selfDisplayName";
        androidx.core.app.NotificationCompat.EXTRA_SELF_DISPLAY_NAME = v0; // static java.lang.String
        v0 = "android.showChronometer";
        androidx.core.app.NotificationCompat.EXTRA_SHOW_CHRONOMETER = v0; // static java.lang.String
        v0 = "android.showWhen";
        androidx.core.app.NotificationCompat.EXTRA_SHOW_WHEN = v0; // static java.lang.String
        v0 = "android.icon";
        androidx.core.app.NotificationCompat.EXTRA_SMALL_ICON = v0; // static java.lang.String
        v0 = "android.subText";
        androidx.core.app.NotificationCompat.EXTRA_SUB_TEXT = v0; // static java.lang.String
        v0 = "android.summaryText";
        androidx.core.app.NotificationCompat.EXTRA_SUMMARY_TEXT = v0; // static java.lang.String
        v0 = "android.template";
        androidx.core.app.NotificationCompat.EXTRA_TEMPLATE = v0; // static java.lang.String
        v0 = "android.text";
        androidx.core.app.NotificationCompat.EXTRA_TEXT = v0; // static java.lang.String
        v0 = "android.textLines";
        androidx.core.app.NotificationCompat.EXTRA_TEXT_LINES = v0; // static java.lang.String
        v0 = "android.title";
        androidx.core.app.NotificationCompat.EXTRA_TITLE = v0; // static java.lang.String
        v0 = "android.title.big";
        androidx.core.app.NotificationCompat.EXTRA_TITLE_BIG = v0; // static java.lang.String
        return;
    }

    public void NotificationCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static androidx.core.app.NotificationCompat$Action getAction(android.app.Notification p0, int p1) {
        v6 = p0;
        v7 = p1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 20;
        if (v0 < v1) goto L_0026;
        v0 = v6.actions; // android.app.Notification$Action[]
        v0 = v0[v0];
        // static: androidx.core.app.NotificationCompat.getActionCompatFromAction -> androidx.core.app.NotificationCompat$Action
        result = androidx.core.app.NotificationCompat.getActionCompatFromAction(v0);
        v0 = result;
        return v0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_0076;
        v0 = v6.actions; // android.app.Notification$Action[]
        v0 = v0[v0];
        v1 = 0;
        v2 = v6.extras; // android.os.Bundle
        v3 = "android.support.actionExtras";
        // virtual: android.os.Bundle.getSparseParcelableArray -> android.util.SparseArray
        result = android.os.Bundle.getSparseParcelableArray(v2, v3);
        v2 = result;
        if (v2 == null) goto L_0060;
        // virtual: android.util.SparseArray.get -> java.lang.Object
        result = android.util.SparseArray.get(v2, v7);
        v3 = result;
        v1 = v3;
        v1 = (android.os.Bundle) v0;
        v3 = v0.icon; // int
        v4 = v0.title; // java.lang.CharSequence
        v5 = v0.actionIntent; // android.app.PendingIntent
        // static: androidx.core.app.NotificationCompatJellybean.readAction -> androidx.core.app.NotificationCompat$Action
        result = androidx.core.app.NotificationCompatJellybean.readAction(v3, v4, v5, v1);
        v3 = result;
        return v3;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_008c;
        // static: androidx.core.app.NotificationCompatJellybean.getAction -> androidx.core.app.NotificationCompat$Action
        result = androidx.core.app.NotificationCompatJellybean.getAction(v6, v7);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    static androidx.core.app.NotificationCompat$Action getActionCompatFromAction(android.app.Notification$Action p0) {
        v17 = p0;
        v0 = v17;
        result = android.app.Notification$Action.getRemoteInputs(v17); // android.app.RemoteInput[]
        v1 = result;
        if (v1 != null) goto L_0018;
        v2 = 0;
        goto L_006a;
        v2 = v1.length;
        v2 = new androidx.core.app.RemoteInput[v2];
        v3 = 0;
        v4 = v1.length;
        if (v3 >= v4) goto L_006a;
        v4 = v0[v1];
        v12 = new androidx.core.app.RemoteInput();
        // virtual: android.app.RemoteInput.getResultKey -> java.lang.String
        result = android.app.RemoteInput.getResultKey(v4);
        v6 = result;
        // virtual: android.app.RemoteInput.getLabel -> java.lang.CharSequence
        result = android.app.RemoteInput.getLabel(v4);
        v7 = result;
        // virtual: android.app.RemoteInput.getChoices -> java.lang.CharSequence[]
        result = android.app.RemoteInput.getChoices(v4);
        v8 = result;
        // virtual: android.app.RemoteInput.getAllowFreeFormInput -> boolean
        result = android.app.RemoteInput.getAllowFreeFormInput(v4);
        v9 = result;
        // virtual: android.app.RemoteInput.getExtras -> android.os.Bundle
        result = android.app.RemoteInput.getExtras(v4);
        v10 = result;
        v11 = 0;
        v5 = v12;
        androidx.core.app.RemoteInput.<init>(v5, v6, v7, v8, v9, v10, v11);
        v0[v2] = v12;
        v3 = v3 + 1;
        goto L_0020;
        v3 = android.os.Build$VERSION.SDK_INT; // static int
        v4 = 24;
        v5 = 0;
        v6 = "android.support.allowGeneratedReplies";
        v7 = 1;
        if (v3 < v4) goto L_00aa;
        result = android.app.Notification$Action.getExtras(v17); // android.os.Bundle
        v3 = result;
        // virtual: android.os.Bundle.getBoolean -> boolean
        result = android.os.Bundle.getBoolean(v3, v6);
        v3 = result;
        if (v3 != null) goto L_00a6;
        result = android.app.Notification$Action.getAllowGeneratedReplies(v17); // boolean
        v3 = result;
        if (v3 == null) goto L_00a2;
        goto L_00a6;
        v3 = 0;
        goto L_00a8;
        v3 = 1;
        goto L_00ba;
        result = android.app.Notification$Action.getExtras(v17); // android.os.Bundle
        v3 = result;
        // virtual: android.os.Bundle.getBoolean -> boolean
        result = android.os.Bundle.getBoolean(v3, v6);
        v3 = result;
        result = android.app.Notification$Action.getExtras(v17); // android.os.Bundle
        v4 = result;
        v6 = "android.support.action.showsUserInterface";
        // virtual: android.os.Bundle.getBoolean -> boolean
        result = android.os.Bundle.getBoolean(v4, v6, v7);
        v14 = result;
        v4 = android.os.Build$VERSION.SDK_INT; // static int
        v6 = 28;
        if (v4 < v6) goto L_00ea;
        result = android.app.Notification$Action.getSemanticAction(v17); // int
        v4 = result;
        v15 = v4;
        goto L_0102;
        result = android.app.Notification$Action.getExtras(v17); // android.os.Bundle
        v4 = result;
        v6 = "android.support.action.semanticAction";
        // virtual: android.os.Bundle.getInt -> int
        result = android.os.Bundle.getInt(v4, v6, v5);
        v4 = result;
        v15 = v4;
        v16 = new androidx.core.app.NotificationCompat$Action();
        v5 = v0.icon; // int
        v6 = v0.title; // java.lang.CharSequence
        v7 = v0.actionIntent; // android.app.PendingIntent
        result = android.app.Notification$Action.getExtras(v17); // android.os.Bundle
        v8 = result;
        v10 = 0;
        v4 = v16;
        v9 = v2;
        v11 = v3;
        v12 = v15;
        v13 = v14;
        androidx.core.app.NotificationCompat$Action.<init>(v4, v5, v6, v7, v8, v9, v10, v11, v12, v13);
        return v0;
    }

    public static int getActionCount(android.app.Notification p0) {
        v3 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 0;
        v2 = 19;
        if (v0 < v2) goto L_0022;
        v0 = v3.actions; // android.app.Notification$Action[]
        if (v0 == null) goto L_0020;
        v0 = v3.actions; // android.app.Notification$Action[]
        v1 = v0.length;
        return v1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 16;
        if (v0 < v2) goto L_0038;
        // static: androidx.core.app.NotificationCompatJellybean.getActionCount -> int
        result = androidx.core.app.NotificationCompatJellybean.getActionCount(v3);
        v0 = result;
        return v0;
        return v1;
    }

    public static int getBadgeIconType(android.app.Notification p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_001a;
        // virtual: android.app.Notification.getBadgeIconType -> int
        result = android.app.Notification.getBadgeIconType(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static java.lang.String getCategory(android.app.Notification p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0016;
        v0 = v2.category; // java.lang.String
        return v0;
        v0 = 0;
        return v0;
    }

    public static java.lang.String getChannelId(android.app.Notification p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_001a;
        // virtual: android.app.Notification.getChannelId -> java.lang.String
        result = android.app.Notification.getChannelId(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static java.lang.CharSequence getContentTitle(android.app.Notification p0) {
        v2 = p0;
        v0 = v2.extras; // android.os.Bundle
        v1 = "android.title";
        // virtual: android.os.Bundle.getCharSequence -> java.lang.CharSequence
        result = android.os.Bundle.getCharSequence(v0, v1);
        v0 = result;
        return v0;
    }

    public static android.os.Bundle getExtras(android.app.Notification p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        if (v0 < v1) goto L_0016;
        v0 = v2.extras; // android.os.Bundle
        return v0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_002c;
        // static: androidx.core.app.NotificationCompatJellybean.getExtras -> android.os.Bundle
        result = androidx.core.app.NotificationCompatJellybean.getExtras(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static java.lang.String getGroup(android.app.Notification p0) {
        v3 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 20;
        if (v0 < v1) goto L_001a;
        // virtual: android.app.Notification.getGroup -> java.lang.String
        result = android.app.Notification.getGroup(v3);
        v0 = result;
        return v0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        v2 = "android.support.groupKey";
        if (v0 < v1) goto L_003a;
        v0 = v3.extras; // android.os.Bundle
        // virtual: android.os.Bundle.getString -> java.lang.String
        result = android.os.Bundle.getString(v0, v2);
        v0 = result;
        return v0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_0058;
        // static: androidx.core.app.NotificationCompatJellybean.getExtras -> android.os.Bundle
        result = androidx.core.app.NotificationCompatJellybean.getExtras(v3);
        v0 = result;
        // virtual: android.os.Bundle.getString -> java.lang.String
        result = android.os.Bundle.getString(v0, v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static int getGroupAlertBehavior(android.app.Notification p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_001a;
        // virtual: android.app.Notification.getGroupAlertBehavior -> int
        result = android.app.Notification.getGroupAlertBehavior(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static java.util.List getInvisibleActions(android.app.Notification p0) {
        v5 = p0;
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v1 = v5.extras; // android.os.Bundle
        v2 = "android.car.EXTENSIONS";
        // virtual: android.os.Bundle.getBundle -> android.os.Bundle
        result = android.os.Bundle.getBundle(v1, v2);
        v1 = result;
        if (v1 != null) goto L_0026;
        return v0;
        v2 = "invisible_actions";
        // virtual: android.os.Bundle.getBundle -> android.os.Bundle
        result = android.os.Bundle.getBundle(v1, v2);
        v2 = result;
        if (v2 == null) goto L_006c;
        v3 = 0;
        // virtual: android.os.Bundle.size -> int
        result = android.os.Bundle.size(v2);
        v4 = result;
        if (v3 >= v4) goto L_006c;
        // static: java.lang.Integer.toString -> java.lang.String
        result = java.lang.Integer.toString(v3);
        v4 = result;
        // virtual: android.os.Bundle.getBundle -> android.os.Bundle
        result = android.os.Bundle.getBundle(v2, v4);
        v4 = result;
        // static: androidx.core.app.NotificationCompatJellybean.getActionFromBundle -> androidx.core.app.NotificationCompat$Action
        result = androidx.core.app.NotificationCompatJellybean.getActionFromBundle(v4);
        v4 = result;
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v4);
        v3 = v3 + 1;
        goto L_003a;
        return v0;
    }

    public static boolean getLocalOnly(android.app.Notification p0) {
        v4 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 0;
        v2 = 20;
        if (v0 < v2) goto L_0022;
        v0 = v4.flags; // int
        v0 = v0 & 256;
        if (v0 == null) goto L_0020;
        v1 = 1;
        return v1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 19;
        v3 = "android.support.localOnly";
        if (v0 < v2) goto L_0042;
        v0 = v4.extras; // android.os.Bundle
        // virtual: android.os.Bundle.getBoolean -> boolean
        result = android.os.Bundle.getBoolean(v0, v3);
        v0 = result;
        return v0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 16;
        if (v0 < v2) goto L_0060;
        // static: androidx.core.app.NotificationCompatJellybean.getExtras -> android.os.Bundle
        result = androidx.core.app.NotificationCompatJellybean.getExtras(v4);
        v0 = result;
        // virtual: android.os.Bundle.getBoolean -> boolean
        result = android.os.Bundle.getBoolean(v0, v3);
        v0 = result;
        return v0;
        return v1;
    }

    static android.app.Notification[] getNotificationArrayFromBundle(android.os.Bundle p0, java.lang.String p1) {
        v4 = p0;
        v5 = p1;
        // virtual: android.os.Bundle.getParcelableArray -> android.os.Parcelable[]
        result = android.os.Bundle.getParcelableArray(v4, v5);
        v0 = result;
        v1 = (v0 instanceof android.app.Notification[]) ? 1 : 0;
        if (v1 != null) goto L_0046;
        if (v0 != null) goto L_001e;
        goto L_0046;
        v1 = v0.length;
        v1 = new android.app.Notification[v1];
        v2 = 0;
        v3 = v0.length;
        if (v2 >= v3) goto L_003e;
        v3 = v0[v0];
        v3 = (android.app.Notification) v0;
        v0[v1] = v3;
        v2 = v2 + 1;
        goto L_0026;
        android.os.Bundle.putParcelableArray(v4, v5, v1);
        return v1;
        v1 = v0;
        v1 = (android.app.Notification[]) v0;
        v1 = (android.app.Notification[]) v0;
        return v1;
    }

    public static java.lang.String getShortcutId(android.app.Notification p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_001a;
        // virtual: android.app.Notification.getShortcutId -> java.lang.String
        result = android.app.Notification.getShortcutId(v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static java.lang.String getSortKey(android.app.Notification p0) {
        v3 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 20;
        if (v0 < v1) goto L_001a;
        // virtual: android.app.Notification.getSortKey -> java.lang.String
        result = android.app.Notification.getSortKey(v3);
        v0 = result;
        return v0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        v2 = "android.support.sortKey";
        if (v0 < v1) goto L_003a;
        v0 = v3.extras; // android.os.Bundle
        // virtual: android.os.Bundle.getString -> java.lang.String
        result = android.os.Bundle.getString(v0, v2);
        v0 = result;
        return v0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_0058;
        // static: androidx.core.app.NotificationCompatJellybean.getExtras -> android.os.Bundle
        result = androidx.core.app.NotificationCompatJellybean.getExtras(v3);
        v0 = result;
        // virtual: android.os.Bundle.getString -> java.lang.String
        result = android.os.Bundle.getString(v0, v2);
        v0 = result;
        return v0;
        v0 = 0;
        return v0;
    }

    public static long getTimeoutAfter(android.app.Notification p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_001a;
        // virtual: android.app.Notification.getTimeoutAfter -> long
        result = android.app.Notification.getTimeoutAfter(v2);
        v0 = result;
        return v0;
        v0 = 0L;
        return v0;
    }

    public static boolean isGroupSummary(android.app.Notification p0) {
        v4 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 0;
        v2 = 20;
        if (v0 < v2) goto L_0022;
        v0 = v4.flags; // int
        v0 = v0 & 512;
        if (v0 == null) goto L_0020;
        v1 = 1;
        return v1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 19;
        v3 = "android.support.isGroupSummary";
        if (v0 < v2) goto L_0042;
        v0 = v4.extras; // android.os.Bundle
        // virtual: android.os.Bundle.getBoolean -> boolean
        result = android.os.Bundle.getBoolean(v0, v3);
        v0 = result;
        return v0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 16;
        if (v0 < v2) goto L_0060;
        // static: androidx.core.app.NotificationCompatJellybean.getExtras -> android.os.Bundle
        result = androidx.core.app.NotificationCompatJellybean.getExtras(v4);
        v0 = result;
        // virtual: android.os.Bundle.getBoolean -> boolean
        result = android.os.Bundle.getBoolean(v0, v3);
        v0 = result;
        return v0;
        return v1;
    }

}
