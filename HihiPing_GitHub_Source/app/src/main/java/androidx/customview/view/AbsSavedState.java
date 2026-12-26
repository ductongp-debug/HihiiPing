package androidx.customview.view;

// Decompiled from: Landroidx/customview/view/AbsSavedState;
public abstract class AbsSavedState implements android.os.Parcelable {

    // --- Static Fields ---
    public static final android.os.Parcelable$Creator CREATOR;
    public static final androidx.customview.view.AbsSavedState EMPTY_STATE;

    // --- Instance Fields ---
    private final android.os.Parcelable mSuperState;

    static {
        v0 = new androidx.customview.view.AbsSavedState$1();
        v0 = /* new androidx.customview.view.AbsSavedState$1(); */ androidx.customview.view.AbsSavedState$1.<init>(v0);
        androidx.customview.view.AbsSavedState.EMPTY_STATE = v0; // static androidx.customview.view.AbsSavedState
        v0 = new androidx.customview.view.AbsSavedState$2();
        v0 = /* new androidx.customview.view.AbsSavedState$2(); */ androidx.customview.view.AbsSavedState$2.<init>(v0);
        androidx.customview.view.AbsSavedState.CREATOR = v0; // static android.os.Parcelable$Creator
        return;
    }

    private void AbsSavedState() {
        v1 = this;
        v1 = /* new java.lang.Object(); */ java.lang.Object.<init>(v1);
        v0 = 0;
        v1.mSuperState = v0; // android.os.Parcelable
        return;
    }

    protected void AbsSavedState(android.os.Parcel p0) {
        v1 = this;
        v2 = p0;
        v0 = 0;
        v1 = /* new androidx.customview.view.AbsSavedState(v2, v0); */ androidx.customview.view.AbsSavedState.<init>(v1, v2, v0);
        return;
    }

    protected void AbsSavedState(android.os.Parcel p0, java.lang.ClassLoader p1) {
        v2 = this;
        v3 = p0;
        v4 = p1;
        v2 = /* new java.lang.Object(); */ java.lang.Object.<init>(v2);
        // virtual: android.os.Parcel.readParcelable -> android.os.Parcelable
        result = android.os.Parcel.readParcelable(v3, v4);
        v0 = result;
        if (v0 == null) goto L_0022;
        v1 = v0;
        goto L_0026;
        v1 = androidx.customview.view.AbsSavedState.EMPTY_STATE; // static androidx.customview.view.AbsSavedState
        v2.mSuperState = v1; // android.os.Parcelable
        return;
    }

    protected void AbsSavedState(android.os.Parcelable p0) {
        v2 = this;
        v3 = p0;
        v2 = /* new java.lang.Object(); */ java.lang.Object.<init>(v2);
        if (v3 == null) goto L_0026;
        v0 = androidx.customview.view.AbsSavedState.EMPTY_STATE; // static androidx.customview.view.AbsSavedState
        if (v3 == v0) goto L_001e;
        v0 = v3;
        goto L_0020;
        v0 = 0;
        v2.mSuperState = v0; // android.os.Parcelable
        return;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "superState must not be null";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

     void AbsSavedState(androidx.customview.view.AbsSavedState$1 p0) {
        v0 = this;
        v1 = p0;
        v0 = /* new androidx.customview.view.AbsSavedState(); */ androidx.customview.view.AbsSavedState.<init>(v0);
        return;
    }

    public void method_24603() {
        v1 = this;
        v0 = 0;
        return v0;
    }

    public final void method_24604() {
        v1 = this;
        v0 = v1.mSuperState; // android.os.Parcelable
        return v0;
    }

    public void method_24605() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = v1.mSuperState; // android.os.Parcelable
        android.os.Parcel.writeParcelable(v2, v0, v3);
        return;
    }

}

// --- Inner/Anonymous class: AbsSavedState$1 ---
// Decompiled from: Landroidx/customview/view/AbsSavedState$1;
final class AbsSavedState$1 extends androidx.customview.view.AbsSavedState {


     void 1() {
        v1 = this;
        v0 = 0;
        v1 = /* new androidx.customview.view.AbsSavedState(v0); */ androidx.customview.view.AbsSavedState.<init>(v1, v0);
        return;
    }

}

// --- Inner/Anonymous class: AbsSavedState$2 ---
// Decompiled from: Landroidx/customview/view/AbsSavedState$2;
final class AbsSavedState$2 implements android.os.Parcelable$ClassLoaderCreator {


     void 2() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public void method_24579() {
        v1 = this;
        v2 = v7;
        v0 = 0;
        // virtual: androidx.customview.view.AbsSavedState$2.createFromParcel -> androidx.customview.view.AbsSavedState
        result = androidx.customview.view.AbsSavedState$2.createFromParcel(v1, v2, v0);
        v0 = result;
        return v0;
    }

    public void method_24580() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        // virtual: android.os.Parcel.readParcelable -> android.os.Parcelable
        result = android.os.Parcel.readParcelable(v4, v5);
        v0 = result;
        if (v0 != null) goto L_001e;
        v1 = androidx.customview.view.AbsSavedState.EMPTY_STATE; // static androidx.customview.view.AbsSavedState
        return v1;
        v1 = new java.lang.IllegalStateException();
        v2 = "superState must be null";
        v1 = /* new java.lang.IllegalStateException(v2); */ java.lang.IllegalStateException.<init>(v1, v2);
        throw v1;
    }

    public void method_24581() {
        v0 = this;
        v1 = v6;
        // virtual: androidx.customview.view.AbsSavedState$2.createFromParcel -> androidx.customview.view.AbsSavedState
        result = androidx.customview.view.AbsSavedState$2.createFromParcel(v0, v1);
        v1 = result;
        return v1;
    }

    public void method_24582() {
        v0 = this;
        v1 = v7;
        v2 = v8;
        // virtual: androidx.customview.view.AbsSavedState$2.createFromParcel -> androidx.customview.view.AbsSavedState
        result = androidx.customview.view.AbsSavedState$2.createFromParcel(v0, v1, v2);
        v1 = result;
        return v1;
    }

    public void method_24583() {
        v1 = this;
        v2 = v7;
        v0 = new androidx.customview.view.AbsSavedState[v2];
        return v0;
    }

    public void method_24584() {
        v0 = this;
        v1 = v6;
        // virtual: androidx.customview.view.AbsSavedState$2.newArray -> androidx.customview.view.AbsSavedState[]
        result = androidx.customview.view.AbsSavedState$2.newArray(v0, v1);
        v1 = result;
        return v1;
    }

}
