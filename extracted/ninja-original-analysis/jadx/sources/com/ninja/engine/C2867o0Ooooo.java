package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o0Ooooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2867o0Ooooo extends C2861o0Oooo0 {
    public int OooOoO;
    public OooO00o OooOoOO;
    public char[] OooOoo;
    public char[] OooOoo0;
    public char[] OooOooO;

    /* JADX INFO: renamed from: com.ninja.engine.o0Ooooo$OooO00o */
    public enum OooO00o {
        UNKNOWN,
        TRUE,
        FALSE,
        NULL
    }

    public C2867o0Ooooo(char[] cArr) {
        super(cArr);
        this.OooOoO = 0;
        this.OooOoOO = OooO00o.UNKNOWN;
        this.OooOoo0 = "true".toCharArray();
        this.OooOoo = "false".toCharArray();
        this.OooOooO = "null".toCharArray();
    }

    public static C2861o0Oooo0 OooOooO(char[] cArr) {
        return new C2867o0Ooooo(cArr);
    }

    @Override // com.ninja.engine.C2861o0Oooo0
    public String OooOoo() {
        if (!C2865o0OoooOO.OooO0Oo) {
            return OooO0o0();
        }
        return "<" + OooO0o0() + ">";
    }

    @Override // com.ninja.engine.C2861o0Oooo0
    public String OooOoo0(int i, int i2) {
        StringBuilder sb = new StringBuilder();
        OooO0OO(sb, i);
        sb.append(OooO0o0());
        return sb.toString();
    }

    public boolean OooOooo() throws C2866o0OoooOo {
        OooO00o oooO00o = this.OooOoOO;
        if (oooO00o == OooO00o.TRUE) {
            return true;
        }
        if (oooO00o == OooO00o.FALSE) {
            return false;
        }
        throw new C2866o0OoooOo("this token is not a boolean: <" + OooO0o0() + ">", this);
    }

    public OooO00o Oooo000() {
        return this.OooOoOO;
    }

    public boolean Oooo00O() throws C2866o0OoooOo {
        if (this.OooOoOO == OooO00o.NULL) {
            return true;
        }
        throw new C2866o0OoooOo("this token is not a null: <" + OooO0o0() + ">", this);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0022 A[PHI: r2
      0x0022: PHI (r2v5 boolean) = (r2v3 boolean), (r2v6 boolean), (r2v8 boolean) binds: [B:29:0x0043, B:22:0x0033, B:15:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    public boolean Oooo00o(char c, long j) {
        OooO00o oooO00o;
        int iOrdinal = this.OooOoOO.ordinal();
        boolean z = false;
        if (iOrdinal == 0) {
            char[] cArr = this.OooOoo0;
            int i = this.OooOoO;
            if (cArr[i] == c) {
                oooO00o = OooO00o.TRUE;
            } else if (this.OooOoo[i] == c) {
                oooO00o = OooO00o.FALSE;
            } else if (this.OooOooO[i] == c) {
                oooO00o = OooO00o.NULL;
            }
            this.OooOoOO = oooO00o;
            z = true;
        } else if (iOrdinal == 1) {
            char[] cArr2 = this.OooOoo0;
            int i2 = this.OooOoO;
            z = cArr2[i2] == c;
            if (z && i2 + 1 == cArr2.length) {
                OooOo(j);
            }
        } else if (iOrdinal == 2) {
            char[] cArr3 = this.OooOoo;
            int i3 = this.OooOoO;
            z = cArr3[i3] == c;
            if (z && i3 + 1 == cArr3.length) {
                OooOo(j);
            }
        } else if (iOrdinal == 3) {
            char[] cArr4 = this.OooOooO;
            int i4 = this.OooOoO;
            z = cArr4[i4] == c;
            if (z && i4 + 1 == cArr4.length) {
                OooOo(j);
            }
        }
        this.OooOoO++;
        return z;
    }
}
