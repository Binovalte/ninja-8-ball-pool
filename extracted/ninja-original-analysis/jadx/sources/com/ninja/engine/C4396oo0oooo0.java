package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oo0oooo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4396oo0oooo0 implements InterfaceC3903oOoo000, InterfaceC1831il {
    public final C1510dv OooO00o;
    public int OooO0O0;
    public C4394oo0oooOO OooO0OO;
    public Object OooO0oO;
    public int OooO0Oo = -1;
    public int OooO0o0 = -1;
    public float OooO0o = 0.0f;

    public C4396oo0oooo0(C1510dv c1510dv) {
        this.OooO00o = c1510dv;
    }

    public C4396oo0oooo0 OooO(Object obj) {
        this.OooO0Oo = this.OooO00o.OooO0oO(obj);
        this.OooO0o0 = -1;
        this.OooO0o = 0.0f;
        return this;
    }

    @Override // com.ninja.engine.InterfaceC3903oOoo000, com.ninja.engine.InterfaceC1831il
    public C3243oO00oOO0 OooO00o() {
        if (this.OooO0OO == null) {
            this.OooO0OO = new C4394oo0oooOO();
        }
        return this.OooO0OO;
    }

    @Override // com.ninja.engine.InterfaceC1831il
    public void OooO0O0(Object obj) {
        this.OooO0oO = obj;
    }

    @Override // com.ninja.engine.InterfaceC1831il
    public InterfaceC3903oOoo000 OooO0OO() {
        return null;
    }

    @Override // com.ninja.engine.InterfaceC1831il
    public void OooO0Oo(C3243oO00oOO0 c3243oO00oOO0) {
        this.OooO0OO = c3243oO00oOO0 instanceof C4394oo0oooOO ? (C4394oo0oooOO) c3243oO00oOO0 : null;
    }

    public int OooO0o() {
        return this.OooO0O0;
    }

    public C4396oo0oooo0 OooO0o0(Object obj) {
        this.OooO0Oo = -1;
        this.OooO0o0 = this.OooO00o.OooO0oO(obj);
        this.OooO0o = 0.0f;
        return this;
    }

    public C4396oo0oooo0 OooO0oO(float f) {
        this.OooO0Oo = -1;
        this.OooO0o0 = -1;
        this.OooO0o = f;
        return this;
    }

    public void OooO0oo(int i) {
        this.OooO0O0 = i;
    }

    @Override // com.ninja.engine.InterfaceC3903oOoo000
    public void apply() {
        this.OooO0OO.o00O00Oo(this.OooO0O0);
        int i = this.OooO0Oo;
        if (i != -1) {
            this.OooO0OO.o00O000o(i);
            return;
        }
        int i2 = this.OooO0o0;
        if (i2 != -1) {
            this.OooO0OO.o00O00(i2);
        } else {
            this.OooO0OO.o00O00O(this.OooO0o);
        }
    }

    @Override // com.ninja.engine.InterfaceC1831il
    public Object getKey() {
        return this.OooO0oO;
    }
}
