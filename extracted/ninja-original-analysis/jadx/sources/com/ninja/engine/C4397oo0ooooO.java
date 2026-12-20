package com.ninja.engine;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* JADX INFO: renamed from: com.ninja.engine.oo0ooooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4397oo0ooooO implements InterfaceC1509du {
    public static final byte OooOo = 1;
    public static final byte OooOoO = 3;
    public static final byte OooOoO0 = 2;
    public static final byte OooOoOO = 4;
    public static final byte OooOoo = 1;
    public static final byte OooOoo0 = 0;
    public static final byte OooOooO = 2;
    public static final byte OooOooo = 3;
    public final Inflater OooOo0;
    public final InterfaceC2799o0Oo0o0O OooOo00;
    public final C4622ooOo0o0o OooOo0O;
    public int OooOOoo = 0;
    public final CRC32 OooOo0o = new CRC32();

    public C4397oo0ooooO(InterfaceC1509du interfaceC1509du) {
        if (interfaceC1509du == null) {
            throw new IllegalArgumentException("source == null");
        }
        Inflater inflater = new Inflater(true);
        this.OooOo0 = inflater;
        InterfaceC2799o0Oo0o0O interfaceC2799o0Oo0o0OOooO0Oo = C0544Eb.OooO0Oo(interfaceC1509du);
        this.OooOo00 = interfaceC2799o0Oo0o0OOooO0Oo;
        this.OooOo0O = new C4622ooOo0o0o(interfaceC2799o0Oo0o0OOooO0Oo, inflater);
    }

    public final void OooO00o(String str, int i, int i2) throws IOException {
        if (i2 != i) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", str, Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }

    public final void OooO0O0() throws IOException {
        this.OooOo00.o0000O0(10L);
        byte bOooo0OO = this.OooOo00.OooO0o().Oooo0OO(3L);
        boolean z = ((bOooo0OO >> 1) & 1) == 1;
        if (z) {
            OooO0Oo(this.OooOo00.OooO0o(), 0L, 10L);
        }
        OooO00o("ID1ID2", 8075, this.OooOo00.readShort());
        this.OooOo00.skip(8L);
        if (((bOooo0OO >> 2) & 1) == 1) {
            this.OooOo00.o0000O0(2L);
            if (z) {
                OooO0Oo(this.OooOo00.OooO0o(), 0L, 2L);
            }
            long jO00000OO = this.OooOo00.OooO0o().o00000OO();
            this.OooOo00.o0000O0(jO00000OO);
            if (z) {
                OooO0Oo(this.OooOo00.OooO0o(), 0L, jO00000OO);
            }
            this.OooOo00.skip(jO00000OO);
        }
        if (((bOooo0OO >> 3) & 1) == 1) {
            long jO0000OO0 = this.OooOo00.o0000OO0((byte) 0);
            if (jO0000OO0 == -1) {
                throw new EOFException();
            }
            if (z) {
                OooO0Oo(this.OooOo00.OooO0o(), 0L, jO0000OO0 + 1);
            }
            this.OooOo00.skip(jO0000OO0 + 1);
        }
        if (((bOooo0OO >> 4) & 1) == 1) {
            long jO0000OO1 = this.OooOo00.o0000OO0((byte) 0);
            if (jO0000OO1 == -1) {
                throw new EOFException();
            }
            if (z) {
                OooO0Oo(this.OooOo00.OooO0o(), 0L, jO0000OO1 + 1);
            }
            this.OooOo00.skip(jO0000OO1 + 1);
        }
        if (z) {
            OooO00o("FHCRC", this.OooOo00.o00000OO(), (short) this.OooOo0o.getValue());
            this.OooOo0o.reset();
        }
    }

    public final void OooO0OO() throws IOException {
        OooO00o("CRC", this.OooOo00.o0OOO0o(), (int) this.OooOo0o.getValue());
        OooO00o("ISIZE", this.OooOo00.o0OOO0o(), (int) this.OooOo0.getBytesWritten());
    }

    public final void OooO0Oo(C2794o0Oo0Oo c2794o0Oo0Oo, long j, long j2) {
        C0481Bp c0481Bp = c2794o0Oo0Oo.OooOOoo;
        while (true) {
            int i = c0481Bp.OooO0OO;
            int i2 = c0481Bp.OooO0O0;
            if (j < i - i2) {
                break;
            }
            j -= (long) (i - i2);
            c0481Bp = c0481Bp.OooO0o;
        }
        while (j2 > 0) {
            int i3 = (int) (((long) c0481Bp.OooO0O0) + j);
            int iMin = (int) Math.min(c0481Bp.OooO0OO - i3, j2);
            this.OooOo0o.update(c0481Bp.OooO00o, i3, iMin);
            j2 -= (long) iMin;
            c0481Bp = c0481Bp.OooO0o;
            j = 0;
        }
    }

    @Override // com.ninja.engine.InterfaceC1509du
    public Iz OooO0oO() {
        return this.OooOo00.OooO0oO();
    }

    @Override // com.ninja.engine.InterfaceC1509du
    public long Oooo0(C2794o0Oo0Oo c2794o0Oo0Oo, long j) throws IOException {
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (j == 0) {
            return 0L;
        }
        if (this.OooOOoo == 0) {
            OooO0O0();
            this.OooOOoo = 1;
        }
        if (this.OooOOoo == 1) {
            long j2 = c2794o0Oo0Oo.OooOo00;
            long jOooo0 = this.OooOo0O.Oooo0(c2794o0Oo0Oo, j);
            if (jOooo0 != -1) {
                OooO0Oo(c2794o0Oo0Oo, j2, jOooo0);
                return jOooo0;
            }
            this.OooOOoo = 2;
        }
        if (this.OooOOoo == 2) {
            OooO0OO();
            this.OooOOoo = 3;
            if (!this.OooOo00.Oooo00O()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    @Override // com.ninja.engine.InterfaceC1509du, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.OooOo0O.close();
    }
}
