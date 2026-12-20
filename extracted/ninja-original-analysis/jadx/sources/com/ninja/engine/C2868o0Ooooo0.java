package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.o0Ooooo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2868o0Ooooo0 extends C2861o0Oooo0 {
    public C2868o0Ooooo0(char[] cArr) {
        super(cArr);
    }

    public static C2861o0Oooo0 OooOooO(char[] cArr) {
        return new C2868o0Ooooo0(cArr);
    }

    @InterfaceC1485da
    public static C2868o0Ooooo0 OooOooo(@InterfaceC1485da String str) {
        C2868o0Ooooo0 c2868o0Ooooo0 = new C2868o0Ooooo0(str.toCharArray());
        c2868o0Ooooo0.OooOoOO(0L);
        c2868o0Ooooo0.OooOo(str.length() - 1);
        return c2868o0Ooooo0;
    }

    @Override // com.ninja.engine.C2861o0Oooo0
    public String OooOoo() {
        return "'" + OooO0o0() + "'";
    }

    @Override // com.ninja.engine.C2861o0Oooo0
    public String OooOoo0(int i, int i2) {
        StringBuilder sb = new StringBuilder();
        OooO0OO(sb, i);
        sb.append("'");
        sb.append(OooO0o0());
        sb.append("'");
        return sb.toString();
    }

    @Override // com.ninja.engine.C2861o0Oooo0
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof C2868o0Ooooo0) && OooO0o0().equals(((C2868o0Ooooo0) obj).OooO0o0())) {
            return true;
        }
        return super.equals(obj);
    }

    @Override // com.ninja.engine.C2861o0Oooo0
    public int hashCode() {
        return super.hashCode();
    }
}
