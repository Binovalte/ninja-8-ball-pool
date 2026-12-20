package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.ooO00oO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4423ooO00oO0 {

    @InterfaceC1485da
    @InterfaceC4555ooOOOOoo
    public final int[] OooO00o;

    @InterfaceC0711Ka
    public final C4421ooO00o0o OooO0O0;

    @InterfaceC2615o0O00Ooo
    public final int OooO0OO;

    /* JADX INFO: renamed from: com.ninja.engine.ooO00oO0$OooO0O0 */
    public static class OooO0O0 {

        @InterfaceC0711Ka
        public C4421ooO00o0o OooO0O0;

        @InterfaceC1485da
        @InterfaceC4555ooOOOOoo
        public int[] OooO00o = new int[0];

        @InterfaceC2615o0O00Ooo
        public int OooO0OO = C1293ak.OooO0OO.o00Oo0O;

        @InterfaceC1485da
        public C4423ooO00oO0 OooO0Oo() {
            return new C4423ooO00oO0(this);
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO0O0 OooO0o(@InterfaceC0711Ka C4421ooO00o0o c4421ooO00o0o) {
            this.OooO0O0 = c4421ooO00o0o;
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO0O0 OooO0o0(@InterfaceC2615o0O00Ooo int i) {
            this.OooO0OO = i;
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public OooO0O0 OooO0oO(@InterfaceC1485da @InterfaceC4555ooOOOOoo int[] iArr) {
            this.OooO00o = iArr;
            return this;
        }
    }

    public C4423ooO00oO0(OooO0O0 oooO0O0) {
        this.OooO00o = oooO0O0.OooO00o;
        this.OooO0O0 = oooO0O0.OooO0O0;
        this.OooO0OO = oooO0O0.OooO0OO;
    }

    @InterfaceC1485da
    public static C4423ooO00oO0 OooO00o() {
        return new OooO0O0().OooO0o(C4421ooO00o0o.OooO0OO()).OooO0Oo();
    }

    @InterfaceC2615o0O00Ooo
    public int OooO0O0() {
        return this.OooO0OO;
    }

    @InterfaceC0711Ka
    public C4421ooO00o0o OooO0OO() {
        return this.OooO0O0;
    }

    @InterfaceC1485da
    @InterfaceC4555ooOOOOoo
    public int[] OooO0Oo() {
        return this.OooO00o;
    }

    @InterfaceC5439ww
    public int OooO0o0(@InterfaceC5439ww int i) {
        C4421ooO00o0o c4421ooO00o0o = this.OooO0O0;
        return (c4421ooO00o0o == null || c4421ooO00o0o.OooO0o0() == 0) ? i : this.OooO0O0.OooO0o0();
    }
}
