package com.ninja.engine;

import com.app.framework.utils.ShellUtils;

/* JADX INFO: renamed from: com.ninja.engine.o0Ooo0oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2856o0Ooo0oo extends C2844o0Ooo {
    public C2856o0Ooo0oo(char[] cArr) {
        super(cArr);
    }

    public static C2861o0Oooo0 OooOooo(char[] cArr) {
        return new C2856o0Ooo0oo(cArr);
    }

    @Override // com.ninja.engine.C2861o0Oooo0
    public String OooOoo() {
        StringBuilder sb = new StringBuilder(OooO0oO() + "[");
        boolean z = true;
        for (int i = 0; i < this.OooOoO.size(); i++) {
            if (z) {
                z = false;
            } else {
                sb.append(", ");
            }
            sb.append(this.OooOoO.get(i).OooOoo());
        }
        return ((Object) sb) + "]";
    }

    @Override // com.ninja.engine.C2861o0Oooo0
    public String OooOoo0(int i, int i2) {
        StringBuilder sb = new StringBuilder();
        String strOooOoo = OooOoo();
        if (i2 > 0 || strOooOoo.length() + i >= C2861o0Oooo0.OooOo) {
            sb.append("[\n");
            boolean z = true;
            for (C2861o0Oooo0 c2861o0Oooo0 : this.OooOoO) {
                if (z) {
                    z = false;
                } else {
                    sb.append(",\n");
                }
                OooO0OO(sb, C2861o0Oooo0.OooOoO0 + i);
                sb.append(c2861o0Oooo0.OooOoo0(C2861o0Oooo0.OooOoO0 + i, i2 - 1));
            }
            sb.append(ShellUtils.COMMAND_LINE_END);
            OooO0OO(sb, i);
            sb.append("]");
        } else {
            sb.append(strOooOoo);
        }
        return sb.toString();
    }
}
