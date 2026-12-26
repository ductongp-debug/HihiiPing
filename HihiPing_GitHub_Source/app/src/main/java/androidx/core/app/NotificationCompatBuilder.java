package androidx.core.app;

// Decompiled from: Landroidx/core/app/NotificationCompatBuilder;
 class NotificationCompatBuilder implements androidx.core.app.NotificationBuilderWithBuilderAccessor {


    // --- Instance Fields ---
    private final java.util.List mActionExtrasList;
    private android.widget.RemoteViews mBigContentView;
    private final android.app.Notification$Builder mBuilder;
    private final androidx.core.app.NotificationCompat$Builder mBuilderCompat;
    private android.widget.RemoteViews mContentView;
    private final android.os.Bundle mExtras;
    private int mGroupAlertBehavior;
    private android.widget.RemoteViews mHeadsUpContentView;

     void NotificationCompatBuilder(androidx.core.app.NotificationCompat$Builder p0) {
        v9 = this;
        v10 = p0;
        v9 = /* new java.lang.Object(); */ java.lang.Object.<init>(v9);
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v9.mActionExtrasList = v0; // java.util.List
        v0 = new android.os.Bundle();
        v0 = /* new android.os.Bundle(); */ android.os.Bundle.<init>(v0);
        v9.mExtras = v0; // android.os.Bundle
        v9.mBuilderCompat = v10; // androidx.core.app.NotificationCompat$Builder
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_0052;
        v0 = new android.app.Notification$Builder();
        v2 = v10.mContext; // android.content.Context
        v3 = v10.mChannelId; // java.lang.String
        v0 = /* new android.app.Notification$Builder(v2, v3); */ android.app.Notification$Builder.<init>(v0, v2, v3);
        v9.mBuilder = v0; // android.app.Notification$Builder
        goto L_0064;
        v0 = new android.app.Notification$Builder();
        v2 = v10.mContext; // android.content.Context
        v0 = /* new android.app.Notification$Builder(v2); */ android.app.Notification$Builder.<init>(v0, v2);
        v9.mBuilder = v0; // android.app.Notification$Builder
        v0 = v10.mNotification; // android.app.Notification
        v2 = v9.mBuilder; // android.app.Notification$Builder
        v3 = v0.when; // long
        // virtual: android.app.Notification$Builder.setWhen -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setWhen(v2, v3, v4);
        v2 = result;
        v3 = v0.icon; // int
        v4 = v0.iconLevel; // int
        // virtual: android.app.Notification$Builder.setSmallIcon -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setSmallIcon(v2, v3, v4);
        v2 = result;
        v3 = v0.contentView; // android.widget.RemoteViews
        // virtual: android.app.Notification$Builder.setContent -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setContent(v2, v3);
        v2 = result;
        v3 = v0.tickerText; // java.lang.CharSequence
        v4 = v10.mTickerView; // android.widget.RemoteViews
        // virtual: android.app.Notification$Builder.setTicker -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setTicker(v2, v3, v4);
        v2 = result;
        v3 = v0.vibrate; // long[]
        // virtual: android.app.Notification$Builder.setVibrate -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setVibrate(v2, v3);
        v2 = result;
        v3 = v0.ledARGB; // int
        v4 = v0.ledOnMS; // int
        v5 = v0.ledOffMS; // int
        // virtual: android.app.Notification$Builder.setLights -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setLights(v2, v3, v4, v5);
        v2 = result;
        v3 = v0.flags; // int
        v3 = v3 & 2;
        v4 = 1;
        v5 = 0;
        if (v3 == null) goto L_00d8;
        v3 = 1;
        goto L_00da;
        v3 = 0;
        // virtual: android.app.Notification$Builder.setOngoing -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setOngoing(v2, v3);
        v2 = result;
        v3 = v0.flags; // int
        v3 = v3 & 8;
        if (v3 == null) goto L_00f2;
        v3 = 1;
        goto L_00f4;
        v3 = 0;
        // virtual: android.app.Notification$Builder.setOnlyAlertOnce -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setOnlyAlertOnce(v2, v3);
        v2 = result;
        v3 = v0.flags; // int
        v6 = 16;
        v3 &= v6;
        if (v3 == null) goto L_010e;
        v3 = 1;
        goto L_0110;
        v3 = 0;
        // virtual: android.app.Notification$Builder.setAutoCancel -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setAutoCancel(v2, v3);
        v2 = result;
        v3 = v0.defaults; // int
        // virtual: android.app.Notification$Builder.setDefaults -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setDefaults(v2, v3);
        v2 = result;
        v3 = v10.mContentTitle; // java.lang.CharSequence
        // virtual: android.app.Notification$Builder.setContentTitle -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setContentTitle(v2, v3);
        v2 = result;
        v3 = v10.mContentText; // java.lang.CharSequence
        // virtual: android.app.Notification$Builder.setContentText -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setContentText(v2, v3);
        v2 = result;
        v3 = v10.mContentInfo; // java.lang.CharSequence
        // virtual: android.app.Notification$Builder.setContentInfo -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setContentInfo(v2, v3);
        v2 = result;
        v3 = v10.mContentIntent; // android.app.PendingIntent
        // virtual: android.app.Notification$Builder.setContentIntent -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setContentIntent(v2, v3);
        v2 = result;
        v3 = v0.deleteIntent; // android.app.PendingIntent
        // virtual: android.app.Notification$Builder.setDeleteIntent -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setDeleteIntent(v2, v3);
        v2 = result;
        v3 = v10.mFullScreenIntent; // android.app.PendingIntent
        v7 = v0.flags; // int
        v7 = v7 & 128;
        if (v7 == null) goto L_0174;
        v7 = 1;
        goto L_0176;
        v7 = 0;
        // virtual: android.app.Notification$Builder.setFullScreenIntent -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setFullScreenIntent(v2, v3, v7);
        v2 = result;
        v3 = v10.mLargeIcon; // android.graphics.Bitmap
        // virtual: android.app.Notification$Builder.setLargeIcon -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setLargeIcon(v2, v3);
        v2 = result;
        v3 = v10.mNumber; // int
        // virtual: android.app.Notification$Builder.setNumber -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setNumber(v2, v3);
        v2 = result;
        v3 = v10.mProgressMax; // int
        v7 = v10.mProgress; // int
        v8 = v10.mProgressIndeterminate; // boolean
        // virtual: android.app.Notification$Builder.setProgress -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setProgress(v2, v3, v7, v8);
        v2 = android.os.Build$VERSION.SDK_INT; // static int
        v3 = 21;
        if (v2 >= v3) goto L_01c6;
        v2 = v9.mBuilder; // android.app.Notification$Builder
        v7 = v0.sound; // android.net.Uri
        v8 = v0.audioStreamType; // int
        // virtual: android.app.Notification$Builder.setSound -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setSound(v2, v7, v8);
        v2 = android.os.Build$VERSION.SDK_INT; // static int
        v7 = 20;
        if (v2 < v6) goto L_02cc;
        v2 = v9.mBuilder; // android.app.Notification$Builder
        v6 = v10.mSubText; // java.lang.CharSequence
        // virtual: android.app.Notification$Builder.setSubText -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setSubText(v2, v6);
        v2 = result;
        v6 = v10.mUseChronometer; // boolean
        // virtual: android.app.Notification$Builder.setUsesChronometer -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setUsesChronometer(v2, v6);
        v2 = result;
        v6 = v10.mPriority; // int
        // virtual: android.app.Notification$Builder.setPriority -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setPriority(v2, v6);
        v2 = v10.mActions; // java.util.ArrayList
        // virtual: java.util.ArrayList.iterator -> java.util.Iterator
        result = java.util.ArrayList.iterator(v2);
        v2 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v2);
        v6 = result;
        if (v6 == null) goto L_0224;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v2);
        v6 = result;
        v6 = (androidx.core.app.NotificationCompat$Action) v0;
        androidx.core.app.NotificationCompatBuilder.addAction(v9, v6);
        goto L_0204;
        v2 = v10.mExtras; // android.os.Bundle
        if (v2 == null) goto L_023a;
        v2 = v9.mExtras; // android.os.Bundle
        v6 = v10.mExtras; // android.os.Bundle
        android.os.Bundle.putAll(v2, v6);
        v2 = android.os.Build$VERSION.SDK_INT; // static int
        if (v2 >= v7) goto L_02bc;
        v2 = v10.mLocalOnly; // boolean
        if (v2 == null) goto L_025a;
        v2 = v9.mExtras; // android.os.Bundle
        v6 = "android.support.localOnly";
        android.os.Bundle.putBoolean(v2, v6, v4);
        v2 = v10.mGroupKey; // java.lang.String
        if (v2 == null) goto L_02a0;
        v2 = v9.mExtras; // android.os.Bundle
        v6 = v10.mGroupKey; // java.lang.String
        v8 = "android.support.groupKey";
        android.os.Bundle.putString(v2, v8, v6);
        v2 = v10.mGroupSummary; // boolean
        if (v2 == null) goto L_0290;
        v2 = v9.mExtras; // android.os.Bundle
        v6 = "android.support.isGroupSummary";
        android.os.Bundle.putBoolean(v2, v6, v4);
        goto L_02a0;
        v2 = v9.mExtras; // android.os.Bundle
        v6 = "android.support.useSideChannel";
        android.os.Bundle.putBoolean(v2, v6, v4);
        v2 = v10.mSortKey; // java.lang.String
        if (v2 == null) goto L_02bc;
        v2 = v9.mExtras; // android.os.Bundle
        v4 = v10.mSortKey; // java.lang.String
        v6 = "android.support.sortKey";
        android.os.Bundle.putString(v2, v6, v4);
        v2 = v10.mContentView; // android.widget.RemoteViews
        v9.mContentView = v2; // android.widget.RemoteViews
        v2 = v10.mBigContentView; // android.widget.RemoteViews
        v9.mBigContentView = v2; // android.widget.RemoteViews
        v2 = android.os.Build$VERSION.SDK_INT; // static int
        v4 = 19;
        if (v2 < v4) goto L_0336;
        v2 = v9.mBuilder; // android.app.Notification$Builder
        v4 = v10.mShowWhen; // boolean
        // virtual: android.app.Notification$Builder.setShowWhen -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setShowWhen(v2, v4);
        v2 = android.os.Build$VERSION.SDK_INT; // static int
        if (v2 >= v3) goto L_0336;
        v2 = v10.mPeople; // java.util.ArrayList
        if (v2 == null) goto L_0336;
        v2 = v10.mPeople; // java.util.ArrayList
        // virtual: java.util.ArrayList.isEmpty -> boolean
        result = java.util.ArrayList.isEmpty(v2);
        v2 = result;
        if (v2 != null) goto L_0336;
        v2 = v9.mExtras; // android.os.Bundle
        v4 = v10.mPeople; // java.util.ArrayList
        v6 = v10.mPeople; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v6);
        v6 = result;
        v6 = new java.lang.String[v6];
        // virtual: java.util.ArrayList.toArray -> java.lang.Object[]
        result = java.util.ArrayList.toArray(v4, v6);
        v4 = result;
        v4 = (java.lang.String[]) v0;
        v6 = "android.people";
        android.os.Bundle.putStringArray(v2, v6, v4);
        v2 = android.os.Build$VERSION.SDK_INT; // static int
        if (v2 < v7) goto L_0378;
        v2 = v9.mBuilder; // android.app.Notification$Builder
        v4 = v10.mLocalOnly; // boolean
        // virtual: android.app.Notification$Builder.setLocalOnly -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setLocalOnly(v2, v4);
        v2 = result;
        v4 = v10.mGroupKey; // java.lang.String
        // virtual: android.app.Notification$Builder.setGroup -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setGroup(v2, v4);
        v2 = result;
        v4 = v10.mGroupSummary; // boolean
        // virtual: android.app.Notification$Builder.setGroupSummary -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setGroupSummary(v2, v4);
        v2 = result;
        v4 = v10.mSortKey; // java.lang.String
        // virtual: android.app.Notification$Builder.setSortKey -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setSortKey(v2, v4);
        v2 = v10.mGroupAlertBehavior; // int
        v9.mGroupAlertBehavior = v2; // int
        v2 = android.os.Build$VERSION.SDK_INT; // static int
        if (v2 < v3) goto L_04a0;
        v2 = v9.mBuilder; // android.app.Notification$Builder
        v3 = v10.mCategory; // java.lang.String
        // virtual: android.app.Notification$Builder.setCategory -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setCategory(v2, v3);
        v2 = result;
        v3 = v10.mColor; // int
        // virtual: android.app.Notification$Builder.setColor -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setColor(v2, v3);
        v2 = result;
        v3 = v10.mVisibility; // int
        // virtual: android.app.Notification$Builder.setVisibility -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setVisibility(v2, v3);
        v2 = result;
        v3 = v10.mPublicVersion; // android.app.Notification
        // virtual: android.app.Notification$Builder.setPublicVersion -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setPublicVersion(v2, v3);
        v2 = result;
        v3 = v0.sound; // android.net.Uri
        v4 = v0.audioAttributes; // android.media.AudioAttributes
        // virtual: android.app.Notification$Builder.setSound -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setSound(v2, v3, v4);
        v2 = v10.mPeople; // java.util.ArrayList
        // virtual: java.util.ArrayList.iterator -> java.util.Iterator
        result = java.util.ArrayList.iterator(v2);
        v2 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v2);
        v3 = result;
        if (v3 == null) goto L_03f2;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v2);
        v3 = result;
        v3 = (java.lang.String) v0;
        v4 = v9.mBuilder; // android.app.Notification$Builder
        // virtual: android.app.Notification$Builder.addPerson -> android.app.Notification$Builder
        result = android.app.Notification$Builder.addPerson(v4, v3);
        goto L_03ce;
        v2 = v10.mHeadsUpContentView; // android.widget.RemoteViews
        v9.mHeadsUpContentView = v2; // android.widget.RemoteViews
        v2 = v10.mInvisibleActions; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v2);
        v2 = result;
        if (v2 <= 0) goto L_04a0;
        // virtual: androidx.core.app.NotificationCompat$Builder.getExtras -> android.os.Bundle
        result = androidx.core.app.NotificationCompat$Builder.getExtras(v10);
        v2 = result;
        v3 = "android.car.EXTENSIONS";
        // virtual: android.os.Bundle.getBundle -> android.os.Bundle
        result = android.os.Bundle.getBundle(v2, v3);
        v2 = result;
        if (v2 != null) goto L_0432;
        v4 = new android.os.Bundle();
        v4 = /* new android.os.Bundle(); */ android.os.Bundle.<init>(v4);
        v2 = v4;
        v4 = new android.os.Bundle();
        v4 = /* new android.os.Bundle(); */ android.os.Bundle.<init>(v4);
        v6 = 0;
        v7 = v10.mInvisibleActions; // java.util.ArrayList
        // virtual: java.util.ArrayList.size -> int
        result = java.util.ArrayList.size(v7);
        v7 = result;
        if (v6 >= v7) goto L_047c;
        // static: java.lang.Integer.toString -> java.lang.String
        result = java.lang.Integer.toString(v6);
        v7 = result;
        v8 = v10.mInvisibleActions; // java.util.ArrayList
        // virtual: java.util.ArrayList.get -> java.lang.Object
        result = java.util.ArrayList.get(v8, v6);
        v8 = result;
        v8 = (androidx.core.app.NotificationCompat$Action) v0;
        // static: androidx.core.app.NotificationCompatJellybean.getBundleForAction -> android.os.Bundle
        result = androidx.core.app.NotificationCompatJellybean.getBundleForAction(v8);
        v8 = result;
        android.os.Bundle.putBundle(v4, v7, v8);
        v6 = v6 + 1;
        goto L_043e;
        v6 = "invisible_actions";
        android.os.Bundle.putBundle(v2, v6, v4);
        // virtual: androidx.core.app.NotificationCompat$Builder.getExtras -> android.os.Bundle
        result = androidx.core.app.NotificationCompat$Builder.getExtras(v10);
        v6 = result;
        android.os.Bundle.putBundle(v6, v3, v2);
        v6 = v9.mExtras; // android.os.Bundle
        android.os.Bundle.putBundle(v6, v3, v2);
        v2 = android.os.Build$VERSION.SDK_INT; // static int
        v3 = 24;
        if (v2 < v3) goto L_0508;
        v2 = v9.mBuilder; // android.app.Notification$Builder
        v3 = v10.mExtras; // android.os.Bundle
        // virtual: android.app.Notification$Builder.setExtras -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setExtras(v2, v3);
        v2 = result;
        v3 = v10.mRemoteInputHistory; // java.lang.CharSequence[]
        // virtual: android.app.Notification$Builder.setRemoteInputHistory -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setRemoteInputHistory(v2, v3);
        v2 = v10.mContentView; // android.widget.RemoteViews
        if (v2 == null) goto L_04dc;
        v2 = v9.mBuilder; // android.app.Notification$Builder
        v3 = v10.mContentView; // android.widget.RemoteViews
        // virtual: android.app.Notification$Builder.setCustomContentView -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setCustomContentView(v2, v3);
        v2 = v10.mBigContentView; // android.widget.RemoteViews
        if (v2 == null) goto L_04f2;
        v2 = v9.mBuilder; // android.app.Notification$Builder
        v3 = v10.mBigContentView; // android.widget.RemoteViews
        // virtual: android.app.Notification$Builder.setCustomBigContentView -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setCustomBigContentView(v2, v3);
        v2 = v10.mHeadsUpContentView; // android.widget.RemoteViews
        if (v2 == null) goto L_0508;
        v2 = v9.mBuilder; // android.app.Notification$Builder
        v3 = v10.mHeadsUpContentView; // android.widget.RemoteViews
        // virtual: android.app.Notification$Builder.setCustomHeadsUpContentView -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setCustomHeadsUpContentView(v2, v3);
        v2 = android.os.Build$VERSION.SDK_INT; // static int
        if (v2 < v1) goto L_058c;
        v1 = v9.mBuilder; // android.app.Notification$Builder
        v2 = v10.mBadgeIcon; // int
        // virtual: android.app.Notification$Builder.setBadgeIconType -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setBadgeIconType(v1, v2);
        v1 = result;
        v2 = v10.mShortcutId; // java.lang.String
        // virtual: android.app.Notification$Builder.setShortcutId -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setShortcutId(v1, v2);
        v1 = result;
        v2 = v10.mTimeout; // long
        // virtual: android.app.Notification$Builder.setTimeoutAfter -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setTimeoutAfter(v1, v2, v3);
        v1 = result;
        v2 = v10.mGroupAlertBehavior; // int
        // virtual: android.app.Notification$Builder.setGroupAlertBehavior -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setGroupAlertBehavior(v1, v2);
        v1 = v10.mColorizedSet; // boolean
        if (v1 == null) goto L_0558;
        v1 = v9.mBuilder; // android.app.Notification$Builder
        v2 = v10.mColorized; // boolean
        // virtual: android.app.Notification$Builder.setColorized -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setColorized(v1, v2);
        v1 = v10.mChannelId; // java.lang.String
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v1);
        v1 = result;
        if (v1 != null) goto L_058c;
        v1 = v9.mBuilder; // android.app.Notification$Builder
        v2 = 0;
        // virtual: android.app.Notification$Builder.setSound -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setSound(v1, v2);
        v1 = result;
        // virtual: android.app.Notification$Builder.setDefaults -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setDefaults(v1, v5);
        v1 = result;
        // virtual: android.app.Notification$Builder.setLights -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setLights(v1, v5, v5, v5);
        v1 = result;
        // virtual: android.app.Notification$Builder.setVibrate -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setVibrate(v1, v2);
        return;
    }

    private void addAction(androidx.core.app.NotificationCompat$Action p0) {
        v5 = this;
        v6 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 20;
        if (v0 < v1) goto L_0126;
        v0 = new android.app.Notification$Action$Builder();
        // virtual: androidx.core.app.NotificationCompat$Action.getIcon -> int
        result = androidx.core.app.NotificationCompat$Action.getIcon(v6);
        v1 = result;
        // virtual: androidx.core.app.NotificationCompat$Action.getTitle -> java.lang.CharSequence
        result = androidx.core.app.NotificationCompat$Action.getTitle(v6);
        v2 = result;
        // virtual: androidx.core.app.NotificationCompat$Action.getActionIntent -> android.app.PendingIntent
        result = androidx.core.app.NotificationCompat$Action.getActionIntent(v6);
        v3 = result;
        v0 = /* new android.app.Notification$Action$Builder(v1, v2, v3); */ android.app.Notification$Action$Builder.<init>(v0, v1, v2, v3);
        // virtual: androidx.core.app.NotificationCompat$Action.getRemoteInputs -> androidx.core.app.RemoteInput[]
        result = androidx.core.app.NotificationCompat$Action.getRemoteInputs(v6);
        v1 = result;
        if (v1 == null) goto L_006c;
        // virtual: androidx.core.app.NotificationCompat$Action.getRemoteInputs -> androidx.core.app.RemoteInput[]
        result = androidx.core.app.NotificationCompat$Action.getRemoteInputs(v6);
        v1 = result;
        // static: androidx.core.app.RemoteInput.fromCompat -> android.app.RemoteInput[]
        result = androidx.core.app.RemoteInput.fromCompat(v1);
        v1 = result;
        v2 = v1.length;
        v3 = 0;
        if (v3 >= v2) goto L_006c;
        v4 = v0[v1];
        // virtual: android.app.Notification$Action$Builder.addRemoteInput -> android.app.Notification$Action$Builder
        result = android.app.Notification$Action$Builder.addRemoteInput(v0, v4);
        v3 = v3 + 1;
        goto L_0058;
        // virtual: androidx.core.app.NotificationCompat$Action.getExtras -> android.os.Bundle
        result = androidx.core.app.NotificationCompat$Action.getExtras(v6);
        v1 = result;
        if (v1 == null) goto L_008c;
        v1 = new android.os.Bundle();
        // virtual: androidx.core.app.NotificationCompat$Action.getExtras -> android.os.Bundle
        result = androidx.core.app.NotificationCompat$Action.getExtras(v6);
        v2 = result;
        v1 = /* new android.os.Bundle(v2); */ android.os.Bundle.<init>(v1, v2);
        goto L_0096;
        v1 = new android.os.Bundle();
        v1 = /* new android.os.Bundle(); */ android.os.Bundle.<init>(v1);
        // virtual: androidx.core.app.NotificationCompat$Action.getAllowGeneratedReplies -> boolean
        result = androidx.core.app.NotificationCompat$Action.getAllowGeneratedReplies(v6);
        v2 = result;
        v3 = "android.support.allowGeneratedReplies";
        android.os.Bundle.putBoolean(v1, v3, v2);
        v2 = android.os.Build$VERSION.SDK_INT; // static int
        v3 = 24;
        if (v2 < v3) goto L_00c6;
        // virtual: androidx.core.app.NotificationCompat$Action.getAllowGeneratedReplies -> boolean
        result = androidx.core.app.NotificationCompat$Action.getAllowGeneratedReplies(v6);
        v2 = result;
        // virtual: android.app.Notification$Action$Builder.setAllowGeneratedReplies -> android.app.Notification$Action$Builder
        result = android.app.Notification$Action$Builder.setAllowGeneratedReplies(v0, v2);
        // virtual: androidx.core.app.NotificationCompat$Action.getSemanticAction -> int
        result = androidx.core.app.NotificationCompat$Action.getSemanticAction(v6);
        v2 = result;
        v3 = "android.support.action.semanticAction";
        android.os.Bundle.putInt(v1, v3, v2);
        v2 = android.os.Build$VERSION.SDK_INT; // static int
        v3 = 28;
        if (v2 < v3) goto L_00f6;
        // virtual: androidx.core.app.NotificationCompat$Action.getSemanticAction -> int
        result = androidx.core.app.NotificationCompat$Action.getSemanticAction(v6);
        v2 = result;
        // virtual: android.app.Notification$Action$Builder.setSemanticAction -> android.app.Notification$Action$Builder
        result = android.app.Notification$Action$Builder.setSemanticAction(v0, v2);
        // virtual: androidx.core.app.NotificationCompat$Action.getShowsUserInterface -> boolean
        result = androidx.core.app.NotificationCompat$Action.getShowsUserInterface(v6);
        v2 = result;
        v3 = "android.support.action.showsUserInterface";
        android.os.Bundle.putBoolean(v1, v3, v2);
        // virtual: android.app.Notification$Action$Builder.addExtras -> android.app.Notification$Action$Builder
        result = android.app.Notification$Action$Builder.addExtras(v0, v1);
        v2 = v5.mBuilder; // android.app.Notification$Builder
        // virtual: android.app.Notification$Action$Builder.build -> android.app.Notification$Action
        result = android.app.Notification$Action$Builder.build(v0);
        v3 = result;
        // virtual: android.app.Notification$Builder.addAction -> android.app.Notification$Builder
        result = android.app.Notification$Builder.addAction(v2, v3);
        goto L_014a;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_014a;
        v0 = v5.mActionExtrasList; // java.util.List
        v1 = v5.mBuilder; // android.app.Notification$Builder
        // static: androidx.core.app.NotificationCompatJellybean.writeActionAndGetExtras -> android.os.Bundle
        result = androidx.core.app.NotificationCompatJellybean.writeActionAndGetExtras(v1, v6);
        v1 = result;
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v0, v1);
        goto L_014c;
        return;
    }

    private void removeSoundAndVibration(android.app.Notification p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v2.sound = v0; // android.net.Uri
        v2.vibrate = v0; // long[]
        v0 = v2.defaults; // int
        v0 = v0 & -2;
        v2.defaults = v0; // int
        v0 = v2.defaults; // int
        v0 = v0 & -3;
        v2.defaults = v0; // int
        return;
    }

    static {
        v6 = v10;
        v0 = v6.mBuilderCompat; // androidx.core.app.NotificationCompat$Builder
        v0 = v0.mStyle; // androidx.core.app.NotificationCompat$Style
        if (v0 == null) goto L_0016;
        androidx.core.app.NotificationCompat$Style.apply(v0, v6);
        if (v0 == null) goto L_0024;
        // virtual: androidx.core.app.NotificationCompat$Style.makeContentView -> android.widget.RemoteViews
        result = androidx.core.app.NotificationCompat$Style.makeContentView(v0, v6);
        v1 = result;
        goto L_0026;
        v1 = 0;
        // virtual: androidx.core.app.NotificationCompatBuilder.buildInternal -> android.app.Notification
        result = androidx.core.app.NotificationCompatBuilder.buildInternal(v6);
        v2 = result;
        if (v1 == null) goto L_0038;
        v2.contentView = v1; // android.widget.RemoteViews
        goto L_0050;
        v3 = v6.mBuilderCompat; // androidx.core.app.NotificationCompat$Builder
        v3 = v3.mContentView; // android.widget.RemoteViews
        if (v3 == null) goto L_0050;
        v3 = v6.mBuilderCompat; // androidx.core.app.NotificationCompat$Builder
        v3 = v3.mContentView; // android.widget.RemoteViews
        v2.contentView = v3; // android.widget.RemoteViews
        v3 = android.os.Build$VERSION.SDK_INT; // static int
        v4 = 16;
        if (v3 < v4) goto L_0070;
        if (v0 == null) goto L_0070;
        // virtual: androidx.core.app.NotificationCompat$Style.makeBigContentView -> android.widget.RemoteViews
        result = androidx.core.app.NotificationCompat$Style.makeBigContentView(v0, v6);
        v3 = result;
        if (v3 == null) goto L_0070;
        v2.bigContentView = v3; // android.widget.RemoteViews
        v3 = android.os.Build$VERSION.SDK_INT; // static int
        v5 = 21;
        if (v3 < v5) goto L_0098;
        if (v0 == null) goto L_0098;
        v3 = v6.mBuilderCompat; // androidx.core.app.NotificationCompat$Builder
        v3 = v3.mStyle; // androidx.core.app.NotificationCompat$Style
        // virtual: androidx.core.app.NotificationCompat$Style.makeHeadsUpContentView -> android.widget.RemoteViews
        result = androidx.core.app.NotificationCompat$Style.makeHeadsUpContentView(v3, v6);
        v3 = result;
        if (v3 == null) goto L_0098;
        v2.headsUpContentView = v3; // android.widget.RemoteViews
        v3 = android.os.Build$VERSION.SDK_INT; // static int
        if (v3 < v4) goto L_00b6;
        if (v0 == null) goto L_00b6;
        // static: androidx.core.app.NotificationCompat.getExtras -> android.os.Bundle
        result = androidx.core.app.NotificationCompat.getExtras(v2);
        v3 = result;
        if (v3 == null) goto L_00b6;
        androidx.core.app.NotificationCompat$Style.addCompatExtras(v0, v3);
        return v2;
    }

    protected void NotificationCompatBuilder(android.content.Context p0) {
        v7 = this;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 26;
        if (v0 < v1) goto L_001e;
        v0 = v7.mBuilder; // android.app.Notification$Builder
        // virtual: android.app.Notification$Builder.build -> android.app.Notification
        result = android.app.Notification$Builder.build(v0);
        v0 = result;
        return v0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 24;
        v2 = 1;
        v3 = 2;
        if (v0 < v1) goto L_0090;
        v0 = v7.mBuilder; // android.app.Notification$Builder
        // virtual: android.app.Notification$Builder.build -> android.app.Notification
        result = android.app.Notification$Builder.build(v0);
        v0 = result;
        v1 = v7.mGroupAlertBehavior; // int
        if (v1 == null) goto L_008e;
        // virtual: android.app.Notification.getGroup -> java.lang.String
        result = android.app.Notification.getGroup(v0);
        v1 = result;
        if (v1 == null) goto L_0068;
        v1 = v0.flags; // int
        v1 = v1 & 512;
        if (v1 == null) goto L_0068;
        v1 = v7.mGroupAlertBehavior; // int
        if (v1 != v3) goto L_0068;
        androidx.core.app.NotificationCompatBuilder.removeSoundAndVibration(v7, v0);
        // virtual: android.app.Notification.getGroup -> java.lang.String
        result = android.app.Notification.getGroup(v0);
        v1 = result;
        if (v1 == null) goto L_008e;
        v1 = v0.flags; // int
        v1 = v1 & 512;
        if (v1 != null) goto L_008e;
        v1 = v7.mGroupAlertBehavior; // int
        if (v1 != v2) goto L_008e;
        androidx.core.app.NotificationCompatBuilder.removeSoundAndVibration(v7, v0);
        return v0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 21;
        if (v0 < v1) goto L_0130;
        v0 = v7.mBuilder; // android.app.Notification$Builder
        v1 = v7.mExtras; // android.os.Bundle
        // virtual: android.app.Notification$Builder.setExtras -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setExtras(v0, v1);
        v0 = v7.mBuilder; // android.app.Notification$Builder
        // virtual: android.app.Notification$Builder.build -> android.app.Notification
        result = android.app.Notification$Builder.build(v0);
        v0 = result;
        v1 = v7.mContentView; // android.widget.RemoteViews
        if (v1 == null) goto L_00c2;
        v0.contentView = v1; // android.widget.RemoteViews
        v1 = v7.mBigContentView; // android.widget.RemoteViews
        if (v1 == null) goto L_00ce;
        v0.bigContentView = v1; // android.widget.RemoteViews
        v1 = v7.mHeadsUpContentView; // android.widget.RemoteViews
        if (v1 == null) goto L_00da;
        v0.headsUpContentView = v1; // android.widget.RemoteViews
        v1 = v7.mGroupAlertBehavior; // int
        if (v1 == null) goto L_012e;
        // virtual: android.app.Notification.getGroup -> java.lang.String
        result = android.app.Notification.getGroup(v0);
        v1 = result;
        if (v1 == null) goto L_0108;
        v1 = v0.flags; // int
        v1 = v1 & 512;
        if (v1 == null) goto L_0108;
        v1 = v7.mGroupAlertBehavior; // int
        if (v1 != v3) goto L_0108;
        androidx.core.app.NotificationCompatBuilder.removeSoundAndVibration(v7, v0);
        // virtual: android.app.Notification.getGroup -> java.lang.String
        result = android.app.Notification.getGroup(v0);
        v1 = result;
        if (v1 == null) goto L_012e;
        v1 = v0.flags; // int
        v1 = v1 & 512;
        if (v1 != null) goto L_012e;
        v1 = v7.mGroupAlertBehavior; // int
        if (v1 != v2) goto L_012e;
        androidx.core.app.NotificationCompatBuilder.removeSoundAndVibration(v7, v0);
        return v0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 20;
        if (v0 < v1) goto L_01c4;
        v0 = v7.mBuilder; // android.app.Notification$Builder
        v1 = v7.mExtras; // android.os.Bundle
        // virtual: android.app.Notification$Builder.setExtras -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setExtras(v0, v1);
        v0 = v7.mBuilder; // android.app.Notification$Builder
        // virtual: android.app.Notification$Builder.build -> android.app.Notification
        result = android.app.Notification$Builder.build(v0);
        v0 = result;
        v1 = v7.mContentView; // android.widget.RemoteViews
        if (v1 == null) goto L_0162;
        v0.contentView = v1; // android.widget.RemoteViews
        v1 = v7.mBigContentView; // android.widget.RemoteViews
        if (v1 == null) goto L_016e;
        v0.bigContentView = v1; // android.widget.RemoteViews
        v1 = v7.mGroupAlertBehavior; // int
        if (v1 == null) goto L_01c2;
        // virtual: android.app.Notification.getGroup -> java.lang.String
        result = android.app.Notification.getGroup(v0);
        v1 = result;
        if (v1 == null) goto L_019c;
        v1 = v0.flags; // int
        v1 = v1 & 512;
        if (v1 == null) goto L_019c;
        v1 = v7.mGroupAlertBehavior; // int
        if (v1 != v3) goto L_019c;
        androidx.core.app.NotificationCompatBuilder.removeSoundAndVibration(v7, v0);
        // virtual: android.app.Notification.getGroup -> java.lang.String
        result = android.app.Notification.getGroup(v0);
        v1 = result;
        if (v1 == null) goto L_01c2;
        v1 = v0.flags; // int
        v1 = v1 & 512;
        if (v1 != null) goto L_01c2;
        v1 = v7.mGroupAlertBehavior; // int
        if (v1 != v2) goto L_01c2;
        androidx.core.app.NotificationCompatBuilder.removeSoundAndVibration(v7, v0);
        return v0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 19;
        v2 = "android.support.actionExtras";
        if (v0 < v1) goto L_0224;
        v0 = v7.mActionExtrasList; // java.util.List
        // static: androidx.core.app.NotificationCompatJellybean.buildActionExtrasMap -> android.util.SparseArray
        result = androidx.core.app.NotificationCompatJellybean.buildActionExtrasMap(v0);
        v0 = result;
        if (v0 == null) goto L_01f0;
        v1 = v7.mExtras; // android.os.Bundle
        android.os.Bundle.putSparseParcelableArray(v1, v2, v0);
        v1 = v7.mBuilder; // android.app.Notification$Builder
        v2 = v7.mExtras; // android.os.Bundle
        // virtual: android.app.Notification$Builder.setExtras -> android.app.Notification$Builder
        result = android.app.Notification$Builder.setExtras(v1, v2);
        v1 = v7.mBuilder; // android.app.Notification$Builder
        // virtual: android.app.Notification$Builder.build -> android.app.Notification
        result = android.app.Notification$Builder.build(v1);
        v1 = result;
        v2 = v7.mContentView; // android.widget.RemoteViews
        if (v2 == null) goto L_0216;
        v1.contentView = v2; // android.widget.RemoteViews
        v2 = v7.mBigContentView; // android.widget.RemoteViews
        if (v2 == null) goto L_0222;
        v1.bigContentView = v2; // android.widget.RemoteViews
        return v1;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 16;
        if (v0 < v1) goto L_02d0;
        v0 = v7.mBuilder; // android.app.Notification$Builder
        // virtual: android.app.Notification$Builder.build -> android.app.Notification
        result = android.app.Notification$Builder.build(v0);
        v0 = result;
        // static: androidx.core.app.NotificationCompat.getExtras -> android.os.Bundle
        result = androidx.core.app.NotificationCompat.getExtras(v0);
        v1 = result;
        v3 = new android.os.Bundle();
        v4 = v7.mExtras; // android.os.Bundle
        v3 = /* new android.os.Bundle(v4); */ android.os.Bundle.<init>(v3, v4);
        v4 = v7.mExtras; // android.os.Bundle
        // virtual: android.os.Bundle.keySet -> java.util.Set
        result = android.os.Bundle.keySet(v4);
        v4 = result;
        // interface: java.util.Set.iterator -> java.util.Iterator
        result = java.util.Set.iterator(v4);
        v4 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v4);
        v5 = result;
        if (v5 == null) goto L_0292;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v4);
        v5 = result;
        v5 = (java.lang.String) v0;
        // virtual: android.os.Bundle.containsKey -> boolean
        result = android.os.Bundle.containsKey(v1, v5);
        v6 = result;
        if (v6 == null) goto L_0290;
        android.os.Bundle.remove(v3, v5);
        goto L_0266;
        android.os.Bundle.putAll(v1, v3);
        v4 = v7.mActionExtrasList; // java.util.List
        // static: androidx.core.app.NotificationCompatJellybean.buildActionExtrasMap -> android.util.SparseArray
        result = androidx.core.app.NotificationCompatJellybean.buildActionExtrasMap(v4);
        v4 = result;
        if (v4 == null) goto L_02b6;
        // static: androidx.core.app.NotificationCompat.getExtras -> android.os.Bundle
        result = androidx.core.app.NotificationCompat.getExtras(v0);
        v5 = result;
        android.os.Bundle.putSparseParcelableArray(v5, v2, v4);
        v2 = v7.mContentView; // android.widget.RemoteViews
        if (v2 == null) goto L_02c2;
        v0.contentView = v2; // android.widget.RemoteViews
        v2 = v7.mBigContentView; // android.widget.RemoteViews
        if (v2 == null) goto L_02ce;
        v0.bigContentView = v2; // android.widget.RemoteViews
        return v0;
        v0 = v7.mBuilder; // android.app.Notification$Builder
        // virtual: android.app.Notification$Builder.getNotification -> android.app.Notification
        result = android.app.Notification$Builder.getNotification(v0);
        v0 = result;
        return v0;
    }

    public void NotificationCompatBuilder(android.content.Context p0, android.util.AttributeSet p1) {
        v1 = this;
        v0 = v1.mBuilder; // android.app.Notification$Builder
        return v0;
    }

}
