package androidx.fragment.app;

// Decompiled from: Landroidx/fragment/app/DialogFragment;
public class DialogFragment extends androidx.fragment.app.Fragment implements android.content.DialogInterface$OnCancelListener, android.content.DialogInterface$OnDismissListener {

    // --- Static Fields ---
    private static java.lang.String SAVED_BACK_STACK_ID;
    private static java.lang.String SAVED_CANCELABLE;
    private static java.lang.String SAVED_DIALOG_STATE_TAG;
    private static java.lang.String SAVED_SHOWS_DIALOG;
    private static java.lang.String SAVED_STYLE;
    private static java.lang.String SAVED_THEME;
    public static final int STYLE_NORMAL;
    public static final int STYLE_NO_FRAME;
    public static final int STYLE_NO_INPUT;
    public static final int STYLE_NO_TITLE;

    // --- Instance Fields ---
     int mBackStackId;
     boolean mCancelable;
     android.app.Dialog mDialog;
     boolean mDismissed;
     boolean mShownByMe;
     boolean mShowsDialog;
     int mStyle;
     int mTheme;
     boolean mViewDestroyed;

    static {
        v0 = "android:backStackId";
        androidx.fragment.app.DialogFragment.SAVED_BACK_STACK_ID = v0; // static java.lang.String
        v0 = "android:cancelable";
        androidx.fragment.app.DialogFragment.SAVED_CANCELABLE = v0; // static java.lang.String
        v0 = "android:savedDialogState";
        androidx.fragment.app.DialogFragment.SAVED_DIALOG_STATE_TAG = v0; // static java.lang.String
        v0 = "android:showsDialog";
        androidx.fragment.app.DialogFragment.SAVED_SHOWS_DIALOG = v0; // static java.lang.String
        v0 = "android:style";
        androidx.fragment.app.DialogFragment.SAVED_STYLE = v0; // static java.lang.String
        v0 = "android:theme";
        androidx.fragment.app.DialogFragment.SAVED_THEME = v0; // static java.lang.String
        return;
    }

    public void DialogFragment() {
        v1 = this;
        v1 = /* new androidx.fragment.app.Fragment(); */ androidx.fragment.app.Fragment.<init>(v1);
        v0 = 0;
        v1.mStyle = v0; // int
        v1.mTheme = v0; // int
        v0 = 1;
        v1.mCancelable = v0; // boolean
        v1.mShowsDialog = v0; // boolean
        v0 = -1;
        v1.mBackStackId = v0; // int
        return;
    }

    public void method_25633() {
        v1 = this;
        v0 = 0;
        androidx.fragment.app.DialogFragment.dismissInternal(v1, v0);
        return;
    }

    public void method_25634() {
        v1 = this;
        v0 = 1;
        androidx.fragment.app.DialogFragment.dismissInternal(v1, v0);
        return;
    }

     void method_25635() {
        v3 = this;
        v4 = v9;
        v0 = v3.mDismissed; // boolean
        if (v0 == null) goto L_0012;
        return;
        v0 = 1;
        v3.mDismissed = v0; // boolean
        v1 = 0;
        v3.mShownByMe = v1; // boolean
        v1 = v3.mDialog; // android.app.Dialog
        if (v1 == null) goto L_002c;
        android.app.Dialog.dismiss(v1);
        v3.mViewDestroyed = v0; // boolean
        v1 = v3.mBackStackId; // int
        if (v1 < 0) goto L_0052;
        // virtual: androidx.fragment.app.DialogFragment.getFragmentManager -> androidx.fragment.app.FragmentManager
        result = androidx.fragment.app.DialogFragment.getFragmentManager(v3);
        v1 = result;
        v2 = v3.mBackStackId; // int
        androidx.fragment.app.FragmentManager.popBackStack(v1, v2, v0);
        v0 = -1;
        v3.mBackStackId = v0; // int
        goto L_007a;
        // virtual: androidx.fragment.app.DialogFragment.getFragmentManager -> androidx.fragment.app.FragmentManager
        result = androidx.fragment.app.DialogFragment.getFragmentManager(v3);
        v0 = result;
        // virtual: androidx.fragment.app.FragmentManager.beginTransaction -> androidx.fragment.app.FragmentTransaction
        result = androidx.fragment.app.FragmentManager.beginTransaction(v0);
        v0 = result;
        // virtual: androidx.fragment.app.FragmentTransaction.remove -> androidx.fragment.app.FragmentTransaction
        result = androidx.fragment.app.FragmentTransaction.remove(v0, v3);
        if (v4 == null) goto L_0074;
        // virtual: androidx.fragment.app.FragmentTransaction.commitAllowingStateLoss -> int
        result = androidx.fragment.app.FragmentTransaction.commitAllowingStateLoss(v0);
        goto L_007a;
        // virtual: androidx.fragment.app.FragmentTransaction.commit -> int
        result = androidx.fragment.app.FragmentTransaction.commit(v0);
        return;
    }

    public void method_25637() {
        v1 = this;
        v0 = v1.mDialog; // android.app.Dialog
        return v0;
    }

    public void method_25639() {
        v1 = this;
        v0 = v1.mShowsDialog; // boolean
        return v0;
    }

    public void method_25640() {
        v1 = this;
        v0 = v1.mTheme; // int
        return v0;
    }

    public void method_25642() {
        v1 = this;
        v0 = v1.mCancelable; // boolean
        return v0;
    }

    public void method_25643() {
        v4 = this;
        v5 = v10;
        androidx.fragment.app.Fragment.onActivityCreated(v4, v5);
        v0 = v4.mShowsDialog; // boolean
        if (v0 != null) goto L_0018;
        return;
        // virtual: androidx.fragment.app.DialogFragment.getView -> android.view.View
        result = androidx.fragment.app.DialogFragment.getView(v4);
        v0 = result;
        if (v0 == null) goto L_004e;
        // virtual: android.view.View.getParent -> android.view.ViewParent
        result = android.view.View.getParent(v0);
        v1 = result;
        if (v1 != null) goto L_003c;
        v1 = v4.mDialog; // android.app.Dialog
        android.app.Dialog.setContentView(v1, v0);
        goto L_004e;
        v1 = new java.lang.IllegalStateException();
        v2 = "DialogFragment can not be attached to a container view";
        v1 = /* new java.lang.IllegalStateException(v2); */ java.lang.IllegalStateException.<init>(v1, v2);
        throw v1;
        // virtual: androidx.fragment.app.DialogFragment.getActivity -> androidx.fragment.app.FragmentActivity
        result = androidx.fragment.app.DialogFragment.getActivity(v4);
        v1 = result;
        if (v1 == null) goto L_0064;
        v2 = v4.mDialog; // android.app.Dialog
        android.app.Dialog.setOwnerActivity(v2, v1);
        v2 = v4.mDialog; // android.app.Dialog
        v3 = v4.mCancelable; // boolean
        android.app.Dialog.setCancelable(v2, v3);
        v2 = v4.mDialog; // android.app.Dialog
        android.app.Dialog.setOnCancelListener(v2, v4);
        v2 = v4.mDialog; // android.app.Dialog
        android.app.Dialog.setOnDismissListener(v2, v4);
        if (v5 == null) goto L_00a6;
        v2 = "android:savedDialogState";
        // virtual: android.os.Bundle.getBundle -> android.os.Bundle
        result = android.os.Bundle.getBundle(v5, v2);
        v2 = result;
        if (v2 == null) goto L_00a6;
        v3 = v4.mDialog; // android.app.Dialog
        android.app.Dialog.onRestoreInstanceState(v3, v2);
        return;
    }

    public void method_25644() {
        v1 = this;
        v2 = v7;
        androidx.fragment.app.Fragment.onAttach(v1, v2);
        v0 = v1.mShownByMe; // boolean
        if (v0 != null) goto L_001c;
        v0 = 0;
        v1.mDismissed = v0; // boolean
        return;
    }

    public void method_25645() {
        v0 = this;
        v1 = v6;
        return;
    }

    public void method_25646() {
        v0 = 1266;
        noxid.fox.sckit.VMPPBridge.i_L_V(v0, this, v2);
        return;
    }

    public void method_25647() {
        v3 = this;
        v4 = v9;
        v0 = new android.app.Dialog();
        // virtual: androidx.fragment.app.DialogFragment.getActivity -> androidx.fragment.app.FragmentActivity
        result = androidx.fragment.app.DialogFragment.getActivity(v3);
        v1 = result;
        // virtual: androidx.fragment.app.DialogFragment.getTheme -> int
        result = androidx.fragment.app.DialogFragment.getTheme(v3);
        v2 = result;
        v0 = /* new android.app.Dialog(v1, v2); */ android.app.Dialog.<init>(v0, v1, v2);
        return v0;
    }

    public void method_25648() {
        v2 = this;
        androidx.fragment.app.Fragment.onDestroyView(v2);
        v0 = v2.mDialog; // android.app.Dialog
        if (v0 == null) goto L_0024;
        v1 = 1;
        v2.mViewDestroyed = v1; // boolean
        android.app.Dialog.dismiss(v0);
        v0 = 0;
        v2.mDialog = v0; // android.app.Dialog
        return;
    }

    public void method_25649() {
        v1 = this;
        androidx.fragment.app.Fragment.onDetach(v1);
        v0 = v1.mShownByMe; // boolean
        if (v0 != null) goto L_0020;
        v0 = v1.mDismissed; // boolean
        if (v0 != null) goto L_0020;
        v0 = 1;
        v1.mDismissed = v0; // boolean
        return;
    }

    public void method_25650() {
        v1 = this;
        v2 = v7;
        v0 = v1.mViewDestroyed; // boolean
        if (v0 != null) goto L_0018;
        v0 = 1;
        androidx.fragment.app.DialogFragment.dismissInternal(v1, v0);
        return;
    }

    public void method_25651() {
        v3 = this;
        v4 = v9;
        v0 = v3.mShowsDialog; // boolean
        if (v0 != null) goto L_001a;
        // super: androidx.fragment.app.Fragment.onGetLayoutInflater -> android.view.LayoutInflater
        result = androidx.fragment.app.Fragment.onGetLayoutInflater(v3, v4);
        v0 = result;
        return v0;
        // virtual: androidx.fragment.app.DialogFragment.onCreateDialog -> android.app.Dialog
        result = androidx.fragment.app.DialogFragment.onCreateDialog(v3, v4);
        v0 = result;
        v3.mDialog = v0; // android.app.Dialog
        v1 = "layout_inflater";
        if (v0 == null) goto L_0054;
        v2 = v3.mStyle; // int
        androidx.fragment.app.DialogFragment.setupDialog(v3, v0, v2);
        v0 = v3.mDialog; // android.app.Dialog
        // virtual: android.app.Dialog.getContext -> android.content.Context
        result = android.app.Dialog.getContext(v0);
        v0 = result;
        // virtual: android.content.Context.getSystemService -> java.lang.Object
        result = android.content.Context.getSystemService(v0, v1);
        v0 = result;
        v0 = (android.view.LayoutInflater) v0;
        return v0;
        v0 = v3.mHost; // androidx.fragment.app.FragmentHostCallback
        // virtual: androidx.fragment.app.FragmentHostCallback.getContext -> android.content.Context
        result = androidx.fragment.app.FragmentHostCallback.getContext(v0);
        v0 = result;
        // virtual: android.content.Context.getSystemService -> java.lang.Object
        result = android.content.Context.getSystemService(v0, v1);
        v0 = result;
        v0 = (android.view.LayoutInflater) v0;
        return v0;
    }

    public void method_25652() {
        v2 = this;
        v3 = v8;
        androidx.fragment.app.Fragment.onSaveInstanceState(v2, v3);
        v0 = v2.mDialog; // android.app.Dialog
        if (v0 == null) goto L_002e;
        // virtual: android.app.Dialog.onSaveInstanceState -> android.os.Bundle
        result = android.app.Dialog.onSaveInstanceState(v0);
        v0 = result;
        if (v0 == null) goto L_002e;
        v1 = "android:savedDialogState";
        android.os.Bundle.putBundle(v3, v1, v0);
        v0 = v2.mStyle; // int
        if (v0 == null) goto L_0042;
        v1 = "android:style";
        android.os.Bundle.putInt(v3, v1, v0);
        v0 = v2.mTheme; // int
        if (v0 == null) goto L_0056;
        v1 = "android:theme";
        android.os.Bundle.putInt(v3, v1, v0);
        v0 = v2.mCancelable; // boolean
        if (v0 != null) goto L_006a;
        v1 = "android:cancelable";
        android.os.Bundle.putBoolean(v3, v1, v0);
        v0 = v2.mShowsDialog; // boolean
        if (v0 != null) goto L_007e;
        v1 = "android:showsDialog";
        android.os.Bundle.putBoolean(v3, v1, v0);
        v0 = v2.mBackStackId; // int
        v1 = -1;
        if (v0 == v1) goto L_0094;
        v1 = "android:backStackId";
        android.os.Bundle.putInt(v3, v1, v0);
        return;
    }

    public void method_25653() {
        v2 = this;
        androidx.fragment.app.Fragment.onStart(v2);
        v0 = v2.mDialog; // android.app.Dialog
        if (v0 == null) goto L_001e;
        v1 = 0;
        v2.mViewDestroyed = v1; // boolean
        android.app.Dialog.show(v0);
        return;
    }

    public void method_25654() {
        v1 = this;
        androidx.fragment.app.Fragment.onStop(v1);
        v0 = v1.mDialog; // android.app.Dialog
        if (v0 == null) goto L_0018;
        android.app.Dialog.hide(v0);
        return;
    }

    public void method_25655() {
        v1 = this;
        v2 = v7;
        v1.mCancelable = v2; // boolean
        v0 = v1.mDialog; // android.app.Dialog
        if (v0 == null) goto L_001a;
        android.app.Dialog.setCancelable(v0, v2);
        return;
    }

    public void method_25656() {
        v0 = this;
        v1 = v6;
        v0.mShowsDialog = v1; // boolean
        return;
    }

    public void method_25657() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v1.mStyle = v2; // int
        v0 = 2;
        if (v2 == v0) goto L_001c;
        v0 = 3;
        if (v2 != v0) goto L_0026;
        v0 = 16973913;
        v1.mTheme = v0; // int
        if (v3 == null) goto L_002e;
        v1.mTheme = v3; // int
        return;
    }

    public void method_25658() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        switch (v4) { /* packed/sparse-switch */ }
        goto L_002e;
        // virtual: android.app.Dialog.getWindow -> android.view.Window
        result = android.app.Dialog.getWindow(v3);
        v0 = result;
        v1 = 24;
        android.view.Window.addFlags(v0, v1);
        v0 = 1;
        // virtual: android.app.Dialog.requestWindowFeature -> boolean
        result = android.app.Dialog.requestWindowFeature(v3, v0);
        return;
        v1 = v0;
        v0 = exception;
        v0 = exception;
        v0 = v0;
    }

    public void method_25659() {
        v2 = this;
        v3 = v9;
        v4 = v10;
        v0 = 0;
        v2.mDismissed = v0; // boolean
        v1 = 1;
        v2.mShownByMe = v1; // boolean
        // virtual: androidx.fragment.app.FragmentTransaction.add -> androidx.fragment.app.FragmentTransaction
        result = androidx.fragment.app.FragmentTransaction.add(v3, v2, v4);
        v2.mViewDestroyed = v0; // boolean
        // virtual: androidx.fragment.app.FragmentTransaction.commit -> int
        result = androidx.fragment.app.FragmentTransaction.commit(v3);
        v0 = result;
        v2.mBackStackId = v0; // int
        return v0;
    }

    public void method_25660() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = 0;
        v1.mDismissed = v0; // boolean
        v0 = 1;
        v1.mShownByMe = v0; // boolean
        // virtual: androidx.fragment.app.FragmentManager.beginTransaction -> androidx.fragment.app.FragmentTransaction
        result = androidx.fragment.app.FragmentManager.beginTransaction(v2);
        v0 = result;
        // virtual: androidx.fragment.app.FragmentTransaction.add -> androidx.fragment.app.FragmentTransaction
        result = androidx.fragment.app.FragmentTransaction.add(v0, v1, v3);
        // virtual: androidx.fragment.app.FragmentTransaction.commit -> int
        result = androidx.fragment.app.FragmentTransaction.commit(v0);
        return;
    }

    public void method_25661() {
        v1 = this;
        v2 = v8;
        v3 = v9;
        v0 = 0;
        v1.mDismissed = v0; // boolean
        v0 = 1;
        v1.mShownByMe = v0; // boolean
        // virtual: androidx.fragment.app.FragmentManager.beginTransaction -> androidx.fragment.app.FragmentTransaction
        result = androidx.fragment.app.FragmentManager.beginTransaction(v2);
        v0 = result;
        // virtual: androidx.fragment.app.FragmentTransaction.add -> androidx.fragment.app.FragmentTransaction
        result = androidx.fragment.app.FragmentTransaction.add(v0, v1, v3);
        androidx.fragment.app.FragmentTransaction.commitNow(v0);
        return;
    }

}
