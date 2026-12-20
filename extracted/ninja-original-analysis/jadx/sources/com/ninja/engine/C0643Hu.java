package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.Hu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0643Hu<T> implements InterfaceC3787oOo00OOO<T>, InterfaceC3365oO0o0O {

    @InterfaceC1993ka
    public final InterfaceC3787oOo00OOO<T> OooOOoo;

    @InterfaceC1993ka
    public final InterfaceC3333oO0OoO OooOo00;

    /* JADX WARN: Multi-variable type inference failed */
    public C0643Hu(@InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        this.OooOOoo = interfaceC3787oOo00OOO;
        this.OooOo00 = interfaceC3333oO0OoO;
    }

    @Override // com.ninja.engine.InterfaceC3787oOo00OOO
    @InterfaceC1993ka
    public InterfaceC3333oO0OoO OooO() {
        return this.OooOo00;
    }

    @Override // com.ninja.engine.InterfaceC3365oO0o0O
    @InterfaceC0687Ja
    public InterfaceC3365oO0o0O OooOo00() {
        InterfaceC3787oOo00OOO<T> interfaceC3787oOo00OOO = this.OooOOoo;
        if (interfaceC3787oOo00OOO instanceof InterfaceC3365oO0o0O) {
            return (InterfaceC3365oO0o0O) interfaceC3787oOo00OOO;
        }
        return null;
    }

    @Override // com.ninja.engine.InterfaceC3787oOo00OOO
    public void OooOo0O(@InterfaceC1993ka Object obj) {
        this.OooOOoo.OooOo0O(obj);
    }

    @Override // com.ninja.engine.InterfaceC3365oO0o0O
    @InterfaceC0687Ja
    public StackTraceElement Oooo0OO() {
        return null;
    }
}
