package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oOooooO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4003oOooooO0 extends AbstractC3673oOOo0OOO<C4003oOooooO0> {
    public final OooO00o Oooo00O;

    /* JADX INFO: renamed from: com.ninja.engine.oOooooO0$OooO00o */
    public static final class OooO00o implements InterfaceC4178oo00oOoo {
        public static final float OooO0Oo = -4.2f;
        public static final float OooO0o0 = 62.5f;
        public float OooO0O0;
        public float OooO00o = -4.2f;
        public final AbstractC3673oOOo0OOO.C3679OooOOOo OooO0OO = new AbstractC3673oOOo0OOO.C3679OooOOOo();

        @Override // com.ninja.engine.InterfaceC4178oo00oOoo
        public boolean OooO00o(float f, float f2) {
            return Math.abs(f2) < this.OooO0O0;
        }

        @Override // com.ninja.engine.InterfaceC4178oo00oOoo
        public float OooO0O0(float f, float f2) {
            return f2 * this.OooO00o;
        }

        public float OooO0OO() {
            return this.OooO00o / (-4.2f);
        }

        public void OooO0Oo(float f) {
            this.OooO00o = f * (-4.2f);
        }

        public AbstractC3673oOOo0OOO.C3679OooOOOo OooO0o(float f, float f2, long j) {
            float f3 = j;
            this.OooO0OO.OooO0O0 = (float) (((double) f2) * Math.exp((f3 / 1000.0f) * this.OooO00o));
            AbstractC3673oOOo0OOO.C3679OooOOOo c3679OooOOOo = this.OooO0OO;
            float f4 = this.OooO00o;
            c3679OooOOOo.OooO00o = (float) (((double) (f - (f2 / f4))) + (((double) (f2 / f4)) * Math.exp((f4 * f3) / 1000.0f)));
            AbstractC3673oOOo0OOO.C3679OooOOOo c3679OooOOOo2 = this.OooO0OO;
            if (OooO00o(c3679OooOOOo2.OooO00o, c3679OooOOOo2.OooO0O0)) {
                this.OooO0OO.OooO0O0 = 0.0f;
            }
            return this.OooO0OO;
        }

        public void OooO0o0(float f) {
            this.OooO0O0 = f * 62.5f;
        }
    }

    public C4003oOooooO0(C4060oo000Ooo c4060oo000Ooo) {
        super(c4060oo000Ooo);
        OooO00o oooO00o = new OooO00o();
        this.Oooo00O = oooO00o;
        oooO00o.OooO0o0(OooO());
    }

    @Override // com.ninja.engine.AbstractC3673oOOo0OOO
    public float OooO0o(float f, float f2) {
        return this.Oooo00O.OooO0O0(f, f2);
    }

    @Override // com.ninja.engine.AbstractC3673oOOo0OOO
    public boolean OooOO0(float f, float f2) {
        return f >= this.OooO0oO || f <= this.OooO0oo || this.Oooo00O.OooO00o(f, f2);
    }

    @Override // com.ninja.engine.AbstractC3673oOOo0OOO
    public void OooOo0O(float f) {
        this.Oooo00O.OooO0o0(f);
    }

    public float OooOoO() {
        return this.Oooo00O.OooO0OO();
    }

    @Override // com.ninja.engine.AbstractC3673oOOo0OOO
    public boolean OooOoO0(long j) {
        AbstractC3673oOOo0OOO.C3679OooOOOo c3679OooOOOoOooO0o = this.Oooo00O.OooO0o(this.OooO0O0, this.OooO00o, j);
        float f = c3679OooOOOoOooO0o.OooO00o;
        this.OooO0O0 = f;
        float f2 = c3679OooOOOoOooO0o.OooO0O0;
        this.OooO00o = f2;
        float f3 = this.OooO0oo;
        if (f < f3) {
            this.OooO0O0 = f3;
            return true;
        }
        float f4 = this.OooO0oO;
        if (f <= f4) {
            return OooOO0(f, f2);
        }
        this.OooO0O0 = f4;
        return true;
    }

    public C4003oOooooO0 OooOoOO(@InterfaceC4054oo000OO(from = 0.0d, fromInclusive = false) float f) {
        if (f <= 0.0f) {
            throw new IllegalArgumentException("Friction must be positive");
        }
        this.Oooo00O.OooO0Oo(f);
        return this;
    }

    @Override // com.ninja.engine.AbstractC3673oOOo0OOO
    /* JADX INFO: renamed from: OooOoo, reason: merged with bridge method [inline-methods] */
    public C4003oOooooO0 OooOOo0(float f) {
        super.OooOOo0(f);
        return this;
    }

    @Override // com.ninja.engine.AbstractC3673oOOo0OOO
    /* JADX INFO: renamed from: OooOoo0, reason: merged with bridge method [inline-methods] */
    public C4003oOooooO0 OooOOOo(float f) {
        super.OooOOOo(f);
        return this;
    }

    @Override // com.ninja.engine.AbstractC3673oOOo0OOO
    /* JADX INFO: renamed from: OooOooO, reason: merged with bridge method [inline-methods] */
    public C4003oOooooO0 OooOo0(float f) {
        super.OooOo0(f);
        return this;
    }

    public <K> C4003oOooooO0(K k, AbstractC4246oo0OOOO<K> abstractC4246oo0OOOO) {
        super(k, abstractC4246oo0OOOO);
        OooO00o oooO00o = new OooO00o();
        this.Oooo00O = oooO00o;
        oooO00o.OooO0o0(OooO());
    }
}
