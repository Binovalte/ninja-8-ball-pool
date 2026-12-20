package com.ninja.engine;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class KB implements InterfaceC3253oO00ooO0, o0OO00OO.OooO0O0 {
    public final String OooO00o;
    public final boolean OooO0O0;
    public final List<o0OO00OO.OooO0O0> OooO0OO = new ArrayList();
    public final C1245Zq.OooO00o OooO0Oo;
    public final o0OO00OO<?, Float> OooO0o;
    public final o0OO00OO<?, Float> OooO0o0;
    public final o0OO00OO<?, Float> OooO0oO;

    public KB(AbstractC2699o0OO00oo abstractC2699o0OO00oo, C1245Zq c1245Zq) {
        this.OooO00o = c1245Zq.OooO0OO();
        this.OooO0O0 = c1245Zq.OooO0oO();
        this.OooO0Oo = c1245Zq.OooO0o();
        o0OO00OO<Float, Float> o0oo00ooOooO00o = c1245Zq.OooO0o0().OooO00o();
        this.OooO0o0 = o0oo00ooOooO00o;
        o0OO00OO<Float, Float> o0oo00ooOooO00o2 = c1245Zq.OooO0O0().OooO00o();
        this.OooO0o = o0oo00ooOooO00o2;
        o0OO00OO<Float, Float> o0oo00ooOooO00o3 = c1245Zq.OooO0Oo().OooO00o();
        this.OooO0oO = o0oo00ooOooO00o3;
        abstractC2699o0OO00oo.OooOO0(o0oo00ooOooO00o);
        abstractC2699o0OO00oo.OooOO0(o0oo00ooOooO00o2);
        abstractC2699o0OO00oo.OooOO0(o0oo00ooOooO00o3);
        o0oo00ooOooO00o.OooO00o(this);
        o0oo00ooOooO00o2.OooO00o(this);
        o0oo00ooOooO00o3.OooO00o(this);
    }

    public o0OO00OO<?, Float> OooO() {
        return this.OooO0o0;
    }

    @Override // com.ninja.engine.o0OO00OO.OooO0O0
    public void OooO00o() {
        for (int i = 0; i < this.OooO0OO.size(); i++) {
            this.OooO0OO.get(i).OooO00o();
        }
    }

    public void OooO0Oo(o0OO00OO.OooO0O0 oooO0O0) {
        this.OooO0OO.add(oooO0O0);
    }

    public o0OO00OO<?, Float> OooO0o0() {
        return this.OooO0o;
    }

    public o0OO00OO<?, Float> OooO0oo() {
        return this.OooO0oO;
    }

    public C1245Zq.OooO00o OooOO0() {
        return this.OooO0Oo;
    }

    public boolean OooOO0O() {
        return this.OooO0O0;
    }

    @Override // com.ninja.engine.InterfaceC3253oO00ooO0
    public String getName() {
        return this.OooO00o;
    }

    @Override // com.ninja.engine.InterfaceC3253oO00ooO0
    public void OooO0O0(List<InterfaceC3253oO00ooO0> list, List<InterfaceC3253oO00ooO0> list2) {
    }
}
