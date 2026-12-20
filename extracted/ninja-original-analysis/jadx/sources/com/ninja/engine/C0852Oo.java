package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0852Oo<T> extends AbstractC0884OooOo0o<T> implements InterfaceC3365oO0o0O {

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public final InterfaceC3787oOo00OOO<T> OooOo0;

    /* JADX WARN: Multi-variable type inference failed */
    public C0852Oo(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO) {
        super(interfaceC3333oO0OoO, true, true);
        this.OooOo0 = interfaceC3787oOo00OOO;
    }

    @Override // com.ninja.engine.InterfaceC3365oO0o0O
    @InterfaceC0687Ja
    public final InterfaceC3365oO0o0O OooOo00() {
        InterfaceC3787oOo00OOO<T> interfaceC3787oOo00OOO = this.OooOo0;
        if (interfaceC3787oOo00OOO instanceof InterfaceC3365oO0o0O) {
            return (InterfaceC3365oO0o0O) interfaceC3787oOo00OOO;
        }
        return null;
    }

    @Override // com.ninja.engine.InterfaceC3365oO0o0O
    @InterfaceC0687Ja
    public final StackTraceElement Oooo0OO() {
        return null;
    }

    @Override // com.ninja.engine.C4779oooOOO0O
    public void OoooooO(@InterfaceC0687Ja Object obj) {
        C3558oOOO000.OooO0oO(C4711oooO00.OooO0o0(this.OooOo0), C3204oO00OOoo.OooO00o(obj, this.OooOo0), null, 2, null);
    }

    @Override // com.ninja.engine.C4779oooOOO0O
    public final boolean o0000Oo0() {
        return true;
    }

    @Override // com.ninja.engine.AbstractC0884OooOo0o
    public void o000OOO(@InterfaceC0687Ja Object obj) {
        InterfaceC3787oOo00OOO<T> interfaceC3787oOo00OOO = this.OooOo0;
        interfaceC3787oOo00OOO.OooOo0O(C3204oO00OOoo.OooO00o(obj, interfaceC3787oOo00OOO));
    }

    @InterfaceC0687Ja
    public final InterfaceC4709oooO o000Oo0o() {
        InterfaceC3030o0oo00O interfaceC3030o0oo00OO0000O0 = o0000O0();
        if (interfaceC3030o0oo00OO0000O0 != null) {
            return interfaceC3030o0oo00OO0000O0.getParent();
        }
        return null;
    }
}
