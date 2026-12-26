package com.hihidev.dev;

// Decompiled from: Lcom/hihidev/dev/GameCommandHeader;
public final class GameCommandHeader {


    // --- Instance Fields ---
    public final int bodyLength;
    public final int commandId;
    public final int flags;
    public final int headerLength;
    public final int xorKey;

    public void GameCommandHeader(int p0, int p1, int p2) {
        v6 = this;
        v7 = p0;
        v8 = p1;
        v9 = p2;
        v4 = 0;
        v5 = -1;
        v0 = v6;
        v1 = v7;
        v2 = v8;
        v3 = v9;
        com.hihidev.dev.GameCommandHeader.<init>(v0, v1, v2, v3, v4, v5);
        return;
    }

    public void GameCommandHeader(int p0, int p1, int p2, int p3, int p4) {
        v0 = this;
        v1 = p0;
        v2 = p1;
        v3 = p2;
        v4 = p3;
        v5 = p4;
        v0 = /* new java.lang.Object(); */ java.lang.Object.<init>(v0);
        v0.commandId = v1; // int
        v0.bodyLength = v2; // int
        v0.headerLength = v3; // int
        v0.flags = v4; // int
        v0.xorKey = v5; // int
        return;
    }

}
