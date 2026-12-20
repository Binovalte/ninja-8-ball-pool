package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.rI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5077rI extends AbstractC3614oOOOo00O<C4953pI> implements InterfaceC4619ooOo0o {
    public C5077rI(C4953pI c4953pI) {
        super(c4953pI);
    }

    @Override // com.ninja.engine.InterfaceC5371vm
    public void OooO00o() {
        ((C4953pI) this.OooOOoo).stop();
        ((C4953pI) this.OooOOoo).OooOOo();
    }

    @Override // com.ninja.engine.InterfaceC5371vm
    public int OooO0O0() {
        return ((C4953pI) this.OooOOoo).OooOOOO();
    }

    @Override // com.ninja.engine.InterfaceC5371vm
    public Class<C4953pI> OooO0OO() {
        return C4953pI.class;
    }

    @Override // com.ninja.engine.AbstractC3614oOOOo00O, com.ninja.engine.InterfaceC4619ooOo0o
    public void initialize() {
        ((C4953pI) this.OooOOoo).OooO0oo().prepareToDraw();
    }
}
