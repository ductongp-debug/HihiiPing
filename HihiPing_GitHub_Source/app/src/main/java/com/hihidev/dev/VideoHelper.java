package com.hihidev.dev;

// Decompiled from: Lcom/hihidev/dev/VideoHelper;
public class VideoHelper {

    // --- Static Fields ---
    private static java.lang.String TAG;

    static {
        v0 = "VideoHelper";
        com.hihidev.dev.VideoHelper.TAG = v0; // static java.lang.String
        return;
    }

    public void VideoHelper() {
        v0 = this;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        return;
    }

    public static com.hihidev.dev.VideoHelper$VideoPlayerController attach(android.content.Context p0, android.view.TextureView p1, java.lang.String p2) {
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v0 = new com.hihidev.dev.VideoHelper$VideoPlayerController();
        v0 = /* new com.hihidev.dev.VideoHelper$VideoPlayerController(v1, v2, v3); */ com.hihidev.dev.VideoHelper$VideoPlayerController.<init>(v0, v1, v2, v3);
        return v0;
    }

    public static void setDataSource(android.content.Context p0, android.media.MediaPlayer p1, java.lang.String p2) {
        v0 = 1119;
        noxid.fox.sckit.VMPPBridge.s_LLL_V(v0, p0, p1, p2);
        return;
    }

}
