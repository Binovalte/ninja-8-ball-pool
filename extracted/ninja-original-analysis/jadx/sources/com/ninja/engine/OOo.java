package com.ninja.engine;

/* JADX INFO: loaded from: classes2.dex */
public class OOo extends OoO00 {
    @Override // com.ninja.engine.OoO00
    public /* bridge */ /* synthetic */ boolean o0000() {
        return ((Boolean) o0000OO()).booleanValue();
    }

    @Override // com.ninja.engine.OoO00
    @InterfaceC0687Ja
    public OoO00 o00000oo() {
        return null;
    }

    public final /* synthetic */ <T extends OoO00> void o0000O(InterfaceC4234oo0OO00<? super T, C1736hE> interfaceC4234oo0OO00) {
        for (OoO00 ooO00O00000O = (OoO00) o00000O0(); !C4897ooooo0.OooO0oO(ooO00O00000O, this); ooO00O00000O = ooO00O00000O.o00000O()) {
            C4897ooooo0.OooOoO0(3, C3854oOoOOo0o.o00o0ooo);
            if (ooO00O00000O instanceof OoO00) {
                interfaceC4234oo0OO00.OooOoO(ooO00O00000O);
            }
        }
    }

    @InterfaceC1993ka
    public final Void o0000OO() {
        throw new IllegalStateException("head cannot be removed".toString());
    }

    public final boolean o0000OO0() {
        return o00000O0() == this;
    }

    public final void o0000OOO() {
        OoO00 ooO00 = (OoO00) o00000O0();
        OoO00 ooO01 = this;
        while (!C4897ooooo0.OooO0oO(ooO00, this)) {
            OoO00 ooO00O00000O = ooO00.o00000O();
            ooO00.o000OO(ooO01, ooO00O00000O);
            ooO01 = ooO00;
            ooO00 = ooO00O00000O;
        }
        o000OO(ooO01, (OoO00) o00000O0());
    }

    @Override // com.ninja.engine.OoO00
    public boolean o0000Ooo() {
        return false;
    }
}
