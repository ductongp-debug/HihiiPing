package androidx.appcompat.view;

// Decompiled from: Landroidx/appcompat/view/ViewPropertyAnimatorCompatSet;
public class ViewPropertyAnimatorCompatSet {


    // --- Instance Fields ---
    final java.util.ArrayList mAnimators;
    private long mDuration;
    private android.view.animation.Interpolator mInterpolator;
    private boolean mIsStarted;
     androidx.core.view.ViewPropertyAnimatorListener mListener;
    private final androidx.core.view.ViewPropertyAnimatorListenerAdapter mProxyListener;

    public void ViewPropertyAnimatorCompatSet() {
        v2 = this;
        v2 = /* new java.lang.Object(); */ java.lang.Object.<init>(v2);
        v0 = -1L;
        v2.mDuration = v0; // long
        v0 = new androidx.appcompat.view.ViewPropertyAnimatorCompatSet$1();
        v0 = /* new androidx.appcompat.view.ViewPropertyAnimatorCompatSet$1(v2); */ androidx.appcompat.view.ViewPropertyAnimatorCompatSet$1.<init>(v0, v2);
        v2.mProxyListener = v0; // androidx.core.view.ViewPropertyAnimatorListenerAdapter
        v0 = new java.util.ArrayList();
        v0 = /* new java.util.ArrayList(); */ java.util.ArrayList.<init>(v0);
        v2.mAnimators = v0; // java.util.ArrayList
        return;
    }

    public void abortCreation(java.lang.Object p0) {
        v2 = this;
        v0 = v2.mIsStarted; // boolean
        if (v0 != null) goto L_000e;
        return;
        v0 = v2.mAnimators; // java.util.ArrayList
        // virtual: java.util.ArrayList.iterator -> java.util.Iterator
        result = java.util.ArrayList.iterator(v0);
        v0 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v0);
        v1 = result;
        if (v1 == null) goto L_003a;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v0);
        v1 = result;
        v1 = (androidx.core.view.ViewPropertyAnimatorCompat) v0;
        androidx.core.view.ViewPropertyAnimatorCompat.cancel(v1);
        goto L_001a;
        v0 = 0;
        v2.mIsStarted = v0; // boolean
        return;
    }

     boolean addFontFromAssetManager(android.content.Context p0, java.lang.Object p1, java.lang.String p2, int p3, int p4, int p5, android.graphics.fonts.FontVariationAxis[] p6) {
        v1 = this;
        v0 = 0;
        v1.mIsStarted = v0; // boolean
        return;
    }

    public boolean addFontFromBuffer(java.lang.Object p0, java.nio.ByteBuffer p1, int p2, int p3, int p4) {
        v1 = this;
        v2 = p0;
        v0 = v1.mIsStarted; // boolean
        if (v0 != null) goto L_001a;
        v0 = v1.mAnimators; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v2);
        return v1;
    }

    public android.graphics.Typeface createFromFamiliesWithDefault(java.lang.Object p0) {
        v2 = this;
        v3 = p0;
        v4 = v10;
        v0 = v2.mAnimators; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v3);
        // virtual: androidx.core.view.ViewPropertyAnimatorCompat.getDuration -> long
        result = androidx.core.view.ViewPropertyAnimatorCompat.getDuration(v3);
        v0 = result;
        // virtual: androidx.core.view.ViewPropertyAnimatorCompat.setStartDelay -> androidx.core.view.ViewPropertyAnimatorCompat
        result = androidx.core.view.ViewPropertyAnimatorCompat.setStartDelay(v4, v0, v1);
        v0 = v2.mAnimators; // java.util.ArrayList
        // virtual: java.util.ArrayList.add -> boolean
        result = java.util.ArrayList.add(v0, v4);
        return v2;
    }

    public android.graphics.Typeface createFromFontFamilyFilesResourceEntry(android.content.Context p0, androidx.core.content.res.FontResourcesParserCompat$FontFamilyFilesResourceEntry p1, android.content.res.Resources p2, int p3) {
        v1 = this;
        v2 = v0;
        v0 = v1.mIsStarted; // boolean
        if (v0 != null) goto L_0014;
        v1.mDuration = v2; // long
        return v1;
    }

    public android.graphics.Typeface createFromFontInfo(android.content.Context p0, android.os.CancellationSignal p1, androidx.core.provider.FontsContractCompat$FontInfo[] p2, int p3) {
        v1 = this;
        v2 = p0;
        v0 = v1.mIsStarted; // boolean
        if (v0 != null) goto L_0014;
        v1.mInterpolator = v2; // android.view.animation.Interpolator
        return v1;
    }

    public android.graphics.Typeface createFromResourcesFontFile(android.content.Context p0, android.content.res.Resources p1, int p2, java.lang.String p3, int p4) {
        v1 = this;
        v2 = p0;
        v0 = v1.mIsStarted; // boolean
        if (v0 != null) goto L_0014;
        v1.mListener = v2; // androidx.core.view.ViewPropertyAnimatorListener
        return v1;
    }

    public androidx.core.provider.FontsContractCompat$FontInfo findBestInfo(androidx.core.provider.FontsContractCompat$FontInfo[] p0, int p1) {
        v7 = this;
        v0 = v7.mIsStarted; // boolean
        if (v0 == null) goto L_000e;
        return;
        v0 = v7.mAnimators; // java.util.ArrayList
        // virtual: java.util.ArrayList.iterator -> java.util.Iterator
        result = java.util.ArrayList.iterator(v0);
        v0 = result;
        // interface: java.util.Iterator.hasNext -> boolean
        result = java.util.Iterator.hasNext(v0);
        v1 = result;
        if (v1 == null) goto L_0070;
        // interface: java.util.Iterator.next -> java.lang.Object
        result = java.util.Iterator.next(v0);
        v1 = result;
        v1 = (androidx.core.view.ViewPropertyAnimatorCompat) v0;
        v2 = v7.mDuration; // long
        v4 = 0L;
        v6 = cmp-long(v2, v4);
        if (v6 < 0) goto L_0048;
        // virtual: androidx.core.view.ViewPropertyAnimatorCompat.setDuration -> androidx.core.view.ViewPropertyAnimatorCompat
        result = androidx.core.view.ViewPropertyAnimatorCompat.setDuration(v1, v2, v3);
        v2 = v7.mInterpolator; // android.view.animation.Interpolator
        if (v2 == null) goto L_0056;
        // virtual: androidx.core.view.ViewPropertyAnimatorCompat.setInterpolator -> androidx.core.view.ViewPropertyAnimatorCompat
        result = androidx.core.view.ViewPropertyAnimatorCompat.setInterpolator(v1, v2);
        v2 = v7.mListener; // androidx.core.view.ViewPropertyAnimatorListener
        if (v2 == null) goto L_0068;
        v2 = v7.mProxyListener; // androidx.core.view.ViewPropertyAnimatorListenerAdapter
        // virtual: androidx.core.view.ViewPropertyAnimatorCompat.setListener -> androidx.core.view.ViewPropertyAnimatorCompat
        result = androidx.core.view.ViewPropertyAnimatorCompat.setListener(v1, v2);
        androidx.core.view.ViewPropertyAnimatorCompat.start(v1);
        goto L_001a;
        v0 = 1;
        v7.mIsStarted = v0; // boolean
        return;
    }

}
