package com.ninja.engine;

import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: com.ninja.engine.o0Oo0o0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC2799o0Oo0o0O extends InterfaceC1509du, ReadableByteChannel {
    @Deprecated
    C2794o0Oo0Oo OooO0o();

    boolean OooOOOO(long j, C2848o0Ooo00O c2848o0Ooo00O, int i, int i2) throws IOException;

    long OooOOOo(C2848o0Ooo00O c2848o0Ooo00O, long j) throws IOException;

    String OooOOo0(long j) throws IOException;

    C2848o0Ooo00O OooOo00(long j) throws IOException;

    byte[] OooOooO() throws IOException;

    C2794o0Oo0Oo OooOooo();

    @Nullable
    String Oooo() throws IOException;

    boolean Oooo00O() throws IOException;

    long Oooo0o(byte b, long j) throws IOException;

    void Oooo0o0(C2794o0Oo0Oo c2794o0Oo0Oo, long j) throws IOException;

    long Oooo0oO(InterfaceC5498xt interfaceC5498xt) throws IOException;

    long Oooo0oo(byte b, long j, long j2) throws IOException;

    String OoooO(long j) throws IOException;

    long OoooO0() throws IOException;

    String OooooO0(Charset charset) throws IOException;

    int Oooooo0() throws IOException;

    String o00000(long j, Charset charset) throws IOException;

    String o000000() throws IOException;

    long o000000O(C2848o0Ooo00O c2848o0Ooo00O) throws IOException;

    boolean o00000O0(long j, C2848o0Ooo00O c2848o0Ooo00O) throws IOException;

    short o00000OO() throws IOException;

    long o00000Oo(C2848o0Ooo00O c2848o0Ooo00O, long j) throws IOException;

    long o00000o0() throws IOException;

    long o00000oO(C2848o0Ooo00O c2848o0Ooo00O) throws IOException;

    void o0000O0(long j) throws IOException;

    InterfaceC2799o0Oo0o0O o0000O00();

    long o0000OO() throws IOException;

    long o0000OO0(byte b) throws IOException;

    InputStream o0000OOO();

    boolean o00Ooo(long j) throws IOException;

    byte[] o0O0O00(long j) throws IOException;

    int o0OOO0o() throws IOException;

    String o0ooOOo() throws IOException;

    int o0ooOoO(C0443Ac c0443Ac) throws IOException;

    C2848o0Ooo00O ooOO() throws IOException;

    int read(byte[] bArr) throws IOException;

    int read(byte[] bArr, int i, int i2) throws IOException;

    byte readByte() throws IOException;

    void readFully(byte[] bArr) throws IOException;

    int readInt() throws IOException;

    long readLong() throws IOException;

    short readShort() throws IOException;

    void skip(long j) throws IOException;
}
