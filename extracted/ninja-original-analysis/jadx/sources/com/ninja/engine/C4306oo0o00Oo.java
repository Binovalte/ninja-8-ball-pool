package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oo0o00Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4306oo0o00Oo extends AbstractC3614oOOOo00O<C4304oo0o00O0> implements InterfaceC4619ooOo0o {
    public C4306oo0o00Oo(C4304oo0o00O0 c4304oo0o00O0) {
        super(c4304oo0o00O0);
    }

    @Override // com.ninja.engine.InterfaceC5371vm
    public void OooO00o() {
        ((C4304oo0o00O0) this.OooOOoo).stop();
        ((C4304oo0o00O0) this.OooOOoo).OooOOOo();
    }

    @Override // com.ninja.engine.InterfaceC5371vm
    public int OooO0O0() {
        return ((C4304oo0o00O0) this.OooOOoo).OooOOO0();
    }

    @Override // com.ninja.engine.InterfaceC5371vm
    @InterfaceC1485da
    public Class<C4304oo0o00O0> OooO0OO() {
        return C4304oo0o00O0.class;
    }

    @Override // com.ninja.engine.AbstractC3614oOOOo00O, com.ninja.engine.InterfaceC4619ooOo0o
    public void initialize() {
        ((C4304oo0o00O0) this.OooOOoo).OooO0oo().prepareToDraw();
    }
}
