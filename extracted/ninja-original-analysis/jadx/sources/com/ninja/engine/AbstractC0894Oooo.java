package com.ninja.engine;

import com.ninja.engine.AbstractC0913OoooO0;
import java.util.Arrays;

/* JADX INFO: renamed from: com.ninja.engine.Oooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0894Oooo<S extends AbstractC0913OoooO0<?>> {

    @InterfaceC0687Ja
    public S[] OooOOoo;
    public int OooOo0;
    public int OooOo00;

    @InterfaceC0687Ja
    public Ew OooOo0O;

    @InterfaceC1993ka
    public final S OooO() {
        S s;
        Ew ew;
        synchronized (this) {
            try {
                S[] sArr = this.OooOOoo;
                if (sArr == null) {
                    sArr = (S[]) OooOO0O(2);
                    this.OooOOoo = sArr;
                } else if (this.OooOo00 >= sArr.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(sArr, sArr.length * 2);
                    C4897ooooo0.OooOOOO(objArrCopyOf, "copyOf(this, newSize)");
                    this.OooOOoo = (S[]) ((AbstractC0913OoooO0[]) objArrCopyOf);
                    sArr = (S[]) ((AbstractC0913OoooO0[]) objArrCopyOf);
                }
                int i = this.OooOo0;
                do {
                    s = sArr[i];
                    if (s == null) {
                        s = (S) OooOO0();
                        sArr[i] = s;
                    }
                    i++;
                    if (i >= sArr.length) {
                        i = 0;
                    }
                } while (!s.OooO00o(this));
                this.OooOo0 = i;
                this.OooOo00++;
                ew = this.OooOo0O;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (ew != null) {
            ew.Oooooo(1);
        }
        return s;
    }

    @InterfaceC1993ka
    public abstract S OooOO0();

    @InterfaceC1993ka
    public abstract S[] OooOO0O(int i);

    public final void OooOOO(@InterfaceC1993ka S s) {
        Ew ew;
        int i;
        InterfaceC3787oOo00OOO<C1736hE>[] interfaceC3787oOo00OOOArrOooO0O0;
        synchronized (this) {
            try {
                int i2 = this.OooOo00 - 1;
                this.OooOo00 = i2;
                ew = this.OooOo0O;
                if (i2 == 0) {
                    this.OooOo0 = 0;
                }
                interfaceC3787oOo00OOOArrOooO0O0 = s.OooO0O0(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (InterfaceC3787oOo00OOO<C1736hE> interfaceC3787oOo00OOO : interfaceC3787oOo00OOOArrOooO0O0) {
            if (interfaceC3787oOo00OOO != null) {
                C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
                interfaceC3787oOo00OOO.OooOo0O(C1241Zm.OooO0O0(C1736hE.OooO00o));
            }
        }
        if (ew != null) {
            ew.Oooooo(-1);
        }
    }

    public final void OooOOO0(@InterfaceC1993ka InterfaceC4234oo0OO00<? super S, C1736hE> interfaceC4234oo0OO00) {
        AbstractC0913OoooO0[] abstractC0913OoooO0Arr;
        if (this.OooOo00 == 0 || (abstractC0913OoooO0Arr = this.OooOOoo) == null) {
            return;
        }
        for (AbstractC0913OoooO0 abstractC0913OoooO0 : abstractC0913OoooO0Arr) {
            if (abstractC0913OoooO0 != null) {
                interfaceC4234oo0OO00.OooOoO(abstractC0913OoooO0);
            }
        }
    }

    public final int OooOOOO() {
        return this.OooOo00;
    }

    @InterfaceC0687Ja
    public final S[] OooOOOo() {
        return this.OooOOoo;
    }

    @InterfaceC1993ka
    public final InterfaceC1644fv<Integer> OooOo() {
        Ew ew;
        synchronized (this) {
            ew = this.OooOo0O;
            if (ew == null) {
                ew = new Ew(this.OooOo00);
                this.OooOo0O = ew;
            }
        }
        return ew;
    }

    public static /* synthetic */ void OooOOo0() {
    }
}
