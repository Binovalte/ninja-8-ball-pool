package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o0Oooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2860o0Oooo extends C2861o0Oooo0 {
    public float OooOoO;

    public C2860o0Oooo(float f) {
        super(null);
        this.OooOoO = f;
    }

    public static C2861o0Oooo0 OooOooO(char[] cArr) {
        return new C2860o0Oooo(cArr);
    }

    @Override // com.ninja.engine.C2861o0Oooo0
    public float OooOO0() {
        if (Float.isNaN(this.OooOoO) && OooOOoo()) {
            this.OooOoO = Float.parseFloat(OooO0o0());
        }
        return this.OooOoO;
    }

    @Override // com.ninja.engine.C2861o0Oooo0
    public int OooOOO() {
        if (Float.isNaN(this.OooOoO) && OooOOoo()) {
            this.OooOoO = Integer.parseInt(OooO0o0());
        }
        return (int) this.OooOoO;
    }

    @Override // com.ninja.engine.C2861o0Oooo0
    public String OooOoo() {
        float fOooOO0 = OooOO0();
        int i = (int) fOooOO0;
        if (i == fOooOO0) {
            return "" + i;
        }
        return "" + fOooOO0;
    }

    @Override // com.ninja.engine.C2861o0Oooo0
    public String OooOoo0(int i, int i2) {
        StringBuilder sb = new StringBuilder();
        OooO0OO(sb, i);
        float fOooOO0 = OooOO0();
        int i3 = (int) fOooOO0;
        if (i3 == fOooOO0) {
            sb.append(i3);
        } else {
            sb.append(fOooOO0);
        }
        return sb.toString();
    }

    public boolean OooOooo() {
        float fOooOO0 = OooOO0();
        return ((float) ((int) fOooOO0)) == fOooOO0;
    }

    public void Oooo000(float f) {
        this.OooOoO = f;
    }

    @Override // com.ninja.engine.C2861o0Oooo0
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2860o0Oooo)) {
            return false;
        }
        float fOooOO0 = OooOO0();
        float fOooOO1 = ((C2860o0Oooo) obj).OooOO0();
        return (Float.isNaN(fOooOO0) && Float.isNaN(fOooOO1)) || fOooOO0 == fOooOO1;
    }

    @Override // com.ninja.engine.C2861o0Oooo0
    public int hashCode() {
        int iHashCode = super.hashCode() * 31;
        float f = this.OooOoO;
        return iHashCode + (f != 0.0f ? Float.floatToIntBits(f) : 0);
    }

    public C2860o0Oooo(char[] cArr) {
        super(cArr);
        this.OooOoO = Float.NaN;
    }
}
