package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.kB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1966kB {
    public static final String OooO00o = "TransitionBuilder";

    public static C5002q7.OooO0O0 OooO00o(C5002q7 c5002q7, int i, int i2, androidx.constraintlayout.widget.OooO0o oooO0o, int i3, androidx.constraintlayout.widget.OooO0o oooO0o2) {
        C5002q7.OooO0O0 oooO0O0 = new C5002q7.OooO0O0(i, c5002q7, i2, i3);
        OooO0O0(c5002q7, oooO0O0, oooO0o, oooO0o2);
        return oooO0O0;
    }

    public static void OooO0O0(C5002q7 c5002q7, C5002q7.OooO0O0 oooO0O0, androidx.constraintlayout.widget.OooO0o oooO0o, androidx.constraintlayout.widget.OooO0o oooO0o2) {
        int iOooo0 = oooO0O0.Oooo0();
        int iOooOoo0 = oooO0O0.OooOoo0();
        c5002q7.o0OoOo0(iOooo0, oooO0o);
        c5002q7.o0OoOo0(iOooOoo0, oooO0o2);
    }

    public static void OooO0OO(C2092m7 c2092m7) {
        C5002q7 c5002q7 = c2092m7.OoooOoO;
        if (c5002q7 == null) {
            throw new RuntimeException("Invalid motion layout. Layout missing Motion Scene.");
        }
        if (!c5002q7.o00oO0O(c2092m7)) {
            throw new RuntimeException("MotionLayout doesn't have the right motion scene.");
        }
        if (c5002q7.OooO0OO == null || c5002q7.OooOOoo().isEmpty()) {
            throw new RuntimeException("Invalid motion layout. Motion Scene doesn't have any transition.");
        }
    }
}
