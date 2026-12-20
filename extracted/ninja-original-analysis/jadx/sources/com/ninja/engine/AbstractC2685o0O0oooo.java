package com.ninja.engine;

import java.io.Serializable;

/* JADX INFO: renamed from: com.ninja.engine.o0O0oooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC5048qt(version = "1.3")
public abstract class AbstractC2685o0O0oooo implements InterfaceC3787oOo00OOO<Object>, InterfaceC3365oO0o0O, Serializable {

    @InterfaceC0687Ja
    public final InterfaceC3787oOo00OOO<Object> OooOOoo;

    public AbstractC2685o0O0oooo(@InterfaceC0687Ja InterfaceC3787oOo00OOO<Object> interfaceC3787oOo00OOO) {
        this.OooOOoo = interfaceC3787oOo00OOO;
    }

    @InterfaceC0687Ja
    public InterfaceC3365oO0o0O OooOo00() {
        InterfaceC3787oOo00OOO<Object> interfaceC3787oOo00OOO = this.OooOOoo;
        if (interfaceC3787oOo00OOO instanceof InterfaceC3365oO0o0O) {
            return (InterfaceC3365oO0o0O) interfaceC3787oOo00OOO;
        }
        return null;
    }

    @Override // com.ninja.engine.InterfaceC3787oOo00OOO
    public final void OooOo0O(@InterfaceC1993ka Object obj) {
        InterfaceC3787oOo00OOO<Object> interfaceC3787oOo00OOO = this;
        while (true) {
            C3773oOo000OO.OooO0O0(interfaceC3787oOo00OOO);
            AbstractC2685o0O0oooo abstractC2685o0O0oooo = (AbstractC2685o0O0oooo) interfaceC3787oOo00OOO;
            InterfaceC3787oOo00OOO<Object> interfaceC3787oOo00OOO2 = abstractC2685o0O0oooo.OooOOoo;
            C4897ooooo0.OooOOO0(interfaceC3787oOo00OOO2);
            try {
                Object objOooo00O = abstractC2685o0O0oooo.Oooo00O(obj);
                if (objOooo00O == C4721oooO00O0.OooOO0o()) {
                    return;
                }
                C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
                obj = C1241Zm.OooO0O0(objOooo00O);
            } catch (Throwable th) {
                C1241Zm.OooO00o oooO00o2 = C1241Zm.OooOo00;
                obj = C1241Zm.OooO0O0(C1301an.OooO00o(th));
            }
            abstractC2685o0O0oooo.Oooo0O0();
            if (!(interfaceC3787oOo00OOO2 instanceof AbstractC2685o0O0oooo)) {
                interfaceC3787oOo00OOO2.OooOo0O(obj);
                return;
            }
            interfaceC3787oOo00OOO = interfaceC3787oOo00OOO2;
        }
    }

    @InterfaceC1993ka
    public InterfaceC3787oOo00OOO<C1736hE> OooOoOO(@InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
        C4897ooooo0.OooOOOo(interfaceC3787oOo00OOO, "completion");
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    @InterfaceC1993ka
    public InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
        C4897ooooo0.OooOOOo(interfaceC3787oOo00OOO, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    @InterfaceC0687Ja
    public final InterfaceC3787oOo00OOO<Object> Oooo000() {
        return this.OooOOoo;
    }

    @InterfaceC0687Ja
    public abstract Object Oooo00O(@InterfaceC1993ka Object obj);

    @InterfaceC0687Ja
    public StackTraceElement Oooo0OO() {
        return C3444oO0oooO.OooO0o0(this);
    }

    @InterfaceC1993ka
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Continuation at ");
        Object objOooo0OO = Oooo0OO();
        if (objOooo0OO == null) {
            objOooo0OO = getClass().getName();
        }
        sb.append(objOooo0OO);
        return sb.toString();
    }

    public void Oooo0O0() {
    }
}
