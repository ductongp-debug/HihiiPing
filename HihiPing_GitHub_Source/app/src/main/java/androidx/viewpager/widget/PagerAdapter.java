package androidx.viewpager.widget;

// Decompiled from: Landroidx/viewpager/widget/PagerAdapter;
public abstract class PagerAdapter {

    // --- Static Fields ---
    public static final int POSITION_NONE;
    public static final int POSITION_UNCHANGED;

    // --- Instance Fields ---
    private final android.database.DataSetObservable mObservable;
    private android.database.DataSetObserver mViewPagerObserver;

    public void PagerAdapter() {
        v1 = this;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = new android.database.DataSetObservable();
        v0 = /* new android.database.DataSetObservable(); */ android.database.DataSetObservable.<init>(v0);
        v1.mObservable = v0; // android.database.DataSetObservable
        return;
    }

    public void method_36339() {
        v2 = this;
        v3 = v10;
        v4 = v11;
        v5 = v12;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Required method destroyItem was not overridden";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
    }

    public void method_36340() {
        v0 = this;
        v1 = v8;
        v2 = v9;
        v3 = v10;
        androidx.viewpager.widget.PagerAdapter.destroyItem(v0, v1, v2, v3);
        return;
    }

    public void method_36341() {
        v0 = this;
        v1 = v6;
        return;
    }

    public void method_36342() {
        v0 = this;
        v1 = v6;
        androidx.viewpager.widget.PagerAdapter.finishUpdate(v0, v1);
        return;
    }

    public abstract void method_36343();

    public void method_36344() {
        v1 = this;
        v2 = v7;
        v0 = -1;
        return v0;
    }

    public void method_36345() {
        v1 = this;
        v2 = v7;
        v0 = 0;
        return v0;
    }

    public void method_36346() {
        v1 = this;
        v2 = v7;
        v0 = 1.0f; // 0x3f800000
        return v0;
    }

    public void method_36347() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = new java.lang.UnsupportedOperationException();
        v1 = "Required method instantiateItem was not overridden";
        v0 = /* new java.lang.UnsupportedOperationException(v1); */ java.lang.UnsupportedOperationException.<init>(v0, v1);
        throw v0;
    }

    public void method_36348() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        // virtual: androidx.viewpager.widget.PagerAdapter.instantiateItem -> java.lang.Object
        result = androidx.viewpager.widget.PagerAdapter.instantiateItem(v1, v2, v3);
        v0 = result;
        return v0;
    }

    public abstract void method_36349();

    public void method_36350() {
        v1 = this;
        synchronized (v1) {
        v0 = v1.mViewPagerObserver; // android.database.DataSetObserver
        if (v0 == null) goto L_0014;
        android.database.DataSetObserver.onChanged(v0);
        } // end synchronized v1
        v0 = v1.mObservable; // android.database.DataSetObservable
        android.database.DataSetObservable.notifyChanged(v0);
        return;
        v0 = exception;
        } // end synchronized v1
        throw v0;
    }

    public void method_36351() {
        v1 = this;
        v2 = v7;
        v0 = v1.mObservable; // android.database.DataSetObservable
        android.database.DataSetObservable.registerObserver(v0, v2);
        return;
    }

    public void method_36352() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        return;
    }

    public void method_36353() {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public void method_36354() {
        v0 = this;
        v1 = v8;
        v2 = v9;
        v3 = v10;
        return;
    }

    public void method_36355() {
        v0 = this;
        v1 = v8;
        v2 = v9;
        v3 = v10;
        androidx.viewpager.widget.PagerAdapter.setPrimaryItem(v0, v1, v2, v3);
        return;
    }

     void method_36356() {
        v1 = this;
        v2 = v7;
        synchronized (v1) {
        v1.mViewPagerObserver = v2; // android.database.DataSetObserver
        } // end synchronized v1
        return;
        v0 = exception;
        } // end synchronized v1
        throw v0;
    }

    public void method_36357() {
        v0 = this;
        v1 = v6;
        return;
    }

    public void method_36358() {
        v0 = this;
        v1 = v6;
        androidx.viewpager.widget.PagerAdapter.startUpdate(v0, v1);
        return;
    }

    public void method_36359() {
        v1 = this;
        v2 = v7;
        v0 = v1.mObservable; // android.database.DataSetObservable
        android.database.DataSetObservable.unregisterObserver(v0, v2);
        return;
    }

}
