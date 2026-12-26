package androidx.appcompat.app;

// Decompiled from: Landroidx/appcompat/app/AppCompatDialogFragment;
public class AppCompatDialogFragment extends androidx.fragment.app.DialogFragment {


    public void AppCompatDialogFragment() {
        v0 = this;
        v0 = /* new androidx.fragment.app.DialogFragment(); */ androidx.fragment.app.DialogFragment.<init>(v0);
        return;
    }

    public java.lang.Object get(int p0) {
        v3 = this;
        v4 = p0;
        v0 = new androidx.appcompat.app.AppCompatDialog();
        // virtual: androidx.appcompat.app.AppCompatDialogFragment.getContext -> android.content.Context
        result = androidx.appcompat.app.AppCompatDialogFragment.getContext(v3);
        v1 = result;
        // virtual: androidx.appcompat.app.AppCompatDialogFragment.getTheme -> int
        result = androidx.appcompat.app.AppCompatDialogFragment.getTheme(v3);
        v2 = result;
        v0 = /* new androidx.appcompat.app.AppCompatDialog(v1, v2); */ androidx.appcompat.app.AppCompatDialog.<init>(v0, v1, v2);
        return v0;
    }

    public java.lang.Object getFirst() {
        v3 = this;
        v4 = v10;
        v5 = v11;
        v0 = (v4 instanceof androidx.appcompat.app.AppCompatDialog) ? 1 : 0;
        if (v0 == null) goto L_003e;
        v0 = v4;
        v0 = (androidx.appcompat.app.AppCompatDialog) v0;
        switch (v5) { /* packed/sparse-switch */ }
        goto L_003c;
        // virtual: android.app.Dialog.getWindow -> android.view.Window
        result = android.app.Dialog.getWindow(v4);
        v1 = result;
        v2 = 24;
        android.view.Window.addFlags(v1, v2);
        v1 = 1;
        // virtual: androidx.appcompat.app.AppCompatDialog.supportRequestWindowFeature -> boolean
        result = androidx.appcompat.app.AppCompatDialog.supportRequestWindowFeature(v0, v1);
        goto L_0044;
        androidx.fragment.app.DialogFragment.setupDialog(v3, v4, v5);
        return;
        v1 = v0;
        v0 = exception;
        v0 = exception;
        v0 = v0;
    }

}
