package com.ninja.engine;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: com.ninja.engine.o0O0O0Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2624o0O0O0Oo<T> {
    public static final /* synthetic */ AtomicIntegerFieldUpdater OooO0O0 = AtomicIntegerFieldUpdater.newUpdater(C2624o0O0O0Oo.class, "notCompletedCount");

    @InterfaceC1993ka
    public final InterfaceC3456oOO0<T>[] OooO00o;

    @InterfaceC1993ka
    volatile /* synthetic */ int notCompletedCount;

    /* JADX INFO: renamed from: com.ninja.engine.o0O0O0Oo$OooO00o */
    public final class OooO00o extends AbstractC4777oooOOO0 {
        public oOOO0OO0 OooOo;

        @InterfaceC1993ka
        public final InterfaceC2898o0o00o00<List<? extends T>> OooOo0o;

        @InterfaceC1993ka
        private volatile /* synthetic */ Object _disposer = null;

        /* JADX WARN: Multi-variable type inference failed */
        public OooO00o(InterfaceC2898o0o00o00<? super List<? extends T>> interfaceC2898o0o00o00) {
            this.OooOo0o = interfaceC2898o0o00o00;
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ C1736hE OooOoO(Throwable th) {
            o0000O(th);
            return C1736hE.OooO00o;
        }

        @Override // com.ninja.engine.AbstractC3202oO00OOo0
        public void o0000O(@InterfaceC0687Ja Throwable th) {
            if (th != null) {
                Object objOooo0o = this.OooOo0o.Oooo0o(th);
                if (objOooo0o != null) {
                    this.OooOo0o.o00oO0O(objOooo0o);
                    C2624o0O0O0Oo<T>.OooO0O0 oooO0O0O0000OOO = o0000OOO();
                    if (oooO0O0O0000OOO != null) {
                        oooO0O0O0000OOO.OooO0Oo();
                        return;
                    }
                    return;
                }
                return;
            }
            if (C2624o0O0O0Oo.OooO0O0.decrementAndGet(C2624o0O0O0Oo.this) == 0) {
                InterfaceC2898o0o00o00<List<? extends T>> interfaceC2898o0o00o00 = this.OooOo0o;
                InterfaceC3456oOO0[] interfaceC3456oOO0Arr = C2624o0O0O0Oo.this.OooO00o;
                ArrayList arrayList = new ArrayList(interfaceC3456oOO0Arr.length);
                for (InterfaceC3456oOO0 interfaceC3456oOO0 : interfaceC3456oOO0Arr) {
                    arrayList.add(interfaceC3456oOO0.OooOOo());
                }
                C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
                interfaceC2898o0o00o00.OooOo0O(C1241Zm.OooO0O0(arrayList));
            }
        }

        @InterfaceC0687Ja
        public final C2624o0O0O0Oo<T>.OooO0O0 o0000OOO() {
            return (OooO0O0) this._disposer;
        }

        @InterfaceC1993ka
        public final oOOO0OO0 o0000OOo() {
            oOOO0OO0 oooo0oo0 = this.OooOo;
            if (oooo0oo0 != null) {
                return oooo0oo0;
            }
            C4897ooooo0.OoooO0O("handle");
            return null;
        }

        public final void o0000Oo(@InterfaceC1993ka oOOO0OO0 oooo0oo0) {
            this.OooOo = oooo0oo0;
        }

        public final void o0000Oo0(@InterfaceC0687Ja C2624o0O0O0Oo<T>.OooO0O0 oooO0O0) {
            this._disposer = oooO0O0;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0O0O0Oo$OooO0O0 */
    public final class OooO0O0 extends AbstractC2890o0o00OOO {

        @InterfaceC1993ka
        public final C2624o0O0O0Oo<T>.OooO00o[] OooOOoo;

        public OooO0O0(C2624o0O0O0Oo<T>.OooO00o[] oooO00oArr) {
            this.OooOOoo = oooO00oArr;
        }

        @Override // com.ninja.engine.AbstractC2891o0o00OOo
        public void OooO0OO(@InterfaceC0687Ja Throwable th) {
            OooO0Oo();
        }

        public final void OooO0Oo() {
            for (C2624o0O0O0Oo<T>.OooO00o oooO00o : this.OooOOoo) {
                oooO00o.o0000OOo().OooO0Oo();
            }
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ C1736hE OooOoO(Throwable th) {
            OooO0OO(th);
            return C1736hE.OooO00o;
        }

        @InterfaceC1993ka
        public String toString() {
            return "DisposeHandlersOnCancel[" + this.OooOOoo + ']';
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2624o0O0O0Oo(@InterfaceC1993ka InterfaceC3456oOO0<? extends T>[] interfaceC3456oOO0Arr) {
        this.OooO00o = interfaceC3456oOO0Arr;
        this.notCompletedCount = interfaceC3456oOO0Arr.length;
    }

    @InterfaceC0687Ja
    public final Object OooO0O0(@InterfaceC1993ka InterfaceC3787oOo00OOO<? super List<? extends T>> interfaceC3787oOo00OOO) {
        C2897o0o00o0 c2897o0o00o0 = new C2897o0o00o0(C4711oooO00.OooO0o0(interfaceC3787oOo00OOO), 1);
        c2897o0o00o0.OoooO();
        int length = this.OooO00o.length;
        OooO00o[] oooO00oArr = new OooO00o[length];
        for (int i = 0; i < length; i++) {
            InterfaceC3456oOO0 interfaceC3456oOO0 = this.OooO00o[i];
            interfaceC3456oOO0.start();
            OooO00o oooO00o = new OooO00o(c2897o0o00o0);
            oooO00o.o0000Oo(interfaceC3456oOO0.OoooOo0(oooO00o));
            C1736hE c1736hE = C1736hE.OooO00o;
            oooO00oArr[i] = oooO00o;
        }
        C2624o0O0O0Oo<T>.OooO0O0 oooO0O0 = new OooO0O0(oooO00oArr);
        for (int i2 = 0; i2 < length; i2++) {
            oooO00oArr[i2].o0000Oo0(oooO0O0);
        }
        if (c2897o0o00o0.OooOOO0()) {
            oooO0O0.OooO0Oo();
        } else {
            c2897o0o00o0.OooOOO(oooO0O0);
        }
        Object objOooOoO = c2897o0o00o0.OooOoO();
        if (objOooOoO == C4721oooO00O0.OooOO0o()) {
            C3773oOo000OO.OooO0OO(interfaceC3787oOo00OOO);
        }
        return objOooOoO;
    }
}
