package com.ninja.engine;

import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Deflater;

/* JADX INFO: renamed from: com.ninja.engine.oo0oooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4395oo0oooo implements InterfaceC5498xt {
    public final InterfaceC2798o0Oo0o00 OooOOoo;
    public final oOO0O000 OooOo0;
    public final Deflater OooOo00;
    public boolean OooOo0O;
    public final CRC32 OooOo0o = new CRC32();

    public C4395oo0oooo(InterfaceC5498xt interfaceC5498xt) {
        if (interfaceC5498xt == null) {
            throw new IllegalArgumentException("sink == null");
        }
        Deflater deflater = new Deflater(-1, true);
        this.OooOo00 = deflater;
        InterfaceC2798o0Oo0o00 interfaceC2798o0Oo0o00OooO0OO = C0544Eb.OooO0OO(interfaceC5498xt);
        this.OooOOoo = interfaceC2798o0Oo0o00OooO0OO;
        this.OooOo0 = new oOO0O000(interfaceC2798o0Oo0o00OooO0OO, deflater);
        OooO0Oo();
    }

    public final Deflater OooO00o() {
        return this.OooOo00;
    }

    public final void OooO0O0(C2794o0Oo0Oo c2794o0Oo0Oo, long j) {
        C0481Bp c0481Bp = c2794o0Oo0Oo.OooOOoo;
        while (j > 0) {
            int iMin = (int) Math.min(j, c0481Bp.OooO0OO - c0481Bp.OooO0O0);
            this.OooOo0o.update(c0481Bp.OooO00o, c0481Bp.OooO0O0, iMin);
            j -= (long) iMin;
            c0481Bp = c0481Bp.OooO0o;
        }
    }

    public final void OooO0OO() throws IOException {
        this.OooOOoo.Oooo000((int) this.OooOo0o.getValue());
        this.OooOOoo.Oooo000((int) this.OooOo00.getBytesRead());
    }

    public final void OooO0Oo() {
        C2794o0Oo0Oo c2794o0Oo0OoOooO0o = this.OooOOoo.OooO0o();
        c2794o0Oo0OoOooO0o.OooOo0O(8075);
        c2794o0Oo0OoOooO0o.Oooo00o(8);
        c2794o0Oo0OoOooO0o.Oooo00o(0);
        c2794o0Oo0OoOooO0o.OooOo(0);
        c2794o0Oo0OoOooO0o.Oooo00o(0);
        c2794o0Oo0OoOooO0o.Oooo00o(0);
    }

    @Override // com.ninja.engine.InterfaceC5498xt
    public Iz OooO0oO() {
        return this.OooOOoo.OooO0oO();
    }

    @Override // com.ninja.engine.InterfaceC5498xt
    public void OooOOO(C2794o0Oo0Oo c2794o0Oo0Oo, long j) throws IOException {
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (j == 0) {
            return;
        }
        OooO0O0(c2794o0Oo0Oo, j);
        this.OooOo0.OooOOO(c2794o0Oo0Oo, j);
    }

    @Override // com.ninja.engine.InterfaceC5498xt, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.OooOo0O) {
            return;
        }
        this.OooOo0.OooO0O0();
        OooO0OO();
        th = null;
        try {
            this.OooOo00.end();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        try {
            this.OooOOoo.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.OooOo0O = true;
        if (th != null) {
            C1539eF.OooO0o(th);
        }
    }

    @Override // com.ninja.engine.InterfaceC5498xt, java.io.Flushable
    public void flush() throws IOException {
        this.OooOo0.flush();
    }
}
