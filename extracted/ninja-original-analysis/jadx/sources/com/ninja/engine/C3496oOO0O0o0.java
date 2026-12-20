package com.ninja.engine;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.oOO0O0o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3496oOO0O0o0 implements oOO0O0OO {
    public EI OooO0Oo;
    public int OooO0o;
    public int OooO0oO;
    public oOO0O0OO OooO00o = null;
    public boolean OooO0O0 = false;
    public boolean OooO0OO = false;
    public OooO00o OooO0o0 = OooO00o.UNKNOWN;
    public int OooO0oo = 1;
    public C3526oOO0oO0O OooO = null;
    public boolean OooOO0 = false;
    public List<oOO0O0OO> OooOO0O = new ArrayList();
    public List<C3496oOO0O0o0> OooOO0o = new ArrayList();

    /* JADX INFO: renamed from: com.ninja.engine.oOO0O0o0$OooO00o */
    public enum OooO00o {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public C3496oOO0O0o0(EI ei) {
        this.OooO0Oo = ei;
    }

    @Override // com.ninja.engine.oOO0O0OO
    public void OooO00o(oOO0O0OO ooo0o0oo) {
        Iterator<C3496oOO0O0o0> it = this.OooOO0o.iterator();
        while (it.hasNext()) {
            if (!it.next().OooOO0) {
                return;
            }
        }
        this.OooO0OO = true;
        oOO0O0OO ooo0o0oo2 = this.OooO00o;
        if (ooo0o0oo2 != null) {
            ooo0o0oo2.OooO00o(this);
        }
        if (this.OooO0O0) {
            this.OooO0Oo.OooO00o(this);
            return;
        }
        C3496oOO0O0o0 c3496oOO0O0o0 = null;
        int i = 0;
        for (C3496oOO0O0o0 c3496oOO0O0o1 : this.OooOO0o) {
            if (!(c3496oOO0O0o1 instanceof C3526oOO0oO0O)) {
                i++;
                c3496oOO0O0o0 = c3496oOO0O0o1;
            }
        }
        if (c3496oOO0O0o0 != null && i == 1 && c3496oOO0O0o0.OooOO0) {
            C3526oOO0oO0O c3526oOO0oO0O = this.OooO;
            if (c3526oOO0oO0O != null) {
                if (!c3526oOO0oO0O.OooOO0) {
                    return;
                } else {
                    this.OooO0o = this.OooO0oo * c3526oOO0oO0O.OooO0oO;
                }
            }
            OooO0o0(c3496oOO0O0o0.OooO0oO + this.OooO0o);
        }
        oOO0O0OO ooo0o0oo3 = this.OooO00o;
        if (ooo0o0oo3 != null) {
            ooo0o0oo3.OooO00o(this);
        }
    }

    public void OooO0O0(oOO0O0OO ooo0o0oo) {
        this.OooOO0O.add(ooo0o0oo);
        if (this.OooOO0) {
            ooo0o0oo.OooO00o(ooo0o0oo);
        }
    }

    public void OooO0OO() {
        this.OooOO0o.clear();
        this.OooOO0O.clear();
        this.OooOO0 = false;
        this.OooO0oO = 0;
        this.OooO0OO = false;
        this.OooO0O0 = false;
    }

    public String OooO0Oo() {
        StringBuilder sb;
        String str;
        String strOooOoO0 = this.OooO0Oo.OooO0O0.OooOoO0();
        OooO00o oooO00o = this.OooO0o0;
        if (oooO00o == OooO00o.LEFT || oooO00o == OooO00o.RIGHT) {
            sb = new StringBuilder();
            sb.append(strOooOoO0);
            str = "_HORIZONTAL";
        } else {
            sb = new StringBuilder();
            sb.append(strOooOoO0);
            str = "_VERTICAL";
        }
        sb.append(str);
        return sb.toString() + ":" + this.OooO0o0.name();
    }

    public void OooO0o0(int i) {
        if (this.OooOO0) {
            return;
        }
        this.OooOO0 = true;
        this.OooO0oO = i;
        for (oOO0O0OO ooo0o0oo : this.OooOO0O) {
            ooo0o0oo.OooO00o(ooo0o0oo);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.OooO0Oo.OooO0O0.OooOoO0());
        sb.append(":");
        sb.append(this.OooO0o0);
        sb.append(C5333v7.OooO0OO);
        sb.append(this.OooOO0 ? Integer.valueOf(this.OooO0oO) : "unresolved");
        sb.append(") <t=");
        sb.append(this.OooOO0o.size());
        sb.append(":d=");
        sb.append(this.OooOO0O.size());
        sb.append(">");
        return sb.toString();
    }
}
