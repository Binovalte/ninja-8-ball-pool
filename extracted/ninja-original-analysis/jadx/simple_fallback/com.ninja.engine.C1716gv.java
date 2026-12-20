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

        public OooO00o(C1716gv<T> r1, InterfaceC3787oOo00OOO<? super OooO00o> r2) {
            this.OooOoo0 = r1;
            super(r2);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object r2) {
            this.OooOoOO = r2;
            this.OooOoo |= Integer.MIN_VALUE;
            return this.OooOoo0.OooO00o(null, this);
        }
    }

    public C1716gv(@InterfaceC1993ka Object r1) {
        this._state = r1;
    }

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
    @Override // com.ninja.engine.InterfaceC2012kr, com.ninja.engine.InterfaceC4066oo000oO
    @InterfaceC0687Ja
    public Object OooO00o(@InterfaceC1993ka InterfaceC4070oo000oo0<? super T> r11, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r12) {
        if ((r12 instanceof OooO00o) == false) goto L7;
        OooO00o r0 = (OooO00o) r12;
        int r1 = r0.OooOoo;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.OooOoo = r1 - Integer.MIN_VALUE;
    L8:
        Object r13 = r0.OooOoOO;
        Object r2 = C4886ooooOo.OooOO0o();
        int r3 = r0.OooOoo;
        ?? r6 = 1;
        if (r3 == 0) goto L26;
        if (r3 == 1) goto L23;
        if (r3 == 2) goto L20;
        if (r3 != 3) goto L19;
        Object r14 = r0.OooOoO;
        InterfaceC4709oooO r4 = (InterfaceC4709oooO) r0.OooOoO0;
        C1840iv r7 = (C1840iv) r0.OooOo;
        InterfaceC4070oo000oo0 r8 = (InterfaceC4070oo000oo0) r0.OooOo0o;
        C1716gv<T> r9 = (C1716gv) r0.OooOo0O;
        C1301an.OooOOO(r13);     // Catch: Throwable -> L16
        r6 = r7;
        ?? r10 = r8;
    L36:
        Object r15 = r9._state;     // Catch: Throwable -> L16
        if (r4 == null) goto L39;
        C4775oooOO0oo.OooOoOO(r4);     // Catch: Throwable -> L16
    L39:
        if (r14 == null) goto L43;
        ?? r16 = r6;
        ?? r17 = r10;
        if (C4897ooooo0.OooO0oO(r14, r15) == false) goto L43;
    L50:
        boolean r18 = r16.OooO0oO();     // Catch: Throwable -> L16
        r6 = r16;
        r10 = r17;
        if (r18 == true) goto L36;
        r0.OooOo0O = r9;     // Catch: Throwable -> L16
        r0.OooOo0o = r17;     // Catch: Throwable -> L16
        r0.OooOo = r16;     // Catch: Throwable -> L16
        r0.OooOoO0 = r4;     // Catch: Throwable -> L16
        r0.OooOoO = r14;     // Catch: Throwable -> L16
        r0.OooOoo = 3;     // Catch: Throwable -> L16
        Object r19 = r16.OooO0Oo(r0);     // Catch: Throwable -> L16
        r6 = r16;
        r10 = r17;
        if (r19 != r2) goto L36;
        return r2;
    L43:
        if (r15 != C0650Ia.OooO00o) goto L45;
        Object r110 = null;
    L46:
        r0.OooOo0O = r9;     // Catch: Throwable -> L16
        r0.OooOo0o = r10;     // Catch: Throwable -> L16
        r0.OooOo = r6;     // Catch: Throwable -> L16
        r0.OooOoO0 = r4;     // Catch: Throwable -> L16
        r0.OooOoO = r15;     // Catch: Throwable -> L16
        r0.OooOoo = 2;     // Catch: Throwable -> L16
        if (r10.OooO0Oo(r110, r0) != r2) goto L49;
        return r2;
    L49:
        r14 = r15;
        r16 = r6;
        r17 = r10;
        goto L50
    L45:
        r110 = r15;
        goto L46
    L19:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L20:
        r14 = r0.OooOoO;
        r4 = (InterfaceC4709oooO) r0.OooOoO0;
        C1840iv r20 = (C1840iv) r0.OooOo;
        InterfaceC4070oo000oo0 r21 = (InterfaceC4070oo000oo0) r0.OooOo0o;
        r9 = (C1716gv) r0.OooOo0O;
        C1301an.OooOOO(r13);     // Catch: Throwable -> L16
        r16 = r20;
        r17 = r21;
        goto L50
    L23:
        C1840iv r22 = (C1840iv) r0.OooOo;
        r11 = (InterfaceC4070oo000oo0) r0.OooOo0o;
        r9 = (C1716gv) r0.OooOo0O;
        C1301an.OooOOO(r13);     // Catch: Throwable -> L16
        C1840iv r23 = r22;
    L35:
        r10 = r11;
        r4 = (InterfaceC4709oooO) r0.OooO().OooO0O0(InterfaceC4709oooO.OooOO0O);     // Catch: Throwable -> L16
        r14 = null;
        r6 = r23;
        goto L36
    L26:
        C1301an.OooOOO(r13);
        C1840iv r111 = OooO();
    L32:
        th = th;
        r9 = this;
        r6 = r111;
    L55:
        r9.OooOOO(r6);
        throw th;
    L28:
        if ((r11 instanceof Cw) == false) goto L34;
        r0.OooOo0O = this;     // Catch: Throwable -> L32
        r0.OooOo0o = r11;     // Catch: Throwable -> L32
        r0.OooOo = r111;     // Catch: Throwable -> L32
        r0.OooOoo = 1;     // Catch: Throwable -> L32
        if (((Cw) r11).OooO00o(r0) != r2) goto L34;
        return r2;
    L34:
        r9 = this;
        r23 = r111;
    L16:
        th = th;
    L7:
        r0 = new OooO00o(this, r12);
        goto L8
    }

    @Override // com.ninja.engine.InterfaceC2012kr
    @InterfaceC1993ka
    public List<T> OooO0O0() {
        return C3113o0oooOo0.OooOO0O(getValue());
    }

    @Override // com.ninja.engine.InterfaceC4264oo0Oo000
    @InterfaceC1993ka
    public InterfaceC4066oo000oO<T> OooO0OO(@InterfaceC1993ka InterfaceC3333oO0OoO r1, int r2, @InterfaceC1993ka EnumC2803o0Oo0oOo r3) {
        return C1784hv.OooO0Oo(this, r1, r2, r3);
    }

    @Override // com.ninja.engine.B8, com.ninja.engine.InterfaceC4070oo000oo0
    @InterfaceC0687Ja
    public Object OooO0Oo(T r1, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r2) {
        setValue(r1);
        return C1736hE.OooO00o;
    }

    @Override // com.ninja.engine.C8
    public boolean OooO0oO(T r1, T r2) {
        if (r1 != null) goto L4;
        r1 = (T) C0650Ia.OooO00o;
    L4:
        if (r2 != null) goto L7;
        r2 = (T) C0650Ia.OooO00o;
    L7:
        return OooOo0(r1, r2);
    }

    @Override // com.ninja.engine.B8
    public void OooO0oo() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    @Override // com.ninja.engine.AbstractC0894Oooo
    public /* bridge */ /* synthetic */ AbstractC0913OoooO0 OooOO0() {
        return OooOOo();
    }

    @Override // com.ninja.engine.AbstractC0894Oooo
    public /* bridge */ /* synthetic */ AbstractC0913OoooO0[] OooOO0O(int r1) {
        return OooOOoo(r1);
    }

    @Override // com.ninja.engine.B8
    public boolean OooOO0o(T r1) {
        setValue(r1);
        return true;
    }

    @InterfaceC1993ka
    public C1840iv OooOOo() {
        return new C1840iv();
    }

    @InterfaceC1993ka
    public C1840iv[] OooOOoo(int r1) {
        return new C1840iv[r1];
    }

    public final boolean OooOo0(Object r7, Object r8) {
        OooOOOo();
        monitor-enter(this);
        Object r0 = this._state;     // Catch: Throwable -> L10
        if (r7 == null) goto L14;
        if (C4897ooooo0.OooO0oO(r0, r7) == true) goto L14;
        monitor-exit(this);
        return false;
    L14:
        if (C4897ooooo0.OooO0oO(r0, r8) == false) goto L17;
        monitor-exit(this);
        return true;
    L17:
        this._state = r8;     // Catch: Throwable -> L10
        int r9 = this.OooOo0o;     // Catch: Throwable -> L10
        if ((r9 & 1) != 0) goto L43;
        int r10 = r9 + 1;     // Catch: Throwable -> L10
        this.OooOo0o = r10;     // Catch: Throwable -> L10
        C1840iv[] r11 = OooOOOo();     // Catch: Throwable -> L10
        C1736hE r2 = C1736hE.OooO00o;     // Catch: Throwable -> L10
        monitor-exit(this);
    L21:
        C1840iv[] r12 = r11;
        if (r12 == null) goto L29;
        int r3 = r12.length;
        int r4 = 0;
    L24:
        if (r4 >= r3) goto L29;
        C1840iv r5 = r12[r4];
        if (r5 == null) goto L28;
        r5.OooO0o();
    L28:
        r4 = r4 + 1;
    L29:
        monitor-enter(this);
        int r13 = this.OooOo0o;     // Catch: Throwable -> L35
        if (r13 == r10) goto L32;
        C1840iv[] r14 = OooOOOo();     // Catch: Throwable -> L35
        C1736hE r6 = C1736hE.OooO00o;     // Catch: Throwable -> L35
        monitor-exit(this);
        r11 = r14;
        r10 = r13;
        goto L21
    L32:
        this.OooOo0o = r10 + 1;     // Catch: Throwable -> L35
        monitor-exit(this);
        return true;
    L35:
        th = move-exception;
        throw th;
    L43:
        this.OooOo0o = r9 + 2;     // Catch: Throwable -> L10
        monitor-exit(this);
        return true;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.ninja.engine.C8, com.ninja.engine.InterfaceC1644fv
    public T getValue() {
        C1514dx r0 = C0650Ia.OooO00o;
        T r1 = (T) this._state;
        if (r1 != r0) goto L6;
        return null;
    L6:
        return r1;
    }

    @Override // com.ninja.engine.C8
    public void setValue(T r2) {
        if (r2 != null) goto L4;
        r2 = (T) C0650Ia.OooO00o;
    L4:
        OooOo0(null, r2);
    }

    public static /* synthetic */ void OooOo00() {
    }
}
