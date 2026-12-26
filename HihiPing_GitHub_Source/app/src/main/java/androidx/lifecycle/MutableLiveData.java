package androidx.lifecycle;

// Decompiled from: Landroidx/lifecycle/MutableLiveData;
public class MutableLiveData extends androidx.lifecycle.LiveData {


    public void MutableLiveData() {
        v0 = this;
        v0 = /* new androidx.lifecycle.LiveData(); */ androidx.lifecycle.LiveData.<init>(v0);
        return;
    }

    public void method_27801() {
        v0 = this;
        v1 = v6;
        androidx.lifecycle.LiveData.postValue(v0, v1);
        return;
    }

    public void method_27803() {
        v0 = this;
        v1 = v6;
        androidx.lifecycle.LiveData.setValue(v0, v1);
        return;
    }

}
