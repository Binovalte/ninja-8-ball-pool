package com.ninja.engine;

import android.os.Looper;
import android.util.AndroidRuntimeException;

/* JADX INFO: renamed from: com.ninja.engine.Du, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0532Du extends AbstractC3673oOOo0OOO<C0532Du> {
    public static final float Oooo0O0 = Float.MAX_VALUE;
    public boolean Oooo0;
    public C0565Eu Oooo00O;
    public float Oooo00o;

    public C0532Du(C4060oo000Ooo c4060oo000Ooo) {
        super(c4060oo000Ooo);
        this.Oooo00O = null;
        this.Oooo00o = Float.MAX_VALUE;
        this.Oooo0 = false;
    }

    @Override // com.ninja.engine.AbstractC3673oOOo0OOO
    public float OooO0o(float f, float f2) {
        return this.Oooo00O.OooO0O0(f, f2);
    }

    @Override // com.ninja.engine.AbstractC3673oOOo0OOO
    public boolean OooOO0(float f, float f2) {
        return this.Oooo00O.OooO00o(f, f2);
    }

    @Override // com.ninja.engine.AbstractC3673oOOo0OOO
    public void OooOo0o() {
        OooOoo();
        this.Oooo00O.OooOO0(OooO());
        super.OooOo0o();
    }

    public void OooOoO(float f) {
        if (OooOO0O()) {
            this.Oooo00o = f;
            return;
        }
        if (this.Oooo00O == null) {
            this.Oooo00O = new C0565Eu(f);
        }
        this.Oooo00O.OooO0oo(f);
        OooOo0o();
    }

    @Override // com.ninja.engine.AbstractC3673oOOo0OOO
    public boolean OooOoO0(long j) {
        C0565Eu c0565Eu;
        double d;
        double d2;
        long j2;
        if (this.Oooo0) {
            float f = this.Oooo00o;
            if (f != Float.MAX_VALUE) {
                this.Oooo00O.OooO0oo(f);
                this.Oooo00o = Float.MAX_VALUE;
            }
            this.OooO0O0 = this.Oooo00O.OooO0Oo();
            this.OooO00o = 0.0f;
            this.Oooo0 = false;
            return true;
        }
        if (this.Oooo00o != Float.MAX_VALUE) {
            this.Oooo00O.OooO0Oo();
            j2 = j / 2;
            AbstractC3673oOOo0OOO.C3679OooOOOo c3679OooOOOoOooOO0O = this.Oooo00O.OooOO0O(this.OooO0O0, this.OooO00o, j2);
            this.Oooo00O.OooO0oo(this.Oooo00o);
            this.Oooo00o = Float.MAX_VALUE;
            c0565Eu = this.Oooo00O;
            d = c3679OooOOOoOooOO0O.OooO00o;
            d2 = c3679OooOOOoOooOO0O.OooO0O0;
        } else {
            c0565Eu = this.Oooo00O;
            d = this.OooO0O0;
            d2 = this.OooO00o;
            j2 = j;
        }
        AbstractC3673oOOo0OOO.C3679OooOOOo c3679OooOOOoOooOO0O2 = c0565Eu.OooOO0O(d, d2, j2);
        this.OooO0O0 = c3679OooOOOoOooOO0O2.OooO00o;
        this.OooO00o = c3679OooOOOoOooOO0O2.OooO0O0;
        float fMax = Math.max(this.OooO0O0, this.OooO0oo);
        this.OooO0O0 = fMax;
        float fMin = Math.min(fMax, this.OooO0oO);
        this.OooO0O0 = fMin;
        if (!OooOO0(fMin, this.OooO00o)) {
            return false;
        }
        this.OooO0O0 = this.Oooo00O.OooO0Oo();
        this.OooO00o = 0.0f;
        return true;
    }

    public boolean OooOoOO() {
        return this.Oooo00O.OooO0O0 > 0.0d;
    }

    public final void OooOoo() {
        C0565Eu c0565Eu = this.Oooo00O;
        if (c0565Eu == null) {
            throw new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
        }
        double dOooO0Oo = c0565Eu.OooO0Oo();
        if (dOooO0Oo > this.OooO0oO) {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        if (dOooO0Oo < this.OooO0oo) {
            throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
        }
    }

    public C0565Eu OooOoo0() {
        return this.Oooo00O;
    }

    public C0532Du OooOooO(C0565Eu c0565Eu) {
        this.Oooo00O = c0565Eu;
        return this;
    }

    public void OooOooo() {
        if (!OooOoOO()) {
            throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        if (this.OooO0o) {
            this.Oooo0 = true;
        }
    }

    public <K> C0532Du(K k, AbstractC4246oo0OOOO<K> abstractC4246oo0OOOO) {
        super(k, abstractC4246oo0OOOO);
        this.Oooo00O = null;
        this.Oooo00o = Float.MAX_VALUE;
        this.Oooo0 = false;
    }

    public <K> C0532Du(K k, AbstractC4246oo0OOOO<K> abstractC4246oo0OOOO, float f) {
        super(k, abstractC4246oo0OOOO);
        this.Oooo00O = null;
        this.Oooo00o = Float.MAX_VALUE;
        this.Oooo0 = false;
        this.Oooo00O = new C0565Eu(f);
    }

    @Override // com.ninja.engine.AbstractC3673oOOo0OOO
    public void OooOo0O(float f) {
    }
}
