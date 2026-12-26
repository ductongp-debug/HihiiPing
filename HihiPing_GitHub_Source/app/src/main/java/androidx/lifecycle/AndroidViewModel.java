package androidx.lifecycle;

// Decompiled from: Landroidx/lifecycle/AndroidViewModel;
public class AndroidViewModel extends androidx.lifecycle.ViewModel {


    // --- Instance Fields ---
    private android.app.Application mApplication;

    public void AndroidViewModel(android.app.Application p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new androidx.lifecycle.ViewModel(); */ androidx.lifecycle.ViewModel.<init>(v0);
        v0.mApplication = v1; // android.app.Application
        return;
    }

    public void method_27529() {
        v1 = this;
        v0 = v1.mApplication; // android.app.Application
        return v0;
    }

}
