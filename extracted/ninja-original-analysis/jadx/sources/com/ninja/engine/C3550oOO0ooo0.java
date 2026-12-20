package com.ninja.engine;

import android.util.Log;
import java.io.File;
import java.io.IOException;

/* JADX INFO: renamed from: com.ninja.engine.oOO0ooo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3550oOO0ooo0 implements InterfaceC3538oOO0oo0 {
    public static C3550oOO0ooo0 OooO = null;
    public static final String OooO0o = "DiskLruCacheWrapper";
    public static final int OooO0oO = 1;
    public static final int OooO0oo = 1;
    public final File OooO0O0;
    public final long OooO0OO;
    public C3545oOO0ooOO OooO0o0;
    public final C3537oOO0oo OooO0Oo = new C3537oOO0oo();
    public final C1433co OooO00o = new C1433co();

    @Deprecated
    public C3550oOO0ooo0(File file, long j) {
        this.OooO0O0 = file;
        this.OooO0OO = j;
    }

    public static InterfaceC3538oOO0oo0 OooO0Oo(File file, long j) {
        return new C3550oOO0ooo0(file, j);
    }

    @Deprecated
    public static synchronized InterfaceC3538oOO0oo0 OooO0o0(File file, long j) {
        try {
            if (OooO == null) {
                OooO = new C3550oOO0ooo0(file, j);
            }
        } catch (Throwable th) {
            throw th;
        }
        return OooO;
    }

    @Override // com.ninja.engine.InterfaceC3538oOO0oo0
    public void OooO00o(InterfaceC4889ooooOoO interfaceC4889ooooOoO) {
        try {
            OooO0o().o00oO0o(this.OooO00o.OooO0O0(interfaceC4889ooooOoO));
        } catch (IOException unused) {
            Log.isLoggable(OooO0o, 5);
        }
    }

    @Override // com.ninja.engine.InterfaceC3538oOO0oo0
    public void OooO0O0(InterfaceC4889ooooOoO interfaceC4889ooooOoO, InterfaceC3538oOO0oo0.OooO0O0 oooO0O0) {
        String strOooO0O0 = this.OooO00o.OooO0O0(interfaceC4889ooooOoO);
        this.OooO0Oo.OooO00o(strOooO0O0);
        try {
            if (Log.isLoggable(OooO0o, 2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Put: Obtained: ");
                sb.append(strOooO0O0);
                sb.append(" for for Key: ");
                sb.append(interfaceC4889ooooOoO);
            }
            try {
                C3545oOO0ooOO c3545oOO0ooOOOooO0o = OooO0o();
                if (c3545oOO0ooOOOooO0o.OoooOO0(strOooO0O0) != null) {
                    this.OooO0Oo.OooO0O0(strOooO0O0);
                    return;
                }
                C3545oOO0ooOO.OooO0OO oooO0OOOooo0O0 = c3545oOO0ooOOOooO0o.Oooo0O0(strOooO0O0);
                if (oooO0OOOooo0O0 == null) {
                    throw new IllegalStateException("Had two simultaneous puts for: " + strOooO0O0);
                }
                try {
                    if (oooO0O0.OooO00o(oooO0OOOooo0O0.OooO0o(0))) {
                        oooO0OOOooo0O0.OooO0o0();
                    }
                    oooO0OOOooo0O0.OooO0O0();
                    this.OooO0Oo.OooO0O0(strOooO0O0);
                } catch (Throwable th) {
                    oooO0OOOooo0O0.OooO0O0();
                    throw th;
                }
            } catch (IOException unused) {
                Log.isLoggable(OooO0o, 5);
            }
        } catch (Throwable th2) {
            this.OooO0Oo.OooO0O0(strOooO0O0);
            throw th2;
        }
    }

    @Override // com.ninja.engine.InterfaceC3538oOO0oo0
    public File OooO0OO(InterfaceC4889ooooOoO interfaceC4889ooooOoO) {
        String strOooO0O0 = this.OooO00o.OooO0O0(interfaceC4889ooooOoO);
        if (Log.isLoggable(OooO0o, 2)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Get: Obtained: ");
            sb.append(strOooO0O0);
            sb.append(" for for Key: ");
            sb.append(interfaceC4889ooooOoO);
        }
        try {
            C3545oOO0ooOO.C3547OooO0o0 c3547OooO0o0OoooOO0 = OooO0o().OoooOO0(strOooO0O0);
            if (c3547OooO0o0OoooOO0 != null) {
                return c3547OooO0o0OoooOO0.OooO0O0(0);
            }
            return null;
        } catch (IOException unused) {
            Log.isLoggable(OooO0o, 5);
            return null;
        }
    }

    public final synchronized C3545oOO0ooOO OooO0o() throws IOException {
        try {
            if (this.OooO0o0 == null) {
                this.OooO0o0 = C3545oOO0ooOO.Oooooo(this.OooO0O0, 1, 1, this.OooO0OO);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.OooO0o0;
    }

    public final synchronized void OooO0oO() {
        this.OooO0o0 = null;
    }

    @Override // com.ninja.engine.InterfaceC3538oOO0oo0
    public synchronized void clear() {
        try {
            try {
                OooO0o().OooOoOO();
            } catch (IOException unused) {
                Log.isLoggable(OooO0o, 5);
            }
            OooO0oO();
        } catch (Throwable th) {
            OooO0oO();
            throw th;
        }
    }
}
