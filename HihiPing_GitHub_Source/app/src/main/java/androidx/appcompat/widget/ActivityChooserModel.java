package androidx.appcompat.widget;

// Decompiled from: Landroidx/appcompat/widget/ActivityChooserModel;
 class ActivityChooserModel extends android.database.DataSetObservable {

    // --- Static Fields ---
    static java.lang.String ATTRIBUTE_ACTIVITY;
    static java.lang.String ATTRIBUTE_TIME;
    static java.lang.String ATTRIBUTE_WEIGHT;
    static final boolean DEBUG;
    private static final int DEFAULT_ACTIVITY_INFLATION;
    private static final float DEFAULT_HISTORICAL_RECORD_WEIGHT;
    public static java.lang.String DEFAULT_HISTORY_FILE_NAME;
    public static final int DEFAULT_HISTORY_MAX_LENGTH;
    private static java.lang.String HISTORY_FILE_EXTENSION;
    private static final int INVALID_INDEX;
    static final java.lang.String LOG_TAG;
    static java.lang.String TAG_HISTORICAL_RECORD;
    static java.lang.String TAG_HISTORICAL_RECORDS;
    private static final java.util.Map sDataModelRegistry;
    private static final java.lang.Object sRegistryLock;

    // --- Instance Fields ---
    private final java.util.List mActivities;
    private androidx.appcompat.widget.ActivityChooserModel$OnChooseActivityListener mActivityChoserModelPolicy;
    private androidx.appcompat.widget.ActivityChooserModel$ActivitySorter mActivitySorter;
     boolean mCanReadHistoricalData;
    final android.content.Context mContext;
    private final java.util.List mHistoricalRecords;
    private boolean mHistoricalRecordsChanged;
    final java.lang.String mHistoryFileName;
    private int mHistoryMaxSize;
    private final java.lang.Object mInstanceLock;
    private android.content.Intent mIntent;
    private boolean mReadShareHistoryCalled;
    private boolean mReloadActivities;

    static {
        v0 = "activity";
        androidx.appcompat.widget.ActivityChooserModel.ATTRIBUTE_ACTIVITY = v0; // static java.lang.String
        v0 = "time";
        androidx.appcompat.widget.ActivityChooserModel.ATTRIBUTE_TIME = v0; // static java.lang.String
        v0 = "weight";
        androidx.appcompat.widget.ActivityChooserModel.ATTRIBUTE_WEIGHT = v0; // static java.lang.String
        v0 = "activity_choser_model_history.xml";
        androidx.appcompat.widget.ActivityChooserModel.DEFAULT_HISTORY_FILE_NAME = v0; // static java.lang.String
        v0 = ".xml";
        androidx.appcompat.widget.ActivityChooserModel.HISTORY_FILE_EXTENSION = v0; // static java.lang.String
        v0 = "historical-record";
        androidx.appcompat.widget.ActivityChooserModel.TAG_HISTORICAL_RECORD = v0; // static java.lang.String
        v0 = "historical-records";
        androidx.appcompat.widget.ActivityChooserModel.TAG_HISTORICAL_RECORDS = v0; // static java.lang.String
        v0 = androidx.appcompat.widget.ActivityChooserModel.class;
        // virtual: java.lang.Class.getSimpleName -> java.lang.String
        result = java.lang.Class.getSimpleName(v0);
        v0 = result;
        androidx.appcompat.widget.ActivityChooserModel.LOG_TAG = v0; // static java.lang.String
        v0 = new java.lang.Object();
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        androidx.appcompat.widget.ActivityChooserModel.sRegistryLock = v0; // static java.lang.Object
        v0 = new java.util.HashMap();
        v0 = /* new java.util.HashMap(); */ java.util.HashMap.<init>(v0);
        androidx.appcompat.widget.ActivityChooserModel.sDataModelRegistry = v0; // static java.util.Map
        return;
    }

    private void ActivityChooserModel(android.content.Context p0, java.lang.String p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v2 = /* new android.database.DataSetObservable(); */ android.database.DataSetObservable.<init>(v2);
        v0 = new java.lang.Object();
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v2.mInstanceLock = v0; // java.lang.Object
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v2.mActivities = v0; // java.util.List
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v2.mHistoricalRecords = v0; // java.util.List
        v0 = new androidx.appcompat.widget.ActivityChooserModel$DefaultSorter();
        v0 = /* new androidx.appcompat.widget.ActivityChooserModel$DefaultSorter(); */ androidx.appcompat.widget.ActivityChooserModel$DefaultSorter.<init>(v0);
        v2.mActivitySorter = v0; // androidx.appcompat.widget.ActivityChooserModel$ActivitySorter
        v0 = 50;
        v2.mHistoryMaxSize = v0; // int
        v0 = 1;
        v2.mCanReadHistoricalData = v0; // boolean
        v1 = 0;
        v2.mReadShareHistoryCalled = v1; // boolean
        v2.mHistoricalRecordsChanged = v0; // boolean
        v2.mReloadActivities = v1; // boolean
        // virtual: android.content.Context.getApplicationContext -> android.content.Context
        result = android.content.Context.getApplicationContext(v3);
        v0 = result;
        v2.mContext = v0; // android.content.Context
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v4);
        v0 = result;
        if (v0 != null) goto L_00b4;
        v0 = ".xml";
        // virtual: java.lang.String.endsWith -> boolean
        result = java.lang.String.endsWith(v4, v0);
        v1 = result;
        if (v1 != null) goto L_00b4;
        v1 = new java.lang.StringBuilder();
        v1 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v1);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v1, v0);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v1);
        v0 = result;
        v2.mHistoryFileName = v0; // java.lang.String
        goto L_00b8;
        v2.mHistoryFileName = v4; // java.lang.String
        return;
    }

    private boolean addHistoricalRecord(androidx.appcompat.widget.ActivityChooserModel$HistoricalRecord p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mHistoricalRecords; // java.util.List
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v0, v3);
        v0 = result;
        if (v0 == null) goto L_0036;
        v1 = 1;
        v2.mHistoricalRecordsChanged = v1; // boolean
        androidx.appcompat.widget.ActivityChooserModel.pruneExcessiveHistoricalRecordsIfNeeded(v2);
        androidx.appcompat.widget.ActivityChooserModel.persistHistoricalDataIfNeeded(v2);
        // direct: androidx.appcompat.widget.ActivityChooserModel.sortActivitiesIfNeeded -> boolean
        result = androidx.appcompat.widget.ActivityChooserModel.sortActivitiesIfNeeded(v2);
        androidx.appcompat.widget.ActivityChooserModel.notifyChanged(v2);
        return v0;
    }

    private void ensureConsistentState() {
        v2 = this;
        // direct: androidx.appcompat.widget.ActivityChooserModel.loadActivitiesIfNeeded -> boolean
        result = androidx.appcompat.widget.ActivityChooserModel.loadActivitiesIfNeeded(v2);
        v0 = result;
        // direct: androidx.appcompat.widget.ActivityChooserModel.readHistoricalDataIfNeeded -> boolean
        result = androidx.appcompat.widget.ActivityChooserModel.readHistoricalDataIfNeeded(v2);
        v1 = result;
        v0 |= v1;
        androidx.appcompat.widget.ActivityChooserModel.pruneExcessiveHistoricalRecordsIfNeeded(v2);
        if (v0 == null) goto L_002c;
        // direct: androidx.appcompat.widget.ActivityChooserModel.sortActivitiesIfNeeded -> boolean
        result = androidx.appcompat.widget.ActivityChooserModel.sortActivitiesIfNeeded(v2);
        androidx.appcompat.widget.ActivityChooserModel.notifyChanged(v2);
        return;
    }

    public static androidx.appcompat.widget.ActivityChooserModel get(android.content.Context p0, java.lang.String p1) {
        v4 = p0;
        v5 = p1;
        v0 = androidx.appcompat.widget.ActivityChooserModel.sRegistryLock; // static java.lang.Object
        synchronized (v0) {
        v1 = androidx.appcompat.widget.ActivityChooserModel.sDataModelRegistry; // static java.util.Map
        // interface: java.util.Map.get -> java.lang.Object
        result = java.util.Map.get(v1, v5);
        v2 = result;
        v2 = (androidx.appcompat.widget.ActivityChooserModel) v0;
        if (v2 != null) goto L_0034;
        v3 = new androidx.appcompat.widget.ActivityChooserModel();
        v3 = /* new androidx.appcompat.widget.ActivityChooserModel(v4, v5); */ androidx.appcompat.widget.ActivityChooserModel.<init>(v3, v4, v5);
        v2 = v3;
        // interface: java.util.Map.put -> java.lang.Object
        result = java.util.Map.put(v1, v5, v2);
        } // end synchronized v0
        return v2;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    private boolean loadActivitiesIfNeeded() {
        v6 = this;
        v0 = v6.mReloadActivities; // boolean
        v1 = 0;
        if (v0 == null) goto L_0074;
        v0 = v6.mIntent; // android.content.Intent
        if (v0 == null) goto L_0074;
        v6.mReloadActivities = v1; // boolean
        v0 = v6.mActivities; // java.util.List
        java.util.List.clear(v0);
        v0 = v6.mContext; // android.content.Context
        // virtual: android.content.Context.getPackageManager -> android.content.pm.PackageManager
        result = android.content.Context.getPackageManager(v0);
        v0 = result;
        v2 = v6.mIntent; // android.content.Intent
        // virtual: android.content.pm.PackageManager.queryIntentActivities -> java.util.List
        result = android.content.pm.PackageManager.queryIntentActivities(v0, v2, v1);
        v0 = result;
        // interface: java.util.List.size -> int
        result = java.util.List.size(v0);
        v1 = result;
        v2 = 0;
        if (v2 >= v1) goto L_0070;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v0, v2);
        v3 = result;
        v3 = (android.content.pm.ResolveInfo) v0;
        v4 = v6.mActivities; // java.util.List
        v5 = new androidx.appcompat.widget.ActivityChooserModel$ActivityResolveInfo();
        v5 = /* new androidx.appcompat.widget.ActivityChooserModel$ActivityResolveInfo(v3); */ androidx.appcompat.widget.ActivityChooserModel$ActivityResolveInfo.<init>(v5, v3);
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v4, v5);
        v2 = v2 + 1;
        goto L_0046;
        v2 = 1;
        return v2;
        return v1;
    }

    private void persistHistoricalDataIfNeeded() {
        v6 = this;
        v0 = v6.mReadShareHistoryCalled; // boolean
        if (v0 == null) goto L_0064;
        v0 = v6.mHistoricalRecordsChanged; // boolean
        if (v0 != null) goto L_0016;
        return;
        v0 = 0;
        v6.mHistoricalRecordsChanged = v0; // boolean
        v1 = v6.mHistoryFileName; // java.lang.String
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v1);
        v1 = result;
        if (v1 != null) goto L_0062;
        v1 = new androidx.appcompat.widget.ActivityChooserModel$PersistHistoryAsyncTask();
        v1 = /* new androidx.appcompat.widget.ActivityChooserModel$PersistHistoryAsyncTask(v6); */ androidx.appcompat.widget.ActivityChooserModel$PersistHistoryAsyncTask.<init>(v1, v6);
        v2 = android.os.AsyncTask.THREAD_POOL_EXECUTOR; // static java.util.concurrent.Executor
        v3 = 2;
        v3 = new java.lang.Object[v3];
        v4 = new java.util.ArrayList();
        v5 = v6.mHistoricalRecords; // java.util.List
        v4 = /* new java.util.ArrayList(v5); */ java.util.ArrayList.<init>(v4, v5);
        v0[v3] = v4;
        v0 = 1;
        v4 = v6.mHistoryFileName; // java.lang.String
        v0[v3] = v4;
        // virtual: androidx.appcompat.widget.ActivityChooserModel$PersistHistoryAsyncTask.executeOnExecutor -> android.os.AsyncTask
        result = androidx.appcompat.widget.ActivityChooserModel$PersistHistoryAsyncTask.executeOnExecutor(v1, v2, v3);
        return;
        v0 = new java.lang.IllegalStateException();
        v1 = "No preceding call to #readHistoricalData";
        v0 = /* new java.lang.IllegalStateException(v1); */ java.lang.IllegalStateException.<init>(v0, v1);
        throw v0;
    }

    private void pruneExcessiveHistoricalRecordsIfNeeded() {
        v4 = this;
        v0 = v4.mHistoricalRecords; // java.util.List
        // interface: java.util.List.size -> int
        result = java.util.List.size(v0);
        v0 = result;
        v1 = v4.mHistoryMaxSize; // int
        v0 -= v1;
        if (v0 > 0) goto L_001c;
        return;
        v1 = 1;
        v4.mHistoricalRecordsChanged = v1; // boolean
        v1 = 0;
        if (v1 >= v0) goto L_0040;
        v2 = v4.mHistoricalRecords; // java.util.List
        v3 = 0;
        // interface: java.util.List.remove -> java.lang.Object
        result = java.util.List.remove(v2, v3);
        v2 = result;
        v2 = (androidx.appcompat.widget.ActivityChooserModel$HistoricalRecord) v0;
        v1 = v1 + 1;
        goto L_0024;
        return;
    }

    private boolean readHistoricalDataIfNeeded() {
        v2 = this;
        v0 = v2.mCanReadHistoricalData; // boolean
        v1 = 0;
        if (v0 == null) goto L_0038;
        v0 = v2.mHistoricalRecordsChanged; // boolean
        if (v0 == null) goto L_0038;
        v0 = v2.mHistoryFileName; // java.lang.String
        // static: android.text.TextUtils.isEmpty -> boolean
        result = android.text.TextUtils.isEmpty(v0);
        v0 = result;
        if (v0 != null) goto L_0038;
        v2.mCanReadHistoricalData = v1; // boolean
        v0 = 1;
        v2.mReadShareHistoryCalled = v0; // boolean
        androidx.appcompat.widget.ActivityChooserModel.readHistoricalDataImpl(v2);
        return v0;
        return v1;
    }

    private void readHistoricalDataImpl() {
        v12 = this;
        v0 = "Error reading historical recrod file: ";
        v1 = 0;
        v2 = v12.mContext; // android.content.Context
        v3 = v12.mHistoryFileName; // java.lang.String
        // virtual: android.content.Context.openFileInput -> java.io.FileInputStream
        result = android.content.Context.openFileInput(v2, v3);
        v2 = result;
        v1 = v2;
        // static: android.util.Xml.newPullParser -> org.xmlpull.v1.XmlPullParser
        result = android.util.Xml.newPullParser();
        v2 = result;
        v3 = "UTF-8";
        org.xmlpull.v1.XmlPullParser.setInput(v2, v1, v3);
        v3 = 0;
        v4 = 1;
        if (v3 == v4) goto L_004e;
        v5 = 2;
        if (v3 == v5) goto L_004e;
        // interface: org.xmlpull.v1.XmlPullParser.next -> int
        result = org.xmlpull.v1.XmlPullParser.next(v2);
        v4 = result;
        v3 = v4;
        goto L_0036;
        v5 = "historical-records";
        // interface: org.xmlpull.v1.XmlPullParser.getName -> java.lang.String
        result = org.xmlpull.v1.XmlPullParser.getName(v2);
        v6 = result;
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v5, v6);
        v5 = result;
        if (v5 == null) goto L_011a;
        v5 = v12.mHistoricalRecords; // java.util.List
        java.util.List.clear(v5);
        // interface: org.xmlpull.v1.XmlPullParser.next -> int
        result = org.xmlpull.v1.XmlPullParser.next(v2);
        v6 = result;
        v3 = v6;
        if (v3 != v4) goto L_0090;
        if (v1 == null) goto L_01ac;
        java.io.FileInputStream.close(v1);
        goto L_01a6;
        v6 = 3;
        if (v3 == v6) goto L_0072;
        v6 = 4;
        if (v3 != v6) goto L_009e;
        goto L_0072;
        // interface: org.xmlpull.v1.XmlPullParser.getName -> java.lang.String
        result = org.xmlpull.v1.XmlPullParser.getName(v2);
        v6 = result;
        v7 = "historical-record";
        // virtual: java.lang.String.equals -> boolean
        result = java.lang.String.equals(v7, v6);
        v7 = result;
        if (v7 == null) goto L_0108;
        v7 = "activity";
        v8 = 0;
        // interface: org.xmlpull.v1.XmlPullParser.getAttributeValue -> java.lang.String
        result = org.xmlpull.v1.XmlPullParser.getAttributeValue(v2, v8, v7);
        v7 = result;
        v9 = "time";
        // interface: org.xmlpull.v1.XmlPullParser.getAttributeValue -> java.lang.String
        result = org.xmlpull.v1.XmlPullParser.getAttributeValue(v2, v8, v9);
        v9 = result;
        // static: java.lang.Long.parseLong -> long
        result = java.lang.Long.parseLong(v9);
        v9 = result;
        v11 = "weight";
        // interface: org.xmlpull.v1.XmlPullParser.getAttributeValue -> java.lang.String
        result = org.xmlpull.v1.XmlPullParser.getAttributeValue(v2, v8, v11);
        v8 = result;
        // static: java.lang.Float.parseFloat -> float
        result = java.lang.Float.parseFloat(v8);
        v8 = result;
        v11 = new androidx.appcompat.widget.ActivityChooserModel$HistoricalRecord();
        v11 = /* new androidx.appcompat.widget.ActivityChooserModel$HistoricalRecord(v7, v9, v10, v8); */ androidx.appcompat.widget.ActivityChooserModel$HistoricalRecord.<init>(v11, v7, v9, v10, v8);
        // interface: java.util.List.add -> boolean
        result = java.util.List.add(v5, v11);
        goto L_0072;
        v4 = new org.xmlpull.v1.XmlPullParserException();
        v7 = "Share records file not well-formed.";
        v4 = /* new org.xmlpull.v1.XmlPullParserException(v7); */ org.xmlpull.v1.XmlPullParserException.<init>(v4, v7);
        throw v4;
        v4 = new org.xmlpull.v1.XmlPullParserException();
        v5 = "Share records file does not start with historical-records tag.";
        v4 = /* new org.xmlpull.v1.XmlPullParserException(v5); */ org.xmlpull.v1.XmlPullParserException.<init>(v4, v5);
        throw v4;
        v0 = exception;
        goto L_01ae;
        v2 = exception;
        v3 = androidx.appcompat.widget.ActivityChooserModel.LOG_TAG; // static java.lang.String
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v0);
        v0 = v12.mHistoryFileName; // java.lang.String
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v0);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v0 = result;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v3, v0, v2);
        if (v1 == null) goto L_01ac;
        java.io.FileInputStream.close(v1);
        goto L_01a6;
        v2 = exception;
        v3 = androidx.appcompat.widget.ActivityChooserModel.LOG_TAG; // static java.lang.String
        v4 = new java.lang.StringBuilder();
        v4 = /* new java.lang.StringBuilder(); */ java.lang.StringBuilder.<init>(v4);
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v0);
        v0 = v12.mHistoryFileName; // java.lang.String
        // virtual: java.lang.StringBuilder.append -> java.lang.StringBuilder
        result = java.lang.StringBuilder.append(v4, v0);
        // virtual: java.lang.StringBuilder.toString -> java.lang.String
        result = java.lang.StringBuilder.toString(v4);
        v0 = result;
        // static: android.util.Log.e -> int
        result = android.util.Log.e(v3, v0, v2);
        if (v1 == null) goto L_01ac;
        java.io.FileInputStream.close(v1);
        goto L_01ac;
        v0 = exception;
        goto L_01a6;
        return;
        if (v1 == null) goto L_01bc;
        java.io.FileInputStream.close(v1);
        goto L_01bc;
        v2 = exception;
        throw v0;
        v0 = exception;
        return;
    }

    private boolean sortActivitiesIfNeeded() {
        v4 = this;
        v0 = v4.mActivitySorter; // androidx.appcompat.widget.ActivityChooserModel$ActivitySorter
        if (v0 == null) goto L_0056;
        v0 = v4.mIntent; // android.content.Intent
        if (v0 == null) goto L_0056;
        v0 = v4.mActivities; // java.util.List
        // interface: java.util.List.isEmpty -> boolean
        result = java.util.List.isEmpty(v0);
        v0 = result;
        if (v0 != null) goto L_0056;
        v0 = v4.mHistoricalRecords; // java.util.List
        // interface: java.util.List.isEmpty -> boolean
        result = java.util.List.isEmpty(v0);
        v0 = result;
        if (v0 != null) goto L_0056;
        v0 = v4.mActivitySorter; // androidx.appcompat.widget.ActivityChooserModel$ActivitySorter
        v1 = v4.mIntent; // android.content.Intent
        v2 = v4.mActivities; // java.util.List
        v3 = v4.mHistoricalRecords; // java.util.List
        // static: java.util.Collections.unmodifiableList -> java.util.List
        result = java.util.Collections.unmodifiableList(v3);
        v3 = result;
        androidx.appcompat.widget.ActivityChooserModel$ActivitySorter.sort(v0, v1, v2, v3);
        v0 = 1;
        return v0;
        v0 = 0;
        return v0;
    }

    public boolean dispatchTransformedGenericPointerEvent(android.view.MotionEvent p0, android.view.View p1) {
        v8 = this;
        v9 = p0;
        v0 = v8.mInstanceLock; // java.lang.Object
        synchronized (v0) {
        v1 = v8.mIntent; // android.content.Intent
        v2 = 0;
        if (v1 != null) goto L_001c;
        } // end synchronized v0
        return v2;
        androidx.appcompat.widget.ActivityChooserModel.ensureConsistentState(v8);
        v1 = v8.mActivities; // java.util.List
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v1, v9);
        v1 = result;
        v1 = (androidx.appcompat.widget.ActivityChooserModel$ActivityResolveInfo) v0;
        v3 = new android.content.ComponentName();
        v4 = v1.resolveInfo; // android.content.pm.ResolveInfo
        v4 = v4.activityInfo; // android.content.pm.ActivityInfo
        v4 = v4.packageName; // java.lang.String
        v5 = v1.resolveInfo; // android.content.pm.ResolveInfo
        v5 = v5.activityInfo; // android.content.pm.ActivityInfo
        v5 = v5.name; // java.lang.String
        v3 = /* new android.content.ComponentName(v4, v5); */ android.content.ComponentName.<init>(v3, v4, v5);
        v4 = new android.content.Intent();
        v5 = v8.mIntent; // android.content.Intent
        v4 = /* new android.content.Intent(v5); */ android.content.Intent.<init>(v4, v5);
        // virtual: android.content.Intent.setComponent -> android.content.Intent
        result = android.content.Intent.setComponent(v4, v3);
        v5 = v8.mActivityChoserModelPolicy; // androidx.appcompat.widget.ActivityChooserModel$OnChooseActivityListener
        if (v5 == null) goto L_008e;
        v5 = new android.content.Intent();
        v5 = /* new android.content.Intent(v4); */ android.content.Intent.<init>(v5, v4);
        v6 = v8.mActivityChoserModelPolicy; // androidx.appcompat.widget.ActivityChooserModel$OnChooseActivityListener
        // interface: androidx.appcompat.widget.ActivityChooserModel$OnChooseActivityListener.onChooseActivity -> boolean
        result = androidx.appcompat.widget.ActivityChooserModel$OnChooseActivityListener.onChooseActivity(v6, v8, v5);
        v6 = result;
        if (v6 == null) goto L_008e;
        } // end synchronized v0
        return v2;
        v2 = new androidx.appcompat.widget.ActivityChooserModel$HistoricalRecord();
        // static: java.lang.System.currentTimeMillis -> long
        result = java.lang.System.currentTimeMillis();
        v5 = result;
        v7 = 1.0f; // 0x3f800000
        v2 = /* new androidx.appcompat.widget.ActivityChooserModel$HistoricalRecord(v3, v5, v6, v7); */ androidx.appcompat.widget.ActivityChooserModel$HistoricalRecord.<init>(v2, v3, v5, v6, v7);
        // direct: androidx.appcompat.widget.ActivityChooserModel.addHistoricalRecord -> boolean
        result = androidx.appcompat.widget.ActivityChooserModel.addHistoricalRecord(v8, v2);
        } // end synchronized v0
        return v4;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    public android.view.View findOpenDrawer() {
        v2 = this;
        v3 = v8;
        v0 = v2.mInstanceLock; // java.lang.Object
        synchronized (v0) {
        androidx.appcompat.widget.ActivityChooserModel.ensureConsistentState(v2);
        v1 = v2.mActivities; // java.util.List
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v1, v3);
        v1 = result;
        v1 = (androidx.appcompat.widget.ActivityChooserModel$ActivityResolveInfo) v0;
        v1 = v1.resolveInfo; // android.content.pm.ResolveInfo
        } // end synchronized v0
        return v1;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    public android.view.View findVisibleDrawer() {
        v2 = this;
        v0 = v2.mInstanceLock; // java.lang.Object
        synchronized (v0) {
        androidx.appcompat.widget.ActivityChooserModel.ensureConsistentState(v2);
        v1 = v2.mActivities; // java.util.List
        // interface: java.util.List.size -> int
        result = java.util.List.size(v1);
        v1 = result;
        } // end synchronized v0
        return v1;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    public android.view.ViewGroup$LayoutParams generateDefaultLayoutParams() {
        v6 = this;
        v7 = v12;
        v0 = v6.mInstanceLock; // java.lang.Object
        synchronized (v0) {
        androidx.appcompat.widget.ActivityChooserModel.ensureConsistentState(v6);
        v1 = v6.mActivities; // java.util.List
        // interface: java.util.List.size -> int
        result = java.util.List.size(v1);
        v2 = result;
        v3 = 0;
        if (v3 >= v2) goto L_0044;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v1, v3);
        v4 = result;
        v4 = (androidx.appcompat.widget.ActivityChooserModel$ActivityResolveInfo) v0;
        v5 = v4.resolveInfo; // android.content.pm.ResolveInfo
        if (v5 != v7) goto L_003e;
        } // end synchronized v0
        return v3;
        v3 = v3 + 1;
        goto L_0022;
        v3 = -1;
        } // end synchronized v0
        return v3;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    public android.view.ViewGroup$LayoutParams generateLayoutParams(android.util.AttributeSet p0) {
        v3 = this;
        v0 = v3.mInstanceLock; // java.lang.Object
        synchronized (v0) {
        androidx.appcompat.widget.ActivityChooserModel.ensureConsistentState(v3);
        v1 = v3.mActivities; // java.util.List
        // interface: java.util.List.isEmpty -> boolean
        result = java.util.List.isEmpty(v1);
        v1 = result;
        if (v1 != null) goto L_003a;
        v1 = v3.mActivities; // java.util.List
        v2 = 0;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v1, v2);
        v1 = result;
        v1 = (androidx.appcompat.widget.ActivityChooserModel$ActivityResolveInfo) v0;
        v1 = v1.resolveInfo; // android.content.pm.ResolveInfo
        } // end synchronized v0
        return v1;
        } // end synchronized v0
        v0 = 0;
        return v0;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    public android.view.ViewGroup$LayoutParams generateLayoutParams(android.view.ViewGroup$LayoutParams p0) {
        v2 = this;
        v0 = v2.mInstanceLock; // java.lang.Object
        synchronized (v0) {
        v1 = v2.mHistoryMaxSize; // int
        } // end synchronized v0
        return v1;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    public android.graphics.drawable.Drawable getBackground() {
        v2 = this;
        v0 = v2.mInstanceLock; // java.lang.Object
        synchronized (v0) {
        androidx.appcompat.widget.ActivityChooserModel.ensureConsistentState(v2);
        v1 = v2.mHistoricalRecords; // java.util.List
        // interface: java.util.List.size -> int
        result = java.util.List.size(v1);
        v1 = result;
        } // end synchronized v0
        return v1;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    public android.view.View getChildAt(int p0) {
        v2 = this;
        v0 = v2.mInstanceLock; // java.lang.Object
        synchronized (v0) {
        v1 = v2.mIntent; // android.content.Intent
        } // end synchronized v0
        return v1;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    public java.lang.CharSequence getDrawerTitle(int p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mInstanceLock; // java.lang.Object
        synchronized (v0) {
        v1 = v2.mActivitySorter; // androidx.appcompat.widget.ActivityChooserModel$ActivitySorter
        if (v1 != v3) goto L_001a;
        } // end synchronized v0
        return;
        v2.mActivitySorter = v3; // androidx.appcompat.widget.ActivityChooserModel$ActivitySorter
        // direct: androidx.appcompat.widget.ActivityChooserModel.sortActivitiesIfNeeded -> boolean
        result = androidx.appcompat.widget.ActivityChooserModel.sortActivitiesIfNeeded(v2);
        v1 = result;
        if (v1 == null) goto L_0030;
        androidx.appcompat.widget.ActivityChooserModel.notifyChanged(v2);
        } // end synchronized v0
        return;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    public int getDrawerViewAbsoluteGravity(android.view.View p0) {
        v8 = this;
        v9 = p0;
        v0 = v8.mInstanceLock; // java.lang.Object
        synchronized (v0) {
        androidx.appcompat.widget.ActivityChooserModel.ensureConsistentState(v8);
        v1 = v8.mActivities; // java.util.List
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v1, v9);
        v1 = result;
        v1 = (androidx.appcompat.widget.ActivityChooserModel$ActivityResolveInfo) v0;
        v2 = v8.mActivities; // java.util.List
        v3 = 0;
        // interface: java.util.List.get -> java.lang.Object
        result = java.util.List.get(v2, v3);
        v2 = result;
        v2 = (androidx.appcompat.widget.ActivityChooserModel$ActivityResolveInfo) v0;
        if (v2 == null) goto L_004c;
        v3 = v2.weight; // float
        v4 = v1.weight; // float
        v3 -= v4;
        v4 = 5.0f; // 0x40a00000
        v3 += v4;
        goto L_0050;
        v3 = 1.0f; // 0x3f800000
        v4 = new android.content.ComponentName();
        v5 = v1.resolveInfo; // android.content.pm.ResolveInfo
        v5 = v5.activityInfo; // android.content.pm.ActivityInfo
        v5 = v5.packageName; // java.lang.String
        v6 = v1.resolveInfo; // android.content.pm.ResolveInfo
        v6 = v6.activityInfo; // android.content.pm.ActivityInfo
        v6 = v6.name; // java.lang.String
        v4 = /* new android.content.ComponentName(v5, v6); */ android.content.ComponentName.<init>(v4, v5, v6);
        v5 = new androidx.appcompat.widget.ActivityChooserModel$HistoricalRecord();
        // static: java.lang.System.currentTimeMillis -> long
        result = java.lang.System.currentTimeMillis();
        v6 = result;
        v5 = /* new androidx.appcompat.widget.ActivityChooserModel$HistoricalRecord(v4, v6, v7, v3); */ androidx.appcompat.widget.ActivityChooserModel$HistoricalRecord.<init>(v5, v4, v6, v7, v3);
        // direct: androidx.appcompat.widget.ActivityChooserModel.addHistoricalRecord -> boolean
        result = androidx.appcompat.widget.ActivityChooserModel.addHistoricalRecord(v8, v5);
        } // end synchronized v0
        return;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    public float getDrawerViewOffset(android.view.View p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mInstanceLock; // java.lang.Object
        synchronized (v0) {
        v1 = v2.mHistoryMaxSize; // int
        if (v1 != v3) goto L_001a;
        } // end synchronized v0
        return;
        v2.mHistoryMaxSize = v3; // int
        androidx.appcompat.widget.ActivityChooserModel.pruneExcessiveHistoricalRecordsIfNeeded(v2);
        // direct: androidx.appcompat.widget.ActivityChooserModel.sortActivitiesIfNeeded -> boolean
        result = androidx.appcompat.widget.ActivityChooserModel.sortActivitiesIfNeeded(v2);
        v1 = result;
        if (v1 == null) goto L_0036;
        androidx.appcompat.widget.ActivityChooserModel.notifyChanged(v2);
        } // end synchronized v0
        return;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    public int getHeight() {
        v2 = this;
        v3 = v8;
        v0 = v2.mInstanceLock; // java.lang.Object
        synchronized (v0) {
        v1 = v2.mIntent; // android.content.Intent
        if (v1 != v3) goto L_001a;
        } // end synchronized v0
        return;
        v2.mIntent = v3; // android.content.Intent
        v1 = 1;
        v2.mReloadActivities = v1; // boolean
        androidx.appcompat.widget.ActivityChooserModel.ensureConsistentState(v2);
        } // end synchronized v0
        return;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

    public android.content.res.Resources getResources() {
        v2 = this;
        v3 = v8;
        v0 = v2.mInstanceLock; // java.lang.Object
        synchronized (v0) {
        v2.mActivityChoserModelPolicy = v3; // androidx.appcompat.widget.ActivityChooserModel$OnChooseActivityListener
        } // end synchronized v0
        return;
        v1 = exception;
        } // end synchronized v0
        throw v1;
    }

}
