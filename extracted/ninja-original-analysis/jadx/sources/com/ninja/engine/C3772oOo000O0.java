package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oOo000O0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3772oOo000O0<Z> implements InterfaceC5371vm<Z>, C3899oOoo00.OooO0o {
    public static final C0447Ag.OooO00o<C3772oOo000O0<?>> OooOo0o = C3899oOoo00.OooO0o0(20, new OooO00o());
    public final AbstractC2079lv OooOOoo = AbstractC2079lv.OooO00o();
    public boolean OooOo0;
    public InterfaceC5371vm<Z> OooOo00;
    public boolean OooOo0O;

    /* JADX INFO: renamed from: com.ninja.engine.oOo000O0$OooO00o */
    public class OooO00o implements C3899oOoo00.InterfaceC3900OooO0Oo<C3772oOo000O0<?>> {
        @Override // com.ninja.engine.C3899oOoo00.InterfaceC3900OooO0Oo
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public C3772oOo000O0<?> OooO00o() {
            return new C3772oOo000O0<>();
        }
    }

    @InterfaceC1485da
    public static <Z> C3772oOo000O0<Z> OooO0o0(InterfaceC5371vm<Z> interfaceC5371vm) {
        C3772oOo000O0<Z> c3772oOo000O0 = (C3772oOo000O0) C1760hh.OooO0o0(OooOo0o.OooO0O0());
        c3772oOo000O0.OooO0Oo(interfaceC5371vm);
        return c3772oOo000O0;
    }

    private void OooO0oO() {
        this.OooOo00 = null;
        OooOo0o.OooO00o(this);
    }

    @Override // com.ninja.engine.InterfaceC5371vm
    public synchronized void OooO00o() {
        this.OooOOoo.OooO0OO();
        this.OooOo0O = true;
        if (!this.OooOo0) {
            this.OooOo00.OooO00o();
            OooO0oO();
        }
    }

    @Override // com.ninja.engine.InterfaceC5371vm
    public int OooO0O0() {
        return this.OooOo00.OooO0O0();
    }

    @Override // com.ninja.engine.InterfaceC5371vm
    @InterfaceC1485da
    public Class<Z> OooO0OO() {
        return this.OooOo00.OooO0OO();
    }

    public final void OooO0Oo(InterfaceC5371vm<Z> interfaceC5371vm) {
        this.OooOo0O = false;
        this.OooOo0 = true;
        this.OooOo00 = interfaceC5371vm;
    }

    @Override // com.ninja.engine.C3899oOoo00.OooO0o
    @InterfaceC1485da
    public AbstractC2079lv OooO0o() {
        return this.OooOOoo;
    }

    public synchronized void OooO0oo() {
        this.OooOOoo.OooO0OO();
        if (!this.OooOo0) {
            throw new IllegalStateException("Already unlocked");
        }
        this.OooOo0 = false;
        if (this.OooOo0O) {
            OooO00o();
        }
    }

    @Override // com.ninja.engine.InterfaceC5371vm
    @InterfaceC1485da
    public Z get() {
        return this.OooOo00.get();
    }
}
