package com.ninja.engine;

import android.os.CancellationSignal;

/* JADX INFO: renamed from: com.ninja.engine.o0o00oo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class C2905o0o00oo0 {
    public boolean OooO00o;
    public OooO00o OooO0O0;
    public Object OooO0OO;
    public boolean OooO0Oo;

    /* JADX INFO: renamed from: com.ninja.engine.o0o00oo0$OooO00o */
    public interface OooO00o {
        void onCancel();
    }

    public void OooO00o() {
        synchronized (this) {
            try {
                if (this.OooO00o) {
                    return;
                }
                this.OooO00o = true;
                this.OooO0Oo = true;
                OooO00o oooO00o = this.OooO0O0;
                Object obj = this.OooO0OO;
                if (oooO00o != null) {
                    try {
                        oooO00o.onCancel();
                    } catch (Throwable th) {
                        synchronized (this) {
                            this.OooO0Oo = false;
                            notifyAll();
                            throw th;
                        }
                    }
                }
                if (obj != null) {
                    ((CancellationSignal) obj).cancel();
                }
                synchronized (this) {
                    this.OooO0Oo = false;
                    notifyAll();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @InterfaceC0711Ka
    public Object OooO0O0() {
        Object obj;
        synchronized (this) {
            try {
                if (this.OooO0OO == null) {
                    CancellationSignal cancellationSignal = new CancellationSignal();
                    this.OooO0OO = cancellationSignal;
                    if (this.OooO00o) {
                        cancellationSignal.cancel();
                    }
                }
                obj = this.OooO0OO;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    public boolean OooO0OO() {
        boolean z;
        synchronized (this) {
            z = this.OooO00o;
        }
        return z;
    }

    public void OooO0Oo(@InterfaceC0711Ka OooO00o oooO00o) {
        synchronized (this) {
            try {
                OooO0o();
                if (this.OooO0O0 == oooO00o) {
                    return;
                }
                this.OooO0O0 = oooO00o;
                if (this.OooO00o && oooO00o != null) {
                    oooO00o.onCancel();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void OooO0o() {
        while (this.OooO0Oo) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    public void OooO0o0() {
        if (OooO0OO()) {
            throw new C5031qc();
        }
    }
}
