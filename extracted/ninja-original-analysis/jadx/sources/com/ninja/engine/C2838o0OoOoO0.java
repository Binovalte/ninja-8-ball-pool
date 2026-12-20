package com.ninja.engine;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.ninja.engine.o0OoOoO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2838o0OoOoO0 {
    public static int OooO00o(ByteBuffer byteBuffer) {
        return byteBuffer.getInt(byteBuffer.position());
    }

    public static ByteBuffer OooO0O0(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
        return byteBufferDuplicate;
    }
}
