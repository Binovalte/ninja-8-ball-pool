package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o0O0oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2674o0O0oo extends C4445ooO0OO0o {
    public C2673o0O0oOoo o00oO0o;
    public C1510dv.OooO0OO o00ooo;
    public int oo000o;

    /* JADX INFO: renamed from: com.ninja.engine.o0O0oo$OooO00o */
    public static /* synthetic */ class OooO00o {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[C1510dv.OooO0OO.values().length];
            OooO00o = iArr;
            try {
                iArr[C1510dv.OooO0OO.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO00o[C1510dv.OooO0OO.START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                OooO00o[C1510dv.OooO0OO.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                OooO00o[C1510dv.OooO0OO.END.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                OooO00o[C1510dv.OooO0OO.TOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                OooO00o[C1510dv.OooO0OO.BOTTOM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public C2674o0O0oo(C1510dv c1510dv) {
        super(c1510dv, C1510dv.EnumC1511OooO0Oo.BARRIER);
    }

    @Override // com.ninja.engine.C3350oO0OooOo
    public C3350oO0OooOo OooooOO(int i) {
        this.oo000o = i;
        return this;
    }

    @Override // com.ninja.engine.C3350oO0OooOo
    public C3350oO0OooOo OooooOo(Object obj) {
        OooooOO(this.o00O0O.OooO0oO(obj));
        return this;
    }

    @Override // com.ninja.engine.C4445ooO0OO0o, com.ninja.engine.C3350oO0OooOo, com.ninja.engine.InterfaceC1831il, com.ninja.engine.InterfaceC3903oOoo000
    public void apply() {
        o0000oo();
        int i = OooO00o.OooO00o[this.o00ooo.ordinal()];
        int i2 = 3;
        if (i == 3 || i == 4) {
            i2 = 1;
        } else if (i == 5) {
            i2 = 2;
        } else if (i != 6) {
            i2 = 0;
        }
        this.o00oO0o.o0O0ooO(i2);
        this.o00oO0o.o00oOoo(this.oo000o);
    }

    public void o0000O0O(C1510dv.OooO0OO oooO0OO) {
        this.o00ooo = oooO0OO;
    }

    @Override // com.ninja.engine.C4445ooO0OO0o
    public C4447ooO0OOO0 o0000oo() {
        if (this.o00oO0o == null) {
            this.o00oO0o = new C2673o0O0oOoo();
        }
        return this.o00oO0o;
    }
}
