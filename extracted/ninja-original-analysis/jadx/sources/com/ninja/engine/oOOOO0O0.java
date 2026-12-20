package com.ninja.engine;

/* JADX INFO: loaded from: classes.dex */
public class oOOOO0O0 implements Runnable {
    public final EnumC0573Fh OooOOoo;
    public final C3636oOOOoo00 OooOo0;
    public final int OooOo00;

    public oOOOO0O0(C3636oOOOoo00 c3636oOOOoo00) {
        this.OooOo0 = c3636oOOOoo00;
        this.OooOOoo = c3636oOOOoo00.OooOo();
        this.OooOo00 = c3636oOOOoo00.OooOoOO();
    }

    @Override // java.lang.Runnable
    public void run() {
        this.OooOo0.OoooO(EnumC5317uv.RUNNING);
        C1080Tm c1080TmOooOO0O = C3590oOOOO0O.OooO0Oo(this.OooOo0).OooOO0O();
        if (c1080TmOooOO0O.OooO0Oo()) {
            this.OooOo0.OooOO0O();
            return;
        }
        if (c1080TmOooOO0O.OooO0OO()) {
            this.OooOo0.OooO();
        } else if (c1080TmOooOO0O.OooO00o() != null) {
            this.OooOo0.OooO0oo(c1080TmOooOO0O.OooO00o());
        } else {
            if (c1080TmOooOO0O.OooO0O0()) {
                return;
            }
            this.OooOo0.OooO0oo(new C3820oOoO0ooO());
        }
    }
}
