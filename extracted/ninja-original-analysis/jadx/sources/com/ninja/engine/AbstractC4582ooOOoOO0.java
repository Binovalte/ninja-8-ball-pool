package com.ninja.engine;

import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: com.ninja.engine.ooOOoOO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4582ooOOoOO0<T> implements Nx<T> {
    public final int OooOOoo;

    @InterfaceC0711Ka
    public InterfaceC0751Ll OooOo0;
    public final int OooOo00;

    public AbstractC4582ooOOoOO0() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // com.ninja.engine.Nx
    public final void OooOOOO(@InterfaceC0711Ka InterfaceC0751Ll interfaceC0751Ll) {
        this.OooOo0 = interfaceC0751Ll;
    }

    @Override // com.ninja.engine.Nx
    public final void OooOOo(@InterfaceC1485da InterfaceC0531Dt interfaceC0531Dt) {
        interfaceC0531Dt.OooO0o0(this.OooOOoo, this.OooOo00);
    }

    @Override // com.ninja.engine.Nx
    @InterfaceC0711Ka
    public final InterfaceC0751Ll OooOOoo() {
        return this.OooOo0;
    }

    public AbstractC4582ooOOoOO0(int i, int i2) {
        if (C1465dF.OooOo(i, i2)) {
            this.OooOOoo = i;
            this.OooOo00 = i2;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + i + " and height: " + i2);
    }

    @Override // com.ninja.engine.InterfaceC2873o0o00000
    public void OooO0O0() {
    }

    @Override // com.ninja.engine.InterfaceC2873o0o00000
    public void OooOO0() {
    }

    @Override // com.ninja.engine.InterfaceC2873o0o00000
    public void OooOOO0() {
    }

    @Override // com.ninja.engine.Nx
    public final void OooO0oo(@InterfaceC1485da InterfaceC0531Dt interfaceC0531Dt) {
    }

    @Override // com.ninja.engine.Nx
    public void OooOO0o(@InterfaceC0711Ka Drawable drawable) {
    }

    @Override // com.ninja.engine.Nx
    public void OooOOo0(@InterfaceC0711Ka Drawable drawable) {
    }
}
