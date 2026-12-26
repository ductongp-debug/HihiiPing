package androidx.appcompat.app;

// Decompiled from: Landroidx/appcompat/app/TwilightManager;
 class TwilightManager {

    // --- Static Fields ---
    private static final int SUNRISE;
    private static final int SUNSET;
    private static java.lang.String TAG;
    private static androidx.appcompat.app.TwilightManager sInstance;

    // --- Instance Fields ---
    private final android.content.Context mContext;
    private final android.location.LocationManager mLocationManager;
    private final androidx.appcompat.app.TwilightManager$TwilightState mTwilightState;

    static {
        v0 = "TwilightManager";
        androidx.appcompat.app.TwilightManager.TAG = v0; // static java.lang.String
        return;
    }

     void TwilightManager(android.content.Context p0, android.location.LocationManager p1) {
        v1 = this;
        v2 = p0;
        v3 = p1;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = new androidx.appcompat.app.TwilightManager$TwilightState();
        v0 = /* new androidx.appcompat.app.TwilightManager$TwilightState(); */ androidx.appcompat.app.TwilightManager$TwilightState.<init>(v0);
        v1.mTwilightState = v0; // androidx.appcompat.app.TwilightManager$TwilightState
        v1.mContext = v2; // android.content.Context
        v1.mLocationManager = v3; // android.location.LocationManager
        return;
    }

    static androidx.appcompat.app.TwilightManager getInstance(android.content.Context p0) {
        v2 = p0;
        v0 = androidx.appcompat.app.TwilightManager.sInstance; // static androidx.appcompat.app.TwilightManager
        if (v0 != null) goto L_0034;
        // virtual: android.content.Context.getApplicationContext -> android.content.Context
        result = android.content.Context.getApplicationContext(v2);
        v2 = result;
        v0 = new androidx.appcompat.app.TwilightManager();
        v1 = "location";
        // virtual: android.content.Context.getSystemService -> java.lang.Object
        result = android.content.Context.getSystemService(v2, v1);
        v1 = result;
        v1 = (android.location.LocationManager) v0;
        v0 = /* new androidx.appcompat.app.TwilightManager(v2, v1); */ androidx.appcompat.app.TwilightManager.<init>(v0, v2, v1);
        androidx.appcompat.app.TwilightManager.sInstance = v0; // static androidx.appcompat.app.TwilightManager
        v0 = androidx.appcompat.app.TwilightManager.sInstance; // static androidx.appcompat.app.TwilightManager
        return v0;
    }

    private android.location.Location getLastKnownLocation() {
        v8 = this;
        v0 = 0;
        v1 = 0;
        v2 = v8.mContext; // android.content.Context
        v3 = "android.permission.ACCESS_COARSE_LOCATION";
        // static: androidx.core.content.PermissionChecker.checkSelfPermission -> int
        result = androidx.core.content.PermissionChecker.checkSelfPermission(v2, v3);
        v2 = result;
        if (v2 != null) goto L_002c;
        v3 = "network";
        // direct: androidx.appcompat.app.TwilightManager.getLastKnownLocationForProvider -> android.location.Location
        result = androidx.appcompat.app.TwilightManager.getLastKnownLocationForProvider(v8, v3);
        v0 = result;
        v3 = v8.mContext; // android.content.Context
        v4 = "android.permission.ACCESS_FINE_LOCATION";
        // static: androidx.core.content.PermissionChecker.checkSelfPermission -> int
        result = androidx.core.content.PermissionChecker.checkSelfPermission(v3, v4);
        v2 = result;
        if (v2 != null) goto L_0050;
        v3 = "gps";
        // direct: androidx.appcompat.app.TwilightManager.getLastKnownLocationForProvider -> android.location.Location
        result = androidx.appcompat.app.TwilightManager.getLastKnownLocationForProvider(v8, v3);
        v1 = result;
        if (v1 == null) goto L_0078;
        if (v0 == null) goto L_0078;
        // virtual: android.location.Location.getTime -> long
        result = android.location.Location.getTime(v1);
        v3 = result;
        // virtual: android.location.Location.getTime -> long
        result = android.location.Location.getTime(v0);
        v5 = result;
        v7 = cmp-long(v3, v5);
        if (v7 <= 0) goto L_0074;
        v3 = v1;
        goto L_0076;
        v3 = v0;
        return v3;
        if (v1 == null) goto L_0080;
        v3 = v1;
        goto L_0082;
        v3 = v0;
        return v3;
    }

    private android.location.Location getLastKnownLocationForProvider(java.lang.String p0) {
        v3 = this;
        v4 = p0;
        v0 = v3.mLocationManager; // android.location.LocationManager
        // virtual: android.location.LocationManager.isProviderEnabled -> boolean
        result = android.location.LocationManager.isProviderEnabled(v0, v4);
        v0 = result;
        if (v0 == null) goto L_0026;
        v0 = v3.mLocationManager; // android.location.LocationManager
        // virtual: android.location.LocationManager.getLastKnownLocation -> android.location.Location
        result = android.location.LocationManager.getLastKnownLocation(v0, v4);
        v0 = result;
        return v0;
        goto L_003c;
        v0 = exception;
        v1 = "TwilightManager";
        v2 = "Failed to get last known location";
        // static: android.util.Log.d -> int
        result = android.util.Log.d(v1, v2, v0);
        v0 = 0;
        return v0;
    }

    private boolean isStateValid() {
        v5 = this;
        v0 = v5.mTwilightState; // androidx.appcompat.app.TwilightManager$TwilightState
        v0 = v0.nextUpdate; // long
        // static: java.lang.System.currentTimeMillis -> long
        result = java.lang.System.currentTimeMillis();
        v2 = result;
        v4 = cmp-long(v0, v2);
        if (v4 <= 0) goto L_0020;
        v0 = 1;
        goto L_0022;
        v0 = 0;
        return v0;
    }

    static void setInstance(androidx.appcompat.app.TwilightManager p0) {
        v0 = p0;
        androidx.appcompat.app.TwilightManager.sInstance = v0; // static androidx.appcompat.app.TwilightManager
        return;
    }

    private void updateState(android.location.Location p0) {
        v22 = this;
        v23 = p0;
        v0 = v22;
        v1 = v0.mTwilightState; // androidx.appcompat.app.TwilightManager$TwilightState
        // static: java.lang.System.currentTimeMillis -> long
        result = java.lang.System.currentTimeMillis();
        v9 = result;
        // static: androidx.appcompat.app.TwilightCalculator.getInstance -> androidx.appcompat.app.TwilightCalculator
        result = androidx.appcompat.app.TwilightCalculator.getInstance();
        v11 = result;
        v12 = 86400000L;
        v3 = v9 - v12;
        result = android.location.Location.getLatitude(v23); // double
        v5 = result;
        result = android.location.Location.getLongitude(v23); // double
        v7 = result;
        v2 = v11;
        androidx.appcompat.app.TwilightCalculator.calculateTwilight(v2, v3, v4, v5, v6, v7, v8);
        v14 = v11.sunset; // long
        result = android.location.Location.getLatitude(v23); // double
        v5 = result;
        result = android.location.Location.getLongitude(v23); // double
        v7 = result;
        v3 = v9;
        androidx.appcompat.app.TwilightCalculator.calculateTwilight(v2, v3, v4, v5, v6, v7, v8);
        v2 = v11.state; // int
        v3 = 1;
        if (v2 != v3) goto L_006a;
        goto L_006c;
        v3 = 0;
        v7 = v3;
        v5 = v11.sunrise; // long
        v3 = v11.sunset; // long
        v12 += v9;
        result = android.location.Location.getLatitude(v23); // double
        v16 = result;
        result = android.location.Location.getLongitude(v23); // double
        v18 = result;
        v2 = v11;
        v4 = v1;
        v14 = v3;
        v3 = v12;
        v12 = v5;
        v5 = v0;
        v0 = v7;
        v7 = v0;
        androidx.appcompat.app.TwilightCalculator.calculateTwilight(v2, v3, v4, v5, v6, v7, v8);
        v2 = v11.sunrise; // long
        v4 = 0L;
        v6 = -1L;
        v8 = cmp-long(v12, v6);
        if (v8 == null) goto L_00e6;
        v8 = cmp-long(v14, v6);
        if (v8 != null) goto L_00c2;
        goto L_00e6;
        v6 = cmp-long(v9, v14);
        if (v6 <= 0) goto L_00ce;
        v4 += v2;
        goto L_00dc;
        v6 = cmp-long(v9, v12);
        if (v6 <= 0) goto L_00da;
        v4 += v14;
        goto L_00dc;
        v4 += v12;
        v6 = 60000L;
        v4 += v6;
        goto L_00f0;
        v6 = 43200000L;
        v4 = v9 + v6;
        v1.isNight = v0; // boolean
        v6 = v0;
        v1.yesterdaySunset = v6; // long
        v1.todaySunrise = v12; // long
        v1.todaySunset = v14; // long
        v1.tomorrowSunrise = v2; // long
        v1.nextUpdate = v4; // long
        return;
    }

     androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior getBehavior() {
        v5 = this;
        v0 = v5.mTwilightState; // androidx.appcompat.app.TwilightManager$TwilightState
        // direct: androidx.appcompat.app.TwilightManager.isStateValid -> boolean
        result = androidx.appcompat.app.TwilightManager.isStateValid(v5);
        v1 = result;
        if (v1 == null) goto L_001a;
        v1 = v0.isNight; // boolean
        return v1;
        // direct: androidx.appcompat.app.TwilightManager.getLastKnownLocation -> android.location.Location
        result = androidx.appcompat.app.TwilightManager.getLastKnownLocation(v5);
        v1 = result;
        if (v1 == null) goto L_0032;
        androidx.appcompat.app.TwilightManager.updateState(v5, v1);
        v2 = v0.isNight; // boolean
        return v2;
        v2 = "TwilightManager";
        v3 = "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.";
        // static: android.util.Log.i -> int
        result = android.util.Log.i(v2, v3);
        // static: java.util.Calendar.getInstance -> java.util.Calendar
        result = java.util.Calendar.getInstance();
        v2 = result;
        v3 = 11;
        // virtual: java.util.Calendar.get -> int
        result = java.util.Calendar.get(v2, v3);
        v3 = result;
        v4 = 6;
        if (v3 < v4) goto L_006c;
        v4 = 22;
        if (v3 < v4) goto L_0068;
        goto L_006c;
        v4 = 0;
        goto L_006e;
        v4 = 1;
        return v4;
    }

}
