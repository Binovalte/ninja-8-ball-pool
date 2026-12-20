package com.ninja.engine;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.oooooo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4914oooooo0 {
    public static final C4914oooooo0 OooO0OO = new C4914oooooo0("COMPOSITION");
    public final List<String> OooO00o;

    @InterfaceC0711Ka
    public InterfaceC4916oooooo0O OooO0O0;

    public C4914oooooo0(C4914oooooo0 c4914oooooo0) {
        this.OooO00o = new ArrayList(c4914oooooo0.OooO00o);
        this.OooO0O0 = c4914oooooo0.OooO0O0;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public boolean OooO(String str, int i) {
        return "__container".equals(str) || i < this.OooO00o.size() - 1 || this.OooO00o.get(i).equals("**");
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @InterfaceC3024o0oOooo0
    public C4914oooooo0 OooO00o(String str) {
        C4914oooooo0 c4914oooooo0 = new C4914oooooo0(this);
        c4914oooooo0.OooO00o.add(str);
        return c4914oooooo0;
    }

    public final boolean OooO0O0() {
        List<String> list = this.OooO00o;
        return list.get(list.size() - 1).equals("**");
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public boolean OooO0OO(String str, int i) {
        if (i >= this.OooO00o.size()) {
            return false;
        }
        boolean z = i == this.OooO00o.size() - 1;
        String str2 = this.OooO00o.get(i);
        if (!str2.equals("**")) {
            return (z || (i == this.OooO00o.size() + (-2) && OooO0O0())) && (str2.equals(str) || str2.equals("*"));
        }
        if (!z && this.OooO00o.get(i + 1).equals(str)) {
            return i == this.OooO00o.size() + (-2) || (i == this.OooO00o.size() + (-3) && OooO0O0());
        }
        if (z) {
            return true;
        }
        int i2 = i + 1;
        if (i2 < this.OooO00o.size() - 1) {
            return false;
        }
        return this.OooO00o.get(i2).equals(str);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @InterfaceC0711Ka
    public InterfaceC4916oooooo0O OooO0Oo() {
        return this.OooO0O0;
    }

    public final boolean OooO0o(String str) {
        return "__container".equals(str);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public int OooO0o0(String str, int i) {
        if (OooO0o(str)) {
            return 0;
        }
        if (this.OooO00o.get(i).equals("**")) {
            return (i != this.OooO00o.size() - 1 && this.OooO00o.get(i + 1).equals(str)) ? 2 : 0;
        }
        return 1;
    }

    public String OooO0oO() {
        return this.OooO00o.toString();
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public boolean OooO0oo(String str, int i) {
        if (OooO0o(str)) {
            return true;
        }
        if (i >= this.OooO00o.size()) {
            return false;
        }
        return this.OooO00o.get(i).equals(str) || this.OooO00o.get(i).equals("**") || this.OooO00o.get(i).equals("*");
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public C4914oooooo0 OooOO0(InterfaceC4916oooooo0O interfaceC4916oooooo0O) {
        C4914oooooo0 c4914oooooo0 = new C4914oooooo0(this);
        c4914oooooo0.OooO0O0 = interfaceC4916oooooo0O;
        return c4914oooooo0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("KeyPath{keys=");
        sb.append(this.OooO00o);
        sb.append(",resolved=");
        sb.append(this.OooO0O0 != null);
        sb.append('}');
        return sb.toString();
    }

    public C4914oooooo0(String... strArr) {
        this.OooO00o = Arrays.asList(strArr);
    }
}
