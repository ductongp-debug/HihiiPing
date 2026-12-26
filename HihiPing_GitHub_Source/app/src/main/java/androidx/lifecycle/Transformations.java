package androidx.lifecycle;

// Decompiled from: Landroidx/lifecycle/Transformations;
public class Transformations {


    private void Transformations() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static androidx.lifecycle.LiveData map(androidx.lifecycle.LiveData p0, androidx.arch.core.util.Function p1) {
        v2 = p0;
        v3 = p1;
        v0 = new androidx.lifecycle.MediatorLiveData();
        v0 = /* new androidx.lifecycle.MediatorLiveData(); */ androidx.lifecycle.MediatorLiveData.<init>(v0);
        v1 = new androidx.lifecycle.Transformations$1();
        v1 = /* new androidx.lifecycle.Transformations$1(v0, v3); */ androidx.lifecycle.Transformations$1.<init>(v1, v0, v3);
        androidx.lifecycle.MediatorLiveData.addSource(v0, v2, v1);
        return v0;
    }

    public static androidx.lifecycle.LiveData switchMap(androidx.lifecycle.LiveData p0, androidx.arch.core.util.Function p1) {
        v2 = p0;
        v3 = p1;
        v0 = new androidx.lifecycle.MediatorLiveData();
        v0 = /* new androidx.lifecycle.MediatorLiveData(); */ androidx.lifecycle.MediatorLiveData.<init>(v0);
        v1 = new androidx.lifecycle.Transformations$2();
        v1 = /* new androidx.lifecycle.Transformations$2(v3, v0); */ androidx.lifecycle.Transformations$2.<init>(v1, v3, v0);
        androidx.lifecycle.MediatorLiveData.addSource(v0, v2, v1);
        return v0;
    }

}
