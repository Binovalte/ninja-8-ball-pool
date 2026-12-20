package com.ninja.engine;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.oOo00ooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3801oOo00ooO {
    public static final boolean OooOO0 = false;
    public static final int OooOO0O = Integer.MIN_VALUE;
    public C1371bu OooO;
    public int OooO0O0;
    public boolean OooO0OO;
    public final C3243oO00oOO0 OooO0Oo;
    public C3801oOo00ooO OooO0o;
    public final OooO00o OooO0o0;
    public HashSet<C3801oOo00ooO> OooO00o = null;
    public int OooO0oO = 0;
    public int OooO0oo = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: com.ninja.engine.oOo00ooO$OooO00o */
    public enum OooO00o {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public C3801oOo00ooO(C3243oO00oOO0 c3243oO00oOO0, OooO00o oooO00o) {
        this.OooO0Oo = c3243oO00oOO0;
        this.OooO0o0 = oooO00o;
    }

    public C3243oO00oOO0 OooO() {
        return this.OooO0Oo;
    }

    public boolean OooO00o(C3801oOo00ooO c3801oOo00ooO, int i) {
        return OooO0O0(c3801oOo00ooO, i, Integer.MIN_VALUE, false);
    }

    public boolean OooO0O0(C3801oOo00ooO c3801oOo00ooO, int i, int i2, boolean z) {
        if (c3801oOo00ooO == null) {
            OooOo();
            return true;
        }
        if (!z && !OooOo0O(c3801oOo00ooO)) {
            return false;
        }
        this.OooO0o = c3801oOo00ooO;
        if (c3801oOo00ooO.OooO00o == null) {
            c3801oOo00ooO.OooO00o = new HashSet<>();
        }
        HashSet<C3801oOo00ooO> hashSet = this.OooO0o.OooO00o;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.OooO0oO = i;
        this.OooO0oo = i2;
        return true;
    }

    public void OooO0OO(C3801oOo00ooO c3801oOo00ooO, HashMap<C3243oO00oOO0, C3243oO00oOO0> map) {
        HashSet<C3801oOo00ooO> hashSet;
        C3801oOo00ooO c3801oOo00ooO2 = this.OooO0o;
        if (c3801oOo00ooO2 != null && (hashSet = c3801oOo00ooO2.OooO00o) != null) {
            hashSet.remove(this);
        }
        C3801oOo00ooO c3801oOo00ooO3 = c3801oOo00ooO.OooO0o;
        this.OooO0o = c3801oOo00ooO3 != null ? map.get(c3801oOo00ooO.OooO0o.OooO0Oo).OooOOo(c3801oOo00ooO3.OooOO0o()) : null;
        C3801oOo00ooO c3801oOo00ooO4 = this.OooO0o;
        if (c3801oOo00ooO4 != null) {
            if (c3801oOo00ooO4.OooO00o == null) {
                c3801oOo00ooO4.OooO00o = new HashSet<>();
            }
            this.OooO0o.OooO00o.add(this);
        }
        this.OooO0oO = c3801oOo00ooO.OooO0oO;
        this.OooO0oo = c3801oOo00ooO.OooO0oo;
    }

    public void OooO0Oo(int i, ArrayList<DI> arrayList, DI di) {
        HashSet<C3801oOo00ooO> hashSet = this.OooO00o;
        if (hashSet != null) {
            Iterator<C3801oOo00ooO> it = hashSet.iterator();
            while (it.hasNext()) {
                C4381oo0ooOOo.OooO00o(it.next().OooO0Oo, i, arrayList, di);
            }
        }
    }

    public int OooO0o() {
        if (this.OooO0OO) {
            return this.OooO0O0;
        }
        return 0;
    }

    public HashSet<C3801oOo00ooO> OooO0o0() {
        return this.OooO00o;
    }

    public int OooO0oO() {
        C3801oOo00ooO c3801oOo00ooO;
        if (this.OooO0Oo.ooOO() == 8) {
            return 0;
        }
        return (this.OooO0oo == Integer.MIN_VALUE || (c3801oOo00ooO = this.OooO0o) == null || c3801oOo00ooO.OooO0Oo.ooOO() != 8) ? this.OooO0oO : this.OooO0oo;
    }

    public final C3801oOo00ooO OooO0oo() {
        switch (this.OooO0o0) {
            case NONE:
            case BASELINE:
            case CENTER:
            case CENTER_X:
            case CENTER_Y:
                return null;
            case LEFT:
                return this.OooO0Oo.OoooO0O;
            case TOP:
                return this.OooO0Oo.OoooO;
            case RIGHT:
                return this.OooO0Oo.OoooO00;
            case BOTTOM:
                return this.OooO0Oo.OoooO0;
            default:
                throw new AssertionError(this.OooO0o0.name());
        }
    }

    public C1371bu OooOO0() {
        return this.OooO;
    }

    public C3801oOo00ooO OooOO0O() {
        return this.OooO0o;
    }

    public OooO00o OooOO0o() {
        return this.OooO0o0;
    }

    public boolean OooOOO() {
        HashSet<C3801oOo00ooO> hashSet = this.OooO00o;
        return hashSet != null && hashSet.size() > 0;
    }

    public boolean OooOOO0() {
        HashSet<C3801oOo00ooO> hashSet = this.OooO00o;
        if (hashSet == null) {
            return false;
        }
        Iterator<C3801oOo00ooO> it = hashSet.iterator();
        while (it.hasNext()) {
            if (it.next().OooO0oo().OooOOOo()) {
                return true;
            }
        }
        return false;
    }

    public boolean OooOOOO() {
        return this.OooO0OO;
    }

    public boolean OooOOOo() {
        return this.OooO0o != null;
    }

    public boolean OooOOo(C3243oO00oOO0 c3243oO00oOO0, C3801oOo00ooO c3801oOo00ooO) {
        return OooOOo0(c3243oO00oOO0);
    }

    public boolean OooOOo0(C3243oO00oOO0 c3243oO00oOO0) {
        if (OooOOoo(c3243oO00oOO0, new HashSet<>())) {
            return false;
        }
        C3243oO00oOO0 c3243oO00oOO0OoooOO0 = OooO().OoooOO0();
        return c3243oO00oOO0OoooOO0 == c3243oO00oOO0 || c3243oO00oOO0.OoooOO0() == c3243oO00oOO0OoooOO0;
    }

    public final boolean OooOOoo(C3243oO00oOO0 c3243oO00oOO0, HashSet<C3243oO00oOO0> hashSet) {
        if (hashSet.contains(c3243oO00oOO0)) {
            return false;
        }
        hashSet.add(c3243oO00oOO0);
        if (c3243oO00oOO0 == OooO()) {
            return true;
        }
        ArrayList<C3801oOo00ooO> arrayListOooOOoo = c3243oO00oOO0.OooOOoo();
        int size = arrayListOooOOoo.size();
        for (int i = 0; i < size; i++) {
            C3801oOo00ooO c3801oOo00ooO = arrayListOooOOoo.get(i);
            if (c3801oOo00ooO.OooOo0(this) && c3801oOo00ooO.OooOOOo() && OooOOoo(c3801oOo00ooO.OooOO0O().OooO(), hashSet)) {
                return true;
            }
        }
        return false;
    }

    public void OooOo() {
        HashSet<C3801oOo00ooO> hashSet;
        C3801oOo00ooO c3801oOo00ooO = this.OooO0o;
        if (c3801oOo00ooO != null && (hashSet = c3801oOo00ooO.OooO00o) != null) {
            hashSet.remove(this);
            if (this.OooO0o.OooO00o.size() == 0) {
                this.OooO0o.OooO00o = null;
            }
        }
        this.OooO00o = null;
        this.OooO0o = null;
        this.OooO0oO = 0;
        this.OooO0oo = Integer.MIN_VALUE;
        this.OooO0OO = false;
        this.OooO0O0 = 0;
    }

    public boolean OooOo0(C3801oOo00ooO c3801oOo00ooO) {
        OooO00o oooO00oOooOO0o = c3801oOo00ooO.OooOO0o();
        OooO00o oooO00o = this.OooO0o0;
        if (oooO00oOooOO0o == oooO00o) {
            return true;
        }
        switch (oooO00o) {
            case NONE:
                return false;
            case LEFT:
            case RIGHT:
            case CENTER_X:
                return oooO00oOooOO0o == OooO00o.LEFT || oooO00oOooOO0o == OooO00o.RIGHT || oooO00oOooOO0o == OooO00o.CENTER_X;
            case TOP:
            case BOTTOM:
            case BASELINE:
            case CENTER_Y:
                return oooO00oOooOO0o == OooO00o.TOP || oooO00oOooOO0o == OooO00o.BOTTOM || oooO00oOooOO0o == OooO00o.CENTER_Y || oooO00oOooOO0o == OooO00o.BASELINE;
            case CENTER:
                return oooO00oOooOO0o != OooO00o.BASELINE;
            default:
                throw new AssertionError(this.OooO0o0.name());
        }
    }

    public boolean OooOo00() {
        switch (this.OooO0o0) {
            case NONE:
            case BASELINE:
            case CENTER:
            case CENTER_X:
            case CENTER_Y:
                return false;
            case LEFT:
            case TOP:
            case RIGHT:
            case BOTTOM:
                return true;
            default:
                throw new AssertionError(this.OooO0o0.name());
        }
    }

    public boolean OooOo0O(C3801oOo00ooO c3801oOo00ooO) {
        if (c3801oOo00ooO == null) {
            return false;
        }
        OooO00o oooO00oOooOO0o = c3801oOo00ooO.OooOO0o();
        OooO00o oooO00o = this.OooO0o0;
        if (oooO00oOooOO0o == oooO00o) {
            return oooO00o != OooO00o.BASELINE || (c3801oOo00ooO.OooO().o00ooo() && OooO().o00ooo());
        }
        switch (oooO00o) {
            case NONE:
            case CENTER_X:
            case CENTER_Y:
                return false;
            case LEFT:
            case RIGHT:
                boolean z = oooO00oOooOO0o == OooO00o.LEFT || oooO00oOooOO0o == OooO00o.RIGHT;
                if (c3801oOo00ooO.OooO() instanceof C4394oo0oooOO) {
                    return z || oooO00oOooOO0o == OooO00o.CENTER_X;
                }
                return z;
            case TOP:
            case BOTTOM:
                boolean z2 = oooO00oOooOO0o == OooO00o.TOP || oooO00oOooOO0o == OooO00o.BOTTOM;
                if (c3801oOo00ooO.OooO() instanceof C4394oo0oooOO) {
                    return z2 || oooO00oOooOO0o == OooO00o.CENTER_Y;
                }
                return z2;
            case BASELINE:
                return (oooO00oOooOO0o == OooO00o.LEFT || oooO00oOooOO0o == OooO00o.RIGHT) ? false : true;
            case CENTER:
                return (oooO00oOooOO0o == OooO00o.BASELINE || oooO00oOooOO0o == OooO00o.CENTER_X || oooO00oOooOO0o == OooO00o.CENTER_Y) ? false : true;
            default:
                throw new AssertionError(this.OooO0o0.name());
        }
    }

    public boolean OooOo0o() {
        switch (this.OooO0o0) {
            case NONE:
            case TOP:
            case BOTTOM:
            case BASELINE:
            case CENTER_Y:
                return true;
            case LEFT:
            case RIGHT:
            case CENTER:
            case CENTER_X:
                return false;
            default:
                throw new AssertionError(this.OooO0o0.name());
        }
    }

    public void OooOoO(C2872o0o0000 c2872o0o0000) {
        C1371bu c1371bu = this.OooO;
        if (c1371bu == null) {
            this.OooO = new C1371bu(C1371bu.OooO00o.UNRESTRICTED, (String) null);
        } else {
            c1371bu.OooOO0o();
        }
    }

    public void OooOoO0() {
        this.OooO0OO = false;
        this.OooO0O0 = 0;
    }

    public void OooOoOO(int i) {
        this.OooO0O0 = i;
        this.OooO0OO = true;
    }

    public void OooOoo(int i) {
        if (OooOOOo()) {
            this.OooO0oO = i;
        }
    }

    public void OooOoo0(int i) {
        if (OooOOOo()) {
            this.OooO0oo = i;
        }
    }

    public String toString() {
        return this.OooO0Oo.OooOoO0() + ":" + this.OooO0o0.toString();
    }
}
