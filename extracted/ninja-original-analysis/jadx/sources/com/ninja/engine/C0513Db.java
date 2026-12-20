package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.Db, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0513Db extends C3723oOOoOoO0 {
    public final C3723oOOoOoO0 OooOOoo;
    public final float OooOo00;

    public C0513Db(@InterfaceC1485da C3723oOOoOoO0 c3723oOOoOoO0, float f) {
        this.OooOOoo = c3723oOOoOoO0;
        this.OooOo00 = f;
    }

    @Override // com.ninja.engine.C3723oOOoOoO0
    public boolean OooO0OO() {
        return this.OooOOoo.OooO0OO();
    }

    @Override // com.ninja.engine.C3723oOOoOoO0
    public void OooO0Oo(float f, float f2, float f3, @InterfaceC1485da C1084Tq c1084Tq) {
        this.OooOOoo.OooO0Oo(f, f2 - this.OooOo00, f3, c1084Tq);
    }
}
