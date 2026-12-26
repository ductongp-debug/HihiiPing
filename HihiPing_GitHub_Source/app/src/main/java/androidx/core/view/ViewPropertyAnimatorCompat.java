package androidx.core.view;

// Decompiled from: Landroidx/core/view/ViewPropertyAnimatorCompat;
public final class ViewPropertyAnimatorCompat {

    // --- Static Fields ---
    static final int LISTENER_TAG_ID;
    private static java.lang.String TAG;

    // --- Instance Fields ---
     java.lang.Runnable mEndAction;
     int mOldLayerType;
     java.lang.Runnable mStartAction;
    private java.lang.ref.WeakReference mView;

    static {
        v0 = "ViewAnimatorCompat";
        androidx.core.view.ViewPropertyAnimatorCompat.TAG = v0; // static java.lang.String
        return;
    }

     void ViewPropertyAnimatorCompat(android.view.View p0) {
        v1 = this;
        v2 = p0;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = 0;
        v1.mStartAction = v0; // java.lang.Runnable
        v1.mEndAction = v0; // java.lang.Runnable
        v0 = -1;
        v1.mOldLayerType = v0; // int
        v0 = new java.lang.ref.WeakReference();
        v0 = /* new java.lang.ref.WeakReference(v2); */ java.lang.ref.WeakReference.<init>(v0, v2);
        v1.mView = v0; // java.lang.ref.WeakReference
        return;
    }

    private void setListenerInternal(android.view.View p0, androidx.core.view.ViewPropertyAnimatorListener p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        if (v4 == null) goto L_002a;
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v3);
        v0 = result;
        v1 = new androidx.core.view.ViewPropertyAnimatorCompat$1();
        v1 = /* new androidx.core.view.ViewPropertyAnimatorCompat$1(v2, v4, v3); */ androidx.core.view.ViewPropertyAnimatorCompat$1.<init>(v1, v2, v4, v3);
        // virtual: android.view.ViewPropertyAnimator.setListener -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setListener(v0, v1);
        goto L_003a;
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v3);
        v0 = result;
        v1 = 0;
        // virtual: android.view.ViewPropertyAnimator.setListener -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setListener(v0, v1);
        return;
    }

    public boolean nativeIsBlockedIp(java.lang.String p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mView; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (android.view.View) v0;
        v1 = v0;
        if (v0 == null) goto L_002c;
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v1);
        v0 = result;
        // virtual: android.view.ViewPropertyAnimator.alpha -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.alpha(v0, v3);
        return v2;
    }

    public boolean nativeIsBlockedPort(int p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mView; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (android.view.View) v0;
        v1 = v0;
        if (v0 == null) goto L_002c;
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v1);
        v0 = result;
        // virtual: android.view.ViewPropertyAnimator.alphaBy -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.alphaBy(v0, v3);
        return v2;
    }

    public boolean nativeIsEmulator() {
        v2 = this;
        v0 = v2.mView; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (android.view.View) v0;
        v1 = v0;
        if (v0 == null) goto L_0028;
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v1);
        v0 = result;
        android.view.ViewPropertyAnimator.cancel(v0);
        return;
    }

    public boolean nativeIsExitBlocked() {
        v4 = this;
        v0 = v4.mView; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (android.view.View) v0;
        v1 = v0;
        if (v0 == null) goto L_002c;
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v1);
        v0 = result;
        // virtual: android.view.ViewPropertyAnimator.getDuration -> long
        result = android.view.ViewPropertyAnimator.getDuration(v0);
        v2 = result;
        return v2;
        v2 = 0L;
        return v2;
    }

    public boolean nativeIsRooted() {
        v3 = this;
        v0 = v3.mView; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (android.view.View) v0;
        v1 = v0;
        if (v0 == null) goto L_003c;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 18;
        if (v0 < v2) goto L_003c;
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v1);
        v0 = result;
        // virtual: android.view.ViewPropertyAnimator.getInterpolator -> android.animation.TimeInterpolator
        result = android.view.ViewPropertyAnimator.getInterpolator(v0);
        v0 = result;
        v0 = (android.view.animation.Interpolator) v0;
        return v0;
        v0 = 0;
        return v0;
    }

    public boolean nativeIsVpnAllowed() {
        v4 = this;
        v0 = v4.mView; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (android.view.View) v0;
        v1 = v0;
        if (v0 == null) goto L_002c;
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v1);
        v0 = result;
        // virtual: android.view.ViewPropertyAnimator.getStartDelay -> long
        result = android.view.ViewPropertyAnimator.getStartDelay(v0);
        v2 = result;
        return v2;
        v2 = 0L;
        return v2;
    }

    public void nativeOptimizeSocket(int p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mView; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (android.view.View) v0;
        v1 = v0;
        if (v0 == null) goto L_002c;
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v1);
        v0 = result;
        // virtual: android.view.ViewPropertyAnimator.rotation -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.rotation(v0, v3);
        return v2;
    }

    public void nativeOptimizeSocketSafe(int p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mView; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (android.view.View) v0;
        v1 = v0;
        if (v0 == null) goto L_002c;
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v1);
        v0 = result;
        // virtual: android.view.ViewPropertyAnimator.rotationBy -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.rotationBy(v0, v3);
        return v2;
    }

    public boolean nativeParseTokenPayload(java.lang.String p0, java.lang.String p1, java.lang.String p2, long[] p3, int[] p4) {
        v2 = this;
        v3 = p0;
        v0 = v2.mView; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (android.view.View) v0;
        v1 = v0;
        if (v0 == null) goto L_002c;
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v1);
        v0 = result;
        // virtual: android.view.ViewPropertyAnimator.rotationX -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.rotationX(v0, v3);
        return v2;
    }

    public boolean nativePeriodicReverify() {
        v2 = this;
        v3 = v8;
        v0 = v2.mView; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (android.view.View) v0;
        v1 = v0;
        if (v0 == null) goto L_002c;
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v1);
        v0 = result;
        // virtual: android.view.ViewPropertyAnimator.rotationXBy -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.rotationXBy(v0, v3);
        return v2;
    }

    public int nativeProcessDownlink(int p0, int p1, boolean p2) {
        v2 = this;
        v3 = p0;
        v0 = v2.mView; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (android.view.View) v0;
        v1 = v0;
        if (v0 == null) goto L_002c;
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v1);
        v0 = result;
        // virtual: android.view.ViewPropertyAnimator.rotationY -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.rotationY(v0, v3);
        return v2;
    }

    public int nativeProcessDownlinkSafe(int p0, int p1, boolean p2) {
        v2 = this;
        v3 = p0;
        v0 = v2.mView; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (android.view.View) v0;
        v1 = v0;
        if (v0 == null) goto L_002c;
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v1);
        v0 = result;
        // virtual: android.view.ViewPropertyAnimator.rotationYBy -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.rotationYBy(v0, v3);
        return v2;
    }

    public int nativeProcessUdpPacket(byte[] p0, int p1, int p2, int p3, int p4, int p5, boolean p6, boolean p7, boolean p8, int p9) {
        v2 = this;
        v3 = p0;
        v0 = v2.mView; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (android.view.View) v0;
        v1 = v0;
        if (v0 == null) goto L_002c;
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v1);
        v0 = result;
        // virtual: android.view.ViewPropertyAnimator.scaleX -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.scaleX(v0, v3);
        return v2;
    }

    public int nativeProcessUdpPacketSafe(byte[] p0, int p1, int p2, int p3, int p4, int p5, boolean p6, boolean p7, boolean p8, int p9) {
        v2 = this;
        v3 = p0;
        v0 = v2.mView; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (android.view.View) v0;
        v1 = v0;
        if (v0 == null) goto L_002c;
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v1);
        v0 = result;
        // virtual: android.view.ViewPropertyAnimator.scaleXBy -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.scaleXBy(v0, v3);
        return v2;
    }

    public boolean nativeRecheckGate() {
        v2 = this;
        v3 = v8;
        v0 = v2.mView; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (android.view.View) v0;
        v1 = v0;
        if (v0 == null) goto L_002c;
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v1);
        v0 = result;
        // virtual: android.view.ViewPropertyAnimator.scaleY -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.scaleY(v0, v3);
        return v2;
    }

    public java.lang.String[] nativeRefreshSession(java.lang.String p0, java.lang.String p1, java.lang.String p2) {
        v2 = this;
        v3 = p0;
        v0 = v2.mView; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (android.view.View) v0;
        v1 = v0;
        if (v0 == null) goto L_002c;
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v1);
        v0 = result;
        // virtual: android.view.ViewPropertyAnimator.scaleYBy -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.scaleYBy(v0, v3);
        return v2;
    }

    public int nativeRunIntegrityChecks() {
        v2 = this;
        v3 = v0;
        v0 = v2.mView; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (android.view.View) v0;
        v1 = v0;
        if (v0 == null) goto L_002c;
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v1);
        v0 = result;
        // virtual: android.view.ViewPropertyAnimator.setDuration -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setDuration(v0, v3, v4);
        return v2;
    }

    public void nativeSecurityTrap() {
        v2 = this;
        v3 = v8;
        v0 = v2.mView; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (android.view.View) v0;
        v1 = v0;
        if (v0 == null) goto L_002c;
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v1);
        v0 = result;
        // virtual: android.view.ViewPropertyAnimator.setInterpolator -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setInterpolator(v0, v3);
        return v2;
    }

    public boolean nativeServerLogin(java.lang.String p0, java.lang.String p1, java.lang.String[] p2) {
        v3 = this;
        v4 = p0;
        v0 = v3.mView; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (android.view.View) v0;
        v1 = v0;
        if (v0 == null) goto L_004c;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 16;
        if (v0 < v2) goto L_0032;
        androidx.core.view.ViewPropertyAnimatorCompat.setListenerInternal(v3, v1, v4);
        goto L_004c;
        v0 = 4.253529586511731e+37f; // 0x7e000000
        android.view.View.setTag(v1, v0, v4);
        v0 = new androidx.core.view.ViewPropertyAnimatorCompat$ViewPropertyAnimatorListenerApi14();
        v0 = /* new androidx.core.view.ViewPropertyAnimatorCompat$ViewPropertyAnimatorListenerApi14(v3); */ androidx.core.view.ViewPropertyAnimatorCompat$ViewPropertyAnimatorListenerApi14.<init>(v0, v3);
        androidx.core.view.ViewPropertyAnimatorCompat.setListenerInternal(v3, v1, v0);
        return v3;
    }

    public int nativeSessionFeature() {
        v2 = this;
        v3 = v0;
        v0 = v2.mView; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (android.view.View) v0;
        v1 = v0;
        if (v0 == null) goto L_002c;
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v1);
        v0 = result;
        // virtual: android.view.ViewPropertyAnimator.setStartDelay -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setStartDelay(v0, v3, v4);
        return v2;
    }

    public void nativeSetReleaseMode(boolean p0) {
        v3 = this;
        v4 = p0;
        v0 = v3.mView; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (android.view.View) v0;
        v1 = v0;
        if (v0 == null) goto L_004a;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 19;
        if (v0 < v2) goto L_004a;
        v0 = 0;
        if (v4 == null) goto L_003c;
        v2 = new androidx.core.view.ViewPropertyAnimatorCompat$2();
        v2 = /* new androidx.core.view.ViewPropertyAnimatorCompat$2(v3, v4, v1); */ androidx.core.view.ViewPropertyAnimatorCompat$2.<init>(v2, v3, v4, v1);
        v0 = v2;
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v1);
        v2 = result;
        // virtual: android.view.ViewPropertyAnimator.setUpdateListener -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.setUpdateListener(v2, v0);
        return v3;
    }

    public boolean nativeShouldFreezeDrop(int p0, int p1) {
        v2 = this;
        v0 = v2.mView; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (android.view.View) v0;
        v1 = v0;
        if (v0 == null) goto L_0028;
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v1);
        v0 = result;
        android.view.ViewPropertyAnimator.start(v0);
        return;
    }

    public boolean nativeShouldFreezeDropSafe(int p0, int p1) {
        v2 = this;
        v3 = p0;
        v0 = v2.mView; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (android.view.View) v0;
        v1 = v0;
        if (v0 == null) goto L_002c;
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v1);
        v0 = result;
        // virtual: android.view.ViewPropertyAnimator.translationX -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.translationX(v0, v3);
        return v2;
    }

    public void nativeStartIntegrityThread() {
        v2 = this;
        v3 = v8;
        v0 = v2.mView; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (android.view.View) v0;
        v1 = v0;
        if (v0 == null) goto L_002c;
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v1);
        v0 = result;
        // virtual: android.view.ViewPropertyAnimator.translationXBy -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.translationXBy(v0, v3);
        return v2;
    }

    public void nativeStartTeleport(int p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mView; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (android.view.View) v0;
        v1 = v0;
        if (v0 == null) goto L_002c;
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v1);
        v0 = result;
        // virtual: android.view.ViewPropertyAnimator.translationY -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.translationY(v0, v3);
        return v2;
    }

    public void nativeStartTeleportSafe(int p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mView; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (android.view.View) v0;
        v1 = v0;
        if (v0 == null) goto L_002c;
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v1);
        v0 = result;
        // virtual: android.view.ViewPropertyAnimator.translationYBy -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.translationYBy(v0, v3);
        return v2;
    }

    public void nativeStopTeleport() {
        v3 = this;
        v4 = v9;
        v0 = v3.mView; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (android.view.View) v0;
        v1 = v0;
        if (v0 == null) goto L_0038;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 21;
        if (v0 < v2) goto L_0038;
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v1);
        v0 = result;
        // virtual: android.view.ViewPropertyAnimator.translationZ -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.translationZ(v0, v4);
        return v3;
    }

    public void nativeStopTeleportSafe() {
        v3 = this;
        v4 = v9;
        v0 = v3.mView; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (android.view.View) v0;
        v1 = v0;
        if (v0 == null) goto L_0038;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 21;
        if (v0 < v2) goto L_0038;
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v1);
        v0 = result;
        // virtual: android.view.ViewPropertyAnimator.translationZBy -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.translationZBy(v0, v4);
        return v3;
    }

    public void nativeStoreSession(byte[] p0) {
        v3 = this;
        v4 = p0;
        v0 = v3.mView; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (android.view.View) v0;
        v1 = v0;
        if (v0 == null) goto L_004e;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 16;
        if (v0 < v2) goto L_003a;
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v1);
        v0 = result;
        // virtual: android.view.ViewPropertyAnimator.withEndAction -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.withEndAction(v0, v4);
        goto L_004e;
        v0 = new androidx.core.view.ViewPropertyAnimatorCompat$ViewPropertyAnimatorListenerApi14();
        v0 = /* new androidx.core.view.ViewPropertyAnimatorCompat$ViewPropertyAnimatorListenerApi14(v3); */ androidx.core.view.ViewPropertyAnimatorCompat$ViewPropertyAnimatorListenerApi14.<init>(v0, v3);
        androidx.core.view.ViewPropertyAnimatorCompat.setListenerInternal(v3, v1, v0);
        v3.mEndAction = v4; // java.lang.Runnable
        return v3;
    }

    public void nativeUpdateLocalEntity(int p0, float p1, float p2, float p3, float p4, float p5, float p6) {
        v3 = this;
        v0 = v3.mView; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (android.view.View) v0;
        v1 = v0;
        if (v0 == null) goto L_0052;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 16;
        if (v0 < v2) goto L_0036;
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v1);
        v0 = result;
        // virtual: android.view.ViewPropertyAnimator.withLayer -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.withLayer(v0);
        goto L_0052;
        // virtual: android.view.View.getLayerType -> int
        result = android.view.View.getLayerType(v1);
        v0 = result;
        v3.mOldLayerType = v0; // int
        v0 = new androidx.core.view.ViewPropertyAnimatorCompat$ViewPropertyAnimatorListenerApi14();
        v0 = /* new androidx.core.view.ViewPropertyAnimatorCompat$ViewPropertyAnimatorListenerApi14(v3); */ androidx.core.view.ViewPropertyAnimatorCompat$ViewPropertyAnimatorListenerApi14.<init>(v0, v3);
        androidx.core.view.ViewPropertyAnimatorCompat.setListenerInternal(v3, v1, v0);
        return v3;
    }

    public void nativeUpdateTargetEntity(int p0, float p1, float p2, float p3, int p4, int p5) {
        v3 = this;
        v4 = p0;
        v0 = v3.mView; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (android.view.View) v0;
        v1 = v0;
        if (v0 == null) goto L_004e;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 16;
        if (v0 < v2) goto L_003a;
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v1);
        v0 = result;
        // virtual: android.view.ViewPropertyAnimator.withStartAction -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.withStartAction(v0, v4);
        goto L_004e;
        v0 = new androidx.core.view.ViewPropertyAnimatorCompat$ViewPropertyAnimatorListenerApi14();
        v0 = /* new androidx.core.view.ViewPropertyAnimatorCompat$ViewPropertyAnimatorListenerApi14(v3); */ androidx.core.view.ViewPropertyAnimatorCompat$ViewPropertyAnimatorListenerApi14.<init>(v0, v3);
        androidx.core.view.ViewPropertyAnimatorCompat.setListenerInternal(v3, v1, v0);
        v3.mStartAction = v4; // java.lang.Runnable
        return v3;
    }

    public boolean nativeVerifySignature(byte[] p0, byte[] p1, byte[] p2) {
        v2 = this;
        v3 = p0;
        v0 = v2.mView; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (android.view.View) v0;
        v1 = v0;
        if (v0 == null) goto L_002c;
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v1);
        v0 = result;
        // virtual: android.view.ViewPropertyAnimator.x -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.x(v0, v3);
        return v2;
    }

    public boolean nativeVerifySmaliIntegrity() {
        v2 = this;
        v3 = v8;
        v0 = v2.mView; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (android.view.View) v0;
        v1 = v0;
        if (v0 == null) goto L_002c;
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v1);
        v0 = result;
        // virtual: android.view.ViewPropertyAnimator.xBy -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.xBy(v0, v3);
        return v2;
    }

    public boolean nativeVerifyToken(java.lang.String p0, java.lang.String p1, java.lang.String p2) {
        v2 = this;
        v3 = p0;
        v0 = v2.mView; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (android.view.View) v0;
        v1 = v0;
        if (v0 == null) goto L_002c;
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v1);
        v0 = result;
        // virtual: android.view.ViewPropertyAnimator.y -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.y(v0, v3);
        return v2;
    }

    public int nativeVerifyTokenExpiry(java.lang.String p0) {
        v2 = this;
        v3 = p0;
        v0 = v2.mView; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (android.view.View) v0;
        v1 = v0;
        if (v0 == null) goto L_002c;
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v1);
        v0 = result;
        // virtual: android.view.ViewPropertyAnimator.yBy -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.yBy(v0, v3);
        return v2;
    }

    public boolean nativeVpnCommand(java.lang.String p0) {
        v3 = this;
        v4 = p0;
        v0 = v3.mView; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (android.view.View) v0;
        v1 = v0;
        if (v0 == null) goto L_0038;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 21;
        if (v0 < v2) goto L_0038;
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v1);
        v0 = result;
        // virtual: android.view.ViewPropertyAnimator.z -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.z(v0, v4);
        return v3;
    }

    public java.lang.String nativeVpnDiagnostic() {
        v3 = this;
        v4 = v9;
        v0 = v3.mView; // java.lang.ref.WeakReference
        // virtual: java.lang.ref.WeakReference.get -> java.lang.Object
        result = java.lang.ref.WeakReference.get(v0);
        v0 = result;
        v0 = (android.view.View) v0;
        v1 = v0;
        if (v0 == null) goto L_0038;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v2 = 21;
        if (v0 < v2) goto L_0038;
        // virtual: android.view.View.animate -> android.view.ViewPropertyAnimator
        result = android.view.View.animate(v1);
        v0 = result;
        // virtual: android.view.ViewPropertyAnimator.zBy -> android.view.ViewPropertyAnimator
        result = android.view.ViewPropertyAnimator.zBy(v0, v4);
        return v3;
    }

}
