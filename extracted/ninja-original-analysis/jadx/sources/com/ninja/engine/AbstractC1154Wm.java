package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.Wm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC5048qt(version = "1.3")
public abstract class AbstractC1154Wm extends AbstractC2685o0O0oooo {
    public AbstractC1154Wm(@InterfaceC0687Ja InterfaceC3787oOo00OOO<Object> interfaceC3787oOo00OOO) {
        super(interfaceC3787oOo00OOO);
        if (interfaceC3787oOo00OOO != null && interfaceC3787oOo00OOO.OooO() != C3750oOOooOo.OooOOoo) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext".toString());
        }
    }

    @Override // com.ninja.engine.InterfaceC3787oOo00OOO
    @InterfaceC1993ka
    public InterfaceC3333oO0OoO OooO() {
        return C3750oOOooOo.OooOOoo;
    }
}
