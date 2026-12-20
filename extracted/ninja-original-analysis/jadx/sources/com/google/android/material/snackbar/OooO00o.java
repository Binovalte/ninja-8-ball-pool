package com.google.android.material.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class OooO00o {
    public static final int OooO0o = 1500;
    public static final int OooO0o0 = 0;
    public static final int OooO0oO = 2750;
    public static OooO00o OooO0oo;

    @InterfaceC1485da
    public final Object OooO00o = new Object();

    @InterfaceC1485da
    public final Handler OooO0O0 = new Handler(Looper.getMainLooper(), new C0058OooO00o());

    @InterfaceC0711Ka
    public OooO0OO OooO0OO;

    @InterfaceC0711Ka
    public OooO0OO OooO0Oo;

    /* JADX INFO: renamed from: com.google.android.material.snackbar.OooO00o$OooO00o, reason: collision with other inner class name */
    public class C0058OooO00o implements Handler.Callback {
        public C0058OooO00o() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(@InterfaceC1485da Message message) {
            if (message.what != 0) {
                return false;
            }
            OooO00o.this.OooO0Oo((OooO0OO) message.obj);
            return true;
        }
    }

    public interface OooO0O0 {
        void OooO00o();

        void OooO0O0(int i);
    }

    public static class OooO0OO {

        @InterfaceC1485da
        public final WeakReference<OooO0O0> OooO00o;
        public int OooO0O0;
        public boolean OooO0OO;

        public OooO0OO(int i, OooO0O0 oooO0O0) {
            this.OooO00o = new WeakReference<>(oooO0O0);
            this.OooO0O0 = i;
        }

        public boolean OooO00o(@InterfaceC0711Ka OooO0O0 oooO0O0) {
            return oooO0O0 != null && this.OooO00o.get() == oooO0O0;
        }
    }

    public static OooO00o OooO0OO() {
        if (OooO0oo == null) {
            OooO0oo = new OooO00o();
        }
        return OooO0oo;
    }

    public void OooO(OooO0O0 oooO0O0) {
        synchronized (this.OooO00o) {
            try {
                if (OooO0oO(oooO0O0)) {
                    this.OooO0OO = null;
                    if (this.OooO0Oo != null) {
                        OooOOOO();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean OooO00o(@InterfaceC1485da OooO0OO oooO0OO, int i) {
        OooO0O0 oooO0O0 = oooO0OO.OooO00o.get();
        if (oooO0O0 == null) {
            return false;
        }
        this.OooO0O0.removeCallbacksAndMessages(oooO0OO);
        oooO0O0.OooO0O0(i);
        return true;
    }

    public void OooO0O0(OooO0O0 oooO0O0, int i) {
        OooO0OO oooO0OO;
        synchronized (this.OooO00o) {
            try {
                if (OooO0oO(oooO0O0)) {
                    oooO0OO = this.OooO0OO;
                } else if (OooO0oo(oooO0O0)) {
                    oooO0OO = this.OooO0Oo;
                }
                OooO00o(oooO0OO, i);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void OooO0Oo(@InterfaceC1485da OooO0OO oooO0OO) {
        synchronized (this.OooO00o) {
            try {
                if (this.OooO0OO == oooO0OO || this.OooO0Oo == oooO0OO) {
                    OooO00o(oooO0OO, 2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean OooO0o(OooO0O0 oooO0O0) {
        boolean z;
        synchronized (this.OooO00o) {
            try {
                z = OooO0oO(oooO0O0) || OooO0oo(oooO0O0);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public boolean OooO0o0(OooO0O0 oooO0O0) {
        boolean zOooO0oO;
        synchronized (this.OooO00o) {
            zOooO0oO = OooO0oO(oooO0O0);
        }
        return zOooO0oO;
    }

    public final boolean OooO0oO(OooO0O0 oooO0O0) {
        OooO0OO oooO0OO = this.OooO0OO;
        return oooO0OO != null && oooO0OO.OooO00o(oooO0O0);
    }

    public final boolean OooO0oo(OooO0O0 oooO0O0) {
        OooO0OO oooO0OO = this.OooO0Oo;
        return oooO0OO != null && oooO0OO.OooO00o(oooO0O0);
    }

    public void OooOO0(OooO0O0 oooO0O0) {
        synchronized (this.OooO00o) {
            try {
                if (OooO0oO(oooO0O0)) {
                    OooOOO0(this.OooO0OO);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void OooOO0O(OooO0O0 oooO0O0) {
        synchronized (this.OooO00o) {
            try {
                if (OooO0oO(oooO0O0)) {
                    OooO0OO oooO0OO = this.OooO0OO;
                    if (!oooO0OO.OooO0OO) {
                        oooO0OO.OooO0OO = true;
                        this.OooO0O0.removeCallbacksAndMessages(oooO0OO);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void OooOO0o(OooO0O0 oooO0O0) {
        synchronized (this.OooO00o) {
            try {
                if (OooO0oO(oooO0O0)) {
                    OooO0OO oooO0OO = this.OooO0OO;
                    if (oooO0OO.OooO0OO) {
                        oooO0OO.OooO0OO = false;
                        OooOOO0(oooO0OO);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void OooOOO(int i, OooO0O0 oooO0O0) {
        synchronized (this.OooO00o) {
            try {
                if (OooO0oO(oooO0O0)) {
                    OooO0OO oooO0OO = this.OooO0OO;
                    oooO0OO.OooO0O0 = i;
                    this.OooO0O0.removeCallbacksAndMessages(oooO0OO);
                    OooOOO0(this.OooO0OO);
                    return;
                }
                if (OooO0oo(oooO0O0)) {
                    this.OooO0Oo.OooO0O0 = i;
                } else {
                    this.OooO0Oo = new OooO0OO(i, oooO0O0);
                }
                OooO0OO oooO0OO2 = this.OooO0OO;
                if (oooO0OO2 == null || !OooO00o(oooO0OO2, 4)) {
                    this.OooO0OO = null;
                    OooOOOO();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void OooOOO0(@InterfaceC1485da OooO0OO oooO0OO) {
        int i = oooO0OO.OooO0O0;
        if (i == -2) {
            return;
        }
        if (i <= 0) {
            i = i == -1 ? 1500 : OooO0oO;
        }
        this.OooO0O0.removeCallbacksAndMessages(oooO0OO);
        Handler handler = this.OooO0O0;
        handler.sendMessageDelayed(Message.obtain(handler, 0, oooO0OO), i);
    }

    public final void OooOOOO() {
        OooO0OO oooO0OO = this.OooO0Oo;
        if (oooO0OO != null) {
            this.OooO0OO = oooO0OO;
            this.OooO0Oo = null;
            OooO0O0 oooO0O0 = oooO0OO.OooO00o.get();
            if (oooO0O0 != null) {
                oooO0O0.OooO00o();
            } else {
                this.OooO0OO = null;
            }
        }
    }
}
