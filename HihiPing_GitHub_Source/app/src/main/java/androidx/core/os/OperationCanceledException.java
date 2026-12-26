package androidx.core.os;

// Decompiled from: Landroidx/core/os/OperationCanceledException;
public class OperationCanceledException extends java.lang.RuntimeException {


    public void OperationCanceledException() {
        v1 = this;
        v0 = 0;
        v1 = /* new androidx.core.os.OperationCanceledException(v0); */ androidx.core.os.OperationCanceledException.<init>(v1, v0);
        return;
    }

    public void OperationCanceledException(java.lang.String p0) {
        v1 = this;
        v2 = p0;
        if (v2 == null) goto L_0010;
        v0 = v2;
        goto L_0016;
        v0 = "The operation has been canceled.";
        v1 = /* new java.lang.RuntimeException(v0); */ java.lang.RuntimeException.<init>(v1, v0);
        return;
    }

}
