package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oOo00oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3799oOo00oo<Z> implements InterfaceC5371vm<Z> {
    public final boolean OooOOoo;
    public int OooOo;
    public final InterfaceC5371vm<Z> OooOo0;
    public final boolean OooOo00;
    public final OooO00o OooOo0O;
    public final InterfaceC4889ooooOoO OooOo0o;
    public boolean OooOoO0;

    /* JADX INFO: renamed from: com.ninja.engine.oOo00oo$OooO00o */
    public interface OooO00o {
        void OooO00o(InterfaceC4889ooooOoO interfaceC4889ooooOoO, C3799oOo00oo<?> c3799oOo00oo);
    }

    public C3799oOo00oo(InterfaceC5371vm<Z> interfaceC5371vm, boolean z, boolean z2, InterfaceC4889ooooOoO interfaceC4889ooooOoO, OooO00o oooO00o) {
        this.OooOo0 = (InterfaceC5371vm) C1760hh.OooO0o0(interfaceC5371vm);
        this.OooOOoo = z;
        this.OooOo00 = z2;
        this.OooOo0o = interfaceC4889ooooOoO;
        this.OooOo0O = (OooO00o) C1760hh.OooO0o0(oooO00o);
    }

    @Override // com.ninja.engine.InterfaceC5371vm
    public synchronized void OooO00o() {
        if (this.OooOo > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.OooOoO0) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.OooOoO0 = true;
        if (this.OooOo00) {
            this.OooOo0.OooO00o();
        }
    }

    @Override // com.ninja.engine.InterfaceC5371vm
    public int OooO0O0() {
        return this.OooOo0.OooO0O0();
    }

    @Override // com.ninja.engine.InterfaceC5371vm
    @InterfaceC1485da
    public Class<Z> OooO0OO() {
        return this.OooOo0.OooO0OO();
    }

    public synchronized void OooO0Oo() {
        if (this.OooOoO0) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.OooOo++;
    }

    public boolean OooO0o() {
        return this.OooOOoo;
    }

    public InterfaceC5371vm<Z> OooO0o0() {
        return this.OooOo0;
    }

    public void OooO0oO() {
        boolean z;
        synchronized (this) {
            int i = this.OooOo;
            if (i <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z = true;
            int i2 = i - 1;
            this.OooOo = i2;
            if (i2 != 0) {
                z = false;
            }
        }
        if (z) {
            this.OooOo0O.OooO00o(this.OooOo0o, this);
        }
    }

    @Override // com.ninja.engine.InterfaceC5371vm
    @InterfaceC1485da
    public Z get() {
        return this.OooOo0.get();
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.OooOOoo + ", listener=" + this.OooOo0O + ", key=" + this.OooOo0o + ", acquired=" + this.OooOo + ", isRecycled=" + this.OooOoO0 + ", resource=" + this.OooOo0 + '}';
    }
}
