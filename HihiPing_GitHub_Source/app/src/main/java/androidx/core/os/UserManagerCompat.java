package androidx.core.os;

// Decompiled from: Landroidx/core/os/UserManagerCompat;
public class UserManagerCompat {


    private void UserManagerCompat() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static boolean isUserUnlocked(android.content.Context p0) {
        v2 = p0;
        v0 = android.os.Build$VERSION.SDK_INT; // static int
        v1 = 24;
        if (v0 < v1) goto L_002a;
        v0 = android.os.UserManager.class;
        // virtual: android.content.Context.getSystemService -> java.lang.Object
        result = android.content.Context.getSystemService(v2, v0);
        v0 = result;
        v0 = (android.os.UserManager) v0;
        // virtual: android.os.UserManager.isUserUnlocked -> boolean
        result = android.os.UserManager.isUserUnlocked(v0);
        v0 = result;
        return v0;
        v0 = 1;
        return v0;
    }

}
