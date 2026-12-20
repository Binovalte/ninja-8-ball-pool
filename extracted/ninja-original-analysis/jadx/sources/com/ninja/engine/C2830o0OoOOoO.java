package com.ninja.engine;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.ninja.engine.o0OoOOoO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2830o0OoOOoO<Data> implements G6<byte[], Data> {
    public final OooO0O0<Data> OooO00o;

    /* JADX INFO: renamed from: com.ninja.engine.o0OoOOoO$OooO0O0 */
    public interface OooO0O0<Data> {
        Class<Data> OooO00o();

        Data OooO0O0(byte[] bArr);
    }

    public C2830o0OoOOoO(OooO0O0<Data> oooO0O0) {
        this.OooO00o = oooO0O0;
    }

    @Override // com.ninja.engine.G6
    /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
    public G6.OooO00o<Data> OooO0O0(@InterfaceC1485da byte[] bArr, int i, int i2, @InterfaceC1485da C0466Bc c0466Bc) {
        return new G6.OooO00o<>(new C4015ob(bArr), new OooO0OO(bArr, this.OooO00o));
    }

    @Override // com.ninja.engine.G6
    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public boolean OooO00o(@InterfaceC1485da byte[] bArr) {
        return true;
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0OoOOoO$OooO00o */
    public static class OooO00o implements H6<byte[], ByteBuffer> {

        /* JADX INFO: renamed from: com.ninja.engine.o0OoOOoO$OooO00o$OooO00o, reason: collision with other inner class name */
        public class C0088OooO00o implements OooO0O0<ByteBuffer> {
            public C0088OooO00o() {
            }

            @Override // com.ninja.engine.C2830o0OoOOoO.OooO0O0
            public Class<ByteBuffer> OooO00o() {
                return ByteBuffer.class;
            }

            @Override // com.ninja.engine.C2830o0OoOOoO.OooO0O0
            /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
            public ByteBuffer OooO0O0(byte[] bArr) {
                return ByteBuffer.wrap(bArr);
            }
        }

        @Override // com.ninja.engine.H6
        @InterfaceC1485da
        public G6<byte[], ByteBuffer> OooO0o0(@InterfaceC1485da B7 b7) {
            return new C2830o0OoOOoO(new C0088OooO00o());
        }

        @Override // com.ninja.engine.H6
        public void OooO0Oo() {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0OoOOoO$OooO0OO */
    public static class OooO0OO<Data> implements InterfaceC3414oO0oOo0<Data> {
        public final byte[] OooOOoo;
        public final OooO0O0<Data> OooOo00;

        public OooO0OO(byte[] bArr, OooO0O0<Data> oooO0O0) {
            this.OooOOoo = bArr;
            this.OooOo00 = oooO0O0;
        }

        @Override // com.ninja.engine.InterfaceC3414oO0oOo0
        @InterfaceC1485da
        public Class<Data> OooO00o() {
            return this.OooOo00.OooO00o();
        }

        @Override // com.ninja.engine.InterfaceC3414oO0oOo0
        @InterfaceC1485da
        public EnumC3413oO0oOo OooO0Oo() {
            return EnumC3413oO0oOo.LOCAL;
        }

        @Override // com.ninja.engine.InterfaceC3414oO0oOo0
        public void OooO0o(@InterfaceC1485da EnumC0594Gh enumC0594Gh, @InterfaceC1485da InterfaceC3414oO0oOo0.OooO00o<? super Data> oooO00o) {
            oooO00o.OooO0o0(this.OooOo00.OooO0O0(this.OooOOoo));
        }

        @Override // com.ninja.engine.InterfaceC3414oO0oOo0
        public void OooO0O0() {
        }

        @Override // com.ninja.engine.InterfaceC3414oO0oOo0
        public void cancel() {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0OoOOoO$OooO0Oo, reason: case insensitive filesystem */
    public static class C2831OooO0Oo implements H6<byte[], InputStream> {

        /* JADX INFO: renamed from: com.ninja.engine.o0OoOOoO$OooO0Oo$OooO00o */
        public class OooO00o implements OooO0O0<InputStream> {
            public OooO00o() {
            }

            @Override // com.ninja.engine.C2830o0OoOOoO.OooO0O0
            public Class<InputStream> OooO00o() {
                return InputStream.class;
            }

            @Override // com.ninja.engine.C2830o0OoOOoO.OooO0O0
            /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
            public InputStream OooO0O0(byte[] bArr) {
                return new ByteArrayInputStream(bArr);
            }
        }

        @Override // com.ninja.engine.H6
        @InterfaceC1485da
        public G6<byte[], InputStream> OooO0o0(@InterfaceC1485da B7 b7) {
            return new C2830o0OoOOoO(new OooO00o());
        }

        @Override // com.ninja.engine.H6
        public void OooO0Oo() {
        }
    }
}
