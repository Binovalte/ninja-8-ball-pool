package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oOoo00oO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(21)
public class C3912oOoo00oO {
    public static final InterfaceC3908oOoo00OO OooO00o = new OooO00o();
    public static final InterfaceC3908oOoo00OO OooO0O0 = new OooO0O0();
    public static final InterfaceC3908oOoo00OO OooO0OO = new OooO0OO();
    public static final InterfaceC3908oOoo00OO OooO0Oo = new C3913OooO0Oo();

    /* JADX INFO: renamed from: com.ninja.engine.oOoo00oO$OooO00o */
    public class OooO00o implements InterfaceC3908oOoo00OO {
        @Override // com.ninja.engine.InterfaceC3908oOoo00OO
        public C3914oOoo00oo OooO00o(float f, float f2, float f3, float f4) {
            return C3914oOoo00oo.OooO00o(255, AB.OooOOOo(0, 255, f2, f3, f));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoo00oO$OooO0O0 */
    public class OooO0O0 implements InterfaceC3908oOoo00OO {
        @Override // com.ninja.engine.InterfaceC3908oOoo00OO
        public C3914oOoo00oo OooO00o(float f, float f2, float f3, float f4) {
            return C3914oOoo00oo.OooO0O0(AB.OooOOOo(255, 0, f2, f3, f), 255);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoo00oO$OooO0OO */
    public class OooO0OO implements InterfaceC3908oOoo00OO {
        @Override // com.ninja.engine.InterfaceC3908oOoo00OO
        public C3914oOoo00oo OooO00o(float f, float f2, float f3, float f4) {
            return C3914oOoo00oo.OooO0O0(AB.OooOOOo(255, 0, f2, f3, f), AB.OooOOOo(0, 255, f2, f3, f));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoo00oO$OooO0Oo, reason: case insensitive filesystem */
    public class C3913OooO0Oo implements InterfaceC3908oOoo00OO {
        @Override // com.ninja.engine.InterfaceC3908oOoo00OO
        public C3914oOoo00oo OooO00o(float f, float f2, float f3, float f4) {
            float f5 = ((f3 - f2) * f4) + f2;
            return C3914oOoo00oo.OooO0O0(AB.OooOOOo(255, 0, f2, f5, f), AB.OooOOOo(0, 255, f5, f3, f));
        }
    }

    public static InterfaceC3908oOoo00OO OooO00o(int i, boolean z) {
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
