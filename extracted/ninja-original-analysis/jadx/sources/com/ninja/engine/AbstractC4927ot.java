package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.ot, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class AbstractC4927ot<Z> extends AbstractC2708o0OO0o0O<Z> {
    public final int OooOo0;
    public final int OooOo00;

    public AbstractC4927ot() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // com.ninja.engine.Nx
    public final void OooOOo(@InterfaceC1485da InterfaceC0531Dt interfaceC0531Dt) {
        if (C1465dF.OooOo(this.OooOo00, this.OooOo0)) {
            interfaceC0531Dt.OooO0o0(this.OooOo00, this.OooOo0);
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + this.OooOo00 + " and height: " + this.OooOo0 + ", either provide dimensions in the constructor or call override()");
    }

    public AbstractC4927ot(int i, int i2) {
        this.OooOo00 = i;
        this.OooOo0 = i2;
    }

    @Override // com.ninja.engine.Nx
    public void OooO0oo(@InterfaceC1485da InterfaceC0531Dt interfaceC0531Dt) {
    }
}
