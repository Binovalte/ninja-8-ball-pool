package com.ninja.engine;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.lr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C2075lr<T> extends AbstractC0894Oooo<C2216nr> implements B8<T>, InterfaceC2901o0o00oO0<T>, InterfaceC4264oo0Oo000<T> {
    public final int OooOo;
    public final int OooOo0o;

    @InterfaceC0687Ja
    public Object[] OooOoO;

    @InterfaceC1993ka
    public final EnumC2803o0Oo0oOo OooOoO0;
    public long OooOoOO;
    public int OooOoo;
    public long OooOoo0;
    public int OooOooO;

    /* JADX INFO: renamed from: com.ninja.engine.lr$OooO00o */
    public static final class OooO00o implements oOOO0OO0 {

        @InterfaceC1993ka
        @InterfaceC4816oooOoo0
        public final C2075lr<?> OooOOoo;

        @InterfaceC0687Ja
        @InterfaceC4816oooOoo0
        public final Object OooOo0;

        @InterfaceC4816oooOoo0
        public long OooOo00;

        @InterfaceC1993ka
        @InterfaceC4816oooOoo0
        public final InterfaceC3787oOo00OOO<C1736hE> OooOo0O;

        /* JADX WARN: Multi-variable type inference failed */
        public OooO00o(@InterfaceC1993ka C2075lr<?> c2075lr, long j, @InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            this.OooOOoo = c2075lr;
            this.OooOo00 = j;
            this.OooOo0 = obj;
            this.OooOo0O = interfaceC3787oOo00OOO;
        }

        @Override // com.ninja.engine.oOOO0OO0
        public void OooO0Oo() {
            this.OooOOoo.Oooo000(this);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.lr$OooO0O0 */
    public /* synthetic */ class OooO0O0 {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[EnumC2803o0Oo0oOo.values().length];
            iArr[EnumC2803o0Oo0oOo.SUSPEND.ordinal()] = 1;
            iArr[EnumC2803o0Oo0oOo.DROP_LATEST.ordinal()] = 2;
            iArr[EnumC2803o0Oo0oOo.DROP_OLDEST.ordinal()] = 3;
            OooO00o = iArr;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.lr$OooO0OO */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.SharedFlowImpl", f = "SharedFlow.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2}, l = {373, 380, 383}, m = "collect$suspendImpl", n = {"this", "collector", "slot", "this", "collector", "slot", "collectorJob", "this", "collector", "slot", "collectorJob"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"})
    public static final class OooO0OO extends AbstractC3293oO0O0ooO {
        public Object OooOo;
        public Object OooOo0O;
        public Object OooOo0o;
        public /* synthetic */ Object OooOoO;
        public Object OooOoO0;
        public final /* synthetic */ C2075lr<T> OooOoOO;
        public int OooOoo0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0OO(C2075lr<T> c2075lr, InterfaceC3787oOo00OOO<? super OooO0OO> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
            this.OooOoOO = c2075lr;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOoO = obj;
            this.OooOoo0 |= Integer.MIN_VALUE;
            return C2075lr.Oooo00o(this.OooOoOO, null, this);
        }
    }

    public C2075lr(int i, int i2, @InterfaceC1993ka EnumC2803o0Oo0oOo enumC2803o0Oo0oOo) {
        this.OooOo0o = i;
        this.OooOo = i2;
        this.OooOoO0 = enumC2803o0Oo0oOo;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object Oooo00o(C2075lr c2075lr, InterfaceC4070oo000oo0 interfaceC4070oo000oo0, InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) throws Throwable {
        OooO0OO oooO0OO;
        C2075lr c2075lr2;
        Throwable th;
        C2216nr c2216nr;
        InterfaceC4070oo000oo0 interfaceC4070oo000oo1;
        InterfaceC4709oooO interfaceC4709oooO;
        InterfaceC4070oo000oo0 interfaceC4070oo000oo2;
        if (interfaceC3787oOo00OOO instanceof OooO0OO) {
            oooO0OO = (OooO0OO) interfaceC3787oOo00OOO;
            int i = oooO0OO.OooOoo0;
            if ((i & Integer.MIN_VALUE) != 0) {
                oooO0OO.OooOoo0 = i - Integer.MIN_VALUE;
            } else {
                oooO0OO = new OooO0OO(c2075lr, interfaceC3787oOo00OOO);
            }
        } else {
            oooO0OO = new OooO0OO(c2075lr, interfaceC3787oOo00OOO);
        }
        Object obj = oooO0OO.OooOoO;
        Object objOooOO0o = C4721oooO00O0.OooOO0o();
        int i2 = oooO0OO.OooOoo0;
        if (i2 != 0) {
            if (i2 == 1) {
                c2216nr = (C2216nr) oooO0OO.OooOo;
                InterfaceC4070oo000oo0 interfaceC4070oo000oo3 = (InterfaceC4070oo000oo0) oooO0OO.OooOo0o;
                C2075lr c2075lr3 = (C2075lr) oooO0OO.OooOo0O;
                try {
                    C1301an.OooOOO(obj);
                    interfaceC4070oo000oo1 = interfaceC4070oo000oo3;
                    c2075lr = c2075lr3;
                    try {
                        interfaceC4709oooO = (InterfaceC4709oooO) oooO0OO.OooO().OooO0O0(InterfaceC4709oooO.OooOO0O);
                        interfaceC4070oo000oo2 = interfaceC4070oo000oo1;
                    } catch (Throwable th2) {
                        c2075lr2 = c2075lr;
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    c2075lr2 = c2075lr3;
                }
            } else {
                if (i2 != 2 && i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                InterfaceC4709oooO interfaceC4709oooO2 = (InterfaceC4709oooO) oooO0OO.OooOoO0;
                c2216nr = (C2216nr) oooO0OO.OooOo;
                InterfaceC4070oo000oo0 interfaceC4070oo000oo4 = (InterfaceC4070oo000oo0) oooO0OO.OooOo0o;
                c2075lr2 = (C2075lr) oooO0OO.OooOo0O;
                try {
                    C1301an.OooOOO(obj);
                    interfaceC4070oo000oo2 = interfaceC4070oo000oo4;
                    interfaceC4709oooO = interfaceC4709oooO2;
                    c2075lr = c2075lr2;
                } catch (Throwable th4) {
                    th = th4;
                }
            }
            c2075lr2.OooOOO(c2216nr);
            throw th;
        }
        C1301an.OooOOO(obj);
        C2216nr c2216nrOooO = c2075lr.OooO();
        try {
            if (interfaceC4070oo000oo0 instanceof Cw) {
                oooO0OO.OooOo0O = c2075lr;
                oooO0OO.OooOo0o = interfaceC4070oo000oo0;
                oooO0OO.OooOo = c2216nrOooO;
                oooO0OO.OooOoo0 = 1;
                if (((Cw) interfaceC4070oo000oo0).OooO00o(oooO0OO) == objOooOO0o) {
                    return objOooOO0o;
                }
            }
            interfaceC4070oo000oo1 = interfaceC4070oo000oo0;
            c2216nr = c2216nrOooO;
            interfaceC4709oooO = (InterfaceC4709oooO) oooO0OO.OooO().OooO0O0(InterfaceC4709oooO.OooOO0O);
            interfaceC4070oo000oo2 = interfaceC4070oo000oo1;
        } catch (Throwable th5) {
            c2075lr2 = c2075lr;
            th = th5;
            c2216nr = c2216nrOooO;
        }
        while (true) {
            Object objOoooo0o = c2075lr.Ooooo0o(c2216nr);
            if (objOoooo0o == C2147mr.OooO00o) {
                oooO0OO.OooOo0O = c2075lr;
                oooO0OO.OooOo0o = interfaceC4070oo000oo2;
                oooO0OO.OooOo = c2216nr;
                oooO0OO.OooOoO0 = interfaceC4709oooO;
                oooO0OO.OooOoo0 = 2;
                if (c2075lr.OooOooo(c2216nr, oooO0OO) == objOooOO0o) {
                    return objOooOO0o;
                }
            } else {
                if (interfaceC4709oooO != null) {
                    C4775oooOO0oo.OooOoOO(interfaceC4709oooO);
                }
                oooO0OO.OooOo0O = c2075lr;
                oooO0OO.OooOo0o = interfaceC4070oo000oo2;
                oooO0OO.OooOo = c2216nr;
                oooO0OO.OooOoO0 = interfaceC4709oooO;
                oooO0OO.OooOoo0 = 3;
                if (interfaceC4070oo000oo2.OooO0Oo(objOoooo0o, oooO0OO) == objOooOO0o) {
                    return objOooOO0o;
                }
            }
        }
    }

    public static /* synthetic */ Object Oooo0o(C2075lr c2075lr, Object obj, InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
        if (c2075lr.OooOO0o(obj)) {
            return C1736hE.OooO00o;
        }
        Object objOooo0oO = c2075lr.Oooo0oO(obj, interfaceC3787oOo00OOO);
        return objOooo0oO == C4721oooO00O0.OooOO0o() ? objOooo0oO : C1736hE.OooO00o;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long OoooO0() {
        return Math.min(this.OooOoo0, this.OooOoOO);
    }

    @Override // com.ninja.engine.InterfaceC2012kr, com.ninja.engine.InterfaceC4066oo000oO
    @InterfaceC0687Ja
    public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> interfaceC4070oo000oo0, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
        return Oooo00o(this, interfaceC4070oo000oo0, interfaceC3787oOo00OOO);
    }

    @Override // com.ninja.engine.InterfaceC2012kr
    @InterfaceC1993ka
    public List<T> OooO0O0() {
        synchronized (this) {
            int iOoooOOO = OoooOOO();
            if (iOoooOOO == 0) {
                return C3114o0oooOoO.Oooo00o();
            }
            ArrayList arrayList = new ArrayList(iOoooOOO);
            Object[] objArr = this.OooOoO;
            C4897ooooo0.OooOOO0(objArr);
            for (int i = 0; i < iOoooOOO; i++) {
                arrayList.add(C2147mr.OooO0o(objArr, this.OooOoOO + ((long) i)));
            }
            return arrayList;
        }
    }

    @Override // com.ninja.engine.InterfaceC4264oo0Oo000
    @InterfaceC1993ka
    public InterfaceC4066oo000oO<T> OooO0OO(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, int i, @InterfaceC1993ka EnumC2803o0Oo0oOo enumC2803o0Oo0oOo) {
        return C2147mr.OooO0o0(this, interfaceC3333oO0OoO, i, enumC2803o0Oo0oOo);
    }

    @Override // com.ninja.engine.B8, com.ninja.engine.InterfaceC4070oo000oo0
    @InterfaceC0687Ja
    public Object OooO0Oo(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        return Oooo0o(this, t, interfaceC3787oOo00OOO);
    }

    @Override // com.ninja.engine.B8
    public void OooO0oo() {
        synchronized (this) {
            OooooO0(OoooO00(), this.OooOoo0, OoooO00(), o000oOoO());
            C1736hE c1736hE = C1736hE.OooO00o;
        }
    }

    @Override // com.ninja.engine.B8
    public boolean OooOO0o(T t) {
        int i;
        boolean z;
        InterfaceC3787oOo00OOO<C1736hE>[] interfaceC3787oOo00OOOArrOooo = C0914OoooO00.OooO00o;
        synchronized (this) {
            if (OoooOoO(t)) {
                interfaceC3787oOo00OOOArrOooo = Oooo(interfaceC3787oOo00OOOArrOooo);
                z = true;
            } else {
                z = false;
            }
        }
        for (InterfaceC3787oOo00OOO<C1736hE> interfaceC3787oOo00OOO : interfaceC3787oOo00OOOArrOooo) {
            if (interfaceC3787oOo00OOO != null) {
                C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
                interfaceC3787oOo00OOO.OooOo0O(C1241Zm.OooO0O0(C1736hE.OooO00o));
            }
        }
        return z;
    }

    public final Object OooOooo(C2216nr c2216nr, InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        C1736hE c1736hE;
        C2897o0o00o0 c2897o0o00o0 = new C2897o0o00o0(C4711oooO00.OooO0o0(interfaceC3787oOo00OOO), 1);
        c2897o0o00o0.OoooO();
        synchronized (this) {
            try {
                if (Ooooo00(c2216nr) < 0) {
                    c2216nr.OooO0O0 = c2897o0o00o0;
                } else {
                    C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
                    c2897o0o00o0.OooOo0O(C1241Zm.OooO0O0(C1736hE.OooO00o));
                }
                c1736hE = C1736hE.OooO00o;
            } catch (Throwable th) {
                throw th;
            }
        }
        Object objOooOoO = c2897o0o00o0.OooOoO();
        if (objOooOoO == C4721oooO00O0.OooOO0o()) {
            C3773oOo000OO.OooO0OO(interfaceC3787oOo00OOO);
        }
        return objOooOoO == C4721oooO00O0.OooOO0o() ? objOooOoO : c1736hE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [com.ninja.engine.oOo00OOO<com.ninja.engine.hE>[]] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r6v2 */
    public final InterfaceC3787oOo00OOO<C1736hE>[] Oooo(InterfaceC3787oOo00OOO<C1736hE>[] interfaceC3787oOo00OOOArr) {
        AbstractC0913OoooO0[] abstractC0913OoooO0Arr;
        C2216nr c2216nr;
        InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO;
        int length = interfaceC3787oOo00OOOArr.length;
        if (this.OooOo00 != 0 && (abstractC0913OoooO0Arr = this.OooOOoo) != null) {
            int length2 = abstractC0913OoooO0Arr.length;
            int i = 0;
            interfaceC3787oOo00OOOArr = interfaceC3787oOo00OOOArr;
            while (i < length2) {
                AbstractC0913OoooO0 abstractC0913OoooO0 = abstractC0913OoooO0Arr[i];
                if (abstractC0913OoooO0 != null && (interfaceC3787oOo00OOO = (c2216nr = (C2216nr) abstractC0913OoooO0).OooO0O0) != null && Ooooo00(c2216nr) >= 0) {
                    int length3 = interfaceC3787oOo00OOOArr.length;
                    interfaceC3787oOo00OOOArr = interfaceC3787oOo00OOOArr;
                    if (length >= length3) {
                        Object[] objArrCopyOf = Arrays.copyOf((Object[]) interfaceC3787oOo00OOOArr, Math.max(2, interfaceC3787oOo00OOOArr.length * 2));
                        C4897ooooo0.OooOOOO(objArrCopyOf, "copyOf(this, newSize)");
                        interfaceC3787oOo00OOOArr = objArrCopyOf;
                    }
                    ((InterfaceC3787oOo00OOO[]) interfaceC3787oOo00OOOArr)[length] = interfaceC3787oOo00OOO;
                    c2216nr.OooO0O0 = null;
                    length++;
                }
                i++;
                interfaceC3787oOo00OOOArr = interfaceC3787oOo00OOOArr;
            }
        }
        return (InterfaceC3787oOo00OOO[]) interfaceC3787oOo00OOOArr;
    }

    public final void Oooo0(long j) {
        AbstractC0913OoooO0[] abstractC0913OoooO0Arr;
        if (this.OooOo00 != 0 && (abstractC0913OoooO0Arr = this.OooOOoo) != null) {
            for (AbstractC0913OoooO0 abstractC0913OoooO0 : abstractC0913OoooO0Arr) {
                if (abstractC0913OoooO0 != null) {
                    C2216nr c2216nr = (C2216nr) abstractC0913OoooO0;
                    long j2 = c2216nr.OooO00o;
                    if (j2 >= 0 && j2 < j) {
                        c2216nr.OooO00o = j;
                    }
                }
            }
        }
        this.OooOoo0 = j;
    }

    public final void Oooo000(OooO00o oooO00o) {
        synchronized (this) {
            if (oooO00o.OooOo00 < OoooO0()) {
                return;
            }
            Object[] objArr = this.OooOoO;
            C4897ooooo0.OooOOO0(objArr);
            if (C2147mr.OooO0o(objArr, oooO00o.OooOo00) != oooO00o) {
                return;
            }
            C2147mr.OooO0oo(objArr, oooO00o.OooOo00, C2147mr.OooO00o);
            Oooo00O();
            C1736hE c1736hE = C1736hE.OooO00o;
        }
    }

    public final void Oooo00O() {
        if (this.OooOo != 0 || this.OooOooO > 1) {
            Object[] objArr = this.OooOoO;
            C4897ooooo0.OooOOO0(objArr);
            while (this.OooOooO > 0 && C2147mr.OooO0o(objArr, (OoooO0() + ((long) OoooOOo())) - 1) == C2147mr.OooO00o) {
                this.OooOooO--;
                C2147mr.OooO0oo(objArr, OoooO0() + ((long) OoooOOo()), null);
            }
        }
    }

    @Override // com.ninja.engine.AbstractC0894Oooo
    @InterfaceC1993ka
    /* JADX INFO: renamed from: Oooo0O0, reason: merged with bridge method [inline-methods] */
    public C2216nr OooOO0() {
        return new C2216nr();
    }

    @Override // com.ninja.engine.AbstractC0894Oooo
    @InterfaceC1993ka
    /* JADX INFO: renamed from: Oooo0OO, reason: merged with bridge method [inline-methods] */
    public C2216nr[] OooOO0O(int i) {
        return new C2216nr[i];
    }

    public final void Oooo0o0() {
        Object[] objArr = this.OooOoO;
        C4897ooooo0.OooOOO0(objArr);
        C2147mr.OooO0oo(objArr, OoooO0(), null);
        this.OooOoo--;
        long jOoooO0 = OoooO0() + 1;
        if (this.OooOoOO < jOoooO0) {
            this.OooOoOO = jOoooO0;
        }
        if (this.OooOoo0 < jOoooO0) {
            Oooo0(jOoooO0);
        }
    }

    public final Object Oooo0oO(T t, InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        InterfaceC3787oOo00OOO<C1736hE>[] interfaceC3787oOo00OOOArrOooo;
        OooO00o oooO00o;
        C2897o0o00o0 c2897o0o00o0 = new C2897o0o00o0(C4711oooO00.OooO0o0(interfaceC3787oOo00OOO), 1);
        c2897o0o00o0.OoooO();
        InterfaceC3787oOo00OOO<C1736hE>[] interfaceC3787oOo00OOOArrOooo2 = C0914OoooO00.OooO00o;
        synchronized (this) {
            try {
                if (OoooOoO(t)) {
                    C1241Zm.OooO00o oooO00o2 = C1241Zm.OooOo00;
                    c2897o0o00o0.OooOo0O(C1241Zm.OooO0O0(C1736hE.OooO00o));
                    interfaceC3787oOo00OOOArrOooo = Oooo(interfaceC3787oOo00OOOArrOooo2);
                    oooO00o = null;
                } else {
                    OooO00o oooO00o3 = new OooO00o(this, ((long) OoooOOo()) + OoooO0(), t, c2897o0o00o0);
                    Oooo0oo(oooO00o3);
                    this.OooOooO++;
                    if (this.OooOo == 0) {
                        interfaceC3787oOo00OOOArrOooo2 = Oooo(interfaceC3787oOo00OOOArrOooo2);
                    }
                    interfaceC3787oOo00OOOArrOooo = interfaceC3787oOo00OOOArrOooo2;
                    oooO00o = oooO00o3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (oooO00o != null) {
            C2896o0o00o.OooO00o(c2897o0o00o0, oooO00o);
        }
        for (InterfaceC3787oOo00OOO<C1736hE> interfaceC3787oOo00OOO2 : interfaceC3787oOo00OOOArrOooo) {
            if (interfaceC3787oOo00OOO2 != null) {
                C1241Zm.OooO00o oooO00o4 = C1241Zm.OooOo00;
                interfaceC3787oOo00OOO2.OooOo0O(C1241Zm.OooO0O0(C1736hE.OooO00o));
            }
        }
        Object objOooOoO = c2897o0o00o0.OooOoO();
        if (objOooOoO == C4721oooO00O0.OooOO0o()) {
            C3773oOo000OO.OooO0OO(interfaceC3787oOo00OOO);
        }
        return objOooOoO == C4721oooO00O0.OooOO0o() ? objOooOoO : C1736hE.OooO00o;
    }

    public final void Oooo0oo(Object obj) {
        int iOoooOOo = OoooOOo();
        Object[] objArrOoooOo0 = this.OooOoO;
        if (objArrOoooOo0 == null) {
            objArrOoooOo0 = OoooOo0(null, 0, 2);
        } else if (iOoooOOo >= objArrOoooOo0.length) {
            objArrOoooOo0 = OoooOo0(objArrOoooOo0, iOoooOOo, objArrOoooOo0.length * 2);
        }
        C2147mr.OooO0oo(objArrOoooOo0, OoooO0() + ((long) iOoooOOo), obj);
    }

    public final long OoooO00() {
        return OoooO0() + ((long) this.OooOoo);
    }

    public final T OoooO0O() {
        Object[] objArr = this.OooOoO;
        C4897ooooo0.OooOOO0(objArr);
        return (T) C2147mr.OooO0o(objArr, (this.OooOoOO + ((long) OoooOOO())) - 1);
    }

    public final Object OoooOO0(long j) {
        Object[] objArr = this.OooOoO;
        C4897ooooo0.OooOOO0(objArr);
        Object objOooO0o = C2147mr.OooO0o(objArr, j);
        return objOooO0o instanceof OooO00o ? ((OooO00o) objOooO0o).OooOo0 : objOooO0o;
    }

    public final int OoooOOO() {
        return (int) ((OoooO0() + ((long) this.OooOoo)) - this.OooOoOO);
    }

    public final int OoooOOo() {
        return this.OooOoo + this.OooOooO;
    }

    public final Object[] OoooOo0(Object[] objArr, int i, int i2) {
        if (i2 <= 0) {
            throw new IllegalStateException("Buffer size overflow".toString());
        }
        Object[] objArr2 = new Object[i2];
        this.OooOoO = objArr2;
        if (objArr == null) {
            return objArr2;
        }
        long jOoooO0 = OoooO0();
        for (int i3 = 0; i3 < i; i3++) {
            long j = ((long) i3) + jOoooO0;
            C2147mr.OooO0oo(objArr2, j, C2147mr.OooO0o(objArr, j));
        }
        return objArr2;
    }

    public final boolean OoooOoO(T t) {
        if (OooOOOO() == 0) {
            return OoooOoo(t);
        }
        if (this.OooOoo >= this.OooOo && this.OooOoo0 <= this.OooOoOO) {
            int i = OooO0O0.OooO00o[this.OooOoO0.ordinal()];
            if (i == 1) {
                return false;
            }
            if (i == 2) {
                return true;
            }
        }
        Oooo0oo(t);
        int i2 = this.OooOoo + 1;
        this.OooOoo = i2;
        if (i2 > this.OooOo) {
            Oooo0o0();
        }
        if (OoooOOO() > this.OooOo0o) {
            OooooO0(this.OooOoOO + 1, this.OooOoo0, OoooO00(), o000oOoO());
        }
        return true;
    }

    public final boolean OoooOoo(T t) {
        if (this.OooOo0o == 0) {
            return true;
        }
        Oooo0oo(t);
        int i = this.OooOoo + 1;
        this.OooOoo = i;
        if (i > this.OooOo0o) {
            Oooo0o0();
        }
        this.OooOoo0 = OoooO0() + ((long) this.OooOoo);
        return true;
    }

    public final long Ooooo00(C2216nr c2216nr) {
        long j = c2216nr.OooO00o;
        if (j < OoooO00()) {
            return j;
        }
        if (this.OooOo <= 0 && j <= OoooO0() && this.OooOooO != 0) {
            return j;
        }
        return -1L;
    }

    public final Object Ooooo0o(C2216nr c2216nr) {
        Object obj;
        InterfaceC3787oOo00OOO<C1736hE>[] interfaceC3787oOo00OOOArrOooooOO = C0914OoooO00.OooO00o;
        synchronized (this) {
            try {
                long jOoooo00 = Ooooo00(c2216nr);
                if (jOoooo00 < 0) {
                    obj = C2147mr.OooO00o;
                } else {
                    long j = c2216nr.OooO00o;
                    Object objOoooOO0 = OoooOO0(jOoooo00);
                    c2216nr.OooO00o = jOoooo00 + 1;
                    interfaceC3787oOo00OOOArrOooooOO = OooooOO(j);
                    obj = objOoooOO0;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (InterfaceC3787oOo00OOO<C1736hE> interfaceC3787oOo00OOO : interfaceC3787oOo00OOOArrOooooOO) {
            if (interfaceC3787oOo00OOO != null) {
                C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
                interfaceC3787oOo00OOO.OooOo0O(C1241Zm.OooO0O0(C1736hE.OooO00o));
            }
        }
        return obj;
    }

    public final void OooooO0(long j, long j2, long j3, long j4) {
        long jMin = Math.min(j2, j);
        for (long jOoooO0 = OoooO0(); jOoooO0 < jMin; jOoooO0++) {
            Object[] objArr = this.OooOoO;
            C4897ooooo0.OooOOO0(objArr);
            C2147mr.OooO0oo(objArr, jOoooO0, null);
        }
        this.OooOoOO = j;
        this.OooOoo0 = j2;
        this.OooOoo = (int) (j3 - jMin);
        this.OooOooO = (int) (j4 - j3);
    }

    @InterfaceC1993ka
    public final InterfaceC3787oOo00OOO<C1736hE>[] OooooOO(long j) {
        long j2;
        long j3;
        long j4;
        AbstractC0913OoooO0[] abstractC0913OoooO0Arr;
        if (j > this.OooOoo0) {
            return C0914OoooO00.OooO00o;
        }
        long jOoooO0 = OoooO0();
        long j5 = ((long) this.OooOoo) + jOoooO0;
        if (this.OooOo == 0 && this.OooOooO > 0) {
            j5++;
        }
        if (this.OooOo00 != 0 && (abstractC0913OoooO0Arr = this.OooOOoo) != null) {
            for (AbstractC0913OoooO0 abstractC0913OoooO0 : abstractC0913OoooO0Arr) {
                if (abstractC0913OoooO0 != null) {
                    long j6 = ((C2216nr) abstractC0913OoooO0).OooO00o;
                    if (j6 >= 0 && j6 < j5) {
                        j5 = j6;
                    }
                }
            }
        }
        if (j5 <= this.OooOoo0) {
            return C0914OoooO00.OooO00o;
        }
        long jOoooO00 = OoooO00();
        int iMin = OooOOOO() > 0 ? Math.min(this.OooOooO, this.OooOo - ((int) (jOoooO00 - j5))) : this.OooOooO;
        InterfaceC3787oOo00OOO<C1736hE>[] interfaceC3787oOo00OOOArr = C0914OoooO00.OooO00o;
        long j7 = ((long) this.OooOooO) + jOoooO00;
        if (iMin > 0) {
            interfaceC3787oOo00OOOArr = new InterfaceC3787oOo00OOO[iMin];
            Object[] objArr = this.OooOoO;
            C4897ooooo0.OooOOO0(objArr);
            long j8 = jOoooO00;
            int i = 0;
            while (true) {
                if (jOoooO00 >= j7) {
                    j2 = j5;
                    j3 = j7;
                    break;
                }
                Object objOooO0o = C2147mr.OooO0o(objArr, jOoooO00);
                j2 = j5;
                C1514dx c1514dx = C2147mr.OooO00o;
                if (objOooO0o == c1514dx) {
                    j3 = j7;
                    j4 = 1;
                } else {
                    if (objOooO0o == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                    }
                    OooO00o oooO00o = (OooO00o) objOooO0o;
                    int i2 = i + 1;
                    j3 = j7;
                    interfaceC3787oOo00OOOArr[i] = oooO00o.OooOo0O;
                    C2147mr.OooO0oo(objArr, jOoooO00, c1514dx);
                    C2147mr.OooO0oo(objArr, j8, oooO00o.OooOo0);
                    j4 = 1;
                    j8++;
                    if (i2 >= iMin) {
                        break;
                    }
                    i = i2;
                }
                jOoooO00 += j4;
                j5 = j2;
                j7 = j3;
            }
            jOoooO00 = j8;
        } else {
            j2 = j5;
            j3 = j7;
        }
        int i3 = (int) (jOoooO00 - jOoooO0);
        long j9 = OooOOOO() == 0 ? jOoooO00 : j2;
        long jMax = Math.max(this.OooOoOO, jOoooO00 - ((long) Math.min(this.OooOo0o, i3)));
        if (this.OooOo == 0 && jMax < j3) {
            Object[] objArr2 = this.OooOoO;
            C4897ooooo0.OooOOO0(objArr2);
            if (C4897ooooo0.OooO0oO(C2147mr.OooO0o(objArr2, jMax), C2147mr.OooO00o)) {
                jOoooO00++;
                jMax++;
            }
        }
        OooooO0(jMax, j9, jOoooO00, j3);
        Oooo00O();
        return (interfaceC3787oOo00OOOArr.length == 0) ^ true ? Oooo(interfaceC3787oOo00OOOArr) : interfaceC3787oOo00OOOArr;
    }

    public final long OooooOo() {
        long j = this.OooOoOO;
        if (j < this.OooOoo0) {
            this.OooOoo0 = j;
        }
        return j;
    }

    public final long o000oOoO() {
        return OoooO0() + ((long) this.OooOoo) + ((long) this.OooOooO);
    }

    public static /* synthetic */ void OoooO() {
    }
}
