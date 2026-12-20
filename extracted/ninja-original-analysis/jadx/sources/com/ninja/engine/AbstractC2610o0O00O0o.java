package com.ninja.engine;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.ninja.engine.o0O00O0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2610o0O00O0o<D> extends C3081o0ooOO00<D> {
    public static final String OooOOOo = "AsyncTaskLoader";
    public static final boolean OooOOo0 = false;
    public final Executor OooOO0;
    public volatile AbstractC2610o0O00O0o<D>.OooO00o OooOO0O;
    public volatile AbstractC2610o0O00O0o<D>.OooO00o OooOO0o;
    public long OooOOO;
    public long OooOOO0;
    public Handler OooOOOO;

    /* JADX INFO: renamed from: com.ninja.engine.o0O00O0o$OooO00o */
    public final class OooO00o extends L6<Void, Void, D> implements Runnable {
        public final CountDownLatch Oooo0 = new CountDownLatch(1);
        public boolean Oooo0O0;

        public OooO00o() {
        }

        @Override // com.ninja.engine.L6
        public void OooOOO(D d) {
            try {
                AbstractC2610o0O00O0o.this.Oooo000(this, d);
            } finally {
                this.Oooo0.countDown();
            }
        }

        @Override // com.ninja.engine.L6
        public void OooOOO0(D d) {
            try {
                AbstractC2610o0O00O0o.this.OooOooo(this, d);
            } finally {
                this.Oooo0.countDown();
            }
        }

        @Override // com.ninja.engine.L6
        /* JADX INFO: renamed from: OooOo0, reason: merged with bridge method [inline-methods] */
        public D OooO0O0(Void... voidArr) {
            try {
                return (D) AbstractC2610o0O00O0o.this.Oooo0OO();
            } catch (C5031qc e) {
                if (OooOO0O()) {
                    return null;
                }
                throw e;
            }
        }

        public void OooOo0O() {
            try {
                this.Oooo0.await();
            } catch (InterruptedException unused) {
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.Oooo0O0 = false;
            AbstractC2610o0O00O0o.this.Oooo00O();
        }
    }

    public AbstractC2610o0O00O0o(@InterfaceC1485da Context context) {
        this(context, L6.OooOooO);
    }

    @Override // com.ninja.engine.C3081o0ooOO00
    @Deprecated
    public void OooO0oO(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.OooO0oO(str, fileDescriptor, printWriter, strArr);
        if (this.OooOO0O != null) {
            printWriter.print(str);
            printWriter.print("mTask=");
            printWriter.print(this.OooOO0O);
            printWriter.print(" waiting=");
            printWriter.println(this.OooOO0O.Oooo0O0);
        }
        if (this.OooOO0o != null) {
            printWriter.print(str);
            printWriter.print("mCancellingTask=");
            printWriter.print(this.OooOO0o);
            printWriter.print(" waiting=");
            printWriter.println(this.OooOO0o.Oooo0O0);
        }
        if (this.OooOOO0 != 0) {
            printWriter.print(str);
            printWriter.print("mUpdateThrottle=");
            Gz.OooO0OO(this.OooOOO0, printWriter);
            printWriter.print(" mLastLoadCompleteTime=");
            Gz.OooO0O0(this.OooOOO, SystemClock.uptimeMillis(), printWriter);
            printWriter.println();
        }
    }

    @Override // com.ninja.engine.C3081o0ooOO00
    public boolean OooOOOO() {
        if (this.OooOO0O == null) {
            return false;
        }
        if (!this.OooO0o0) {
            this.OooO0oo = true;
        }
        if (this.OooOO0o != null) {
            if (this.OooOO0O.Oooo0O0) {
                this.OooOO0O.Oooo0O0 = false;
                this.OooOOOO.removeCallbacks(this.OooOO0O);
            }
            this.OooOO0O = null;
            return false;
        }
        if (this.OooOO0O.Oooo0O0) {
            this.OooOO0O.Oooo0O0 = false;
            this.OooOOOO.removeCallbacks(this.OooOO0O);
            this.OooOO0O = null;
            return false;
        }
        boolean zOooO00o = this.OooOO0O.OooO00o(false);
        if (zOooO00o) {
            this.OooOO0o = this.OooOO0O;
            OooOooO();
        }
        this.OooOO0O = null;
        return zOooO00o;
    }

    @Override // com.ninja.engine.C3081o0ooOO00
    public void OooOOo0() {
        super.OooOOo0();
        OooO0O0();
        this.OooOO0O = new OooO00o();
        Oooo00O();
    }

    public void OooOooo(AbstractC2610o0O00O0o<D>.OooO00o oooO00o, D d) {
        Oooo0O0(d);
        if (this.OooOO0o == oooO00o) {
            OooOo();
            this.OooOOO = SystemClock.uptimeMillis();
            this.OooOO0o = null;
            OooO0o0();
            Oooo00O();
        }
    }

    @InterfaceC0711Ka
    public abstract D Oooo0();

    public void Oooo000(AbstractC2610o0O00O0o<D>.OooO00o oooO00o, D d) {
        if (this.OooOO0O != oooO00o) {
            OooOooo(oooO00o, d);
            return;
        }
        if (OooOO0O()) {
            Oooo0O0(d);
            return;
        }
        OooO0OO();
        this.OooOOO = SystemClock.uptimeMillis();
        this.OooOO0O = null;
        OooO0o(d);
    }

    public void Oooo00O() {
        if (this.OooOO0o != null || this.OooOO0O == null) {
            return;
        }
        if (this.OooOO0O.Oooo0O0) {
            this.OooOO0O.Oooo0O0 = false;
            this.OooOOOO.removeCallbacks(this.OooOO0O);
        }
        if (this.OooOOO0 <= 0 || SystemClock.uptimeMillis() >= this.OooOOO + this.OooOOO0) {
            this.OooOO0O.OooO0o0(this.OooOO0, null);
        } else {
            this.OooOO0O.Oooo0O0 = true;
            this.OooOOOO.postAtTime(this.OooOO0O, this.OooOOO + this.OooOOO0);
        }
    }

    public boolean Oooo00o() {
        return this.OooOO0o != null;
    }

    @InterfaceC0711Ka
    public D Oooo0OO() {
        return Oooo0();
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public void Oooo0o() {
        AbstractC2610o0O00O0o<D>.OooO00o oooO00o = this.OooOO0O;
        if (oooO00o != null) {
            oooO00o.OooOo0O();
        }
    }

    public void Oooo0o0(long j) {
        this.OooOOO0 = j;
        if (j != 0) {
            this.OooOOOO = new Handler();
        }
    }

    public AbstractC2610o0O00O0o(@InterfaceC1485da Context context, @InterfaceC1485da Executor executor) {
        super(context);
        this.OooOOO = -10000L;
        this.OooOO0 = executor;
    }

    public void OooOooO() {
    }

    public void Oooo0O0(@InterfaceC0711Ka D d) {
    }
}
