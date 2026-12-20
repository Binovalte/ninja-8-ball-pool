package com.ninja.engine;

import java.io.IOException;

/* JADX INFO: renamed from: com.ninja.engine.Nf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0803Nf implements InterfaceC1509du {
    public final InterfaceC2799o0Oo0o0O OooOOoo;
    public long OooOo;
    public C0481Bp OooOo0;
    public final C2794o0Oo0Oo OooOo00;
    public int OooOo0O;
    public boolean OooOo0o;

    public C0803Nf(InterfaceC2799o0Oo0o0O interfaceC2799o0Oo0o0O) {
        this.OooOOoo = interfaceC2799o0Oo0o0O;
        C2794o0Oo0Oo c2794o0Oo0OoOooO0o = interfaceC2799o0Oo0o0O.OooO0o();
        this.OooOo00 = c2794o0Oo0OoOooO0o;
        C0481Bp c0481Bp = c2794o0Oo0OoOooO0o.OooOOoo;
        this.OooOo0 = c0481Bp;
        this.OooOo0O = c0481Bp != null ? c0481Bp.OooO0O0 : -1;
    }

    @Override // com.ninja.engine.InterfaceC1509du
    public Iz OooO0oO() {
        return this.OooOOoo.OooO0oO();
    }

    @Override // com.ninja.engine.InterfaceC1509du
    public long Oooo0(C2794o0Oo0Oo c2794o0Oo0Oo, long j) throws IOException {
        C0481Bp c0481Bp;
        C0481Bp c0481Bp2;
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (this.OooOo0o) {
            throw new IllegalStateException("closed");
        }
        C0481Bp c0481Bp3 = this.OooOo0;
        if (c0481Bp3 != null && (c0481Bp3 != (c0481Bp2 = this.OooOo00.OooOOoo) || this.OooOo0O != c0481Bp2.OooO0O0)) {
            throw new IllegalStateException("Peek source is invalid because upstream source was used");
        }
        if (j == 0) {
            return 0L;
        }
        if (!this.OooOOoo.o00Ooo(this.OooOo + 1)) {
            return -1L;
        }
        if (this.OooOo0 == null && (c0481Bp = this.OooOo00.OooOOoo) != null) {
            this.OooOo0 = c0481Bp;
            this.OooOo0O = c0481Bp.OooO0O0;
        }
        long jMin = Math.min(j, this.OooOo00.OooOo00 - this.OooOo);
        this.OooOo00.OooOO0(c2794o0Oo0Oo, this.OooOo, jMin);
        this.OooOo += jMin;
        return jMin;
    }

    @Override // com.ninja.engine.InterfaceC1509du, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.OooOo0o = true;
    }
}
