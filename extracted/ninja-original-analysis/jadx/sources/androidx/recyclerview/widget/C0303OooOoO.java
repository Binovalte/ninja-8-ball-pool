package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import com.ninja.engine.C2714o0OO0oOo;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.O0OOO;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;

/* JADX INFO: renamed from: androidx.recyclerview.widget.OooOoO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0303OooOoO<T> {
    public static final int OooOO0 = -1;
    public static final int OooOO0O = 10;
    public static final int OooOO0o = 10;
    public static final int OooOOO = 2;
    public static final int OooOOO0 = 1;
    public static final int OooOOOO = 4;
    public final Class<T> OooO;
    public T[] OooO00o;
    public T[] OooO0O0;
    public int OooO0OO;
    public int OooO0Oo;
    public OooO0O0 OooO0o;
    public int OooO0o0;
    public OooO00o OooO0oO;
    public int OooO0oo;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooOoO$OooO00o */
    public static class OooO00o<T2> extends OooO0O0<T2> {
        public final OooO0O0<T2> OooO00o;
        public final C2714o0OO0oOo OooO0O0;

        @SuppressLint({"UnknownNullness"})
        public OooO00o(OooO0O0<T2> oooO0O0) {
            this.OooO00o = oooO0O0;
            this.OooO0O0 = new C2714o0OO0oOo(oooO0O0);
        }

        public void OooO() {
            this.OooO0O0.OooO0o0();
        }

        @Override // com.ninja.engine.O0OOO
        public void OooO00o(int i, int i2) {
            this.OooO0O0.OooO00o(i, i2);
        }

        @Override // com.ninja.engine.O0OOO
        public void OooO0O0(int i, int i2) {
            this.OooO0O0.OooO0O0(i, i2);
        }

        @Override // com.ninja.engine.O0OOO
        public void OooO0OO(int i, int i2) {
            this.OooO0O0.OooO0OO(i, i2);
        }

        @Override // androidx.recyclerview.widget.C0303OooOoO.OooO0O0, com.ninja.engine.O0OOO
        @SuppressLint({"UnknownNullness"})
        public void OooO0Oo(int i, int i2, Object obj) {
            this.OooO0O0.OooO0Oo(i, i2, obj);
        }

        @Override // androidx.recyclerview.widget.C0303OooOoO.OooO0O0
        public boolean OooO0o(T2 t2, T2 t3) {
            return this.OooO00o.OooO0o(t2, t3);
        }

        @Override // androidx.recyclerview.widget.C0303OooOoO.OooO0O0
        public boolean OooO0o0(T2 t2, T2 t3) {
            return this.OooO00o.OooO0o0(t2, t3);
        }

        @Override // androidx.recyclerview.widget.C0303OooOoO.OooO0O0
        @InterfaceC0711Ka
        public Object OooO0oO(T2 t2, T2 t3) {
            return this.OooO00o.OooO0oO(t2, t3);
        }

        @Override // androidx.recyclerview.widget.C0303OooOoO.OooO0O0
        public void OooO0oo(int i, int i2) {
            this.OooO0O0.OooO0Oo(i, i2, null);
        }

        @Override // androidx.recyclerview.widget.C0303OooOoO.OooO0O0, java.util.Comparator
        public int compare(T2 t2, T2 t3) {
            return this.OooO00o.compare(t2, t3);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooOoO$OooO0O0 */
    public static abstract class OooO0O0<T2> implements Comparator<T2>, O0OOO {
        @SuppressLint({"UnknownNullness"})
        public void OooO0Oo(int i, int i2, Object obj) {
            OooO0oo(i, i2);
        }

        public abstract boolean OooO0o(T2 t2, T2 t3);

        public abstract boolean OooO0o0(T2 t2, T2 t3);

        @InterfaceC0711Ka
        public Object OooO0oO(T2 t2, T2 t3) {
            return null;
        }

        public abstract void OooO0oo(int i, int i2);

        @Override // java.util.Comparator
        public abstract int compare(T2 t2, T2 t3);
    }

    public C0303OooOoO(@InterfaceC1485da Class<T> cls, @InterfaceC1485da OooO0O0<T> oooO0O0) {
        this(cls, oooO0O0, 10);
    }

    public void OooO() {
        OooOooo();
        int i = this.OooO0oo;
        if (i == 0) {
            return;
        }
        Arrays.fill(this.OooO00o, 0, i, (Object) null);
        this.OooO0oo = 0;
        this.OooO0o.OooO0OO(0, i);
    }

    public int OooO00o(T t) {
        OooOooo();
        return OooO0O0(t, true);
    }

    public final int OooO0O0(T t, boolean z) {
        int iOooOO0o = OooOO0o(t, this.OooO00o, 0, this.OooO0oo, 1);
        if (iOooOO0o == -1) {
            iOooOO0o = 0;
        } else if (iOooOO0o < this.OooO0oo) {
            T t2 = this.OooO00o[iOooOO0o];
            if (this.OooO0o.OooO0o(t2, t)) {
                if (this.OooO0o.OooO0o0(t2, t)) {
                    this.OooO00o[iOooOO0o] = t;
                    return iOooOO0o;
                }
                this.OooO00o[iOooOO0o] = t;
                OooO0O0 oooO0O0 = this.OooO0o;
                oooO0O0.OooO0Oo(iOooOO0o, 1, oooO0O0.OooO0oO(t2, t));
                return iOooOO0o;
            }
        }
        OooO0oO(iOooOO0o, t);
        if (z) {
            this.OooO0o.OooO0O0(iOooOO0o, 1);
        }
        return iOooOO0o;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void OooO0OO(@InterfaceC1485da Collection<T> collection) {
        OooO0o0(collection.toArray((Object[]) Array.newInstance((Class<?>) this.OooO, collection.size())), true);
    }

    public void OooO0Oo(@InterfaceC1485da T... tArr) {
        OooO0o0(tArr, false);
    }

    public final void OooO0o(T[] tArr) {
        if (tArr.length < 1) {
            return;
        }
        int iOooOooO = OooOooO(tArr);
        if (this.OooO0oo != 0) {
            OooOOo0(tArr, iOooOooO);
            return;
        }
        this.OooO00o = tArr;
        this.OooO0oo = iOooOooO;
        this.OooO0o.OooO0O0(0, iOooOooO);
    }

    public void OooO0o0(@InterfaceC1485da T[] tArr, boolean z) {
        OooOooo();
        if (tArr.length == 0) {
            return;
        }
        if (z) {
            OooO0o(tArr);
        } else {
            OooO0o(OooOO0(tArr));
        }
    }

    public final void OooO0oO(int i, T t) {
        int i2 = this.OooO0oo;
        if (i > i2) {
            throw new IndexOutOfBoundsException("cannot add item to " + i + " because size is " + this.OooO0oo);
        }
        T[] tArr = this.OooO00o;
        if (i2 == tArr.length) {
            T[] tArr2 = (T[]) ((Object[]) Array.newInstance((Class<?>) this.OooO, tArr.length + 10));
            System.arraycopy(this.OooO00o, 0, tArr2, 0, i);
            tArr2[i] = t;
            System.arraycopy(this.OooO00o, i, tArr2, i + 1, this.OooO0oo - i);
            this.OooO00o = tArr2;
        } else {
            System.arraycopy(tArr, i, tArr, i + 1, i2 - i);
            this.OooO00o[i] = t;
        }
        this.OooO0oo++;
    }

    public void OooO0oo() {
        OooOooo();
        OooO0O0 oooO0O0 = this.OooO0o;
        if (oooO0O0 instanceof OooO00o) {
            return;
        }
        if (this.OooO0oO == null) {
            this.OooO0oO = new OooO00o(oooO0O0);
        }
        this.OooO0o = this.OooO0oO;
    }

    public final T[] OooOO0(T[] tArr) {
        T[] tArr2 = (T[]) ((Object[]) Array.newInstance((Class<?>) this.OooO, tArr.length));
        System.arraycopy(tArr, 0, tArr2, 0, tArr.length);
        return tArr2;
    }

    public void OooOO0O() {
        OooOooo();
        OooO0O0 oooO0O0 = this.OooO0o;
        if (oooO0O0 instanceof OooO00o) {
            ((OooO00o) oooO0O0).OooO();
        }
        OooO0O0 oooO0O1 = this.OooO0o;
        OooO00o oooO00o = this.OooO0oO;
        if (oooO0O1 == oooO00o) {
            this.OooO0o = oooO00o.OooO00o;
        }
    }

    public final int OooOO0o(T t, T[] tArr, int i, int i2, int i3) {
        while (i < i2) {
            int i4 = (i + i2) / 2;
            T t2 = tArr[i4];
            int iCompare = this.OooO0o.compare(t2, t);
            if (iCompare < 0) {
                i = i4 + 1;
            } else {
                if (iCompare == 0) {
                    if (this.OooO0o.OooO0o(t2, t)) {
                        return i4;
                    }
                    int iOooOOOo = OooOOOo(t, i4, i, i2);
                    return (i3 == 1 && iOooOOOo == -1) ? i4 : iOooOOOo;
                }
                i2 = i4;
            }
        }
        if (i3 == 1) {
            return i;
        }
        return -1;
    }

    public T OooOOO(int i) throws IndexOutOfBoundsException {
        int i2;
        if (i < this.OooO0oo && i >= 0) {
            T[] tArr = this.OooO0O0;
            return (tArr == null || i < (i2 = this.OooO0o0)) ? this.OooO00o[i] : tArr[(i - i2) + this.OooO0OO];
        }
        throw new IndexOutOfBoundsException("Asked to get item at " + i + " but size is " + this.OooO0oo);
    }

    public final int OooOOO0(T t, T[] tArr, int i, int i2) {
        while (i < i2) {
            if (this.OooO0o.OooO0o(tArr[i], t)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public int OooOOOO(T t) {
        if (this.OooO0O0 == null) {
            return OooOO0o(t, this.OooO00o, 0, this.OooO0oo, 4);
        }
        int iOooOO0o = OooOO0o(t, this.OooO00o, 0, this.OooO0o0, 4);
        if (iOooOO0o != -1) {
            return iOooOO0o;
        }
        int iOooOO0o2 = OooOO0o(t, this.OooO0O0, this.OooO0OO, this.OooO0Oo, 4);
        if (iOooOO0o2 != -1) {
            return (iOooOO0o2 - this.OooO0OO) + this.OooO0o0;
        }
        return -1;
    }

    public final int OooOOOo(T t, int i, int i2, int i3) {
        T t2;
        for (int i4 = i - 1; i4 >= i2; i4--) {
            T t3 = this.OooO00o[i4];
            if (this.OooO0o.compare(t3, t) != 0) {
                break;
            }
            if (this.OooO0o.OooO0o(t3, t)) {
                return i4;
            }
        }
        do {
            i++;
            if (i >= i3) {
                return -1;
            }
            t2 = this.OooO00o[i];
            if (this.OooO0o.compare(t2, t) != 0) {
                return -1;
            }
        } while (!this.OooO0o.OooO0o(t2, t));
        return i;
    }

    public void OooOOo(int i) {
        OooOooo();
        T tOooOOO = OooOOO(i);
        OooOo0O(i, false);
        int iOooO0O0 = OooO0O0(tOooOOO, false);
        if (i != iOooO0O0) {
            this.OooO0o.OooO00o(i, iOooO0O0);
        }
    }

    public final void OooOOo0(T[] tArr, int i) {
        boolean z = !(this.OooO0o instanceof OooO00o);
        if (z) {
            OooO0oo();
        }
        this.OooO0O0 = this.OooO00o;
        int i2 = 0;
        this.OooO0OO = 0;
        int i3 = this.OooO0oo;
        this.OooO0Oo = i3;
        this.OooO00o = (T[]) ((Object[]) Array.newInstance((Class<?>) this.OooO, i3 + i + 10));
        this.OooO0o0 = 0;
        while (true) {
            int i4 = this.OooO0OO;
            int i5 = this.OooO0Oo;
            if (i4 >= i5 && i2 >= i) {
                break;
            }
            if (i4 == i5) {
                int i6 = i - i2;
                System.arraycopy(tArr, i2, this.OooO00o, this.OooO0o0, i6);
                int i7 = this.OooO0o0 + i6;
                this.OooO0o0 = i7;
                this.OooO0oo += i6;
                this.OooO0o.OooO0O0(i7 - i6, i6);
                break;
            }
            if (i2 == i) {
                int i8 = i5 - i4;
                System.arraycopy(this.OooO0O0, i4, this.OooO00o, this.OooO0o0, i8);
                this.OooO0o0 += i8;
                break;
            }
            T t = this.OooO0O0[i4];
            T t2 = tArr[i2];
            int iCompare = this.OooO0o.compare(t, t2);
            if (iCompare > 0) {
                T[] tArr2 = this.OooO00o;
                int i9 = this.OooO0o0;
                this.OooO0o0 = i9 + 1;
                tArr2[i9] = t2;
                this.OooO0oo++;
                i2++;
                this.OooO0o.OooO0O0(i9, 1);
            } else if (iCompare == 0 && this.OooO0o.OooO0o(t, t2)) {
                T[] tArr3 = this.OooO00o;
                int i10 = this.OooO0o0;
                this.OooO0o0 = i10 + 1;
                tArr3[i10] = t2;
                i2++;
                this.OooO0OO++;
                if (!this.OooO0o.OooO0o0(t, t2)) {
                    OooO0O0 oooO0O0 = this.OooO0o;
                    oooO0O0.OooO0Oo(this.OooO0o0 - 1, 1, oooO0O0.OooO0oO(t, t2));
                }
            } else {
                T[] tArr4 = this.OooO00o;
                int i11 = this.OooO0o0;
                this.OooO0o0 = i11 + 1;
                tArr4[i11] = t;
                this.OooO0OO++;
            }
        }
        this.OooO0O0 = null;
        if (z) {
            OooOO0O();
        }
    }

    public boolean OooOOoo(T t) {
        OooOooo();
        return OooOo00(t, true);
    }

    public void OooOo(@InterfaceC1485da T... tArr) {
        OooOoO0(tArr, false);
    }

    public T OooOo0(int i) {
        OooOooo();
        T tOooOOO = OooOOO(i);
        OooOo0O(i, true);
        return tOooOOO;
    }

    public final boolean OooOo00(T t, boolean z) {
        int iOooOO0o = OooOO0o(t, this.OooO00o, 0, this.OooO0oo, 2);
        if (iOooOO0o == -1) {
            return false;
        }
        OooOo0O(iOooOO0o, z);
        return true;
    }

    public final void OooOo0O(int i, boolean z) {
        T[] tArr = this.OooO00o;
        System.arraycopy(tArr, i + 1, tArr, i, (this.OooO0oo - i) - 1);
        int i2 = this.OooO0oo - 1;
        this.OooO0oo = i2;
        this.OooO00o[i2] = null;
        if (z) {
            this.OooO0o.OooO0OO(i, 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void OooOo0o(@InterfaceC1485da Collection<T> collection) {
        OooOoO0(collection.toArray((Object[]) Array.newInstance((Class<?>) this.OooO, collection.size())), true);
    }

    public final void OooOoO(T t) {
        T[] tArr = this.OooO00o;
        int i = this.OooO0o0;
        tArr[i] = t;
        this.OooO0o0 = i + 1;
        this.OooO0oo++;
        this.OooO0o.OooO0O0(i, 1);
    }

    public void OooOoO0(@InterfaceC1485da T[] tArr, boolean z) {
        OooOooo();
        if (z) {
            OooOoOO(tArr);
        } else {
            OooOoOO(OooOO0(tArr));
        }
    }

    public final void OooOoOO(@InterfaceC1485da T[] tArr) {
        boolean z = !(this.OooO0o instanceof OooO00o);
        if (z) {
            OooO0oo();
        }
        this.OooO0OO = 0;
        this.OooO0Oo = this.OooO0oo;
        this.OooO0O0 = this.OooO00o;
        this.OooO0o0 = 0;
        int iOooOooO = OooOooO(tArr);
        this.OooO00o = (T[]) ((Object[]) Array.newInstance((Class<?>) this.OooO, iOooOooO));
        while (true) {
            int i = this.OooO0o0;
            if (i >= iOooOooO && this.OooO0OO >= this.OooO0Oo) {
                break;
            }
            int i2 = this.OooO0OO;
            int i3 = this.OooO0Oo;
            if (i2 >= i3) {
                int i4 = iOooOooO - i;
                System.arraycopy(tArr, i, this.OooO00o, i, i4);
                this.OooO0o0 += i4;
                this.OooO0oo += i4;
                this.OooO0o.OooO0O0(i, i4);
                break;
            }
            if (i >= iOooOooO) {
                int i5 = i3 - i2;
                this.OooO0oo -= i5;
                this.OooO0o.OooO0OO(i, i5);
                break;
            }
            T t = this.OooO0O0[i2];
            T t2 = tArr[i];
            int iCompare = this.OooO0o.compare(t, t2);
            if (iCompare < 0) {
                OooOoo0();
            } else {
                if (iCompare <= 0) {
                    if (this.OooO0o.OooO0o(t, t2)) {
                        T[] tArr2 = this.OooO00o;
                        int i6 = this.OooO0o0;
                        tArr2[i6] = t2;
                        this.OooO0OO++;
                        this.OooO0o0 = i6 + 1;
                        if (!this.OooO0o.OooO0o0(t, t2)) {
                            OooO0O0 oooO0O0 = this.OooO0o;
                            oooO0O0.OooO0Oo(this.OooO0o0 - 1, 1, oooO0O0.OooO0oO(t, t2));
                        }
                    } else {
                        OooOoo0();
                    }
                }
                OooOoO(t2);
            }
        }
        this.OooO0O0 = null;
        if (z) {
            OooOO0O();
        }
    }

    public int OooOoo() {
        return this.OooO0oo;
    }

    public final void OooOoo0() {
        this.OooO0oo--;
        this.OooO0OO++;
        this.OooO0o.OooO0OO(this.OooO0o0, 1);
    }

    public final int OooOooO(@InterfaceC1485da T[] tArr) {
        if (tArr.length == 0) {
            return 0;
        }
        Arrays.sort(tArr, this.OooO0o);
        int i = 1;
        int i2 = 0;
        for (int i3 = 1; i3 < tArr.length; i3++) {
            T t = tArr[i3];
            if (this.OooO0o.compare(tArr[i2], t) == 0) {
                int iOooOOO0 = OooOOO0(t, tArr, i2, i);
                if (iOooOOO0 != -1) {
                    tArr[iOooOOO0] = t;
                } else {
                    if (i != i3) {
                        tArr[i] = t;
                    }
                    i++;
                }
            } else {
                if (i != i3) {
                    tArr[i] = t;
                }
                i2 = i;
                i++;
            }
        }
        return i;
    }

    public final void OooOooo() {
        if (this.OooO0O0 != null) {
            throw new IllegalStateException("Data cannot be mutated in the middle of a batch update operation such as addAll or replaceAll.");
        }
    }

    public void Oooo000(int i, T t) {
        OooOooo();
        T tOooOOO = OooOOO(i);
        boolean z = tOooOOO == t || !this.OooO0o.OooO0o0(tOooOOO, t);
        if (tOooOOO != t && this.OooO0o.compare(tOooOOO, t) == 0) {
            this.OooO00o[i] = t;
            if (z) {
                OooO0O0 oooO0O0 = this.OooO0o;
                oooO0O0.OooO0Oo(i, 1, oooO0O0.OooO0oO(tOooOOO, t));
                return;
            }
            return;
        }
        if (z) {
            OooO0O0 oooO0O1 = this.OooO0o;
            oooO0O1.OooO0Oo(i, 1, oooO0O1.OooO0oO(tOooOOO, t));
        }
        OooOo0O(i, false);
        int iOooO0O0 = OooO0O0(t, false);
        if (i != iOooO0O0) {
            this.OooO0o.OooO00o(i, iOooO0O0);
        }
    }

    public C0303OooOoO(@InterfaceC1485da Class<T> cls, @InterfaceC1485da OooO0O0<T> oooO0O0, int i) {
        this.OooO = cls;
        this.OooO00o = (T[]) ((Object[]) Array.newInstance((Class<?>) cls, i));
        this.OooO0o = oooO0O0;
        this.OooO0oo = 0;
    }
}
