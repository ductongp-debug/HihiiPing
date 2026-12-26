package com.google.android.material.bottomsheet;

// Decompiled from: Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;
public class BottomSheetDialogFragment extends androidx.appcompat.app.AppCompatDialogFragment {


    public void BottomSheetDialogFragment() {
        v0 = this;
        v0 = /* new androidx.appcompat.app.AppCompatDialogFragment(); */ androidx.appcompat.app.AppCompatDialogFragment.<init>(v0);
        return;
    }

    public void method_38597() {
        v3 = this;
        v4 = v9;
        v0 = new com.google.android.material.bottomsheet.BottomSheetDialog();
        // virtual: com.google.android.material.bottomsheet.BottomSheetDialogFragment.getContext -> android.content.Context
        result = com.google.android.material.bottomsheet.BottomSheetDialogFragment.getContext(v3);
        v1 = result;
        // virtual: com.google.android.material.bottomsheet.BottomSheetDialogFragment.getTheme -> int
        result = com.google.android.material.bottomsheet.BottomSheetDialogFragment.getTheme(v3);
        v2 = result;
        v0 = /* new com.google.android.material.bottomsheet.BottomSheetDialog(v1, v2); */ com.google.android.material.bottomsheet.BottomSheetDialog.<init>(v0, v1, v2);
        return v0;
    }

}
