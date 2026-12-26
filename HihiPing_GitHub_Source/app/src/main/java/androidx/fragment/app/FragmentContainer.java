package androidx.fragment.app;

// Decompiled from: Landroidx/fragment/app/FragmentContainer;
public abstract class FragmentContainer {


    public void FragmentContainer() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public void method_26267() {
        v1 = this;
        v2 = v9;
        v3 = v10;
        v4 = v11;
        // static: androidx.fragment.app.Fragment.instantiate -> androidx.fragment.app.Fragment
        result = androidx.fragment.app.Fragment.instantiate(v2, v3, v4);
        v0 = result;
        return v0;
    }

    public abstract void method_26268();

    public abstract void method_26269();

}
