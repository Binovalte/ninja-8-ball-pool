package androidx.recyclerview.widget;

import com.ninja.engine.C0447Ag;
import com.ninja.engine.C1714gt;
import com.ninja.engine.C4579ooOOoO00;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.PH;

/* JADX INFO: renamed from: androidx.recyclerview.widget.OooOooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0309OooOooO {
    public static final boolean OooO0OO = false;

    @PH
    public final C1714gt<RecyclerView.AbstractC0333Oooo00o, OooO00o> OooO00o = new C1714gt<>();

    @PH
    public final C4579ooOOoO00<RecyclerView.AbstractC0333Oooo00o> OooO0O0 = new C4579ooOOoO00<>();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooOooO$OooO00o */
    public static class OooO00o {
        public static final int OooO = 12;
        public static final int OooO0Oo = 1;
        public static final int OooO0o = 4;
        public static final int OooO0o0 = 2;
        public static final int OooO0oO = 8;
        public static final int OooO0oo = 3;
        public static final int OooOO0 = 14;
        public static C0447Ag.OooO00o<OooO00o> OooOO0O = new C0447Ag.OooO0O0(20);
        public int OooO00o;

        @InterfaceC0711Ka
        public RecyclerView.OooOOO0.C0316OooO0Oo OooO0O0;

        @InterfaceC0711Ka
        public RecyclerView.OooOOO0.C0316OooO0Oo OooO0OO;

        public static void OooO00o() {
            while (OooOO0O.OooO0O0() != null) {
            }
        }

        public static OooO00o OooO0O0() {
            OooO00o oooO00oOooO0O0 = OooOO0O.OooO0O0();
            return oooO00oOooO0O0 == null ? new OooO00o() : oooO00oOooO0O0;
        }

        public static void OooO0OO(OooO00o oooO00o) {
            oooO00o.OooO00o = 0;
            oooO00o.OooO0O0 = null;
            oooO00o.OooO0OO = null;
            OooOO0O.OooO00o(oooO00o);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooOooO$OooO0O0 */
    public interface OooO0O0 {
        void OooO00o(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o);

        void OooO0O0(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, @InterfaceC0711Ka RecyclerView.OooOOO0.C0316OooO0Oo c0316OooO0Oo, RecyclerView.OooOOO0.C0316OooO0Oo c0316OooO0Oo2);

        void OooO0OO(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, @InterfaceC1485da RecyclerView.OooOOO0.C0316OooO0Oo c0316OooO0Oo, @InterfaceC0711Ka RecyclerView.OooOOO0.C0316OooO0Oo c0316OooO0Oo2);

        void OooO0Oo(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, @InterfaceC1485da RecyclerView.OooOOO0.C0316OooO0Oo c0316OooO0Oo, @InterfaceC1485da RecyclerView.OooOOO0.C0316OooO0Oo c0316OooO0Oo2);
    }

    public boolean OooO(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
        OooO00o oooO00o = this.OooO00o.get(abstractC0333Oooo00o);
        return (oooO00o == null || (oooO00o.OooO00o & 4) == 0) ? false : true;
    }

    public void OooO00o(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, RecyclerView.OooOOO0.C0316OooO0Oo c0316OooO0Oo) {
        OooO00o oooO00oOooO0O0 = this.OooO00o.get(abstractC0333Oooo00o);
        if (oooO00oOooO0O0 == null) {
            oooO00oOooO0O0 = OooO00o.OooO0O0();
            this.OooO00o.put(abstractC0333Oooo00o, oooO00oOooO0O0);
        }
        oooO00oOooO0O0.OooO00o |= 2;
        oooO00oOooO0O0.OooO0O0 = c0316OooO0Oo;
    }

    public void OooO0O0(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
        OooO00o oooO00oOooO0O0 = this.OooO00o.get(abstractC0333Oooo00o);
        if (oooO00oOooO0O0 == null) {
            oooO00oOooO0O0 = OooO00o.OooO0O0();
            this.OooO00o.put(abstractC0333Oooo00o, oooO00oOooO0O0);
        }
        oooO00oOooO0O0.OooO00o |= 1;
    }

    public void OooO0OO(long j, RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
        this.OooO0O0.OooOo00(j, abstractC0333Oooo00o);
    }

    public void OooO0Oo(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, RecyclerView.OooOOO0.C0316OooO0Oo c0316OooO0Oo) {
        OooO00o oooO00oOooO0O0 = this.OooO00o.get(abstractC0333Oooo00o);
        if (oooO00oOooO0O0 == null) {
            oooO00oOooO0O0 = OooO00o.OooO0O0();
            this.OooO00o.put(abstractC0333Oooo00o, oooO00oOooO0O0);
        }
        oooO00oOooO0O0.OooO0OO = c0316OooO0Oo;
        oooO00oOooO0O0.OooO00o |= 8;
    }

    public void OooO0o() {
        this.OooO00o.clear();
        this.OooO0O0.OooO0Oo();
    }

    public void OooO0o0(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, RecyclerView.OooOOO0.C0316OooO0Oo c0316OooO0Oo) {
        OooO00o oooO00oOooO0O0 = this.OooO00o.get(abstractC0333Oooo00o);
        if (oooO00oOooO0O0 == null) {
            oooO00oOooO0O0 = OooO00o.OooO0O0();
            this.OooO00o.put(abstractC0333Oooo00o, oooO00oOooO0O0);
        }
        oooO00oOooO0O0.OooO0O0 = c0316OooO0Oo;
        oooO00oOooO0O0.OooO00o |= 4;
    }

    public RecyclerView.AbstractC0333Oooo00o OooO0oO(long j) {
        return this.OooO0O0.OooOO0(j);
    }

    public boolean OooO0oo(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
        OooO00o oooO00o = this.OooO00o.get(abstractC0333Oooo00o);
        return (oooO00o == null || (oooO00o.OooO00o & 1) == 0) ? false : true;
    }

    public void OooOO0() {
        OooO00o.OooO00o();
    }

    public void OooOO0O(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
        OooOOOo(abstractC0333Oooo00o);
    }

    public final RecyclerView.OooOOO0.C0316OooO0Oo OooOO0o(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, int i) {
        OooO00o oooO00oOooOOO0;
        RecyclerView.OooOOO0.C0316OooO0Oo c0316OooO0Oo;
        int iOooO0oO = this.OooO00o.OooO0oO(abstractC0333Oooo00o);
        if (iOooO0oO >= 0 && (oooO00oOooOOO0 = this.OooO00o.OooOOO0(iOooO0oO)) != null) {
            int i2 = oooO00oOooOOO0.OooO00o;
            if ((i2 & i) != 0) {
                int i3 = (~i) & i2;
                oooO00oOooOOO0.OooO00o = i3;
                if (i == 4) {
                    c0316OooO0Oo = oooO00oOooOOO0.OooO0O0;
                } else {
                    if (i != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    c0316OooO0Oo = oooO00oOooOOO0.OooO0OO;
                }
                if ((i3 & 12) == 0) {
                    this.OooO00o.OooOO0O(iOooO0oO);
                    OooO00o.OooO0OO(oooO00oOooOOO0);
                }
                return c0316OooO0Oo;
            }
        }
        return null;
    }

    @InterfaceC0711Ka
    public RecyclerView.OooOOO0.C0316OooO0Oo OooOOO(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
        return OooOO0o(abstractC0333Oooo00o, 4);
    }

    @InterfaceC0711Ka
    public RecyclerView.OooOOO0.C0316OooO0Oo OooOOO0(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
        return OooOO0o(abstractC0333Oooo00o, 8);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003a  */
    /* JADX WARN: Code duplicated, block: B:6:0x0021  */
    public void OooOOOO(OooO0O0 oooO0O0) {
        RecyclerView.OooOOO0.C0316OooO0Oo c0316OooO0Oo;
        RecyclerView.OooOOO0.C0316OooO0Oo c0316OooO0Oo2;
        for (int size = this.OooO00o.size() - 1; size >= 0; size--) {
            RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00oOooO = this.OooO00o.OooO(size);
            OooO00o oooO00oOooOO0O = this.OooO00o.OooOO0O(size);
            int i = oooO00oOooOO0O.OooO00o;
            if ((i & 3) != 3) {
                if ((i & 1) != 0) {
                    c0316OooO0Oo = oooO00oOooOO0O.OooO0O0;
                    if (c0316OooO0Oo == null) {
                        oooO0O0.OooO00o(abstractC0333Oooo00oOooO);
                    } else {
                        c0316OooO0Oo2 = oooO00oOooOO0O.OooO0OO;
                    }
                } else if ((i & 14) == 14) {
                    oooO0O0.OooO0O0(abstractC0333Oooo00oOooO, oooO00oOooOO0O.OooO0O0, oooO00oOooOO0O.OooO0OO);
                } else if ((i & 12) == 12) {
                    oooO0O0.OooO0Oo(abstractC0333Oooo00oOooO, oooO00oOooOO0O.OooO0O0, oooO00oOooOO0O.OooO0OO);
                } else if ((i & 4) != 0) {
                    c0316OooO0Oo = oooO00oOooOO0O.OooO0O0;
                    c0316OooO0Oo2 = null;
                } else if ((i & 8) != 0) {
                    oooO0O0.OooO0O0(abstractC0333Oooo00oOooO, oooO00oOooOO0O.OooO0O0, oooO00oOooOO0O.OooO0OO);
                }
                oooO0O0.OooO0OO(abstractC0333Oooo00oOooO, c0316OooO0Oo, c0316OooO0Oo2);
            } else {
                oooO0O0.OooO00o(abstractC0333Oooo00oOooO);
            }
            OooO00o.OooO0OO(oooO00oOooOO0O);
        }
    }

    public void OooOOOo(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
        OooO00o oooO00o = this.OooO00o.get(abstractC0333Oooo00o);
        if (oooO00o == null) {
            return;
        }
        oooO00o.OooO00o &= -2;
    }

    public void OooOOo0(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
        for (int iOooOooO = this.OooO0O0.OooOooO() - 1; iOooOooO >= 0; iOooOooO--) {
            if (abstractC0333Oooo00o == this.OooO0O0.OooOooo(iOooOooO)) {
                this.OooO0O0.OooOoO(iOooOooO);
                break;
            }
        }
        OooO00o oooO00oRemove = this.OooO00o.remove(abstractC0333Oooo00o);
        if (oooO00oRemove != null) {
            OooO00o.OooO0OO(oooO00oRemove);
        }
    }
}
