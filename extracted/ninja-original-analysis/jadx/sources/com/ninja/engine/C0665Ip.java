package com.ninja.engine;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: com.ninja.engine.Ip, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC5299ui
public final class C0665Ip<R> extends OOo implements InterfaceC0634Hp<R>, InterfaceC0787Mp<R>, InterfaceC3787oOo00OOO<R>, InterfaceC3365oO0o0O {

    @InterfaceC1993ka
    public final InterfaceC3787oOo00OOO<R> OooOo0O;
    public static final /* synthetic */ AtomicReferenceFieldUpdater OooOo0o = AtomicReferenceFieldUpdater.newUpdater(C0665Ip.class, Object.class, "_state");
    public static final /* synthetic */ AtomicReferenceFieldUpdater OooOo = AtomicReferenceFieldUpdater.newUpdater(C0665Ip.class, Object.class, "_result");

    @InterfaceC1993ka
    volatile /* synthetic */ Object _state = C0934Op.OooO0o();

    @InterfaceC1993ka
    private volatile /* synthetic */ Object _result = C0934Op.OooO0OO;

    @InterfaceC1993ka
    private volatile /* synthetic */ Object _parentHandle = null;

    /* JADX INFO: renamed from: com.ninja.engine.Ip$OooO00o */
    public static final class OooO00o extends AbstractC2614o0O00OoO<Object> {

        @InterfaceC1993ka
        @InterfaceC4816oooOoo0
        public final C0665Ip<?> OooO0O0;

        @InterfaceC1993ka
        @InterfaceC4816oooOoo0
        public final AbstractC2611o0O00OO OooO0OO;
        public final long OooO0Oo = C0934Op.OooO0o0.OooO00o();

        public OooO00o(@InterfaceC1993ka C0665Ip<?> c0665Ip, @InterfaceC1993ka AbstractC2611o0O00OO abstractC2611o0O00OO) {
            this.OooO0O0 = c0665Ip;
            this.OooO0OO = abstractC2611o0O00OO;
            abstractC2611o0O00OO.OooO0Oo(this);
        }

        @Override // com.ninja.engine.AbstractC2614o0O00OoO
        @InterfaceC0687Ja
        public Object OooO(@InterfaceC0687Ja Object obj) {
            Object objOooOO0O;
            if (obj == null && (objOooOO0O = OooOO0O()) != null) {
                return objOooOO0O;
            }
            try {
                return this.OooO0OO.OooO0OO(this);
            } catch (Throwable th) {
                if (obj == null) {
                    OooOO0o();
                }
                throw th;
            }
        }

        @Override // com.ninja.engine.AbstractC2614o0O00OoO
        public void OooO0Oo(@InterfaceC0687Ja Object obj, @InterfaceC0687Ja Object obj2) {
            OooOO0(obj2);
            this.OooO0OO.OooO00o(this, obj2);
        }

        @Override // com.ninja.engine.AbstractC2614o0O00OoO
        public long OooO0oO() {
            return this.OooO0Oo;
        }

        public final void OooOO0(Object obj) {
            boolean z = obj == null;
            if (C0902Oooo0o.OooO00o(C0665Ip.OooOo0o, this.OooO0O0, this, z ? null : C0934Op.OooO0o()) && z) {
                this.OooO0O0.o0000Oo0();
            }
        }

        public final Object OooOO0O() {
            C0665Ip<?> c0665Ip = this.OooO0O0;
            while (true) {
                Object obj = c0665Ip._state;
                if (obj == this) {
                    return null;
                }
                if (obj instanceof AbstractC1995kc) {
                    ((AbstractC1995kc) obj).OooO0OO(this.OooO0O0);
                } else {
                    if (obj != C0934Op.OooO0o()) {
                        return C0934Op.OooO0Oo();
                    }
                    if (C0902Oooo0o.OooO00o(C0665Ip.OooOo0o, this.OooO0O0, C0934Op.OooO0o(), this)) {
                        return null;
                    }
                }
            }
        }

        public final void OooOO0o() {
            C0902Oooo0o.OooO00o(C0665Ip.OooOo0o, this.OooO0O0, this, C0934Op.OooO0o());
        }

        @Override // com.ninja.engine.AbstractC1995kc
        @InterfaceC1993ka
        public String toString() {
            return "AtomicSelectOp(sequence=" + OooO0oO() + ')';
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Ip$OooO0O0 */
    public static final class OooO0O0 extends OoO00 {

        @InterfaceC1993ka
        @InterfaceC4816oooOoo0
        public final oOOO0OO0 OooOo0O;

        public OooO0O0(@InterfaceC1993ka oOOO0OO0 oooo0oo0) {
            this.OooOo0O = oooo0oo0;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Ip$OooO0OO */
    public static final class OooO0OO extends AbstractC1995kc {

        @InterfaceC1993ka
        @InterfaceC4816oooOoo0
        public final OoO00.C0856OooO0Oo OooO00o;

        public OooO0OO(@InterfaceC1993ka OoO00.C0856OooO0Oo c0856OooO0Oo) {
            this.OooO00o = c0856OooO0Oo;
        }

        @Override // com.ninja.engine.AbstractC1995kc
        @InterfaceC1993ka
        public AbstractC2614o0O00OoO<?> OooO00o() {
            return this.OooO00o.OooO00o();
        }

        @Override // com.ninja.engine.AbstractC1995kc
        @InterfaceC0687Ja
        public Object OooO0OO(@InterfaceC0687Ja Object obj) {
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.selects.SelectBuilderImpl<*>");
            }
            C0665Ip c0665Ip = (C0665Ip) obj;
            this.OooO00o.OooO0Oo();
            Object objOooO0o0 = this.OooO00o.OooO00o().OooO0o0(null);
            C0902Oooo0o.OooO00o(C0665Ip.OooOo0o, c0665Ip, this, objOooO0o0 == null ? this.OooO00o.OooO0OO : C0934Op.OooO0o());
            return objOooO0o0;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Ip$OooO0Oo, reason: case insensitive filesystem */
    public final class C0666OooO0Oo extends AbstractC4762oooOO00 {
        public C0666OooO0Oo() {
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ C1736hE OooOoO(Throwable th) {
            o0000O(th);
            return C1736hE.OooO00o;
        }

        @Override // com.ninja.engine.AbstractC3202oO00OOo0
        public void o0000O(@InterfaceC0687Ja Throwable th) {
            if (C0665Ip.this.OooOooo()) {
                C0665Ip.this.OooooO0(o0000OO0().OoooO0O());
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Ip$OooO0o0, reason: case insensitive filesystem */
    public static final class RunnableC0667OooO0o0 implements Runnable {
        public final /* synthetic */ InterfaceC4234oo0OO00 OooOo00;

        public RunnableC0667OooO0o0(InterfaceC4234oo0OO00 interfaceC4234oo0OO00) {
            this.OooOo00 = interfaceC4234oo0OO00;
        }

        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            if (C0665Ip.this.OooOooo()) {
                C2902o0o00oOO.OooO0Oo(this.OooOo00, C0665Ip.this.Oooo());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0665Ip(@InterfaceC1993ka InterfaceC3787oOo00OOO<? super R> interfaceC3787oOo00OOO) {
        this.OooOo0O = interfaceC3787oOo00OOO;
    }

    private final void OoooO() {
        InterfaceC4709oooO interfaceC4709oooO = (InterfaceC4709oooO) OooO().OooO0O0(InterfaceC4709oooO.OooOO0O);
        if (interfaceC4709oooO == null) {
            return;
        }
        oOOO0OO0 oooo0oo0OooO0o = InterfaceC4709oooO.OooO00o.OooO0o(interfaceC4709oooO, true, false, new C0666OooO0Oo(), 2, null);
        o0000o0o(oooo0oo0OooO0o);
        if (Oooo0O0()) {
            oooo0oo0OooO0o.OooO0Oo();
        }
    }

    @Override // com.ninja.engine.InterfaceC3787oOo00OOO
    @InterfaceC1993ka
    public InterfaceC3333oO0OoO OooO() {
        return this.OooOo0O.OooO();
    }

    @Override // com.ninja.engine.InterfaceC0634Hp
    public void OooO0oO(@InterfaceC1993ka InterfaceC0702Jp interfaceC0702Jp, @InterfaceC1993ka InterfaceC4234oo0OO00<? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4234oo0OO00) {
        interfaceC0702Jp.Oooo000(this, interfaceC4234oo0OO00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ninja.engine.InterfaceC0634Hp
    public <Q> void OooO0oo(@InterfaceC1993ka InterfaceC0727Kp<? extends Q> interfaceC0727Kp, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Q, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4244oo0OO0oo) {
        interfaceC0727Kp.OooOooo(this, interfaceC4244oo0OO0oo);
    }

    @Override // com.ninja.engine.InterfaceC0787Mp
    @InterfaceC0687Ja
    public Object OooOO0o(@InterfaceC1993ka AbstractC2611o0O00OO abstractC2611o0O00OO) {
        return new OooO00o(this, abstractC2611o0O00OO).OooO0OO(null);
    }

    @Override // com.ninja.engine.InterfaceC3365oO0o0O
    @InterfaceC0687Ja
    public InterfaceC3365oO0o0O OooOo00() {
        InterfaceC3787oOo00OOO<R> interfaceC3787oOo00OOO = this.OooOo0O;
        if (interfaceC3787oOo00OOO instanceof InterfaceC3365oO0o0O) {
            return (InterfaceC3365oO0o0O) interfaceC3787oOo00OOO;
        }
        return null;
    }

    @Override // com.ninja.engine.InterfaceC3787oOo00OOO
    public void OooOo0O(@InterfaceC1993ka Object obj) {
        InterfaceC3787oOo00OOO<R> interfaceC3787oOo00OOO;
        while (true) {
            Object obj2 = this._result;
            if (obj2 == C0934Op.OooO0OO) {
                if (C0902Oooo0o.OooO00o(OooOo, this, C0934Op.OooO0OO, C3204oO00OOoo.OooO0Oo(obj, null, 1, null))) {
                    return;
                }
            } else {
                if (obj2 != C4721oooO00O0.OooOO0o()) {
                    throw new IllegalStateException("Already resumed");
                }
                if (C0902Oooo0o.OooO00o(OooOo, this, C4721oooO00O0.OooOO0o(), C0934Op.OooO0Oo)) {
                    if (C1241Zm.OooO(obj)) {
                        interfaceC3787oOo00OOO = this.OooOo0O;
                        Throwable thOooO0o0 = C1241Zm.OooO0o0(obj);
                        C4897ooooo0.OooOOO0(thOooO0o0);
                        C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
                        obj = C1241Zm.OooO0O0(C1301an.OooO00o(thOooO0o0));
                    } else {
                        interfaceC3787oOo00OOO = this.OooOo0O;
                    }
                    interfaceC3787oOo00OOO.OooOo0O(obj);
                    return;
                }
            }
        }
    }

    @Override // com.ninja.engine.InterfaceC0787Mp
    public void OooOoOO(@InterfaceC1993ka oOOO0OO0 oooo0oo0) {
        OooO0O0 oooO0O0 = new OooO0O0(oooo0oo0);
        if (!Oooo0O0()) {
            o0ooOoO(oooO0O0);
            if (!Oooo0O0()) {
                return;
            }
        }
        oooo0oo0.OooO0Oo();
    }

    @Override // com.ninja.engine.InterfaceC0787Mp
    public boolean OooOooo() {
        Object objO00ooo = o00ooo(null);
        if (objO00ooo == C2899o0o00o0O.OooO0Oo) {
            return true;
        }
        if (objO00ooo == null) {
            return false;
        }
        throw new IllegalStateException(("Unexpected trySelectIdempotent result " + objO00ooo).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ninja.engine.InterfaceC0634Hp
    public <P, Q> void Oooo00O(@InterfaceC1993ka InterfaceC0758Lp<? super P, ? extends Q> interfaceC0758Lp, P p, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Q, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4244oo0OO0oo) {
        interfaceC0758Lp.OooOo(this, p, interfaceC4244oo0OO0oo);
    }

    @Override // com.ninja.engine.InterfaceC0787Mp
    public boolean Oooo0O0() {
        while (true) {
            Object obj = this._state;
            if (obj == C0934Op.OooO0o()) {
                return false;
            }
            if (!(obj instanceof AbstractC1995kc)) {
                return true;
            }
            ((AbstractC1995kc) obj).OooO0OO(this);
        }
    }

    @Override // com.ninja.engine.InterfaceC3365oO0o0O
    @InterfaceC0687Ja
    public StackTraceElement Oooo0OO() {
        return null;
    }

    @Override // com.ninja.engine.InterfaceC0634Hp
    public <P, Q> void Oooo0oo(@InterfaceC1993ka InterfaceC0758Lp<? super P, ? extends Q> interfaceC0758Lp, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Q, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4244oo0OO0oo) {
        InterfaceC0634Hp.OooO00o.OooO00o(this, interfaceC0758Lp, interfaceC4244oo0OO0oo);
    }

    @Override // com.ninja.engine.InterfaceC0787Mp
    public void OooooO0(@InterfaceC1993ka Throwable th) {
        while (true) {
            Object obj = this._result;
            if (obj == C0934Op.OooO0OO) {
                if (C0902Oooo0o.OooO00o(OooOo, this, C0934Op.OooO0OO, new C3790oOo00Oo0(th, false, 2, null))) {
                    return;
                }
            } else {
                if (obj != C4721oooO00O0.OooOO0o()) {
                    throw new IllegalStateException("Already resumed");
                }
                if (C0902Oooo0o.OooO00o(OooOo, this, C4721oooO00O0.OooOO0o(), C0934Op.OooO0Oo)) {
                    InterfaceC3787oOo00OOO interfaceC3787oOo00OOOOooO0o0 = C4711oooO00.OooO0o0(this.OooOo0O);
                    C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
                    interfaceC3787oOo00OOOOooO0o0.OooOo0O(C1241Zm.OooO0O0(C1301an.OooO00o(th)));
                    return;
                }
            }
        }
    }

    @Override // com.ninja.engine.InterfaceC0634Hp
    public void OooooOo(long j, @InterfaceC1993ka InterfaceC4234oo0OO00<? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4234oo0OO00) {
        if (j > 0) {
            OooOoOO(C3492oOO0O00o.OooO0Oo(OooO()).oo0o0Oo(j, new RunnableC0667OooO0o0(interfaceC4234oo0OO00), OooO()));
        } else if (OooOooo()) {
            C1464dE.OooO0OO(interfaceC4234oo0OO00, Oooo());
        }
    }

    public final void o0000Oo(InterfaceC4236oo0OO00o<? extends Object> interfaceC4236oo0OO00o, InterfaceC4236oo0OO00o<C1736hE> interfaceC4236oo0OO00o2) {
        while (true) {
            Object obj = this._result;
            if (obj == C0934Op.OooO0OO) {
                if (C0902Oooo0o.OooO00o(OooOo, this, C0934Op.OooO0OO, interfaceC4236oo0OO00o.OooOO0O())) {
                    return;
                }
            } else {
                if (obj != C4721oooO00O0.OooOO0o()) {
                    throw new IllegalStateException("Already resumed");
                }
                if (C0902Oooo0o.OooO00o(OooOo, this, C4721oooO00O0.OooOO0o(), C0934Op.OooO0Oo)) {
                    interfaceC4236oo0OO00o2.OooOO0O();
                    return;
                }
            }
        }
    }

    public final void o0000Oo0() {
        oOOO0OO0 oooo0oo0O0000OoO = o0000OoO();
        if (oooo0oo0O0000OoO != null) {
            oooo0oo0O0000OoO.OooO0Oo();
        }
        for (OoO00 ooO00O00000O = (OoO00) o00000O0(); !C4897ooooo0.OooO0oO(ooO00O00000O, this); ooO00O00000O = ooO00O00000O.o00000O()) {
            if (ooO00O00000O instanceof OooO0O0) {
                ((OooO0O0) ooO00O00000O).OooOo0O.OooO0Oo();
            }
        }
    }

    public final oOOO0OO0 o0000OoO() {
        return (oOOO0OO0) this._parentHandle;
    }

    @InterfaceC0687Ja
    @InterfaceC5299ui
    public final Object o0000o0() {
        if (!Oooo0O0()) {
            OoooO();
        }
        Object obj = this._result;
        if (obj == C0934Op.OooO0OO) {
            if (C0902Oooo0o.OooO00o(OooOo, this, C0934Op.OooO0OO, C4721oooO00O0.OooOO0o())) {
                return C4721oooO00O0.OooOO0o();
            }
            obj = this._result;
        }
        if (obj == C0934Op.OooO0Oo) {
            throw new IllegalStateException("Already resumed");
        }
        if (obj instanceof C3790oOo00Oo0) {
            throw ((C3790oOo00Oo0) obj).OooO00o;
        }
        return obj;
    }

    @InterfaceC5299ui
    public final void o0000o0O(@InterfaceC1993ka Throwable th) {
        if (OooOooo()) {
            C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
            OooOo0O(C1241Zm.OooO0O0(C1301an.OooO00o(th)));
        } else {
            if (th instanceof CancellationException) {
                return;
            }
            Object objO0000o0 = o0000o0();
            if ((objO0000o0 instanceof C3790oOo00Oo0) && ((C3790oOo00Oo0) objO0000o0).OooO00o == th) {
                return;
            }
            C3361oO0o0000.OooO0O0(OooO(), th);
        }
    }

    public final void o0000o0o(oOOO0OO0 oooo0oo0) {
        this._parentHandle = oooo0oo0;
    }

    @Override // com.ninja.engine.InterfaceC0787Mp
    @InterfaceC0687Ja
    public Object o00ooo(@InterfaceC0687Ja OoO00.C0856OooO0Oo c0856OooO0Oo) {
        while (true) {
            Object obj = this._state;
            if (obj == C0934Op.OooO0o()) {
                if (c0856OooO0Oo != null) {
                    OooO0OO oooO0OO = new OooO0OO(c0856OooO0Oo);
                    if (C0902Oooo0o.OooO00o(OooOo0o, this, C0934Op.OooO0o(), oooO0OO)) {
                        Object objOooO0OO = oooO0OO.OooO0OO(this);
                        if (objOooO0OO == null) {
                            break;
                        }
                        return objOooO0OO;
                    }
                } else if (C0902Oooo0o.OooO00o(OooOo0o, this, C0934Op.OooO0o(), null)) {
                    break;
                }
            } else {
                if (!(obj instanceof AbstractC1995kc)) {
                    if (c0856OooO0Oo != null && obj == c0856OooO0Oo.OooO0OO) {
                        return C2899o0o00o0O.OooO0Oo;
                    }
                    return null;
                }
                if (c0856OooO0Oo != null) {
                    AbstractC2614o0O00OoO<?> abstractC2614o0O00OoOOooO00o = c0856OooO0Oo.OooO00o();
                    if ((abstractC2614o0O00OoOOooO00o instanceof OooO00o) && ((OooO00o) abstractC2614o0O00OoOOooO00o).OooO0O0 == this) {
                        throw new IllegalStateException("Cannot use matching select clauses on the same object".toString());
                    }
                    if (abstractC2614o0O00OoOOooO00o.OooO0O0((AbstractC1995kc) obj)) {
                        return C2954o0oO0Ooo.OooO0O0;
                    }
                }
                ((AbstractC1995kc) obj).OooO0OO(this);
            }
        }
        o0000Oo0();
        return C2899o0o00o0O.OooO0Oo;
    }

    @Override // com.ninja.engine.OoO00
    @InterfaceC1993ka
    public String toString() {
        return "SelectInstance(state=" + this._state + ", result=" + this._result + ')';
    }

    @Override // com.ninja.engine.InterfaceC0787Mp
    @InterfaceC1993ka
    public InterfaceC3787oOo00OOO<R> Oooo() {
        return this;
    }
}
