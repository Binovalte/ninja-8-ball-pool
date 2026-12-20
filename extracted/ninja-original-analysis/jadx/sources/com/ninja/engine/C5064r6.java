package com.ninja.engine;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.ninja.engine.r6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5064r6<T> implements InterfaceC1844iz<T> {

    /* JADX INFO: renamed from: com.ninja.engine.r6$OooO00o */
    public class OooO00o implements InterfaceC1844iz.OooO0O0<T> {
        public static final int OooO0o = 1;
        public static final int OooO0oO = 2;
        public static final int OooO0oo = 3;
        public final OooO0OO OooO00o = new OooO0OO();
        public final Handler OooO0O0 = new Handler(Looper.getMainLooper());
        public Runnable OooO0OO = new RunnableC0140OooO00o();
        public final /* synthetic */ InterfaceC1844iz.OooO0O0 OooO0Oo;

        /* JADX INFO: renamed from: com.ninja.engine.r6$OooO00o$OooO00o, reason: collision with other inner class name */
        public class RunnableC0140OooO00o implements Runnable {
            public RunnableC0140OooO00o() {
            }

            @Override // java.lang.Runnable
            public void run() {
                while (true) {
                    C5065OooO0Oo c5065OooO0OoOooO00o = OooO00o.this.OooO00o.OooO00o();
                    if (c5065OooO0OoOooO00o == null) {
                        return;
                    }
                    int i = c5065OooO0OoOooO00o.OooO0O0;
                    if (i == 1) {
                        OooO00o.this.OooO0Oo.OooO0OO(c5065OooO0OoOooO00o.OooO0OO, c5065OooO0OoOooO00o.OooO0Oo);
                    } else if (i == 2) {
                        OooO00o.this.OooO0Oo.OooO00o(c5065OooO0OoOooO00o.OooO0OO, (C5323uz.OooO00o) c5065OooO0OoOooO00o.OooO0oo);
                    } else if (i != 3) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Unsupported message, what=");
                        sb.append(c5065OooO0OoOooO00o.OooO0O0);
                    } else {
                        OooO00o.this.OooO0Oo.OooO0O0(c5065OooO0OoOooO00o.OooO0OO, c5065OooO0OoOooO00o.OooO0Oo);
                    }
                }
            }
        }

        public OooO00o(InterfaceC1844iz.OooO0O0 oooO0O0) {
            this.OooO0Oo = oooO0O0;
        }

        @Override // com.ninja.engine.InterfaceC1844iz.OooO0O0
        public void OooO00o(int i, C5323uz.OooO00o<T> oooO00o) {
            OooO0Oo(C5065OooO0Oo.OooO0OO(2, i, oooO00o));
        }

        @Override // com.ninja.engine.InterfaceC1844iz.OooO0O0
        public void OooO0O0(int i, int i2) {
            OooO0Oo(C5065OooO0Oo.OooO00o(3, i, i2));
        }

        @Override // com.ninja.engine.InterfaceC1844iz.OooO0O0
        public void OooO0OO(int i, int i2) {
            OooO0Oo(C5065OooO0Oo.OooO00o(1, i, i2));
        }

        public final void OooO0Oo(C5065OooO0Oo c5065OooO0Oo) {
            this.OooO00o.OooO0OO(c5065OooO0Oo);
            this.OooO0O0.post(this.OooO0OO);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.r6$OooO0O0 */
    public class OooO0O0 implements InterfaceC1844iz.OooO00o<T> {
        public static final int OooO = 3;
        public static final int OooO0oO = 1;
        public static final int OooO0oo = 2;
        public static final int OooOO0 = 4;
        public final OooO0OO OooO00o = new OooO0OO();
        public final Executor OooO0O0 = AsyncTask.THREAD_POOL_EXECUTOR;
        public AtomicBoolean OooO0OO = new AtomicBoolean(false);
        public Runnable OooO0Oo = new OooO00o();
        public final /* synthetic */ InterfaceC1844iz.OooO00o OooO0o0;

        /* JADX INFO: renamed from: com.ninja.engine.r6$OooO0O0$OooO00o */
        public class OooO00o implements Runnable {
            public OooO00o() {
            }

            @Override // java.lang.Runnable
            public void run() {
                while (true) {
                    C5065OooO0Oo c5065OooO0OoOooO00o = OooO0O0.this.OooO00o.OooO00o();
                    if (c5065OooO0OoOooO00o == null) {
                        OooO0O0.this.OooO0OO.set(false);
                        return;
                    }
                    int i = c5065OooO0OoOooO00o.OooO0O0;
                    if (i == 1) {
                        OooO0O0.this.OooO00o.OooO0O0(1);
                        OooO0O0.this.OooO0o0.OooO0Oo(c5065OooO0OoOooO00o.OooO0OO);
                    } else if (i == 2) {
                        OooO0O0.this.OooO00o.OooO0O0(2);
                        OooO0O0.this.OooO00o.OooO0O0(3);
                        OooO0O0.this.OooO0o0.OooO00o(c5065OooO0OoOooO00o.OooO0OO, c5065OooO0OoOooO00o.OooO0Oo, c5065OooO0OoOooO00o.OooO0o0, c5065OooO0OoOooO00o.OooO0o, c5065OooO0OoOooO00o.OooO0oO);
                    } else if (i == 3) {
                        OooO0O0.this.OooO0o0.OooO0OO(c5065OooO0OoOooO00o.OooO0OO, c5065OooO0OoOooO00o.OooO0Oo);
                    } else if (i != 4) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Unsupported message, what=");
                        sb.append(c5065OooO0OoOooO00o.OooO0O0);
                    } else {
                        OooO0O0.this.OooO0o0.OooO0O0((C5323uz.OooO00o) c5065OooO0OoOooO00o.OooO0oo);
                    }
                }
            }
        }

        public OooO0O0(InterfaceC1844iz.OooO00o oooO00o) {
            this.OooO0o0 = oooO00o;
        }

        @Override // com.ninja.engine.InterfaceC1844iz.OooO00o
        public void OooO00o(int i, int i2, int i3, int i4, int i5) {
            OooO0oO(C5065OooO0Oo.OooO0O0(2, i, i2, i3, i4, i5, null));
        }

        @Override // com.ninja.engine.InterfaceC1844iz.OooO00o
        public void OooO0O0(C5323uz.OooO00o<T> oooO00o) {
            OooO0o(C5065OooO0Oo.OooO0OO(4, 0, oooO00o));
        }

        @Override // com.ninja.engine.InterfaceC1844iz.OooO00o
        public void OooO0OO(int i, int i2) {
            OooO0o(C5065OooO0Oo.OooO00o(3, i, i2));
        }

        @Override // com.ninja.engine.InterfaceC1844iz.OooO00o
        public void OooO0Oo(int i) {
            OooO0oO(C5065OooO0Oo.OooO0OO(1, i, null));
        }

        public final void OooO0o(C5065OooO0Oo c5065OooO0Oo) {
            this.OooO00o.OooO0OO(c5065OooO0Oo);
            OooO0o0();
        }

        public final void OooO0o0() {
            if (this.OooO0OO.compareAndSet(false, true)) {
                this.OooO0O0.execute(this.OooO0Oo);
            }
        }

        public final void OooO0oO(C5065OooO0Oo c5065OooO0Oo) {
            this.OooO00o.OooO0Oo(c5065OooO0Oo);
            OooO0o0();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.r6$OooO0OO */
    public static class OooO0OO {
        public C5065OooO0Oo OooO00o;
        public final Object OooO0O0 = new Object();

        public C5065OooO0Oo OooO00o() {
            synchronized (this.OooO0O0) {
                try {
                    C5065OooO0Oo c5065OooO0Oo = this.OooO00o;
                    if (c5065OooO0Oo == null) {
                        return null;
                    }
                    this.OooO00o = c5065OooO0Oo.OooO00o;
                    return c5065OooO0Oo;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void OooO0O0(int i) {
            C5065OooO0Oo c5065OooO0Oo;
            synchronized (this.OooO0O0) {
                while (true) {
                    try {
                        c5065OooO0Oo = this.OooO00o;
                        if (c5065OooO0Oo == null || c5065OooO0Oo.OooO0O0 != i) {
                            break;
                        }
                        this.OooO00o = c5065OooO0Oo.OooO00o;
                        c5065OooO0Oo.OooO0Oo();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (c5065OooO0Oo != null) {
                    C5065OooO0Oo c5065OooO0Oo2 = c5065OooO0Oo.OooO00o;
                    while (c5065OooO0Oo2 != null) {
                        C5065OooO0Oo c5065OooO0Oo3 = c5065OooO0Oo2.OooO00o;
                        if (c5065OooO0Oo2.OooO0O0 == i) {
                            c5065OooO0Oo.OooO00o = c5065OooO0Oo3;
                            c5065OooO0Oo2.OooO0Oo();
                        } else {
                            c5065OooO0Oo = c5065OooO0Oo2;
                        }
                        c5065OooO0Oo2 = c5065OooO0Oo3;
                    }
                }
            }
        }

        public void OooO0OO(C5065OooO0Oo c5065OooO0Oo) {
            synchronized (this.OooO0O0) {
                try {
                    C5065OooO0Oo c5065OooO0Oo2 = this.OooO00o;
                    if (c5065OooO0Oo2 == null) {
                        this.OooO00o = c5065OooO0Oo;
                        return;
                    }
                    while (true) {
                        C5065OooO0Oo c5065OooO0Oo3 = c5065OooO0Oo2.OooO00o;
                        if (c5065OooO0Oo3 == null) {
                            c5065OooO0Oo2.OooO00o = c5065OooO0Oo;
                            return;
                        }
                        c5065OooO0Oo2 = c5065OooO0Oo3;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void OooO0Oo(C5065OooO0Oo c5065OooO0Oo) {
            synchronized (this.OooO0O0) {
                c5065OooO0Oo.OooO00o = this.OooO00o;
                this.OooO00o = c5065OooO0Oo;
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.r6$OooO0Oo, reason: case insensitive filesystem */
    public static class C5065OooO0Oo {
        public static C5065OooO0Oo OooO;
        public static final Object OooOO0 = new Object();
        public C5065OooO0Oo OooO00o;
        public int OooO0O0;
        public int OooO0OO;
        public int OooO0Oo;
        public int OooO0o;
        public int OooO0o0;
        public int OooO0oO;
        public Object OooO0oo;

        public static C5065OooO0Oo OooO00o(int i, int i2, int i3) {
            return OooO0O0(i, i2, i3, 0, 0, 0, null);
        }

        public static C5065OooO0Oo OooO0O0(int i, int i2, int i3, int i4, int i5, int i6, Object obj) {
            C5065OooO0Oo c5065OooO0Oo;
            synchronized (OooOO0) {
                try {
                    c5065OooO0Oo = OooO;
                    if (c5065OooO0Oo == null) {
                        c5065OooO0Oo = new C5065OooO0Oo();
                    } else {
                        OooO = c5065OooO0Oo.OooO00o;
                        c5065OooO0Oo.OooO00o = null;
                    }
                    c5065OooO0Oo.OooO0O0 = i;
                    c5065OooO0Oo.OooO0OO = i2;
                    c5065OooO0Oo.OooO0Oo = i3;
                    c5065OooO0Oo.OooO0o0 = i4;
                    c5065OooO0Oo.OooO0o = i5;
                    c5065OooO0Oo.OooO0oO = i6;
                    c5065OooO0Oo.OooO0oo = obj;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return c5065OooO0Oo;
        }

        public static C5065OooO0Oo OooO0OO(int i, int i2, Object obj) {
            return OooO0O0(i, i2, 0, 0, 0, 0, obj);
        }

        public void OooO0Oo() {
            this.OooO00o = null;
            this.OooO0oO = 0;
            this.OooO0o = 0;
            this.OooO0o0 = 0;
            this.OooO0Oo = 0;
            this.OooO0OO = 0;
            this.OooO0O0 = 0;
            this.OooO0oo = null;
            synchronized (OooOO0) {
                try {
                    C5065OooO0Oo c5065OooO0Oo = OooO;
                    if (c5065OooO0Oo != null) {
                        this.OooO00o = c5065OooO0Oo;
                    }
                    OooO = this;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.ninja.engine.InterfaceC1844iz
    public InterfaceC1844iz.OooO0O0<T> OooO00o(InterfaceC1844iz.OooO0O0<T> oooO0O0) {
        return new OooO00o(oooO0O0);
    }

    @Override // com.ninja.engine.InterfaceC1844iz
    public InterfaceC1844iz.OooO00o<T> OooO0O0(InterfaceC1844iz.OooO00o<T> oooO00o) {
        return new OooO0O0(oooO00o);
    }
}
