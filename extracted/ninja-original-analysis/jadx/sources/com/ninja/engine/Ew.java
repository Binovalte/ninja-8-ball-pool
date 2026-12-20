package com.ninja.engine;

/* JADX INFO: loaded from: classes2.dex */
public final class Ew extends C2075lr<Integer> implements InterfaceC1644fv<Integer> {
    public Ew(int i) {
        super(1, Integer.MAX_VALUE, EnumC2803o0Oo0oOo.DROP_OLDEST);
        OooOO0o(Integer.valueOf(i));
    }

    public final boolean Oooooo(int i) {
        boolean zOooOO0o;
        synchronized (this) {
            zOooOO0o = OooOO0o(Integer.valueOf(OoooO0O().intValue() + i));
        }
        return zOooOO0o;
    }

    @Override // com.ninja.engine.InterfaceC1644fv
    @InterfaceC1993ka
    /* JADX INFO: renamed from: Oooooo0, reason: merged with bridge method [inline-methods] */
    public Integer getValue() {
        Integer numValueOf;
        synchronized (this) {
            numValueOf = Integer.valueOf(OoooO0O().intValue());
        }
        return numValueOf;
    }
}
