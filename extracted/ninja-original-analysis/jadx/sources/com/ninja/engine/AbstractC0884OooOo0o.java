package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.OooOo0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC4717oooO0000
public abstract class AbstractC0884OooOo0o<T> extends C4779oooOOO0O implements InterfaceC4709oooO, InterfaceC3787oOo00OOO<T>, InterfaceC3366oO0o0O0 {

    @InterfaceC1993ka
    public final InterfaceC3333oO0OoO OooOo00;

    public AbstractC0884OooOo0o(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, boolean z, boolean z2) {
        super(z2);
        if (z) {
            o0000OO((InterfaceC4709oooO) interfaceC3333oO0OoO.OooO0O0(InterfaceC4709oooO.OooOO0O));
        }
        this.OooOo00 = interfaceC3333oO0OoO.OoooOO0(this);
    }

    @Override // com.ninja.engine.InterfaceC3787oOo00OOO
    @InterfaceC1993ka
    public final InterfaceC3333oO0OoO OooO() {
        return this.OooOo00;
    }

    @Override // com.ninja.engine.C4779oooOOO0O, com.ninja.engine.InterfaceC4709oooO
    public boolean OooO0o0() {
        return super.OooO0o0();
    }

    @Override // com.ninja.engine.InterfaceC3787oOo00OOO
    public final void OooOo0O(@InterfaceC1993ka Object obj) {
        Object objO0000o = o0000o(C3204oO00OOoo.OooO0Oo(obj, null, 1, null));
        if (objO0000o == C4782oooOOO0o.OooO0O0) {
            return;
        }
        o000OOO(objO0000o);
    }

    @Override // com.ninja.engine.C4779oooOOO0O
    public final void o0000OO0(@InterfaceC1993ka Throwable th) {
        C3361oO0o0000.OooO0O0(this.OooOo00, th);
    }

    @Override // com.ninja.engine.C4779oooOOO0O
    @InterfaceC1993ka
    public String o0000oOO() {
        String strOooO0O0 = C3344oO0Ooo0.OooO0O0(this.OooOo00);
        if (strOooO0O0 == null) {
            return super.o0000oOO();
        }
        return KC.OooO0O0 + strOooO0O0 + "\":" + super.o0000oOO();
    }

    public void o000OOO(@InterfaceC0687Ja Object obj) {
        OoooooO(obj);
    }

    public final <R> void o000Oo0O(@InterfaceC1993ka EnumC3371oO0o0OO0 enumC3371oO0o0OO0, R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super R, ? super InterfaceC3787oOo00OOO<? super T>, ? extends Object> interfaceC4244oo0OO0oo) {
        enumC3371oO0o0OO0.OooO0o0(interfaceC4244oo0OO0oo, r, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ninja.engine.C4779oooOOO0O
    public final void o000OoO(@InterfaceC0687Ja Object obj) {
        if (!(obj instanceof C3790oOo00Oo0)) {
            o000Oo00(obj);
        } else {
            C3790oOo00Oo0 c3790oOo00Oo0 = (C3790oOo00Oo0) obj;
            o000OOoO(c3790oOo00Oo0.OooO00o, c3790oOo00Oo0.OooO00o());
        }
    }

    @Override // com.ninja.engine.InterfaceC3366oO0o0O0
    @InterfaceC1993ka
    public InterfaceC3333oO0OoO o000oOoO() {
        return this.OooOo00;
    }

    @Override // com.ninja.engine.C4779oooOOO0O
    @InterfaceC1993ka
    public String o0OOO0o() {
        return C3453oO0oooo0.OooO00o(this) + " was cancelled";
    }

    public void o000Oo00(T t) {
    }

    public void o000OOoO(@InterfaceC1993ka Throwable th, boolean z) {
    }

    public static /* synthetic */ void o000OOo0() {
    }
}
