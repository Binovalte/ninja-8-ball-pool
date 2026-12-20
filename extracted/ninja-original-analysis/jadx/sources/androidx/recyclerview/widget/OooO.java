package androidx.recyclerview.widget;

import com.ninja.engine.C2714o0OO0oOo;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC4663ooOoOooO;
import com.ninja.engine.O0OOO;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class OooO {
    public static final Comparator<C0279OooO0Oo> OooO00o = new OooO00o();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooO$OooO, reason: collision with other inner class name */
    public static class C0026OooO {
        public int OooO00o;
        public int OooO0O0;
        public int OooO0OO;
        public int OooO0Oo;
        public boolean OooO0o0;

        public int OooO00o() {
            return Math.min(this.OooO0OO - this.OooO00o, this.OooO0Oo - this.OooO0O0);
        }

        public boolean OooO0O0() {
            return this.OooO0Oo - this.OooO0O0 != this.OooO0OO - this.OooO00o;
        }

        public boolean OooO0OO() {
            return this.OooO0Oo - this.OooO0O0 > this.OooO0OO - this.OooO00o;
        }

        @InterfaceC1485da
        public C0279OooO0Oo OooO0Oo() {
            if (!OooO0O0()) {
                int i = this.OooO00o;
                return new C0279OooO0Oo(i, this.OooO0O0, this.OooO0OO - i);
            }
            if (this.OooO0o0) {
                return new C0279OooO0Oo(this.OooO00o, this.OooO0O0, OooO00o());
            }
            return OooO0OO() ? new C0279OooO0Oo(this.OooO00o, this.OooO0O0 + 1, OooO00o()) : new C0279OooO0Oo(this.OooO00o + 1, this.OooO0O0, OooO00o());
        }
    }

    public class OooO00o implements Comparator<C0279OooO0Oo> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public int compare(C0279OooO0Oo c0279OooO0Oo, C0279OooO0Oo c0279OooO0Oo2) {
            return c0279OooO0Oo.OooO00o - c0279OooO0Oo2.OooO00o;
        }
    }

    public static abstract class OooO0O0 {
        public abstract boolean OooO00o(int i, int i2);

        public abstract boolean OooO0O0(int i, int i2);

        @InterfaceC0711Ka
        public Object OooO0OO(int i, int i2) {
            return null;
        }

        public abstract int OooO0Oo();

        public abstract int OooO0o0();
    }

    public static class OooO0OO {
        public final int[] OooO00o;
        public final int OooO0O0;

        public OooO0OO(int i) {
            int[] iArr = new int[i];
            this.OooO00o = iArr;
            this.OooO0O0 = iArr.length / 2;
        }

        public int[] OooO00o() {
            return this.OooO00o;
        }

        public void OooO0O0(int i) {
            Arrays.fill(this.OooO00o, i);
        }

        public int OooO0OO(int i) {
            return this.OooO00o[i + this.OooO0O0];
        }

        public void OooO0Oo(int i, int i2) {
            this.OooO00o[i + this.OooO0O0] = i2;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooO$OooO0Oo, reason: case insensitive filesystem */
    public static class C0279OooO0Oo {
        public final int OooO00o;
        public final int OooO0O0;
        public final int OooO0OO;

        public C0279OooO0Oo(int i, int i2, int i3) {
            this.OooO00o = i;
            this.OooO0O0 = i2;
            this.OooO0OO = i3;
        }

        public int OooO00o() {
            return this.OooO00o + this.OooO0OO;
        }

        public int OooO0O0() {
            return this.OooO0O0 + this.OooO0OO;
        }
    }

    public static abstract class OooO0o<T> {
        public abstract boolean OooO00o(@InterfaceC1485da T t, @InterfaceC1485da T t2);

        public abstract boolean OooO0O0(@InterfaceC1485da T t, @InterfaceC1485da T t2);

        @InterfaceC0711Ka
        public Object OooO0OO(@InterfaceC1485da T t, @InterfaceC1485da T t2) {
            return null;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooO$OooO0o0, reason: case insensitive filesystem */
    public static class C0280OooO0o0 {
        public static final int OooO = 1;
        public static final int OooO0oo = -1;
        public static final int OooOO0 = 2;
        public static final int OooOO0O = 4;
        public static final int OooOO0o = 8;
        public static final int OooOOO = 4;
        public static final int OooOOO0 = 12;
        public static final int OooOOOO = 15;
        public final List<C0279OooO0Oo> OooO00o;
        public final int[] OooO0O0;
        public final int[] OooO0OO;
        public final OooO0O0 OooO0Oo;
        public final int OooO0o;
        public final int OooO0o0;
        public final boolean OooO0oO;

        public C0280OooO0o0(OooO0O0 oooO0O0, List<C0279OooO0Oo> list, int[] iArr, int[] iArr2, boolean z) {
            this.OooO00o = list;
            this.OooO0O0 = iArr;
            this.OooO0OO = iArr2;
            Arrays.fill(iArr, 0);
            Arrays.fill(iArr2, 0);
            this.OooO0Oo = oooO0O0;
            this.OooO0o0 = oooO0O0.OooO0o0();
            this.OooO0o = oooO0O0.OooO0Oo();
            this.OooO0oO = z;
            OooO00o();
            OooO0oO();
        }

        @InterfaceC0711Ka
        public static C0281OooO0oO OooO(Collection<C0281OooO0oO> collection, int i, boolean z) {
            C0281OooO0oO next;
            Iterator<C0281OooO0oO> it = collection.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (next.OooO00o == i && next.OooO0OO == z) {
                    it.remove();
                    break;
                }
            }
            while (it.hasNext()) {
                C0281OooO0oO next2 = it.next();
                int i2 = next2.OooO0O0;
                next2.OooO0O0 = z ? i2 - 1 : i2 + 1;
            }
            return next;
        }

        public final void OooO00o() {
            C0279OooO0Oo c0279OooO0Oo = this.OooO00o.isEmpty() ? null : this.OooO00o.get(0);
            if (c0279OooO0Oo == null || c0279OooO0Oo.OooO00o != 0 || c0279OooO0Oo.OooO0O0 != 0) {
                this.OooO00o.add(0, new C0279OooO0Oo(0, 0, 0));
            }
            this.OooO00o.add(new C0279OooO0Oo(this.OooO0o0, this.OooO0o, 0));
        }

        public int OooO0O0(@InterfaceC4663ooOoOooO(from = 0) int i) {
            if (i >= 0 && i < this.OooO0o) {
                int i2 = this.OooO0OO[i];
                if ((i2 & 15) == 0) {
                    return -1;
                }
                return i2 >> 4;
            }
            throw new IndexOutOfBoundsException("Index out of bounds - passed position = " + i + ", new list size = " + this.OooO0o);
        }

        public int OooO0OO(@InterfaceC4663ooOoOooO(from = 0) int i) {
            if (i >= 0 && i < this.OooO0o0) {
                int i2 = this.OooO0O0[i];
                if ((i2 & 15) == 0) {
                    return -1;
                }
                return i2 >> 4;
            }
            throw new IndexOutOfBoundsException("Index out of bounds - passed position = " + i + ", old list size = " + this.OooO0o0);
        }

        public void OooO0Oo(@InterfaceC1485da RecyclerView.AbstractC0314OooO0oo abstractC0314OooO0oo) {
            OooO0o0(new androidx.recyclerview.widget.OooO0O0(abstractC0314OooO0oo));
        }

        public final void OooO0o(int i) {
            int size = this.OooO00o.size();
            int iOooO0O0 = 0;
            for (int i2 = 0; i2 < size; i2++) {
                C0279OooO0Oo c0279OooO0Oo = this.OooO00o.get(i2);
                while (iOooO0O0 < c0279OooO0Oo.OooO0O0) {
                    if (this.OooO0OO[iOooO0O0] == 0 && this.OooO0Oo.OooO0O0(i, iOooO0O0)) {
                        int i3 = this.OooO0Oo.OooO00o(i, iOooO0O0) ? 8 : 4;
                        this.OooO0O0[i] = (iOooO0O0 << 4) | i3;
                        this.OooO0OO[iOooO0O0] = (i << 4) | i3;
                        return;
                    }
                    iOooO0O0++;
                }
                iOooO0O0 = c0279OooO0Oo.OooO0O0();
            }
        }

        public void OooO0o0(@InterfaceC1485da O0OOO o0ooo) {
            int i;
            C2714o0OO0oOo c2714o0OO0oOo = o0ooo instanceof C2714o0OO0oOo ? (C2714o0OO0oOo) o0ooo : new C2714o0OO0oOo(o0ooo);
            int i2 = this.OooO0o0;
            ArrayDeque arrayDeque = new ArrayDeque();
            int i3 = this.OooO0o0;
            int i4 = this.OooO0o;
            for (int size = this.OooO00o.size() - 1; size >= 0; size--) {
                C0279OooO0Oo c0279OooO0Oo = this.OooO00o.get(size);
                int iOooO00o = c0279OooO0Oo.OooO00o();
                int iOooO0O0 = c0279OooO0Oo.OooO0O0();
                while (true) {
                    if (i3 <= iOooO00o) {
                        break;
                    }
                    i3--;
                    int i5 = this.OooO0O0[i3];
                    if ((i5 & 12) != 0) {
                        int i6 = i5 >> 4;
                        C0281OooO0oO c0281OooO0oOOooO = OooO(arrayDeque, i6, false);
                        if (c0281OooO0oOOooO != null) {
                            int i7 = (i2 - c0281OooO0oOOooO.OooO0O0) - 1;
                            c2714o0OO0oOo.OooO00o(i3, i7);
                            if ((i5 & 4) != 0) {
                                c2714o0OO0oOo.OooO0Oo(i7, 1, this.OooO0Oo.OooO0OO(i3, i6));
                            }
                        } else {
                            arrayDeque.add(new C0281OooO0oO(i3, (i2 - i3) - 1, true));
                        }
                    } else {
                        c2714o0OO0oOo.OooO0OO(i3, 1);
                        i2--;
                    }
                }
                while (i4 > iOooO0O0) {
                    i4--;
                    int i8 = this.OooO0OO[i4];
                    if ((i8 & 12) != 0) {
                        int i9 = i8 >> 4;
                        C0281OooO0oO c0281OooO0oOOooO2 = OooO(arrayDeque, i9, true);
                        if (c0281OooO0oOOooO2 == null) {
                            arrayDeque.add(new C0281OooO0oO(i4, i2 - i3, false));
                        } else {
                            c2714o0OO0oOo.OooO00o((i2 - c0281OooO0oOOooO2.OooO0O0) - 1, i3);
                            if ((i8 & 4) != 0) {
                                c2714o0OO0oOo.OooO0Oo(i3, 1, this.OooO0Oo.OooO0OO(i9, i4));
                            }
                        }
                    } else {
                        c2714o0OO0oOo.OooO0O0(i3, 1);
                        i2++;
                    }
                }
                int i10 = c0279OooO0Oo.OooO00o;
                int i11 = c0279OooO0Oo.OooO0O0;
                for (i = 0; i < c0279OooO0Oo.OooO0OO; i++) {
                    if ((this.OooO0O0[i10] & 15) == 2) {
                        c2714o0OO0oOo.OooO0Oo(i10, 1, this.OooO0Oo.OooO0OO(i10, i11));
                    }
                    i10++;
                    i11++;
                }
                i3 = c0279OooO0Oo.OooO00o;
                i4 = c0279OooO0Oo.OooO0O0;
            }
            c2714o0OO0oOo.OooO0o0();
        }

        public final void OooO0oO() {
            for (C0279OooO0Oo c0279OooO0Oo : this.OooO00o) {
                for (int i = 0; i < c0279OooO0Oo.OooO0OO; i++) {
                    int i2 = c0279OooO0Oo.OooO00o + i;
                    int i3 = c0279OooO0Oo.OooO0O0 + i;
                    int i4 = this.OooO0Oo.OooO00o(i2, i3) ? 1 : 2;
                    this.OooO0O0[i2] = (i3 << 4) | i4;
                    this.OooO0OO[i3] = (i2 << 4) | i4;
                }
            }
            if (this.OooO0oO) {
                OooO0oo();
            }
        }

        public final void OooO0oo() {
            int iOooO00o = 0;
            for (C0279OooO0Oo c0279OooO0Oo : this.OooO00o) {
                while (iOooO00o < c0279OooO0Oo.OooO00o) {
                    if (this.OooO0O0[iOooO00o] == 0) {
                        OooO0o(iOooO00o);
                    }
                    iOooO00o++;
                }
                iOooO00o = c0279OooO0Oo.OooO00o();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooO$OooO0oO, reason: case insensitive filesystem */
    public static class C0281OooO0oO {
        public int OooO00o;
        public int OooO0O0;
        public boolean OooO0OO;

        public C0281OooO0oO(int i, int i2, boolean z) {
            this.OooO00o = i;
            this.OooO0O0 = i2;
            this.OooO0OO = z;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooO$OooO0oo, reason: case insensitive filesystem */
    public static class C0282OooO0oo {
        public int OooO00o;
        public int OooO0O0;
        public int OooO0OO;
        public int OooO0Oo;

        public C0282OooO0oo() {
        }

        public int OooO00o() {
            return this.OooO0Oo - this.OooO0OO;
        }

        public int OooO0O0() {
            return this.OooO0O0 - this.OooO00o;
        }

        public C0282OooO0oo(int i, int i2, int i3, int i4) {
            this.OooO00o = i;
            this.OooO0O0 = i2;
            this.OooO0OO = i3;
            this.OooO0Oo = i4;
        }
    }

    @InterfaceC0711Ka
    public static C0026OooO OooO00o(C0282OooO0oo c0282OooO0oo, OooO0O0 oooO0O0, OooO0OO oooO0OO, OooO0OO oooO0OO2, int i) {
        int iOooO0OO;
        int i2;
        int i3;
        boolean z = (c0282OooO0oo.OooO0O0() - c0282OooO0oo.OooO00o()) % 2 == 0;
        int iOooO0O0 = c0282OooO0oo.OooO0O0() - c0282OooO0oo.OooO00o();
        int i4 = -i;
        for (int i5 = i4; i5 <= i; i5 += 2) {
            if (i5 == i4 || (i5 != i && oooO0OO2.OooO0OO(i5 + 1) < oooO0OO2.OooO0OO(i5 - 1))) {
                iOooO0OO = oooO0OO2.OooO0OO(i5 + 1);
                i2 = iOooO0OO;
            } else {
                iOooO0OO = oooO0OO2.OooO0OO(i5 - 1);
                i2 = iOooO0OO - 1;
            }
            int i6 = c0282OooO0oo.OooO0Oo - ((c0282OooO0oo.OooO0O0 - i2) - i5);
            int i7 = (i == 0 || i2 != iOooO0OO) ? i6 : i6 + 1;
            while (i2 > c0282OooO0oo.OooO00o && i6 > c0282OooO0oo.OooO0OO && oooO0O0.OooO0O0(i2 - 1, i6 - 1)) {
                i2--;
                i6--;
            }
            oooO0OO2.OooO0Oo(i5, i2);
            if (z && (i3 = iOooO0O0 - i5) >= i4 && i3 <= i && oooO0OO.OooO0OO(i3) >= i2) {
                C0026OooO c0026OooO = new C0026OooO();
                c0026OooO.OooO00o = i2;
                c0026OooO.OooO0O0 = i6;
                c0026OooO.OooO0OO = iOooO0OO;
                c0026OooO.OooO0Oo = i7;
                c0026OooO.OooO0o0 = true;
                return c0026OooO;
            }
        }
        return null;
    }

    @InterfaceC1485da
    public static C0280OooO0o0 OooO0O0(@InterfaceC1485da OooO0O0 oooO0O0) {
        return OooO0OO(oooO0O0, true);
    }

    @InterfaceC1485da
    public static C0280OooO0o0 OooO0OO(@InterfaceC1485da OooO0O0 oooO0O0, boolean z) {
        int iOooO0o0 = oooO0O0.OooO0o0();
        int iOooO0Oo = oooO0O0.OooO0Oo();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new C0282OooO0oo(0, iOooO0o0, 0, iOooO0Oo));
        int i = ((((iOooO0o0 + iOooO0Oo) + 1) / 2) * 2) + 1;
        OooO0OO oooO0OO = new OooO0OO(i);
        OooO0OO oooO0OO2 = new OooO0OO(i);
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            C0282OooO0oo c0282OooO0oo = (C0282OooO0oo) arrayList2.remove(arrayList2.size() - 1);
            C0026OooO c0026OooOOooO0o0 = OooO0o0(c0282OooO0oo, oooO0O0, oooO0OO, oooO0OO2);
            if (c0026OooOOooO0o0 != null) {
                if (c0026OooOOooO0o0.OooO00o() > 0) {
                    arrayList.add(c0026OooOOooO0o0.OooO0Oo());
                }
                C0282OooO0oo c0282OooO0oo2 = arrayList3.isEmpty() ? new C0282OooO0oo() : (C0282OooO0oo) arrayList3.remove(arrayList3.size() - 1);
                c0282OooO0oo2.OooO00o = c0282OooO0oo.OooO00o;
                c0282OooO0oo2.OooO0OO = c0282OooO0oo.OooO0OO;
                c0282OooO0oo2.OooO0O0 = c0026OooOOooO0o0.OooO00o;
                c0282OooO0oo2.OooO0Oo = c0026OooOOooO0o0.OooO0O0;
                arrayList2.add(c0282OooO0oo2);
                c0282OooO0oo.OooO0O0 = c0282OooO0oo.OooO0O0;
                c0282OooO0oo.OooO0Oo = c0282OooO0oo.OooO0Oo;
                c0282OooO0oo.OooO00o = c0026OooOOooO0o0.OooO0OO;
                c0282OooO0oo.OooO0OO = c0026OooOOooO0o0.OooO0Oo;
                arrayList2.add(c0282OooO0oo);
            } else {
                arrayList3.add(c0282OooO0oo);
            }
        }
        Collections.sort(arrayList, OooO00o);
        return new C0280OooO0o0(oooO0O0, arrayList, oooO0OO.OooO00o(), oooO0OO2.OooO00o(), z);
    }

    @InterfaceC0711Ka
    public static C0026OooO OooO0Oo(C0282OooO0oo c0282OooO0oo, OooO0O0 oooO0O0, OooO0OO oooO0OO, OooO0OO oooO0OO2, int i) {
        int iOooO0OO;
        int i2;
        int i3;
        boolean z = Math.abs(c0282OooO0oo.OooO0O0() - c0282OooO0oo.OooO00o()) % 2 == 1;
        int iOooO0O0 = c0282OooO0oo.OooO0O0() - c0282OooO0oo.OooO00o();
        int i4 = -i;
        for (int i5 = i4; i5 <= i; i5 += 2) {
            if (i5 == i4 || (i5 != i && oooO0OO.OooO0OO(i5 + 1) > oooO0OO.OooO0OO(i5 - 1))) {
                iOooO0OO = oooO0OO.OooO0OO(i5 + 1);
                i2 = iOooO0OO;
            } else {
                iOooO0OO = oooO0OO.OooO0OO(i5 - 1);
                i2 = iOooO0OO + 1;
            }
            int i6 = (c0282OooO0oo.OooO0OO + (i2 - c0282OooO0oo.OooO00o)) - i5;
            int i7 = (i == 0 || i2 != iOooO0OO) ? i6 : i6 - 1;
            while (i2 < c0282OooO0oo.OooO0O0 && i6 < c0282OooO0oo.OooO0Oo && oooO0O0.OooO0O0(i2, i6)) {
                i2++;
                i6++;
            }
            oooO0OO.OooO0Oo(i5, i2);
            if (z && (i3 = iOooO0O0 - i5) >= i4 + 1 && i3 <= i - 1 && oooO0OO2.OooO0OO(i3) <= i2) {
                C0026OooO c0026OooO = new C0026OooO();
                c0026OooO.OooO00o = iOooO0OO;
                c0026OooO.OooO0O0 = i7;
                c0026OooO.OooO0OO = i2;
                c0026OooO.OooO0Oo = i6;
                c0026OooO.OooO0o0 = false;
                return c0026OooO;
            }
        }
        return null;
    }

    @InterfaceC0711Ka
    public static C0026OooO OooO0o0(C0282OooO0oo c0282OooO0oo, OooO0O0 oooO0O0, OooO0OO oooO0OO, OooO0OO oooO0OO2) {
        if (c0282OooO0oo.OooO0O0() >= 1 && c0282OooO0oo.OooO00o() >= 1) {
            int iOooO0O0 = ((c0282OooO0oo.OooO0O0() + c0282OooO0oo.OooO00o()) + 1) / 2;
            oooO0OO.OooO0Oo(1, c0282OooO0oo.OooO00o);
            oooO0OO2.OooO0Oo(1, c0282OooO0oo.OooO0O0);
            for (int i = 0; i < iOooO0O0; i++) {
                C0026OooO c0026OooOOooO0Oo = OooO0Oo(c0282OooO0oo, oooO0O0, oooO0OO, oooO0OO2, i);
                if (c0026OooOOooO0Oo != null) {
                    return c0026OooOOooO0Oo;
                }
                C0026OooO c0026OooOOooO00o = OooO00o(c0282OooO0oo, oooO0O0, oooO0OO, oooO0OO2, i);
                if (c0026OooOOooO00o != null) {
                    return c0026OooOOooO00o;
                }
            }
        }
        return null;
    }
}
