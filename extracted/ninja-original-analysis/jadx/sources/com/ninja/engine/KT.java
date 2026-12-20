package com.ninja.engine;

import com.yworks.util.annotation.Obfuscation;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
@Obfuscation(applyToMembers = false)
public class KT {
    public final ArrayList<JT> OooO00o = new ArrayList<>();

    @Obfuscation
    public void OooO00o(int i, String str, String str2, int i2, int i3) {
        this.OooO00o.add(new JT(i, str, str2, i2, i3));
    }

    @Obfuscation
    public void OooO0O0(int i, String str, String str2, String str3, String str4) {
        OooO00o(i, str, str2, Integer.parseInt(str3), Integer.parseInt(str4));
    }

    @Obfuscation
    public int OooO0OO() {
        return this.OooO00o.size();
    }

    @Obfuscation
    public JT OooO0Oo(int i) {
        return this.OooO00o.get(i);
    }

    @Obfuscation
    public ArrayList<JT> OooO0o() {
        return this.OooO00o;
    }

    @Obfuscation
    public JT[] OooO0o0() {
        return (JT[]) this.OooO00o.toArray();
    }

    @Obfuscation
    public void OooO0oO(@InterfaceC1485da String str) {
        this.OooO00o.clear();
        String[] strArrSplit = str.split(";");
        for (int i = 0; i < strArrSplit.length; i++) {
            if (strArrSplit[i].length() > 2) {
                String[] strArrSplit2 = strArrSplit[i].split(":");
                if (strArrSplit2.length == 4) {
                    OooO0O0(i, strArrSplit2[0], strArrSplit2[1], strArrSplit2[2], strArrSplit2[3]);
                }
            }
        }
    }
}
