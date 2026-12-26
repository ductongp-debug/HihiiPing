package androidx.fragment.app;

// Decompiled from: Landroidx/fragment/app/FragmentManager;
public abstract class FragmentManager {

    // --- Static Fields ---
    public static final int POP_BACK_STACK_INCLUSIVE;

    public void FragmentManager() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static void enableDebugLogging(boolean p0) {
        v0 = p0;
        androidx.fragment.app.FragmentManagerImpl.DEBUG = v0; // static boolean
        return;
    }

    public abstract void method_26453();

    public abstract void method_26454();

    public abstract void method_26455();

    public abstract void method_26457();

    public abstract void method_26458();

    public abstract void method_26459();

    public abstract void method_26460();

    public abstract void method_26461();

    public abstract void method_26462();

    public abstract void method_26463();

    public abstract void method_26464();

    public abstract void method_26465();

    public abstract void method_26466();

    public void method_26467() {
        v1 = this;
        // virtual: androidx.fragment.app.FragmentManager.beginTransaction -> androidx.fragment.app.FragmentTransaction
        result = androidx.fragment.app.FragmentManager.beginTransaction(v1);
        v0 = result;
        return v0;
    }

    public abstract void method_26468();

    public abstract void method_26469();

    public abstract void method_26470();

    public abstract void method_26471();

    public abstract void method_26472();

    public abstract void method_26473();

    public abstract void method_26474();

    public abstract void method_26475();

    public abstract void method_26476();

    public abstract void method_26477();

    public abstract void method_26478();

}
