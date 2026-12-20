package androidx.recyclerview.widget;

import com.ninja.engine.C0447Ag;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class OooO00o implements C0299OooOOoo.OooO00o {
    public static final int OooO = 0;
    public static final int OooOO0 = 1;
    public static final boolean OooOO0O = false;
    public static final String OooOO0o = "AHT";
    public C0447Ag.OooO00o<OooO0O0> OooO00o;
    public final ArrayList<OooO0O0> OooO0O0;
    public final ArrayList<OooO0O0> OooO0OO;
    public final InterfaceC0027OooO00o OooO0Oo;
    public final boolean OooO0o;
    public Runnable OooO0o0;
    public final C0299OooOOoo OooO0oO;
    public int OooO0oo;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooO00o$OooO00o, reason: collision with other inner class name */
    public interface InterfaceC0027OooO00o {
        void OooO00o(int i, int i2);

        void OooO0O0(OooO0O0 oooO0O0);

        void OooO0OO(int i, int i2, Object obj);

        void OooO0Oo(OooO0O0 oooO0O0);

        void OooO0o(int i, int i2);

        RecyclerView.AbstractC0333Oooo00o OooO0o0(int i);

        void OooO0oO(int i, int i2);

        void OooO0oo(int i, int i2);
    }

    public static final class OooO0O0 {
        public static final int OooO = 30;
        public static final int OooO0o = 2;
        public static final int OooO0o0 = 1;
        public static final int OooO0oO = 4;
        public static final int OooO0oo = 8;
        public int OooO00o;
        public int OooO0O0;
        public Object OooO0OO;
        public int OooO0Oo;

        public OooO0O0(int i, int i2, int i3, Object obj) {
            this.OooO00o = i;
            this.OooO0O0 = i2;
            this.OooO0Oo = i3;
            this.OooO0OO = obj;
        }

        public String OooO00o() {
            int i = this.OooO00o;
            if (i == 1) {
                return "add";
            }
            if (i == 2) {
                return "rm";
            }
            if (i != 4) {
                return i != 8 ? "??" : "mv";
            }
            return "up";
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof OooO0O0)) {
                return false;
            }
            OooO0O0 oooO0O0 = (OooO0O0) obj;
            int i = this.OooO00o;
            if (i != oooO0O0.OooO00o) {
                return false;
            }
            if (i == 8 && Math.abs(this.OooO0Oo - this.OooO0O0) == 1 && this.OooO0Oo == oooO0O0.OooO0O0 && this.OooO0O0 == oooO0O0.OooO0Oo) {
                return true;
            }
            if (this.OooO0Oo != oooO0O0.OooO0Oo || this.OooO0O0 != oooO0O0.OooO0O0) {
                return false;
            }
            Object obj2 = this.OooO0OO;
            Object obj3 = oooO0O0.OooO0OO;
            if (obj2 != null) {
                if (!obj2.equals(obj3)) {
                    return false;
                }
            } else if (obj3 != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.OooO00o * 31) + this.OooO0O0) * 31) + this.OooO0Oo;
        }

        public String toString() {
            return Integer.toHexString(System.identityHashCode(this)) + "[" + OooO00o() + ",s:" + this.OooO0O0 + "c:" + this.OooO0Oo + ",p:" + this.OooO0OO + "]";
        }
    }

    public OooO00o(InterfaceC0027OooO00o interfaceC0027OooO00o) {
        this(interfaceC0027OooO00o, false);
    }

    public final boolean OooO(int i) {
        int size = this.OooO0OO.size();
        for (int i2 = 0; i2 < size; i2++) {
            OooO0O0 oooO0O0 = this.OooO0OO.get(i2);
            int i3 = oooO0O0.OooO00o;
            if (i3 == 8) {
                if (OooOOOO(oooO0O0.OooO0Oo, i2 + 1) == i) {
                    return true;
                }
            } else if (i3 == 1) {
                int i4 = oooO0O0.OooO0O0;
                int i5 = oooO0O0.OooO0Oo + i4;
                while (i4 < i5) {
                    if (OooOOOO(i4, i2 + 1) == i) {
                        return true;
                    }
                    i4++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.C0299OooOOoo.OooO00o
    public void OooO00o(OooO0O0 oooO0O0) {
        if (this.OooO0o) {
            return;
        }
        oooO0O0.OooO0OO = null;
        this.OooO00o.OooO00o(oooO0O0);
    }

    @Override // androidx.recyclerview.widget.C0299OooOOoo.OooO00o
    public OooO0O0 OooO0O0(int i, int i2, int i3, Object obj) {
        OooO0O0 OooO0O1 = this.OooO00o.OooO0O0();
        if (OooO0O1 == null) {
            return new OooO0O0(i, i2, i3, obj);
        }
        OooO0O1.OooO00o = i;
        OooO0O1.OooO0O0 = i2;
        OooO0O1.OooO0Oo = i3;
        OooO0O1.OooO0OO = obj;
        return OooO0O1;
    }

    public OooO00o OooO0OO(OooO0O0... oooO0O0Arr) {
        Collections.addAll(this.OooO0O0, oooO0O0Arr);
        return this;
    }

    public final void OooO0Oo(OooO0O0 oooO0O0) {
        OooOo0o(oooO0O0);
    }

    public int OooO0o(int i) {
        int size = this.OooO0O0.size();
        for (int i2 = 0; i2 < size; i2++) {
            OooO0O0 oooO0O0 = this.OooO0O0.get(i2);
            int i3 = oooO0O0.OooO00o;
            if (i3 != 1) {
                if (i3 == 2) {
                    int i4 = oooO0O0.OooO0O0;
                    if (i4 <= i) {
                        int i5 = oooO0O0.OooO0Oo;
                        if (i4 + i5 > i) {
                            return -1;
                        }
                        i -= i5;
                    } else {
                        continue;
                    }
                } else if (i3 == 8) {
                    int i6 = oooO0O0.OooO0O0;
                    if (i6 == i) {
                        i = oooO0O0.OooO0Oo;
                    } else {
                        if (i6 < i) {
                            i--;
                        }
                        if (oooO0O0.OooO0Oo <= i) {
                            i++;
                        }
                    }
                }
            } else if (oooO0O0.OooO0O0 <= i) {
                i += oooO0O0.OooO0Oo;
            }
        }
        return i;
    }

    public final void OooO0o0(OooO0O0 oooO0O0) {
        OooOo0o(oooO0O0);
    }

    public final void OooO0oO(OooO0O0 oooO0O0) {
        boolean z;
        byte b;
        int i = oooO0O0.OooO0O0;
        int i2 = oooO0O0.OooO0Oo + i;
        byte b2 = -1;
        int i3 = i;
        int i4 = 0;
        while (i3 < i2) {
            if (this.OooO0Oo.OooO0o0(i3) != null || OooO(i3)) {
                if (b2 == 0) {
                    OooOO0o(OooO0O0(2, i, i4, null));
                    z = true;
                } else {
                    z = false;
                }
                b = 1;
            } else {
                if (b2 == 1) {
                    OooOo0o(OooO0O0(2, i, i4, null));
                    z = true;
                } else {
                    z = false;
                }
                b = 0;
            }
            if (z) {
                i3 -= i4;
                i2 -= i4;
                i4 = 1;
            } else {
                i4++;
            }
            i3++;
            b2 = b;
        }
        if (i4 != oooO0O0.OooO0Oo) {
            OooO00o(oooO0O0);
            oooO0O0 = OooO0O0(2, i, i4, null);
        }
        if (b2 == 0) {
            OooOO0o(oooO0O0);
        } else {
            OooOo0o(oooO0O0);
        }
    }

    public final void OooO0oo(OooO0O0 oooO0O0) {
        int i = oooO0O0.OooO0O0;
        int i2 = oooO0O0.OooO0Oo + i;
        int i3 = i;
        byte b = -1;
        int i4 = 0;
        while (i < i2) {
            if (this.OooO0Oo.OooO0o0(i) != null || OooO(i)) {
                if (b == 0) {
                    OooOO0o(OooO0O0(4, i3, i4, oooO0O0.OooO0OO));
                    i3 = i;
                    i4 = 0;
                }
                b = 1;
            } else {
                if (b == 1) {
                    OooOo0o(OooO0O0(4, i3, i4, oooO0O0.OooO0OO));
                    i3 = i;
                    i4 = 0;
                }
                b = 0;
            }
            i4++;
            i++;
        }
        if (i4 != oooO0O0.OooO0Oo) {
            Object obj = oooO0O0.OooO0OO;
            OooO00o(oooO0O0);
            oooO0O0 = OooO0O0(4, i3, i4, obj);
        }
        if (b == 0) {
            OooOO0o(oooO0O0);
        } else {
            OooOo0o(oooO0O0);
        }
    }

    public void OooOO0() {
        int size = this.OooO0OO.size();
        for (int i = 0; i < size; i++) {
            this.OooO0Oo.OooO0Oo(this.OooO0OO.get(i));
        }
        OooOoO0(this.OooO0OO);
        this.OooO0oo = 0;
    }

    public void OooOO0O() {
        OooOO0();
        int size = this.OooO0O0.size();
        for (int i = 0; i < size; i++) {
            OooO0O0 oooO0O0 = this.OooO0O0.get(i);
            int i2 = oooO0O0.OooO00o;
            if (i2 == 1) {
                this.OooO0Oo.OooO0Oo(oooO0O0);
                this.OooO0Oo.OooO0oO(oooO0O0.OooO0O0, oooO0O0.OooO0Oo);
            } else if (i2 == 2) {
                this.OooO0Oo.OooO0Oo(oooO0O0);
                this.OooO0Oo.OooO0oo(oooO0O0.OooO0O0, oooO0O0.OooO0Oo);
            } else if (i2 == 4) {
                this.OooO0Oo.OooO0Oo(oooO0O0);
                this.OooO0Oo.OooO0OO(oooO0O0.OooO0O0, oooO0O0.OooO0Oo, oooO0O0.OooO0OO);
            } else if (i2 == 8) {
                this.OooO0Oo.OooO0Oo(oooO0O0);
                this.OooO0Oo.OooO00o(oooO0O0.OooO0O0, oooO0O0.OooO0Oo);
            }
            Runnable runnable = this.OooO0o0;
            if (runnable != null) {
                runnable.run();
            }
        }
        OooOoO0(this.OooO0O0);
        this.OooO0oo = 0;
    }

    public final void OooOO0o(OooO0O0 oooO0O0) {
        int i;
        int i2 = oooO0O0.OooO00o;
        if (i2 == 1 || i2 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iOooOoOO = OooOoOO(oooO0O0.OooO0O0, i2);
        int i3 = oooO0O0.OooO0O0;
        int i4 = oooO0O0.OooO00o;
        if (i4 == 2) {
            i = 0;
        } else {
            if (i4 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + oooO0O0);
            }
            i = 1;
        }
        int i5 = 1;
        for (int i6 = 1; i6 < oooO0O0.OooO0Oo; i6++) {
            int iOooOoOO2 = OooOoOO(oooO0O0.OooO0O0 + (i * i6), oooO0O0.OooO00o);
            int i7 = oooO0O0.OooO00o;
            if (i7 == 2 ? iOooOoOO2 != iOooOoOO : !(i7 == 4 && iOooOoOO2 == iOooOoOO + 1)) {
                OooO0O0 OooO0O1 = OooO0O0(i7, iOooOoOO, i5, oooO0O0.OooO0OO);
                OooOOO0(OooO0O1, i3);
                OooO00o(OooO0O1);
                if (oooO0O0.OooO00o == 4) {
                    i3 += i5;
                }
                iOooOoOO = iOooOoOO2;
                i5 = 1;
            } else {
                i5++;
            }
        }
        Object obj = oooO0O0.OooO0OO;
        OooO00o(oooO0O0);
        if (i5 > 0) {
            OooO0O0 OooO0O2 = OooO0O0(oooO0O0.OooO00o, iOooOoOO, i5, obj);
            OooOOO0(OooO0O2, i3);
            OooO00o(OooO0O2);
        }
    }

    public int OooOOO(int i) {
        return OooOOOO(i, 0);
    }

    public void OooOOO0(OooO0O0 oooO0O0, int i) {
        this.OooO0Oo.OooO0O0(oooO0O0);
        int i2 = oooO0O0.OooO00o;
        if (i2 == 2) {
            this.OooO0Oo.OooO0oo(i, oooO0O0.OooO0Oo);
        } else {
            if (i2 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            this.OooO0Oo.OooO0OO(i, oooO0O0.OooO0Oo, oooO0O0.OooO0OO);
        }
    }

    public int OooOOOO(int i, int i2) {
        int size = this.OooO0OO.size();
        while (i2 < size) {
            OooO0O0 oooO0O0 = this.OooO0OO.get(i2);
            int i3 = oooO0O0.OooO00o;
            if (i3 == 8) {
                int i4 = oooO0O0.OooO0O0;
                if (i4 == i) {
                    i = oooO0O0.OooO0Oo;
                } else {
                    if (i4 < i) {
                        i--;
                    }
                    if (oooO0O0.OooO0Oo <= i) {
                        i++;
                    }
                }
            } else {
                int i5 = oooO0O0.OooO0O0;
                if (i5 > i) {
                    continue;
                } else if (i3 == 2) {
                    int i6 = oooO0O0.OooO0Oo;
                    if (i < i5 + i6) {
                        return -1;
                    }
                    i -= i6;
                } else if (i3 == 1) {
                    i += oooO0O0.OooO0Oo;
                }
            }
            i2++;
        }
        return i;
    }

    public boolean OooOOOo(int i) {
        return (i & this.OooO0oo) != 0;
    }

    public boolean OooOOo() {
        return (this.OooO0OO.isEmpty() || this.OooO0O0.isEmpty()) ? false : true;
    }

    public boolean OooOOo0() {
        return this.OooO0O0.size() > 0;
    }

    public boolean OooOOoo(int i, int i2, Object obj) {
        if (i2 < 1) {
            return false;
        }
        this.OooO0O0.add(OooO0O0(4, i, i2, obj));
        this.OooO0oo |= 4;
        return this.OooO0O0.size() == 1;
    }

    public void OooOo() {
        this.OooO0oO.OooO0O0(this.OooO0O0);
        int size = this.OooO0O0.size();
        for (int i = 0; i < size; i++) {
            OooO0O0 oooO0O0 = this.OooO0O0.get(i);
            int i2 = oooO0O0.OooO00o;
            if (i2 == 1) {
                OooO0Oo(oooO0O0);
            } else if (i2 == 2) {
                OooO0oO(oooO0O0);
            } else if (i2 == 4) {
                OooO0oo(oooO0O0);
            } else if (i2 == 8) {
                OooO0o0(oooO0O0);
            }
            Runnable runnable = this.OooO0o0;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.OooO0O0.clear();
    }

    public boolean OooOo0(int i, int i2, int i3) {
        if (i == i2) {
            return false;
        }
        if (i3 != 1) {
            throw new IllegalArgumentException("Moving more than 1 item is not supported yet");
        }
        this.OooO0O0.add(OooO0O0(8, i, i2, null));
        this.OooO0oo |= 8;
        return this.OooO0O0.size() == 1;
    }

    public boolean OooOo00(int i, int i2) {
        if (i2 < 1) {
            return false;
        }
        this.OooO0O0.add(OooO0O0(1, i, i2, null));
        this.OooO0oo |= 1;
        return this.OooO0O0.size() == 1;
    }

    public boolean OooOo0O(int i, int i2) {
        if (i2 < 1) {
            return false;
        }
        this.OooO0O0.add(OooO0O0(2, i, i2, null));
        this.OooO0oo |= 2;
        return this.OooO0O0.size() == 1;
    }

    public final void OooOo0o(OooO0O0 oooO0O0) {
        this.OooO0OO.add(oooO0O0);
        int i = oooO0O0.OooO00o;
        if (i == 1) {
            this.OooO0Oo.OooO0oO(oooO0O0.OooO0O0, oooO0O0.OooO0Oo);
            return;
        }
        if (i == 2) {
            this.OooO0Oo.OooO0o(oooO0O0.OooO0O0, oooO0O0.OooO0Oo);
            return;
        }
        if (i == 4) {
            this.OooO0Oo.OooO0OO(oooO0O0.OooO0O0, oooO0O0.OooO0Oo, oooO0O0.OooO0OO);
        } else {
            if (i == 8) {
                this.OooO0Oo.OooO00o(oooO0O0.OooO0O0, oooO0O0.OooO0Oo);
                return;
            }
            throw new IllegalArgumentException("Unknown update op type for " + oooO0O0);
        }
    }

    public void OooOoO() {
        OooOoO0(this.OooO0O0);
        OooOoO0(this.OooO0OO);
        this.OooO0oo = 0;
    }

    public void OooOoO0(List<OooO0O0> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            OooO00o(list.get(i));
        }
        list.clear();
    }

    /* JADX WARN: Code duplicated, block: B:51:0x009a  */
    public final int OooOoOO(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        for (int size = this.OooO0OO.size() - 1; size >= 0; size--) {
            OooO0O0 oooO0O0 = this.OooO0OO.get(size);
            int i9 = oooO0O0.OooO00o;
            if (i9 == 8) {
                int i10 = oooO0O0.OooO0O0;
                int i11 = oooO0O0.OooO0Oo;
                if (i10 < i11) {
                    i5 = i10;
                    i4 = i11;
                } else {
                    i4 = i10;
                    i5 = i11;
                }
                if (i < i5 || i > i4) {
                    if (i < i10) {
                        if (i2 == 1) {
                            oooO0O0.OooO0O0 = i10 + 1;
                            i6 = i11 + 1;
                        } else if (i2 == 2) {
                            oooO0O0.OooO0O0 = i10 - 1;
                            i6 = i11 - 1;
                        }
                        oooO0O0.OooO0Oo = i6;
                    }
                } else if (i5 == i10) {
                    if (i2 == 1) {
                        i8 = i11 + 1;
                    } else {
                        if (i2 == 2) {
                            i8 = i11 - 1;
                        }
                        i++;
                    }
                    oooO0O0.OooO0Oo = i8;
                    i++;
                } else {
                    if (i2 == 1) {
                        i7 = i10 + 1;
                    } else {
                        if (i2 == 2) {
                            i7 = i10 - 1;
                        }
                        i--;
                    }
                    oooO0O0.OooO0O0 = i7;
                    i--;
                }
            } else {
                int i12 = oooO0O0.OooO0O0;
                if (i12 > i) {
                    if (i2 == 1) {
                        i3 = i12 + 1;
                    } else if (i2 == 2) {
                        i3 = i12 - 1;
                    }
                    oooO0O0.OooO0O0 = i3;
                } else if (i9 == 1) {
                    i -= oooO0O0.OooO0Oo;
                } else if (i9 == 2) {
                    i += oooO0O0.OooO0Oo;
                }
            }
        }
        for (int size2 = this.OooO0OO.size() - 1; size2 >= 0; size2--) {
            OooO0O0 oooO0O1 = this.OooO0OO.get(size2);
            if (oooO0O1.OooO00o == 8) {
                int i13 = oooO0O1.OooO0Oo;
                if (i13 == oooO0O1.OooO0O0 || i13 < 0) {
                    this.OooO0OO.remove(size2);
                    OooO00o(oooO0O1);
                }
            } else if (oooO0O1.OooO0Oo <= 0) {
                this.OooO0OO.remove(size2);
                OooO00o(oooO0O1);
            }
        }
        return i;
    }

    public OooO00o(InterfaceC0027OooO00o interfaceC0027OooO00o, boolean z) {
        this.OooO00o = new C0447Ag.OooO0O0(30);
        this.OooO0O0 = new ArrayList<>();
        this.OooO0OO = new ArrayList<>();
        this.OooO0oo = 0;
        this.OooO0Oo = interfaceC0027OooO00o;
        this.OooO0o = z;
        this.OooO0oO = new C0299OooOOoo(this);
    }
}
