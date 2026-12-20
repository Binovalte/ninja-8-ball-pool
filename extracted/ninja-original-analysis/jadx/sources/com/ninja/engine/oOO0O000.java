package com.ninja.engine;

import java.io.IOException;
import java.util.zip.Deflater;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: loaded from: classes2.dex */
public final class oOO0O000 implements InterfaceC5498xt {
    public final InterfaceC2798o0Oo0o00 OooOOoo;
    public boolean OooOo0;
    public final Deflater OooOo00;

    public oOO0O000(InterfaceC2798o0Oo0o00 interfaceC2798o0Oo0o00, Deflater deflater) {
        if (interfaceC2798o0Oo0o00 == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (deflater == null) {
            throw new IllegalArgumentException("inflater == null");
        }
        this.OooOOoo = interfaceC2798o0Oo0o00;
        this.OooOo00 = deflater;
    }

    @IgnoreJRERequirement
    public final void OooO00o(boolean z) throws IOException {
        C0481Bp c0481BpO0000OOo;
        C2794o0Oo0Oo c2794o0Oo0OoOooO0o = this.OooOOoo.OooO0o();
        while (true) {
            c0481BpO0000OOo = c2794o0Oo0OoOooO0o.o0000OOo(1);
            Deflater deflater = this.OooOo00;
            byte[] bArr = c0481BpO0000OOo.OooO00o;
            int i = c0481BpO0000OOo.OooO0OO;
            int i2 = 8192 - i;
            int iDeflate = z ? deflater.deflate(bArr, i, i2, 2) : deflater.deflate(bArr, i, i2);
            if (iDeflate > 0) {
                c0481BpO0000OOo.OooO0OO += iDeflate;
                c2794o0Oo0OoOooO0o.OooOo00 += (long) iDeflate;
                this.OooOOoo.OoooO00();
            } else if (this.OooOo00.needsInput()) {
                break;
            }
        }
        if (c0481BpO0000OOo.OooO0O0 == c0481BpO0000OOo.OooO0OO) {
            c2794o0Oo0OoOooO0o.OooOOoo = c0481BpO0000OOo.OooO0O0();
            C0560Ep.OooO00o(c0481BpO0000OOo);
        }
    }

    public void OooO0O0() throws IOException {
        this.OooOo00.finish();
        OooO00o(false);
    }

    @Override // com.ninja.engine.InterfaceC5498xt
    public Iz OooO0oO() {
        return this.OooOOoo.OooO0oO();
    }

    @Override // com.ninja.engine.InterfaceC5498xt
    public void OooOOO(C2794o0Oo0Oo c2794o0Oo0Oo, long j) throws IOException {
        C1539eF.OooO0O0(c2794o0Oo0Oo.OooOo00, 0L, j);
        while (j > 0) {
            C0481Bp c0481Bp = c2794o0Oo0Oo.OooOOoo;
            int iMin = (int) Math.min(j, c0481Bp.OooO0OO - c0481Bp.OooO0O0);
            this.OooOo00.setInput(c0481Bp.OooO00o, c0481Bp.OooO0O0, iMin);
            OooO00o(false);
            long j2 = iMin;
            c2794o0Oo0Oo.OooOo00 -= j2;
            int i = c0481Bp.OooO0O0 + iMin;
            c0481Bp.OooO0O0 = i;
            if (i == c0481Bp.OooO0OO) {
                c2794o0Oo0Oo.OooOOoo = c0481Bp.OooO0O0();
                C0560Ep.OooO00o(c0481Bp);
            }
            j -= j2;
        }
    }

    @Override // com.ninja.engine.InterfaceC5498xt, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.OooOo0) {
            return;
        }
        OooO0O0();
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
        this.OooOo0 = true;
        if (th != null) {
            C1539eF.OooO0o(th);
        }
    }

    @Override // com.ninja.engine.InterfaceC5498xt, java.io.Flushable
    public void flush() throws IOException {
        OooO00o(true);
        this.OooOOoo.flush();
    }

    public String toString() {
        return "DeflaterSink(" + this.OooOOoo + C5333v7.OooO0Oo;
    }

    public oOO0O000(InterfaceC5498xt interfaceC5498xt, Deflater deflater) {
        this(C0544Eb.OooO0OO(interfaceC5498xt), deflater);
    }
}
