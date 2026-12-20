package com.ninja.engine;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.ninja.engine.o0OoOo0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2836o0OoOo0o implements com.bumptech.glide.load.data.OooO00o<ByteBuffer> {
    public final ByteBuffer OooO00o;

    /* JADX INFO: renamed from: com.ninja.engine.o0OoOo0o$OooO00o */
    public static class OooO00o implements com.bumptech.glide.load.data.OooO00o.InterfaceC0042OooO00o<ByteBuffer> {
        @Override // com.bumptech.glide.load.data.OooO00o.InterfaceC0042OooO00o
        @InterfaceC1485da
        public Class<ByteBuffer> OooO00o() {
            return ByteBuffer.class;
        }

        @Override // com.bumptech.glide.load.data.OooO00o.InterfaceC0042OooO00o
        @InterfaceC1485da
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public com.bumptech.glide.load.data.OooO00o<ByteBuffer> OooO0O0(ByteBuffer byteBuffer) {
            return new C2836o0OoOo0o(byteBuffer);
        }
    }

    public C2836o0OoOo0o(ByteBuffer byteBuffer) {
        this.OooO00o = byteBuffer;
    }

    @Override // com.bumptech.glide.load.data.OooO00o
    @InterfaceC1485da
    /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
    public ByteBuffer OooO0OO() {
        this.OooO00o.position(0);
        return this.OooO00o;
    }

    @Override // com.bumptech.glide.load.data.OooO00o
    public void OooO0O0() {
    }
}
