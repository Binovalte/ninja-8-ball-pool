package com.ninja.engine;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: renamed from: com.ninja.engine.ooOo0o0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4622ooOo0o0o implements InterfaceC1509du {
    public final InterfaceC2799o0Oo0o0O OooOOoo;
    public int OooOo0;
    public final Inflater OooOo00;
    public boolean OooOo0O;

    public C4622ooOo0o0o(InterfaceC2799o0Oo0o0O interfaceC2799o0Oo0o0O, Inflater inflater) {
        if (interfaceC2799o0Oo0o0O == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (inflater == null) {
            throw new IllegalArgumentException("inflater == null");
        }
        this.OooOOoo = interfaceC2799o0Oo0o0O;
        this.OooOo00 = inflater;
    }

    public final boolean OooO00o() throws IOException {
        if (!this.OooOo00.needsInput()) {
            return false;
        }
        OooO0O0();
        if (this.OooOo00.getRemaining() != 0) {
            throw new IllegalStateException("?");
        }
        if (this.OooOOoo.Oooo00O()) {
            return true;
        }
        C0481Bp c0481Bp = this.OooOOoo.OooO0o().OooOOoo;
        int i = c0481Bp.OooO0OO;
        int i2 = c0481Bp.OooO0O0;
        int i3 = i - i2;
        this.OooOo0 = i3;
        this.OooOo00.setInput(c0481Bp.OooO00o, i2, i3);
        return false;
    }

    public final void OooO0O0() throws IOException {
        int i = this.OooOo0;
        if (i == 0) {
            return;
        }
        int remaining = i - this.OooOo00.getRemaining();
        this.OooOo0 -= remaining;
        this.OooOOoo.skip(remaining);
    }

    @Override // com.ninja.engine.InterfaceC1509du
    public Iz OooO0oO() {
        return this.OooOOoo.OooO0oO();
    }

    @Override // com.ninja.engine.InterfaceC1509du
    public long Oooo0(C2794o0Oo0Oo c2794o0Oo0Oo, long j) throws IOException {
        boolean zOooO00o;
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (this.OooOo0O) {
            throw new IllegalStateException("closed");
        }
        if (j == 0) {
            return 0L;
        }
        do {
            zOooO00o = OooO00o();
            try {
                C0481Bp c0481BpO0000OOo = c2794o0Oo0Oo.o0000OOo(1);
                int iInflate = this.OooOo00.inflate(c0481BpO0000OOo.OooO00o, c0481BpO0000OOo.OooO0OO, (int) Math.min(j, 8192 - c0481BpO0000OOo.OooO0OO));
                if (iInflate > 0) {
                    c0481BpO0000OOo.OooO0OO += iInflate;
                    long j2 = iInflate;
                    c2794o0Oo0Oo.OooOo00 += j2;
                    return j2;
                }
                if (!this.OooOo00.finished() && !this.OooOo00.needsDictionary()) {
                }
                OooO0O0();
                if (c0481BpO0000OOo.OooO0O0 != c0481BpO0000OOo.OooO0OO) {
                    return -1L;
                }
                c2794o0Oo0Oo.OooOOoo = c0481BpO0000OOo.OooO0O0();
                C0560Ep.OooO00o(c0481BpO0000OOo);
                return -1L;
            } catch (DataFormatException e) {
                throw new IOException(e);
            }
        } while (!zOooO00o);
        throw new EOFException("source exhausted prematurely");
    }

    @Override // com.ninja.engine.InterfaceC1509du, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.OooOo0O) {
            return;
        }
        this.OooOo00.end();
        this.OooOo0O = true;
        this.OooOOoo.close();
    }

    public C4622ooOo0o0o(InterfaceC1509du interfaceC1509du, Inflater inflater) {
        this(C0544Eb.OooO0Oo(interfaceC1509du), inflater);
    }
}
