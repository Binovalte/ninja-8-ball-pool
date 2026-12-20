package com.ninja.engine;

import java.io.IOException;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: com.ninja.engine.dg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1491dg {
    public final long OooO00o;
    public boolean OooO0OO;
    public boolean OooO0Oo;

    @Nullable
    public InterfaceC5498xt OooO0oO;
    public final C2794o0Oo0Oo OooO0O0 = new C2794o0Oo0Oo();
    public final InterfaceC5498xt OooO0o0 = new OooO00o();
    public final InterfaceC1509du OooO0o = new OooO0O0();

    /* JADX INFO: renamed from: com.ninja.engine.dg$OooO00o */
    public final class OooO00o implements InterfaceC5498xt {
        public final C5487xi OooOOoo = new C5487xi();

        public OooO00o() {
        }

        @Override // com.ninja.engine.InterfaceC5498xt
        public Iz OooO0oO() {
            return this.OooOOoo;
        }

        @Override // com.ninja.engine.InterfaceC5498xt
        public void OooOOO(C2794o0Oo0Oo c2794o0Oo0Oo, long j) throws IOException {
            InterfaceC5498xt interfaceC5498xt;
            synchronized (C1491dg.this.OooO0O0) {
                try {
                    if (!C1491dg.this.OooO0OO) {
                        while (true) {
                            if (j <= 0) {
                                interfaceC5498xt = null;
                                break;
                            }
                            if (C1491dg.this.OooO0oO != null) {
                                interfaceC5498xt = C1491dg.this.OooO0oO;
                                break;
                            }
                            C1491dg c1491dg = C1491dg.this;
                            if (c1491dg.OooO0Oo) {
                                throw new IOException("source is closed");
                            }
                            long jO00000oo = c1491dg.OooO00o - c1491dg.OooO0O0.o00000oo();
                            if (jO00000oo == 0) {
                                this.OooOOoo.OooOO0O(C1491dg.this.OooO0O0);
                            } else {
                                long jMin = Math.min(jO00000oo, j);
                                C1491dg.this.OooO0O0.OooOOO(c2794o0Oo0Oo, jMin);
                                j -= jMin;
                                C1491dg.this.OooO0O0.notifyAll();
                            }
                        }
                    } else {
                        throw new IllegalStateException("closed");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (interfaceC5498xt != null) {
                this.OooOOoo.OooOOO0(interfaceC5498xt.OooO0oO());
                try {
                    interfaceC5498xt.OooOOO(c2794o0Oo0Oo, j);
                } finally {
                    this.OooOOoo.OooOO0o();
                }
            }
        }

        @Override // com.ninja.engine.InterfaceC5498xt, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            InterfaceC5498xt interfaceC5498xt;
            synchronized (C1491dg.this.OooO0O0) {
                try {
                    C1491dg c1491dg = C1491dg.this;
                    if (c1491dg.OooO0OO) {
                        return;
                    }
                    if (c1491dg.OooO0oO != null) {
                        interfaceC5498xt = C1491dg.this.OooO0oO;
                    } else {
                        C1491dg c1491dg2 = C1491dg.this;
                        if (c1491dg2.OooO0Oo && c1491dg2.OooO0O0.o00000oo() > 0) {
                            throw new IOException("source is closed");
                        }
                        C1491dg c1491dg3 = C1491dg.this;
                        c1491dg3.OooO0OO = true;
                        c1491dg3.OooO0O0.notifyAll();
                        interfaceC5498xt = null;
                    }
                    if (interfaceC5498xt != null) {
                        this.OooOOoo.OooOOO0(interfaceC5498xt.OooO0oO());
                        try {
                            interfaceC5498xt.close();
                        } finally {
                            this.OooOOoo.OooOO0o();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.ninja.engine.InterfaceC5498xt, java.io.Flushable
        public void flush() throws IOException {
            InterfaceC5498xt interfaceC5498xt;
            synchronized (C1491dg.this.OooO0O0) {
                try {
                    C1491dg c1491dg = C1491dg.this;
                    if (c1491dg.OooO0OO) {
                        throw new IllegalStateException("closed");
                    }
                    if (c1491dg.OooO0oO != null) {
                        interfaceC5498xt = C1491dg.this.OooO0oO;
                    } else {
                        C1491dg c1491dg2 = C1491dg.this;
                        if (c1491dg2.OooO0Oo && c1491dg2.OooO0O0.o00000oo() > 0) {
                            throw new IOException("source is closed");
                        }
                        interfaceC5498xt = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (interfaceC5498xt != null) {
                this.OooOOoo.OooOOO0(interfaceC5498xt.OooO0oO());
                try {
                    interfaceC5498xt.flush();
                } finally {
                    this.OooOOoo.OooOO0o();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.dg$OooO0O0 */
    public final class OooO0O0 implements InterfaceC1509du {
        public final Iz OooOOoo = new Iz();

        public OooO0O0() {
        }

        @Override // com.ninja.engine.InterfaceC1509du
        public Iz OooO0oO() {
            return this.OooOOoo;
        }

        @Override // com.ninja.engine.InterfaceC1509du
        public long Oooo0(C2794o0Oo0Oo c2794o0Oo0Oo, long j) throws IOException {
            synchronized (C1491dg.this.OooO0O0) {
                try {
                    if (C1491dg.this.OooO0Oo) {
                        throw new IllegalStateException("closed");
                    }
                    while (C1491dg.this.OooO0O0.o00000oo() == 0) {
                        C1491dg c1491dg = C1491dg.this;
                        if (c1491dg.OooO0OO) {
                            return -1L;
                        }
                        this.OooOOoo.OooOO0O(c1491dg.OooO0O0);
                    }
                    long jOooo0 = C1491dg.this.OooO0O0.Oooo0(c2794o0Oo0Oo, j);
                    C1491dg.this.OooO0O0.notifyAll();
                    return jOooo0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.ninja.engine.InterfaceC1509du, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            synchronized (C1491dg.this.OooO0O0) {
                C1491dg c1491dg = C1491dg.this;
                c1491dg.OooO0Oo = true;
                c1491dg.OooO0O0.notifyAll();
            }
        }
    }

    public C1491dg(long j) {
        if (j >= 1) {
            this.OooO00o = j;
            return;
        }
        throw new IllegalArgumentException("maxBufferSize < 1: " + j);
    }

    public void OooO0O0(InterfaceC5498xt interfaceC5498xt) throws IOException {
        boolean z;
        C2794o0Oo0Oo c2794o0Oo0Oo;
        while (true) {
            synchronized (this.OooO0O0) {
                try {
                    if (this.OooO0oO != null) {
                        throw new IllegalStateException("sink already folded");
                    }
                    if (this.OooO0O0.Oooo00O()) {
                        this.OooO0Oo = true;
                        this.OooO0oO = interfaceC5498xt;
                        return;
                    } else {
                        z = this.OooO0OO;
                        c2794o0Oo0Oo = new C2794o0Oo0Oo();
                        C2794o0Oo0Oo c2794o0Oo0Oo2 = this.OooO0O0;
                        c2794o0Oo0Oo.OooOOO(c2794o0Oo0Oo2, c2794o0Oo0Oo2.OooOo00);
                        this.OooO0O0.notifyAll();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            try {
                interfaceC5498xt.OooOOO(c2794o0Oo0Oo, c2794o0Oo0Oo.OooOo00);
                if (z) {
                    interfaceC5498xt.close();
                } else {
                    interfaceC5498xt.flush();
                }
            } catch (Throwable th2) {
                synchronized (this.OooO0O0) {
                    this.OooO0Oo = true;
                    this.OooO0O0.notifyAll();
                    throw th2;
                }
            }
        }
    }

    public final InterfaceC5498xt OooO0OO() {
        return this.OooO0o0;
    }

    public final InterfaceC1509du OooO0Oo() {
        return this.OooO0o;
    }
}
