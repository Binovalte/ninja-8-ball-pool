package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oO0O0ooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nContinuationImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContinuationImpl.kt\nkotlin/coroutines/jvm/internal/ContinuationImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,168:1\n1#2:169\n*E\n"})
@InterfaceC5048qt(version = "1.3")
public abstract class AbstractC3293oO0O0ooO extends AbstractC2685o0O0oooo {

    @InterfaceC0687Ja
    public transient InterfaceC3787oOo00OOO<Object> OooOo0;

    @InterfaceC0687Ja
    public final InterfaceC3333oO0OoO OooOo00;

    public AbstractC3293oO0O0ooO(@InterfaceC0687Ja InterfaceC3787oOo00OOO<Object> interfaceC3787oOo00OOO) {
        this(interfaceC3787oOo00OOO, interfaceC3787oOo00OOO != null ? interfaceC3787oOo00OOO.OooO() : null);
    }

    @Override // com.ninja.engine.InterfaceC3787oOo00OOO
    @InterfaceC1993ka
    public InterfaceC3333oO0OoO OooO() {
        InterfaceC3333oO0OoO interfaceC3333oO0OoO = this.OooOo00;
        C4897ooooo0.OooOOO0(interfaceC3333oO0OoO);
        return interfaceC3333oO0OoO;
    }

    @Override // com.ninja.engine.AbstractC2685o0O0oooo
    public void Oooo0O0() {
        InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO = this.OooOo0;
        if (interfaceC3787oOo00OOO != null && interfaceC3787oOo00OOO != this) {
            InterfaceC3333oO0OoO.OooO0O0 OooO0O0 = OooO().OooO0O0(InterfaceC3294oO0O0ooo.OooO);
            C4897ooooo0.OooOOO0(OooO0O0);
            ((InterfaceC3294oO0O0ooo) OooO0O0).o00oO0o(interfaceC3787oOo00OOO);
        }
        this.OooOo0 = C3201oO00OOOo.OooOOoo;
    }

    @InterfaceC1993ka
    public final InterfaceC3787oOo00OOO<Object> Oooo0oo() {
        InterfaceC3787oOo00OOO<Object> interfaceC3787oOo00OOOO00Oo0 = this.OooOo0;
        if (interfaceC3787oOo00OOOO00Oo0 == null) {
            InterfaceC3294oO0O0ooo interfaceC3294oO0O0ooo = (InterfaceC3294oO0O0ooo) OooO().OooO0O0(InterfaceC3294oO0O0ooo.OooO);
            if (interfaceC3294oO0O0ooo == null || (interfaceC3787oOo00OOOO00Oo0 = interfaceC3294oO0O0ooo.o00Oo0(this)) == null) {
                interfaceC3787oOo00OOOO00Oo0 = this;
            }
            this.OooOo0 = interfaceC3787oOo00OOOO00Oo0;
        }
        return interfaceC3787oOo00OOOO00Oo0;
    }

    public AbstractC3293oO0O0ooO(@InterfaceC0687Ja InterfaceC3787oOo00OOO<Object> interfaceC3787oOo00OOO, @InterfaceC0687Ja InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        super(interfaceC3787oOo00OOO);
        this.OooOo00 = interfaceC3333oO0OoO;
    }
}
