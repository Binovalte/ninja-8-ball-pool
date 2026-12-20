package com.ninja.engine;

import com.ninja.engine.InterfaceC1648fz;
import java.lang.Comparable;
import java.util.Arrays;

/* JADX INFO: renamed from: com.ninja.engine.ez, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC4717oooO0000
public class C1590ez<T extends InterfaceC1648fz & Comparable<? super T>> {

    @InterfaceC0687Ja
    public T[] OooO00o;

    @InterfaceC1993ka
    private volatile /* synthetic */ int _size = 0;

    @InterfaceC0687Ja
    public final T OooO() {
        T t;
        synchronized (this) {
            t = (T) OooO0o();
        }
        return t;
    }

    @InterfaceC5299ui
    public final void OooO00o(@InterfaceC1993ka T t) {
        t.OooO0OO(this);
        InterfaceC1648fz[] interfaceC1648fzArrOooOO0 = OooOO0();
        int iOooO0oO = OooO0oO();
        OooOOOO(iOooO0oO + 1);
        interfaceC1648fzArrOooOO0[iOooO0oO] = t;
        t.OooO0o(iOooO0oO);
        OooOOo0(iOooO0oO);
    }

    public final void OooO0O0(@InterfaceC1993ka T t) {
        synchronized (this) {
            OooO00o(t);
            C1736hE c1736hE = C1736hE.OooO00o;
        }
    }

    public final boolean OooO0OO(@InterfaceC1993ka T t, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        boolean z;
        synchronized (this) {
            try {
                if (interfaceC4234oo0OO00.OooOoO(OooO0o()).booleanValue()) {
                    OooO00o(t);
                    z = true;
                } else {
                    z = false;
                }
                C4631ooOoO000.OooO0Oo(1);
            } catch (Throwable th) {
                C4631ooOoO000.OooO0Oo(1);
                C4631ooOoO000.OooO0OO(1);
                throw th;
            }
        }
        C4631ooOoO000.OooO0OO(1);
        return z;
    }

    public final void OooO0Oo() {
        synchronized (this) {
            try {
                T[] tArr = this.OooO00o;
                if (tArr != null) {
                    C2602o0O000o0.o000o00O(tArr, null, 0, 0, 6, null);
                }
                this._size = 0;
                C1736hE c1736hE = C1736hE.OooO00o;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @InterfaceC0687Ja
    @InterfaceC5299ui
    public final T OooO0o() {
        T[] tArr = this.OooO00o;
        if (tArr != null) {
            return tArr[0];
        }
        return null;
    }

    @InterfaceC0687Ja
    public final T OooO0o0(@InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        T t;
        synchronized (this) {
            try {
                int iOooO0oO = OooO0oO();
                int i = 0;
                while (true) {
                    t = null;
                    if (i >= iOooO0oO) {
                        break;
                    }
                    T[] tArr = this.OooO00o;
                    if (tArr != null) {
                        t = (Object) tArr[i];
                    }
                    C4897ooooo0.OooOOO0(t);
                    if (interfaceC4234oo0OO00.OooOoO(t).booleanValue()) {
                        break;
                    }
                    i++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return t;
    }

    public final int OooO0oO() {
        return this._size;
    }

    public final boolean OooO0oo() {
        return OooO0oO() == 0;
    }

    public final T[] OooOO0() {
        T[] tArr = this.OooO00o;
        if (tArr == null) {
            T[] tArr2 = (T[]) new InterfaceC1648fz[4];
            this.OooO00o = tArr2;
            return tArr2;
        }
        if (OooO0oO() < tArr.length) {
            return tArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(tArr, OooO0oO() * 2);
        C4897ooooo0.OooOOOO(objArrCopyOf, "copyOf(this, newSize)");
        T[] tArr3 = (T[]) ((InterfaceC1648fz[]) objArrCopyOf);
        this.OooO00o = tArr3;
        return tArr3;
    }

    public final boolean OooOO0O(@InterfaceC1993ka T t) {
        boolean z;
        synchronized (this) {
            if (t.OooO0o0() == null) {
                z = false;
            } else {
                OooOO0o(t.OooO0oo());
                z = true;
            }
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x003a  */
    @InterfaceC1993ka
    @InterfaceC5299ui
    public final T OooOO0o(int i) {
        T[] tArr = this.OooO00o;
        C4897ooooo0.OooOOO0(tArr);
        OooOOOO(OooO0oO() - 1);
        if (i < OooO0oO()) {
            OooOOo(i, OooO0oO());
            int i2 = (i - 1) / 2;
            if (i > 0) {
                T t = tArr[i];
                C4897ooooo0.OooOOO0(t);
                T t2 = tArr[i2];
                C4897ooooo0.OooOOO0(t2);
                if (((Comparable) t).compareTo(t2) < 0) {
                    OooOOo(i, i2);
                    OooOOo0(i2);
                } else {
                    OooOOOo(i);
                }
            } else {
                OooOOOo(i);
            }
        }
        T t3 = tArr[OooO0oO()];
        C4897ooooo0.OooOOO0(t3);
        t3.OooO0OO(null);
        t3.OooO0o(-1);
        tArr[OooO0oO()] = null;
        return t3;
    }

    @InterfaceC0687Ja
    public final T OooOOO() {
        T t;
        synchronized (this) {
            t = OooO0oO() > 0 ? (T) OooOO0o(0) : null;
        }
        return t;
    }

    @InterfaceC0687Ja
    public final T OooOOO0(@InterfaceC1993ka InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        synchronized (this) {
            int i = 1;
            try {
                InterfaceC1648fz interfaceC1648fzOooO0o = OooO0o();
                T t = null;
                if (interfaceC1648fzOooO0o == null) {
                    C4631ooOoO000.OooO0Oo(2);
                    return null;
                }
                if (interfaceC4234oo0OO00.OooOoO(interfaceC1648fzOooO0o).booleanValue()) {
                    t = (T) OooOO0o(0);
                }
                C4631ooOoO000.OooO0Oo(i);
                return t;
            } finally {
                C4631ooOoO000.OooO0Oo(i);
                C4631ooOoO000.OooO0OO(i);
            }
        }
    }

    public final void OooOOOO(int i) {
        this._size = i;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002b  */
    public final void OooOOOo(int i) {
        while (true) {
            int i2 = i * 2;
            int i3 = i2 + 1;
            if (i3 >= OooO0oO()) {
                return;
            }
            T[] tArr = this.OooO00o;
            C4897ooooo0.OooOOO0(tArr);
            int i4 = i2 + 2;
            if (i4 < OooO0oO()) {
                T t = tArr[i4];
                C4897ooooo0.OooOOO0(t);
                T t2 = tArr[i3];
                C4897ooooo0.OooOOO0(t2);
                if (((Comparable) t).compareTo(t2) >= 0) {
                    i4 = i3;
                }
            } else {
                i4 = i3;
            }
            T t3 = tArr[i];
            C4897ooooo0.OooOOO0(t3);
            T t4 = tArr[i4];
            C4897ooooo0.OooOOO0(t4);
            if (((Comparable) t3).compareTo(t4) <= 0) {
                return;
            }
            OooOOo(i, i4);
            i = i4;
        }
    }

    public final void OooOOo(int i, int i2) {
        T[] tArr = this.OooO00o;
        C4897ooooo0.OooOOO0(tArr);
        T t = tArr[i2];
        C4897ooooo0.OooOOO0(t);
        T t2 = tArr[i];
        C4897ooooo0.OooOOO0(t2);
        tArr[i] = t;
        tArr[i2] = t2;
        t.OooO0o(i);
        t2.OooO0o(i2);
    }

    public final void OooOOo0(int i) {
        while (i > 0) {
            T[] tArr = this.OooO00o;
            C4897ooooo0.OooOOO0(tArr);
            int i2 = (i - 1) / 2;
            T t = tArr[i2];
            C4897ooooo0.OooOOO0(t);
            T t2 = tArr[i];
            C4897ooooo0.OooOOO0(t2);
            if (((Comparable) t).compareTo(t2) <= 0) {
                return;
            }
            OooOOo(i, i2);
            i = i2;
        }
    }
}
