package com.ninja.engine;

import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Future;

/* JADX INFO: renamed from: com.ninja.engine.oOOOoo00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3636oOOOoo00 {
    public long OooO;
    public EnumC0573Fh OooO00o;
    public Object OooO0O0;
    public String OooO0OO;
    public String OooO0Oo;
    public int OooO0o;
    public String OooO0o0;
    public Future OooO0oO;
    public long OooO0oo;
    public int OooOO0;
    public int OooOO0O;
    public String OooOO0o;
    public InterfaceC0839Ob OooOOO;
    public InterfaceC1143Wb OooOOO0;
    public InterfaceC1285ac OooOOOO;
    public InterfaceC1094Ub OooOOOo;
    public int OooOOo;
    public InterfaceC0712Kb OooOOo0;
    public HashMap<String, List<String>> OooOOoo;
    public EnumC5317uv OooOo00;

    /* JADX INFO: renamed from: com.ninja.engine.oOOOoo00$OooO00o */
    public class OooO00o implements Runnable {
        public final /* synthetic */ C3820oOoO0ooO OooOOoo;

        public OooO00o(C3820oOoO0ooO c3820oOoO0ooO) {
            this.OooOOoo = c3820oOoO0ooO;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C3636oOOOoo00.this.OooOOO != null) {
                C3636oOOOoo00.this.OooOOO.OooO00o(this.OooOOoo);
            }
            C3636oOOOoo00.this.OooOOO();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOOoo00$OooO0O0 */
    public class OooO0O0 implements Runnable {
        public OooO0O0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C3636oOOOoo00.this.OooOOO != null) {
                C3636oOOOoo00.this.OooOOO.OooO0O0();
            }
            C3636oOOOoo00.this.OooOOO();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOOoo00$OooO0OO */
    public class OooO0OO implements Runnable {
        public OooO0OO() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C3636oOOOoo00.this.OooOOOO != null) {
                C3636oOOOoo00.this.OooOOOO.OooO00o();
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOOoo00$OooO0Oo, reason: case insensitive filesystem */
    public class RunnableC3637OooO0Oo implements Runnable {
        public RunnableC3637OooO0Oo() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C3636oOOOoo00.this.OooOOOo != null) {
                C3636oOOOoo00.this.OooOOOo.OooO00o();
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOOoo00$OooO0o0, reason: case insensitive filesystem */
    public class RunnableC3638OooO0o0 implements Runnable {
        public RunnableC3638OooO0o0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C3636oOOOoo00.this.OooOOo0 != null) {
                C3636oOOOoo00.this.OooOOo0.onCancel();
            }
        }
    }

    public C3636oOOOoo00(oOOOO00O ooooo00o) {
        this.OooO0OO = ooooo00o.OooO00o;
        this.OooO0Oo = ooooo00o.OooO0O0;
        this.OooO0o0 = ooooo00o.OooO0OO;
        this.OooOOoo = ooooo00o.OooO;
        this.OooO00o = ooooo00o.OooO0Oo;
        this.OooO0O0 = ooooo00o.OooO0o0;
        int i = ooooo00o.OooO0o;
        this.OooOO0 = i == 0 ? OooOoO() : i;
        int i2 = ooooo00o.OooO0oO;
        this.OooOO0O = i2 == 0 ? OooOOOo() : i2;
        this.OooOO0o = ooooo00o.OooO0oo;
    }

    public void OooO() {
        if (this.OooOo00 != EnumC5317uv.CANCELLED) {
            C3324oO0Oo00.OooO0O0().OooO00o().OooO0OO().execute(new RunnableC3637OooO0Oo());
        }
    }

    public void OooO0o() {
        this.OooOo00 = EnumC5317uv.CANCELLED;
        Future future = this.OooO0oO;
        if (future != null) {
            future.cancel(true);
        }
        OooO0oO();
        C1737hF.OooO00o(C1737hF.OooO0o0(this.OooO0Oo, this.OooO0o0), this.OooOOo);
    }

    public final void OooO0oO() {
        C3324oO0Oo00.OooO0O0().OooO00o().OooO0OO().execute(new RunnableC3638OooO0o0());
    }

    public void OooO0oo(C3820oOoO0ooO c3820oOoO0ooO) {
        if (this.OooOo00 != EnumC5317uv.CANCELLED) {
            OoooO(EnumC5317uv.FAILED);
            C3324oO0Oo00.OooO0O0().OooO00o().OooO0OO().execute(new OooO00o(c3820oOoO0ooO));
        }
    }

    public void OooOO0() {
        if (this.OooOo00 != EnumC5317uv.CANCELLED) {
            C3324oO0Oo00.OooO0O0().OooO00o().OooO0OO().execute(new OooO0OO());
        }
    }

    public void OooOO0O() {
        if (this.OooOo00 != EnumC5317uv.CANCELLED) {
            OoooO(EnumC5317uv.COMPLETED);
            C3324oO0Oo00.OooO0O0().OooO00o().OooO0OO().execute(new OooO0O0());
        }
    }

    public final void OooOO0o() {
        this.OooOOO0 = null;
        this.OooOOO = null;
        this.OooOOOO = null;
        this.OooOOOo = null;
        this.OooOOo0 = null;
    }

    public final void OooOOO() {
        OooOO0o();
        C3589oOOOO00o.OooO0oO().OooO0o(this);
    }

    public C1080Tm OooOOO0() {
        this.OooOOo = C1737hF.OooO0o(this.OooO0OO, this.OooO0Oo, this.OooO0o0);
        return new C1786hx(this).OooO00o();
    }

    public int OooOOOO() {
        return this.OooOO0O;
    }

    public final int OooOOOo() {
        return C3213oO00OoOo.OooO0Oo().OooO00o();
    }

    public int OooOOo() {
        return this.OooOOo;
    }

    public String OooOOo0() {
        return this.OooO0Oo;
    }

    public long OooOOoo() {
        return this.OooO0oo;
    }

    public EnumC0573Fh OooOo() {
        return this.OooO00o;
    }

    public Future OooOo0() {
        return this.OooO0oO;
    }

    public String OooOo00() {
        return this.OooO0o0;
    }

    public HashMap<String, List<String>> OooOo0O() {
        return this.OooOOoo;
    }

    public InterfaceC1143Wb OooOo0o() {
        return this.OooOOO0;
    }

    public final int OooOoO() {
        return C3213oO00OoOo.OooO0Oo().OooO0o0();
    }

    public int OooOoO0() {
        return this.OooOO0;
    }

    public int OooOoOO() {
        return this.OooO0o;
    }

    public Object OooOoo() {
        return this.OooO0O0;
    }

    public EnumC5317uv OooOoo0() {
        return this.OooOo00;
    }

    public long OooOooO() {
        return this.OooO;
    }

    public String OooOooo() {
        return this.OooO0OO;
    }

    public C3636oOOOoo00 Oooo(InterfaceC1285ac interfaceC1285ac) {
        this.OooOOOO = interfaceC1285ac;
        return this;
    }

    public void Oooo0(int i) {
        this.OooOOo = i;
    }

    public String Oooo000() {
        if (this.OooOO0o == null) {
            this.OooOO0o = C3213oO00OoOo.OooO0Oo().OooO0o();
        }
        return this.OooOO0o;
    }

    public void Oooo00O(int i) {
        this.OooOO0O = i;
    }

    public void Oooo00o(String str) {
        this.OooO0Oo = str;
    }

    public void Oooo0O0(long j) {
        this.OooO0oo = j;
    }

    public void Oooo0OO(String str) {
        this.OooO0o0 = str;
    }

    public C3636oOOOoo00 Oooo0o(InterfaceC0712Kb interfaceC0712Kb) {
        this.OooOOo0 = interfaceC0712Kb;
        return this;
    }

    public void Oooo0o0(Future future) {
        this.OooO0oO = future;
    }

    public C3636oOOOoo00 Oooo0oO(InterfaceC1094Ub interfaceC1094Ub) {
        this.OooOOOo = interfaceC1094Ub;
        return this;
    }

    public C3636oOOOoo00 Oooo0oo(InterfaceC1143Wb interfaceC1143Wb) {
        this.OooOOO0 = interfaceC1143Wb;
        return this;
    }

    public void OoooO(EnumC5317uv enumC5317uv) {
        this.OooOo00 = enumC5317uv;
    }

    public void OoooO0(int i) {
        this.OooOO0 = i;
    }

    public void OoooO00(EnumC0573Fh enumC0573Fh) {
        this.OooO00o = enumC0573Fh;
    }

    public void OoooO0O(int i) {
        this.OooO0o = i;
    }

    public void OoooOO0(Object obj) {
        this.OooO0O0 = obj;
    }

    public void OoooOOO(String str) {
        this.OooO0OO = str;
    }

    public void OoooOOo(String str) {
        this.OooOO0o = str;
    }

    public int OoooOo0(InterfaceC0839Ob interfaceC0839Ob) {
        this.OooOOO = interfaceC0839Ob;
        this.OooOOo = C1737hF.OooO0o(this.OooO0OO, this.OooO0Oo, this.OooO0o0);
        C3589oOOOO00o.OooO0oO().OooO00o(this);
        return this.OooOOo;
    }

    public void o000oOoO(long j) {
        this.OooO = j;
    }
}
