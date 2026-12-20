package com.ninja.engine;

import com.app.framework.utils.ShellUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class DI {
    public static final boolean OooO0oO = false;
    public static int OooO0oo;
    public int OooO0O0;
    public int OooO0Oo;
    public ArrayList<C3243oO00oOO0> OooO00o = new ArrayList<>();
    public boolean OooO0OO = false;
    public ArrayList<OooO00o> OooO0o0 = null;
    public int OooO0o = -1;

    public static class OooO00o {
        public WeakReference<C3243oO00oOO0> OooO00o;
        public int OooO0O0;
        public int OooO0OO;
        public int OooO0Oo;
        public int OooO0o;
        public int OooO0o0;
        public int OooO0oO;

        public OooO00o(C3243oO00oOO0 c3243oO00oOO0, C2635o0O0OOo0 c2635o0O0OOo0, int i) {
            this.OooO00o = new WeakReference<>(c3243oO00oOO0);
            this.OooO0O0 = c2635o0O0OOo0.Oooo0o(c3243oO00oOO0.OoooO00);
            this.OooO0OO = c2635o0O0OOo0.Oooo0o(c3243oO00oOO0.OoooO0);
            this.OooO0Oo = c2635o0O0OOo0.Oooo0o(c3243oO00oOO0.OoooO0O);
            this.OooO0o0 = c2635o0O0OOo0.Oooo0o(c3243oO00oOO0.OoooO);
            this.OooO0o = c2635o0O0OOo0.Oooo0o(c3243oO00oOO0.OoooOO0);
            this.OooO0oO = i;
        }

        public void OooO00o() {
            C3243oO00oOO0 c3243oO00oOO0 = this.OooO00o.get();
            if (c3243oO00oOO0 != null) {
                c3243oO00oOO0.o000O0o(this.OooO0O0, this.OooO0OO, this.OooO0Oo, this.OooO0o0, this.OooO0o, this.OooO0oO);
            }
        }
    }

    public DI(int i) {
        int i2 = OooO0oo;
        OooO0oo = i2 + 1;
        this.OooO0O0 = i2;
        this.OooO0Oo = i;
    }

    public boolean OooO(DI di) {
        for (int i = 0; i < this.OooO00o.size(); i++) {
            if (di.OooO0o0(this.OooO00o.get(i))) {
                return true;
            }
        }
        return false;
    }

    public boolean OooO00o(C3243oO00oOO0 c3243oO00oOO0) {
        if (this.OooO00o.contains(c3243oO00oOO0)) {
            return false;
        }
        this.OooO00o.add(c3243oO00oOO0);
        return true;
    }

    public void OooO0O0() {
        if (this.OooO0o0 != null && this.OooO0OO) {
            for (int i = 0; i < this.OooO0o0.size(); i++) {
                this.OooO0o0.get(i).OooO00o();
            }
        }
    }

    public void OooO0OO(ArrayList<DI> arrayList) {
        int size = this.OooO00o.size();
        if (this.OooO0o != -1 && size > 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                DI di = arrayList.get(i);
                if (this.OooO0o == di.OooO0O0) {
                    OooOOO0(this.OooO0Oo, di);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public void OooO0Oo() {
        this.OooO00o.clear();
    }

    public int OooO0o() {
        return this.OooO0O0;
    }

    public final boolean OooO0o0(C3243oO00oOO0 c3243oO00oOO0) {
        return this.OooO00o.contains(c3243oO00oOO0);
    }

    public int OooO0oO() {
        return this.OooO0Oo;
    }

    public final String OooO0oo() {
        int i = this.OooO0Oo;
        if (i == 0) {
            return "Horizontal";
        }
        if (i == 1) {
            return "Vertical";
        }
        return i == 2 ? "Both" : "Unknown";
    }

    public boolean OooOO0() {
        return this.OooO0OO;
    }

    public final int OooOO0O(int i, C3243oO00oOO0 c3243oO00oOO0) {
        C3243oO00oOO0.OooO0O0 oooO0O0OooOoO = c3243oO00oOO0.OooOoO(i);
        if (oooO0O0OooOoO == C3243oO00oOO0.OooO0O0.WRAP_CONTENT || oooO0O0OooOoO == C3243oO00oOO0.OooO0O0.MATCH_PARENT || oooO0O0OooOoO == C3243oO00oOO0.OooO0O0.FIXED) {
            return i == 0 ? c3243oO00oOO0.o00O0O() : c3243oO00oOO0.OooOooO();
        }
        return -1;
    }

    public int OooOO0o(C2635o0O0OOo0 c2635o0O0OOo0, int i) {
        if (this.OooO00o.size() == 0) {
            return 0;
        }
        return OooOOo0(c2635o0O0OOo0, this.OooO00o, i);
    }

    public void OooOOO(boolean z) {
        this.OooO0OO = z;
    }

    public void OooOOO0(int i, DI di) {
        for (C3243oO00oOO0 c3243oO00oOO0 : this.OooO00o) {
            di.OooO00o(c3243oO00oOO0);
            int iOooO0o = di.OooO0o();
            if (i == 0) {
                c3243oO00oOO0.o0000oO = iOooO0o;
            } else {
                c3243oO00oOO0.o0000O0 = iOooO0o;
            }
        }
        this.OooO0o = di.OooO0O0;
    }

    public void OooOOOO(int i) {
        this.OooO0Oo = i;
    }

    public int OooOOOo() {
        return this.OooO00o.size();
    }

    public final int OooOOo0(C2635o0O0OOo0 c2635o0O0OOo0, ArrayList<C3243oO00oOO0> arrayList, int i) {
        int iOooo0o;
        C3801oOo00ooO c3801oOo00ooO;
        C3242oO00oOO c3242oO00oOO = (C3242oO00oOO) arrayList.get(0).OoooOO0();
        c2635o0O0OOo0.OoooOOO();
        c3242oO00oOO.OooO0oO(c2635o0O0OOo0, false);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            arrayList.get(i2).OooO0oO(c2635o0O0OOo0, false);
        }
        if (i == 0 && c3242oO00oOO.o000Oo > 0) {
            C2925o0o0OOO.OooO0O0(c3242oO00oOO, c2635o0O0OOo0, arrayList, 0);
        }
        if (i == 1 && c3242oO00oOO.o000OoOO > 0) {
            C2925o0o0OOO.OooO0O0(c3242oO00oOO, c2635o0O0OOo0, arrayList, 1);
        }
        try {
            c2635o0O0OOo0.OoooO0();
        } catch (Exception e) {
            System.err.println(e.toString() + ShellUtils.COMMAND_LINE_END + Arrays.toString(e.getStackTrace()).replace("[", "   at ").replace(",", "\n   at").replace("]", ""));
        }
        this.OooO0o0 = new ArrayList<>();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            this.OooO0o0.add(new OooO00o(arrayList.get(i3), c2635o0O0OOo0, i));
        }
        if (i == 0) {
            iOooo0o = c2635o0O0OOo0.Oooo0o(c3242oO00oOO.OoooO00);
            c3801oOo00ooO = c3242oO00oOO.OoooO0O;
        } else {
            iOooo0o = c2635o0O0OOo0.Oooo0o(c3242oO00oOO.OoooO0);
            c3801oOo00ooO = c3242oO00oOO.OoooO;
        }
        int iOooo0o2 = c2635o0O0OOo0.Oooo0o(c3801oOo00ooO);
        c2635o0O0OOo0.OoooOOO();
        return iOooo0o2 - iOooo0o;
    }

    public String toString() {
        String str = OooO0oo() + " [" + this.OooO0O0 + "] <";
        Iterator<C3243oO00oOO0> it = this.OooO00o.iterator();
        while (it.hasNext()) {
            str = str + " " + it.next().OooOoO0();
        }
        return str + " >";
    }
}
