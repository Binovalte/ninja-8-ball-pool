package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.eg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1566eg extends JH {
    @Override // com.ninja.engine.C3243oO00oOO0
    public void OooO0oO(C2635o0O0OOo0 c2635o0O0OOo0, boolean z) {
        super.OooO0oO(c2635o0O0OOo0, z);
        if (this.o000O0oo > 0) {
            C3243oO00oOO0 c3243oO00oOO0 = this.o000O0oO[0];
            c3243oO00oOO0.o0000oO();
            C3801oOo00ooO.OooO00o oooO00o = C3801oOo00ooO.OooO00o.LEFT;
            c3243oO00oOO0.OooOO0(oooO00o, this, oooO00o);
            C3801oOo00ooO.OooO00o oooO00o2 = C3801oOo00ooO.OooO00o.RIGHT;
            c3243oO00oOO0.OooOO0(oooO00o2, this, oooO00o2);
            C3801oOo00ooO.OooO00o oooO00o3 = C3801oOo00ooO.OooO00o.TOP;
            c3243oO00oOO0.OooOO0(oooO00o3, this, oooO00o3);
            C3801oOo00ooO.OooO00o oooO00o4 = C3801oOo00ooO.OooO00o.BOTTOM;
            c3243oO00oOO0.OooOO0(oooO00o4, this, oooO00o4);
        }
    }

    @Override // com.ninja.engine.JH
    public void o00oOoo(int i, int i2, int i3, int i4) {
        int iO00 = o00() + o00O0000();
        int iO0O0ooO = o0O0ooO() + o000oooo();
        if (this.o000O0oo > 0) {
            iO00 += this.o000O0oO[0].o00O0O();
            iO0O0ooO += this.o000O0oO[0].OooOooO();
        }
        int iMax = Math.max(OoooO00(), iO00);
        int iMax2 = Math.max(Oooo(), iO0O0ooO);
        if (i != 1073741824) {
            if (i == Integer.MIN_VALUE) {
                i2 = Math.min(iMax, i2);
            } else {
                i2 = i == 0 ? iMax : 0;
            }
        }
        if (i3 != 1073741824) {
            if (i3 == Integer.MIN_VALUE) {
                i4 = Math.min(iMax2, i4);
            } else {
                i4 = i3 == 0 ? iMax2 : 0;
            }
        }
        oOO00O(i2, i4);
        o000o0o(i2);
        o000O0O0(i4);
        o00O00O(this.o000O0oo > 0);
    }
}
