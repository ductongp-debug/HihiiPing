package androidx.core.view.inputmethod;

// Decompiled from: Landroidx/core/view/inputmethod/InputConnectionCompat;
public final class InputConnectionCompat {

    // --- Static Fields ---
    private static java.lang.String COMMIT_CONTENT_ACTION;
    private static java.lang.String COMMIT_CONTENT_CONTENT_URI_KEY;
    private static java.lang.String COMMIT_CONTENT_DESCRIPTION_KEY;
    private static java.lang.String COMMIT_CONTENT_FLAGS_KEY;
    private static java.lang.String COMMIT_CONTENT_LINK_URI_KEY;
    private static java.lang.String COMMIT_CONTENT_OPTS_KEY;
    private static java.lang.String COMMIT_CONTENT_RESULT_RECEIVER;
    public static final int INPUT_CONTENT_GRANT_READ_URI_PERMISSION;

    static {
        v0 = "androidx.core.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT";
        androidx.core.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT_ACTION = v0; // static java.lang.String
        v0 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_URI";
        androidx.core.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT_CONTENT_URI_KEY = v0; // static java.lang.String
        v0 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION";
        androidx.core.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT_DESCRIPTION_KEY = v0; // static java.lang.String
        v0 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS";
        androidx.core.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT_FLAGS_KEY = v0; // static java.lang.String
        v0 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI";
        androidx.core.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT_LINK_URI_KEY = v0; // static java.lang.String
        v0 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_OPTS";
        androidx.core.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT_OPTS_KEY = v0; // static java.lang.String
        v0 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER";
        androidx.core.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT_RESULT_RECEIVER = v0; // static java.lang.String
        return;
    }

    public void InputConnectionCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static boolean commitContent(android.view.inputmethod.InputConnection p0, android.view.inputmethod.EditorInfo p1, androidx.core.view.inputmethod.InputContentInfoCompat p2, int p3, android.os.Bundle p4) {
        v8 = p0;
        v9 = p1;
        v10 = p2;
        v11 = p3;
        v12 = p4;
        // virtual: androidx.core.view.inputmethod.InputContentInfoCompat.getDescription -> android.content.ClipDescription
        result = androidx.core.view.inputmethod.InputContentInfoCompat.getDescription(v10);
        v0 = result;
        v1 = 0;
        // static: androidx.core.view.inputmethod.EditorInfoCompat.getContentMimeTypes -> java.lang.String[]
        result = androidx.core.view.inputmethod.EditorInfoCompat.getContentMimeTypes(v9);
        v2 = result;
        v3 = v2.length;
        v4 = 0;
        v5 = 0;
        if (v5 >= v3) goto L_004a;
        v6 = v0[v2];
        // virtual: android.content.ClipDescription.hasMimeType -> boolean
        result = android.content.ClipDescription.hasMimeType(v0, v6);
        v7 = result;
        if (v7 == null) goto L_0044;
        v1 = 1;
        goto L_004a;
        v5 = v5 + 1;
        goto L_002c;
        if (v1 != null) goto L_0050;
        return v4;
        v2 = android.os.Build$VERSION.SDK_INT; // static int
        v3 = 25;
        if (v2 < v3) goto L_0074;
        // virtual: androidx.core.view.inputmethod.InputContentInfoCompat.unwrap -> java.lang.Object
        result = androidx.core.view.inputmethod.InputContentInfoCompat.unwrap(v10);
        v2 = result;
        v2 = (android.view.inputmethod.InputContentInfo) v0;
        // interface: android.view.inputmethod.InputConnection.commitContent -> boolean
        result = android.view.inputmethod.InputConnection.commitContent(v8, v2, v11, v12);
        v2 = result;
        return v2;
        v2 = new android.os.Bundle();
        v2 = /* new android.os.Bundle(); */ android.os.Bundle.<init>(v2);
        // virtual: androidx.core.view.inputmethod.InputContentInfoCompat.getContentUri -> android.net.Uri
        result = androidx.core.view.inputmethod.InputContentInfoCompat.getContentUri(v10);
        v3 = result;
        v4 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_URI";
        android.os.Bundle.putParcelable(v2, v4, v3);
        // virtual: androidx.core.view.inputmethod.InputContentInfoCompat.getDescription -> android.content.ClipDescription
        result = androidx.core.view.inputmethod.InputContentInfoCompat.getDescription(v10);
        v3 = result;
        v4 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION";
        android.os.Bundle.putParcelable(v2, v4, v3);
        // virtual: androidx.core.view.inputmethod.InputContentInfoCompat.getLinkUri -> android.net.Uri
        result = androidx.core.view.inputmethod.InputContentInfoCompat.getLinkUri(v10);
        v3 = result;
        v4 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI";
        android.os.Bundle.putParcelable(v2, v4, v3);
        v3 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS";
        android.os.Bundle.putInt(v2, v3, v11);
        v3 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_OPTS";
        android.os.Bundle.putParcelable(v2, v3, v12);
        v3 = "androidx.core.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT";
        // interface: android.view.inputmethod.InputConnection.performPrivateCommand -> boolean
        result = android.view.inputmethod.InputConnection.performPrivateCommand(v8, v3, v2);
        v3 = result;
        return v3;
    }

    public static android.view.inputmethod.InputConnection createWrapper(android.view.inputmethod.InputConnection p0, android.view.inputmethod.EditorInfo p1, androidx.core.view.inputmethod.InputConnectionCompat$OnCommitContentListener p2) {
        v4 = p0;
        v5 = p1;
        v6 = p2;
        if (v4 == null) goto L_0076;
        if (v5 == null) goto L_0064;
        if (v6 == null) goto L_0052;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 25;
        v2 = 0;
        if (v0 < v1) goto L_0034;
        v0 = v6;
        v1 = new androidx.core.view.inputmethod.InputConnectionCompat$1();
        v1 = /* new androidx.core.view.inputmethod.InputConnectionCompat$1(v4, v2, v0); */ androidx.core.view.inputmethod.InputConnectionCompat$1.<init>(v1, v4, v2, v0);
        return v1;
        // static: androidx.core.view.inputmethod.EditorInfoCompat.getContentMimeTypes -> java.lang.String[]
        result = androidx.core.view.inputmethod.EditorInfoCompat.getContentMimeTypes(v5);
        v0 = result;
        v1 = v0.length;
        if (v1 != null) goto L_0044;
        return v4;
        v1 = v6;
        v3 = new androidx.core.view.inputmethod.InputConnectionCompat$2();
        v3 = /* new androidx.core.view.inputmethod.InputConnectionCompat$2(v4, v2, v1); */ androidx.core.view.inputmethod.InputConnectionCompat$2.<init>(v3, v4, v2, v1);
        return v3;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "onCommitContentListener must be non-null";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "editorInfo must be non-null";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
        v0 = new java.lang.IllegalArgumentException();
        v1 = "inputConnection must be non-null";
        v0 = /* new java.lang.IllegalArgumentException(v1); */ java.lang.IllegalArgumentException.<init>(v0, v1);
        throw v0;
    }

    static boolean handlePerformPrivateCommand(java.lang.String p0, android.os.Bundle p1, androidx.core.view.inputmethod.InputConnectionCompat$OnCommitContentListener p2) {
        v11 = p0;
        v12 = p1;
        v13 = p2;
        v0 = "androidx.core.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT";
        // static: android.text.TextUtils.equals -> boolean
        result = android.text.TextUtils.equals(v0, v11);
        v0 = result;
        v1 = 0;
        if (v0 != null) goto L_0022;
        return v1;
        if (v12 != null) goto L_0028;
        return v1;
        v0 = 0;
        v2 = 0;
        v3 = 0;
        v4 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER";
        // virtual: android.os.Bundle.getParcelable -> android.os.Parcelable
        result = android.os.Bundle.getParcelable(v12, v4);
        v4 = result;
        v4 = (android.os.ResultReceiver) v0;
        v0 = v4;
        v4 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_URI";
        // virtual: android.os.Bundle.getParcelable -> android.os.Parcelable
        result = android.os.Bundle.getParcelable(v12, v4);
        v4 = result;
        v4 = (android.net.Uri) v0;
        v5 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION";
        // virtual: android.os.Bundle.getParcelable -> android.os.Parcelable
        result = android.os.Bundle.getParcelable(v12, v5);
        v5 = result;
        v5 = (android.content.ClipDescription) v0;
        v6 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI";
        // virtual: android.os.Bundle.getParcelable -> android.os.Parcelable
        result = android.os.Bundle.getParcelable(v12, v6);
        v6 = result;
        v6 = (android.net.Uri) v0;
        v7 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS";
        // virtual: android.os.Bundle.getInt -> int
        result = android.os.Bundle.getInt(v12, v7);
        v7 = result;
        v8 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_OPTS";
        // virtual: android.os.Bundle.getParcelable -> android.os.Parcelable
        result = android.os.Bundle.getParcelable(v12, v8);
        v8 = result;
        v8 = (android.os.Bundle) v0;
        v9 = new androidx.core.view.inputmethod.InputContentInfoCompat();
        v9 = /* new androidx.core.view.inputmethod.InputContentInfoCompat(v4, v5, v6); */ androidx.core.view.inputmethod.InputContentInfoCompat.<init>(v9, v4, v5, v6);
        // interface: androidx.core.view.inputmethod.InputConnectionCompat$OnCommitContentListener.onCommitContent -> boolean
        result = androidx.core.view.inputmethod.InputConnectionCompat$OnCommitContentListener.onCommitContent(v13, v9, v7, v8);
        v10 = result;
        v2 = v10;
        if (v0 == null) goto L_00bc;
        if (v2 == null) goto L_00b6;
        v1 = 1;
        android.os.ResultReceiver.send(v0, v1, v3);
        return v2;
        v1 = exception;
        if (v0 == null) goto L_00ca;
        android.os.ResultReceiver.send(v0, v2, v3);
        throw v1;
    }

}
