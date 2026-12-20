package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oOoo00o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3910oOoo00o0 {
    public static final InterfaceC3909oOoo00Oo OooO00o = new OooO00o();
    public static final InterfaceC3909oOoo00Oo OooO0O0 = new OooO0O0();
    public static final InterfaceC3909oOoo00Oo OooO0OO = new OooO0OO();
    public static final InterfaceC3909oOoo00Oo OooO0Oo = new C3911OooO0Oo();

    /* JADX INFO: renamed from: com.ninja.engine.oOoo00o0$OooO00o */
    public class OooO00o implements InterfaceC3909oOoo00Oo {
        @Override // com.ninja.engine.InterfaceC3909oOoo00Oo
        public C3924oOoo0Oo0 OooO00o(float f, float f2, float f3, float f4) {
            return C3924oOoo0Oo0.OooO00o(255, BB.OooOOOo(0, 255, f2, f3, f));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoo00o0$OooO0O0 */
    public class OooO0O0 implements InterfaceC3909oOoo00Oo {
        @Override // com.ninja.engine.InterfaceC3909oOoo00Oo
        public C3924oOoo0Oo0 OooO00o(float f, float f2, float f3, float f4) {
            return C3924oOoo0Oo0.OooO0O0(BB.OooOOOo(255, 0, f2, f3, f), 255);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoo00o0$OooO0OO */
    public class OooO0OO implements InterfaceC3909oOoo00Oo {
        @Override // com.ninja.engine.InterfaceC3909oOoo00Oo
        public C3924oOoo0Oo0 OooO00o(float f, float f2, float f3, float f4) {
            return C3924oOoo0Oo0.OooO0O0(BB.OooOOOo(255, 0, f2, f3, f), BB.OooOOOo(0, 255, f2, f3, f));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoo00o0$OooO0Oo, reason: case insensitive filesystem */
    public class C3911OooO0Oo implements InterfaceC3909oOoo00Oo {
        @Override // com.ninja.engine.InterfaceC3909oOoo00Oo
        public C3924oOoo0Oo0 OooO00o(float f, float f2, float f3, float f4) {
            float f5 = ((f3 - f2) * f4) + f2;
            return C3924oOoo0Oo0.OooO0O0(BB.OooOOOo(255, 0, f2, f5, f), BB.OooOOOo(0, 255, f5, f3, f));
        }
    }

    public static InterfaceC3909oOoo00Oo OooO00o(int i, boolean z) {
        if (i == 0) {
            return z ? OooO00o : OooO0O0;
        }
        if (i == 1) {
            return z ? OooO0O0 : OooO00o;
        }
        if (i == 2) {
            return OooO0OO;
        }
        if (i == 3) {
            return OooO0Oo;
        }
        throw new IllegalArgumentException("Invalid fade mode: " + i);
    }
}
