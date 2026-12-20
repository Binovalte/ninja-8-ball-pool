package com.ninja.engine;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.ninja.engine.o0Oo0o00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC2798o0Oo0o00 extends InterfaceC5498xt, WritableByteChannel {
    InterfaceC2798o0Oo0o00 OooO(byte[] bArr, int i, int i2) throws IOException;

    C2794o0Oo0Oo OooO0o();

    InterfaceC2798o0Oo0o00 OooOo(int i) throws IOException;

    InterfaceC2798o0Oo0o00 OooOo0() throws IOException;

    InterfaceC2798o0Oo0o00 OooOo0O(int i) throws IOException;

    InterfaceC2798o0Oo0o00 OooOo0o(int i) throws IOException;

    InterfaceC2798o0Oo0o00 OooOoO(long j) throws IOException;

    InterfaceC2798o0Oo0o00 OooOoo(InterfaceC1509du interfaceC1509du, long j) throws IOException;

    InterfaceC2798o0Oo0o00 Oooo000(int i) throws IOException;

    InterfaceC2798o0Oo0o00 Oooo00o(int i) throws IOException;

    InterfaceC2798o0Oo0o00 OoooO00() throws IOException;

    InterfaceC2798o0Oo0o00 OoooOOo(int i) throws IOException;

    InterfaceC2798o0Oo0o00 OoooOoo(String str) throws IOException;

    long OooooOO(InterfaceC1509du interfaceC1509du) throws IOException;

    InterfaceC2798o0Oo0o00 Ooooooo(String str, int i, int i2) throws IOException;

    @Override // com.ninja.engine.InterfaceC5498xt, java.io.Flushable
    void flush() throws IOException;

    InterfaceC2798o0Oo0o00 o000000o(byte[] bArr) throws IOException;

    InterfaceC2798o0Oo0o00 o0000O0O(long j) throws IOException;

    InterfaceC2798o0Oo0o00 o0000oO(long j) throws IOException;

    InterfaceC2798o0Oo0o00 o0000oo(String str, int i, int i2, Charset charset) throws IOException;

    OutputStream o000OO();

    InterfaceC2798o0Oo0o00 o00O0O(String str, Charset charset) throws IOException;

    InterfaceC2798o0Oo0o00 o0OoOo0(long j) throws IOException;

    InterfaceC2798o0Oo0o00 o0ooOO0(C2848o0Ooo00O c2848o0Ooo00O) throws IOException;
}
