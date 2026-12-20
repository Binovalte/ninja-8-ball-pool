package com.ninja.engine;

import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.gv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1716gv<T> extends AbstractC0894Oooo<C1840iv> implements C8<T>, InterfaceC2901o0o00oO0<T>, InterfaceC4264oo0Oo000<T> {
    public int OooOo0o;

    @InterfaceC1993ka
    private volatile /* synthetic */ Object _state;

    /* JADX INFO: renamed from: com.ninja.engine.gv$OooO00o */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.flow.StateFlowImpl", f = "StateFlow.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2}, l = {386, 398, InterfaceC1967kC.OooO0OO.OooO0Oo}, m = "collect", n = {"this", "collector", "slot", "this", "collector", "slot", "collectorJob", "newState", "this", "collector", "slot", "collectorJob", "oldState"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4"})
    public static final class OooO00o extends AbstractC3293oO0O0ooO {
        public Object OooOo;
        public Object OooOo0O;
        public Object OooOo0o;
        public Object OooOoO;
        public Object OooOoO0;
        public /* synthetic */ Object OooOoOO;
        public int OooOoo;
        public final /* synthetic */ C1716gv<T> OooOoo0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(C1716gv<T> c1716gv, InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
            this.OooOoo0 = c1716gv;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOoOO = obj;
            this.OooOoo |= Integer.MIN_VALUE;
            return this.OooOoo0.OooO00o(null, this);
        }
    }

    public C1716gv(@InterfaceC1993ka Object obj) {
        this._state = obj;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00af A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:14:0x003e, B:36:0x00ab, B:38:0x00af, B:40:0x00b4, B:50:0x00d5, B:52:0x00db, B:42:0x00ba, B:46:0x00c1, B:21:0x0060, B:24:0x0073, B:35:0x009c), top: B:57:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00b4 A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:14:0x003e, B:36:0x00ab, B:38:0x00af, B:40:0x00b4, B:50:0x00d5, B:52:0x00db, B:42:0x00ba, B:46:0x00c1, B:21:0x0060, B:24:0x0073, B:35:0x009c), top: B:57:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00ba A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:14:0x003e, B:36:0x00ab, B:38:0x00af, B:40:0x00b4, B:50:0x00d5, B:52:0x00db, B:42:0x00ba, B:46:0x00c1, B:21:0x0060, B:24:0x0073, B:35:0x009c), top: B:57:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00be  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00db A[Catch: all -> 0x0043, TRY_LEAVE, TryCatch #0 {all -> 0x0043, blocks: (B:14:0x003e, B:36:0x00ab, B:38:0x00af, B:40:0x00b4, B:50:0x00d5, B:52:0x00db, B:42:0x00ba, B:46:0x00c1, B:21:0x0060, B:24:0x0073, B:35:0x009c), top: B:57:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00ed A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2, types: [com.ninja.engine.OoooO0] */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v6, types: [com.ninja.engine.iv, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v2, types: [com.ninja.engine.oo000oo0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x00d9 -> B:36:0x00ab). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x00eb -> B:36:0x00ab). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0026
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.ninja.engine.InterfaceC2012kr, com.ninja.engine.InterfaceC4066oo000oO
    @com.ninja.engine.InterfaceC0687Ja
    public java.lang.Object OooO00o(@com.ninja.engine.InterfaceC1993ka com.ninja.engine.InterfaceC4070oo000oo0<? super T> r11, @com.ninja.engine.InterfaceC1993ka com.ninja.engine.InterfaceC3787oOo00OOO<?> r12) {
        /*
            Method dump skipped, instruction units count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C1716gv.OooO00o(com.ninja.engine.oo000oo0, com.ninja.engine.oOo00OOO):java.lang.Object");
    }

    @Override // com.ninja.engine.InterfaceC2012kr
    @InterfaceC1993ka
    public List<T> OooO0O0() {
        return C3112o0oooOo.OooOO0O(getValue());
    }

    @Override // com.ninja.engine.InterfaceC4264oo0Oo000
    @InterfaceC1993ka
    public InterfaceC4066oo000oO<T> OooO0OO(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, int i, @InterfaceC1993ka EnumC2803o0Oo0oOo enumC2803o0Oo0oOo) {
        return C1784hv.OooO0Oo(this, interfaceC3333oO0OoO, i, enumC2803o0Oo0oOo);
    }

    @Override // com.ninja.engine.B8, com.ninja.engine.InterfaceC4070oo000oo0
    @InterfaceC0687Ja
    public Object OooO0Oo(T t, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        setValue(t);
        return C1736hE.OooO00o;
    }

    @Override // com.ninja.engine.C8
    public boolean OooO0oO(T t, T t2) {
        if (t == null) {
            t = (T) C0650Ia.OooO00o;
        }
        if (t2 == null) {
            t2 = (T) C0650Ia.OooO00o;
        }
        return OooOo0(t, t2);
    }

    @Override // com.ninja.engine.B8
    public void OooO0oo() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    @Override // com.ninja.engine.B8
    public boolean OooOO0o(T t) {
        setValue(t);
        return true;
    }

    @Override // com.ninja.engine.AbstractC0894Oooo
    @InterfaceC1993ka
    /* JADX INFO: renamed from: OooOOo, reason: merged with bridge method [inline-methods] */
    public C1840iv OooOO0() {
        return new C1840iv();
    }

    @Override // com.ninja.engine.AbstractC0894Oooo
    @InterfaceC1993ka
    /* JADX INFO: renamed from: OooOOoo, reason: merged with bridge method [inline-methods] */
    public C1840iv[] OooOO0O(int i) {
        return new C1840iv[i];
    }

    public final boolean OooOo0(Object obj, Object obj2) {
        int i;
        C1840iv[] c1840ivArrOooOOOo;
        OooOOOo();
        synchronized (this) {
            Object obj3 = this._state;
            if (obj != null && !C4897ooooo0.OooO0oO(obj3, obj)) {
                return false;
            }
            if (C4897ooooo0.OooO0oO(obj3, obj2)) {
                return true;
            }
            this._state = obj2;
            int i2 = this.OooOo0o;
            if ((i2 & 1) != 0) {
                this.OooOo0o = i2 + 2;
                return true;
            }
            int i3 = i2 + 1;
            this.OooOo0o = i3;
            C1840iv[] c1840ivArrOooOOOo2 = OooOOOo();
            C1736hE c1736hE = C1736hE.OooO00o;
            while (true) {
                C1840iv[] c1840ivArr = c1840ivArrOooOOOo2;
                if (c1840ivArr != null) {
                    for (C1840iv c1840iv : c1840ivArr) {
                        if (c1840iv != null) {
                            c1840iv.OooO0o();
                        }
                    }
                }
                synchronized (this) {
                    i = this.OooOo0o;
                    if (i == i3) {
                        this.OooOo0o = i3 + 1;
                        return true;
                    }
                    c1840ivArrOooOOOo = OooOOOo();
                    C1736hE c1736hE2 = C1736hE.OooO00o;
                }
                c1840ivArrOooOOOo2 = c1840ivArrOooOOOo;
                i3 = i;
            }
        }
    }

    @Override // com.ninja.engine.C8, com.ninja.engine.InterfaceC1644fv
    public T getValue() {
        C1514dx c1514dx = C0650Ia.OooO00o;
        T t = (T) this._state;
        if (t == c1514dx) {
            return null;
        }
        return t;
    }

    @Override // com.ninja.engine.C8
    public void setValue(T t) {
        if (t == null) {
            t = (T) C0650Ia.OooO00o;
        }
        OooOo0(null, t);
    }

    public static /* synthetic */ void OooOo00() {
    }
}
