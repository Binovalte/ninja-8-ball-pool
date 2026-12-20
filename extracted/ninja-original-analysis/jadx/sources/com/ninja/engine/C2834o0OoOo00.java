package com.ninja.engine;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.ninja.engine.o0OoOo00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2834o0OoOo00 implements G6<File, ByteBuffer> {
    public static final String OooO00o = "ByteBufferFileLoader";

    @Override // com.ninja.engine.G6
    /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
    public G6.OooO00o<ByteBuffer> OooO0O0(@InterfaceC1485da File file, int i, int i2, @InterfaceC1485da C0466Bc c0466Bc) {
        return new G6.OooO00o<>(new C4015ob(file), new OooO00o(file));
    }

    @Override // com.ninja.engine.G6
    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public boolean OooO00o(@InterfaceC1485da File file) {
        return true;
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0OoOo00$OooO00o */
    public static final class OooO00o implements InterfaceC3414oO0oOo0<ByteBuffer> {
        public final File OooOOoo;

        public OooO00o(File file) {
            this.OooOOoo = file;
        }

        @Override // com.ninja.engine.InterfaceC3414oO0oOo0
        @InterfaceC1485da
        public Class<ByteBuffer> OooO00o() {
            return ByteBuffer.class;
        }

        @Override // com.ninja.engine.InterfaceC3414oO0oOo0
        @InterfaceC1485da
        public EnumC3413oO0oOo OooO0Oo() {
            return EnumC3413oO0oOo.LOCAL;
        }

        @Override // com.ninja.engine.InterfaceC3414oO0oOo0
        public void OooO0o(@InterfaceC1485da EnumC0594Gh enumC0594Gh, @InterfaceC1485da InterfaceC3414oO0oOo0.OooO00o<? super ByteBuffer> oooO00o) {
            try {
                oooO00o.OooO0o0(C2832o0OoOo.OooO00o(this.OooOOoo));
            } catch (IOException e) {
                Log.isLoggable(C2834o0OoOo00.OooO00o, 3);
                oooO00o.OooO0OO(e);
            }
        }

        @Override // com.ninja.engine.InterfaceC3414oO0oOo0
        public void OooO0O0() {
        }

        @Override // com.ninja.engine.InterfaceC3414oO0oOo0
        public void cancel() {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0OoOo00$OooO0O0 */
    public static class OooO0O0 implements H6<File, ByteBuffer> {
        @Override // com.ninja.engine.H6
        @InterfaceC1485da
        public G6<File, ByteBuffer> OooO0o0(@InterfaceC1485da B7 b7) {
            return new C2834o0OoOo00();
        }

        @Override // com.ninja.engine.H6
        public void OooO0Oo() {
        }
    }
}
