package cn.beingyi.sckit.shell.stringencryptionv3;

// Decompiled from: Lcn/beingyi/sckit/shell/stringencryptionv3/NativeBridge;
public class NativeBridge {


    static {
        cn.beingyi.sckit.shell.stringencryptionv3.NativeBridge.loadLibrary();
        return;
    }

    public void NativeBridge() {
        super();
        return;
    }

    public static native native java.lang.String decrypt(byte[] p0);

    public static void loadLibrary() {
        v0 = "stringencryptionv3";
        java.lang.System.loadLibrary(v0);
        return;
    }

}
