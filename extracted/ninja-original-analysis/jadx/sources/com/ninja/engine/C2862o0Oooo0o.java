package com.ninja.engine;

import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: renamed from: com.ninja.engine.o0Oooo0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2862o0Oooo0o extends C2844o0Ooo {
    public static ArrayList<String> OooOoOO;

    static {
        ArrayList<String> arrayList = new ArrayList<>();
        OooOoOO = arrayList;
        arrayList.add("ConstraintSets");
        OooOoOO.add("Variables");
        OooOoOO.add("Generate");
        OooOoOO.add("Transitions");
        OooOoOO.add(C4905oooooOO.OooO0o);
        OooOoOO.add("KeyAttributes");
        OooOoOO.add("KeyPositions");
        OooOoOO.add("KeyCycles");
    }

    public C2862o0Oooo0o(char[] cArr) {
        super(cArr);
    }

    public static C2861o0Oooo0 OooOooo(char[] cArr) {
        return new C2862o0Oooo0o(cArr);
    }

    public static C2861o0Oooo0 OoooooO(String str, C2861o0Oooo0 c2861o0Oooo0) {
        C2862o0Oooo0o c2862o0Oooo0o = new C2862o0Oooo0o(str.toCharArray());
        c2862o0Oooo0o.OooOoOO(0L);
        c2862o0Oooo0o.OooOo(str.length() - 1);
        c2862o0Oooo0o.ooOO(c2861o0Oooo0);
        return c2862o0Oooo0o;
    }

    @Override // com.ninja.engine.C2861o0Oooo0
    public String OooOoo() {
        StringBuilder sb;
        String strOooOoo;
        if (this.OooOoO.size() > 0) {
            sb = new StringBuilder();
            sb.append(OooO0oO());
            sb.append(OooO0o0());
            sb.append(": ");
            strOooOoo = this.OooOoO.get(0).OooOoo();
        } else {
            sb = new StringBuilder();
            sb.append(OooO0oO());
            sb.append(OooO0o0());
            strOooOoo = ": <> ";
        }
        sb.append(strOooOoo);
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x002c  */
    @Override // com.ninja.engine.C2861o0Oooo0
    public String OooOoo0(int i, int i2) {
        StringBuilder sb = new StringBuilder(OooO0oO());
        OooO0OO(sb, i);
        String strOooO0o0 = OooO0o0();
        if (this.OooOoO.size() <= 0) {
            return strOooO0o0 + ": <> ";
        }
        sb.append(strOooO0o0);
        sb.append(": ");
        if (OooOoOO.contains(strOooO0o0)) {
            i2 = 3;
        }
        if (i2 > 0) {
            sb.append(this.OooOoO.get(0).OooOoo0(i, i2 - 1));
        } else {
            String strOooOoo = this.OooOoO.get(0).OooOoo();
            if (strOooOoo.length() + i < C2861o0Oooo0.OooOo) {
                sb.append(strOooOoo);
            } else {
                sb.append(this.OooOoO.get(0).OooOoo0(i, i2 - 1));
            }
        }
        return sb.toString();
    }

    public String Ooooooo() {
        return OooO0o0();
    }

    @Override // com.ninja.engine.C2844o0Ooo, com.ninja.engine.C2861o0Oooo0
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2862o0Oooo0o) || Objects.equals(Ooooooo(), ((C2862o0Oooo0o) obj).Ooooooo())) {
            return super.equals(obj);
        }
        return false;
    }

    @Override // com.ninja.engine.C2844o0Ooo, com.ninja.engine.C2861o0Oooo0
    public int hashCode() {
        return super.hashCode();
    }

    public C2861o0Oooo0 o0OoOo0() {
        if (this.OooOoO.size() > 0) {
            return this.OooOoO.get(0);
        }
        return null;
    }

    public void ooOO(C2861o0Oooo0 c2861o0Oooo0) {
        if (this.OooOoO.size() > 0) {
            this.OooOoO.set(0, c2861o0Oooo0);
        } else {
            this.OooOoO.add(c2861o0Oooo0);
        }
    }
}
