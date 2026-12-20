package com.ninja.engine;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public final class E8 implements D8, InterfaceC0758Lp<Object, D8> {
    public static final /* synthetic */ AtomicReferenceFieldUpdater OooOOoo = AtomicReferenceFieldUpdater.newUpdater(E8.class, Object.class, "_state");

    @InterfaceC1993ka
    volatile /* synthetic */ Object _state;

    public final class OooO00o extends OooO0OO {

        @InterfaceC1993ka
        public final InterfaceC2898o0o00o00<C1736hE> OooOoO0;

        /* JADX INFO: renamed from: com.ninja.engine.E8$OooO00o$OooO00o, reason: collision with other inner class name */
        public static final class C0065OooO00o extends O000OO0O implements InterfaceC4234oo0OO00<Throwable, C1736hE> {
            public final /* synthetic */ OooO00o OooOo0;
            public final /* synthetic */ E8 OooOo00;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0065OooO00o(E8 e8, OooO00o oooO00o) {
                super(1);
                this.OooOo00 = e8;
                this.OooOo0 = oooO00o;
            }

            public final void OooO0OO(@InterfaceC1993ka Throwable th) {
                this.OooOo00.OooO0Oo(this.OooOo0.OooOo0O);
            }

            @Override // com.ninja.engine.InterfaceC4234oo0OO00
            public /* bridge */ /* synthetic */ C1736hE OooOoO(Throwable th) {
                OooO0OO(th);
                return C1736hE.OooO00o;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public OooO00o(@InterfaceC1993ka Object obj, InterfaceC2898o0o00o00<? super C1736hE> interfaceC2898o0o00o00) {
            super(obj);
            this.OooOoO0 = interfaceC2898o0o00o00;
        }

        @Override // com.ninja.engine.E8.OooO0OO
        public void o0000O() {
            this.OooOoO0.o00oO0O(C2899o0o00o0O.OooO0Oo);
        }

        @Override // com.ninja.engine.E8.OooO0OO
        public boolean o0000OO() {
            return o0000OO0() && this.OooOoO0.Oooo0(C1736hE.OooO00o, null, new C0065OooO00o(E8.this, this)) != null;
        }

        @Override // com.ninja.engine.OoO00
        @InterfaceC1993ka
        public String toString() {
            return "LockCont[" + this.OooOo0O + ", " + this.OooOoO0 + "] for " + E8.this;
        }
    }

    public final class OooO0O0<R> extends OooO0OO {

        @InterfaceC1993ka
        @InterfaceC4816oooOoo0
        public final InterfaceC4244oo0OO0oo<D8, InterfaceC3787oOo00OOO<? super R>, Object> OooOoO;

        @InterfaceC1993ka
        @InterfaceC4816oooOoo0
        public final InterfaceC0787Mp<R> OooOoO0;

        public static final class OooO00o extends O000OO0O implements InterfaceC4234oo0OO00<Throwable, C1736hE> {
            public final /* synthetic */ OooO0O0<R> OooOo0;
            public final /* synthetic */ E8 OooOo00;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OooO00o(E8 e8, OooO0O0<R> oooO0O0) {
                super(1);
                this.OooOo00 = e8;
                this.OooOo0 = oooO0O0;
            }

            public final void OooO0OO(@InterfaceC1993ka Throwable th) {
                this.OooOo00.OooO0Oo(this.OooOo0.OooOo0O);
            }

            @Override // com.ninja.engine.InterfaceC4234oo0OO00
            public /* bridge */ /* synthetic */ C1736hE OooOoO(Throwable th) {
                OooO0OO(th);
                return C1736hE.OooO00o;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public OooO0O0(@InterfaceC1993ka Object obj, @InterfaceC1993ka InterfaceC0787Mp<? super R> interfaceC0787Mp, InterfaceC4244oo0OO0oo<? super D8, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4244oo0OO0oo) {
            super(obj);
            this.OooOoO0 = interfaceC0787Mp;
            this.OooOoO = interfaceC4244oo0OO0oo;
        }

        @Override // com.ninja.engine.E8.OooO0OO
        public void o0000O() throws Throwable {
            C2902o0o00oOO.OooO0o0(this.OooOoO, E8.this, this.OooOoO0.Oooo(), new OooO00o(E8.this, this));
        }

        @Override // com.ninja.engine.E8.OooO0OO
        public boolean o0000OO() {
            return o0000OO0() && this.OooOoO0.OooOooo();
        }

        @Override // com.ninja.engine.OoO00
        @InterfaceC1993ka
        public String toString() {
            return "LockSelect[" + this.OooOo0O + ", " + this.OooOoO0 + "] for " + E8.this;
        }
    }

    public abstract class OooO0OO extends OoO00 implements oOOO0OO0 {
        public static final /* synthetic */ AtomicIntegerFieldUpdater OooOo = AtomicIntegerFieldUpdater.newUpdater(OooO0OO.class, "isTaken");

        @InterfaceC0687Ja
        @InterfaceC4816oooOoo0
        public final Object OooOo0O;

        @InterfaceC1993ka
        private volatile /* synthetic */ int isTaken = 0;

        public OooO0OO(Object obj) {
            this.OooOo0O = obj;
        }

        @Override // com.ninja.engine.oOOO0OO0
        public final void OooO0Oo() {
            o0000();
        }

        public abstract void o0000O();

        public abstract boolean o0000OO();

        public final boolean o0000OO0() {
            return OooOo.compareAndSet(this, 0, 1);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.E8$OooO0Oo, reason: case insensitive filesystem */
    public static final class C0535OooO0Oo extends OOo {

        @InterfaceC1993ka
        @InterfaceC4816oooOoo0
        public volatile Object owner;

        public C0535OooO0Oo(@InterfaceC1993ka Object obj) {
            this.owner = obj;
        }

        @Override // com.ninja.engine.OoO00
        @InterfaceC1993ka
        public String toString() {
            return "LockedQueue[" + this.owner + ']';
        }
    }

    public static final class OooO0o extends AbstractC2614o0O00OoO<E8> {

        @InterfaceC1993ka
        @InterfaceC4816oooOoo0
        public final C0535OooO0Oo OooO0O0;

        public OooO0o(@InterfaceC1993ka C0535OooO0Oo c0535OooO0Oo) {
            this.OooO0O0 = c0535OooO0Oo;
        }

        @Override // com.ninja.engine.AbstractC2614o0O00OoO
        /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
        public void OooO0Oo(@InterfaceC1993ka E8 e8, @InterfaceC0687Ja Object obj) {
            C0902Oooo0o.OooO00o(E8.OooOOoo, e8, this, obj == null ? F8.OooO0o : this.OooO0O0);
        }

        @Override // com.ninja.engine.AbstractC2614o0O00OoO
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
        public Object OooO(@InterfaceC1993ka E8 e8) {
            if (this.OooO0O0.o0000OO0()) {
                return null;
            }
            return F8.OooO0O0;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.E8$OooO0o0, reason: case insensitive filesystem */
    public static final class C0536OooO0o0 extends AbstractC2611o0O00OO {

        @InterfaceC1993ka
        @InterfaceC4816oooOoo0
        public final E8 OooO0O0;

        @InterfaceC0687Ja
        @InterfaceC4816oooOoo0
        public final Object OooO0OO;

        /* JADX INFO: renamed from: com.ninja.engine.E8$OooO0o0$OooO00o */
        public final class OooO00o extends AbstractC1995kc {

            @InterfaceC1993ka
            public final AbstractC2614o0O00OoO<?> OooO00o;

            public OooO00o(AbstractC2614o0O00OoO<?> abstractC2614o0O00OoO) {
                this.OooO00o = abstractC2614o0O00OoO;
            }

            @Override // com.ninja.engine.AbstractC1995kc
            @InterfaceC1993ka
            public AbstractC2614o0O00OoO<?> OooO00o() {
                return this.OooO00o;
            }

            @Override // com.ninja.engine.AbstractC1995kc
            @InterfaceC0687Ja
            public Object OooO0OO(@InterfaceC0687Ja Object obj) {
                Object objOooO00o = OooO00o().OooO0oo() ? F8.OooO0o : OooO00o();
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.sync.MutexImpl");
                }
                C0902Oooo0o.OooO00o(E8.OooOOoo, (E8) obj, this, objOooO00o);
                return null;
            }
        }

        public C0536OooO0o0(@InterfaceC1993ka E8 e8, @InterfaceC0687Ja Object obj) {
            this.OooO0O0 = e8;
            this.OooO0OO = obj;
        }

        @Override // com.ninja.engine.AbstractC2611o0O00OO
        public void OooO00o(@InterfaceC1993ka AbstractC2614o0O00OoO<?> abstractC2614o0O00OoO, @InterfaceC0687Ja Object obj) {
            C3748oOOooOOO c3748oOOooOOO;
            if (obj != null) {
                c3748oOOooOOO = F8.OooO0o;
            } else {
                Object obj2 = this.OooO0OO;
                c3748oOOooOOO = obj2 == null ? F8.OooO0o0 : new C3748oOOooOOO(obj2);
            }
            C0902Oooo0o.OooO00o(E8.OooOOoo, this.OooO0O0, abstractC2614o0O00OoO, c3748oOOooOOO);
        }

        @Override // com.ninja.engine.AbstractC2611o0O00OO
        @InterfaceC0687Ja
        public Object OooO0OO(@InterfaceC1993ka AbstractC2614o0O00OoO<?> abstractC2614o0O00OoO) {
            OooO00o oooO00o = new OooO00o(abstractC2614o0O00OoO);
            return !C0902Oooo0o.OooO00o(E8.OooOOoo, this.OooO0O0, F8.OooO0o, oooO00o) ? F8.OooO00o : oooO00o.OooO0OO(this.OooO0O0);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.E8$OooO0oO, reason: case insensitive filesystem */
    public static final class C0537OooO0oO extends O000OO0O implements InterfaceC4234oo0OO00<Throwable, C1736hE> {
        public final /* synthetic */ Object OooOo0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0537OooO0oO(Object obj) {
            super(1);
            this.OooOo0 = obj;
        }

        public final void OooO0OO(@InterfaceC1993ka Throwable th) {
            E8.this.OooO0Oo(this.OooOo0);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ C1736hE OooOoO(Throwable th) {
            OooO0OO(th);
            return C1736hE.OooO00o;
        }
    }

    public E8(boolean z) {
        this._state = z ? F8.OooO0o0 : F8.OooO0o;
    }

    public final Object OooO(Object obj, InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        C2897o0o00o0 c2897o0o00o0OooO0O0 = C2896o0o00o.OooO0O0(C4711oooO00.OooO0o0(interfaceC3787oOo00OOO));
        OooO00o oooO00o = new OooO00o(obj, c2897o0o00o0OooO0O0);
        while (true) {
            Object obj2 = this._state;
            if (obj2 instanceof C3748oOOooOOO) {
                C3748oOOooOOO c3748oOOooOOO = (C3748oOOooOOO) obj2;
                if (c3748oOOooOOO.OooO00o != F8.OooO0Oo) {
                    C0902Oooo0o.OooO00o(OooOOoo, this, obj2, new C0535OooO0Oo(c3748oOOooOOO.OooO00o));
                } else {
                    if (C0902Oooo0o.OooO00o(OooOOoo, this, obj2, obj == null ? F8.OooO0o0 : new C3748oOOooOOO(obj))) {
                        c2897o0o00o0OooO0O0.OoooO0(C1736hE.OooO00o, new C0537OooO0oO(obj));
                        break;
                    }
                }
            } else if (obj2 instanceof C0535OooO0Oo) {
                C0535OooO0Oo c0535OooO0Oo = (C0535OooO0Oo) obj2;
                if (c0535OooO0Oo.owner == obj) {
                    throw new IllegalStateException(("Already locked by " + obj).toString());
                }
                c0535OooO0Oo.o0ooOoO(oooO00o);
                if (this._state == obj2 || !oooO00o.o0000OO0()) {
                    C2896o0o00o.OooO0OO(c2897o0o00o0OooO0O0, oooO00o);
                    break;
                }
                oooO00o = new OooO00o(obj, c2897o0o00o0OooO0O0);
            } else {
                if (!(obj2 instanceof AbstractC1995kc)) {
                    throw new IllegalStateException(("Illegal state " + obj2).toString());
                }
                ((AbstractC1995kc) obj2).OooO0OO(this);
            }
        }
        Object objOooOoO = c2897o0o00o0OooO0O0.OooOoO();
        if (objOooOoO == C4721oooO00O0.OooOO0o()) {
            C3773oOo000OO.OooO0OO(interfaceC3787oOo00OOO);
        }
        return objOooOoO == C4721oooO00O0.OooOO0o() ? objOooOoO : C1736hE.OooO00o;
    }

    @Override // com.ninja.engine.D8
    public boolean OooO00o(@InterfaceC0687Ja Object obj) {
        while (true) {
            Object obj2 = this._state;
            if (obj2 instanceof C3748oOOooOOO) {
                if (((C3748oOOooOOO) obj2).OooO00o != F8.OooO0Oo) {
                    return false;
                }
                if (C0902Oooo0o.OooO00o(OooOOoo, this, obj2, obj == null ? F8.OooO0o0 : new C3748oOOooOOO(obj))) {
                    return true;
                }
            } else {
                if (obj2 instanceof C0535OooO0Oo) {
                    if (((C0535OooO0Oo) obj2).owner != obj) {
                        return false;
                    }
                    throw new IllegalStateException(("Already locked by " + obj).toString());
                }
                if (!(obj2 instanceof AbstractC1995kc)) {
                    throw new IllegalStateException(("Illegal state " + obj2).toString());
                }
                ((AbstractC1995kc) obj2).OooO0OO(this);
            }
        }
    }

    @Override // com.ninja.engine.D8
    @InterfaceC0687Ja
    public Object OooO0O0(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        if (OooO00o(obj)) {
            return C1736hE.OooO00o;
        }
        Object objOooO = OooO(obj, interfaceC3787oOo00OOO);
        return objOooO == C4721oooO00O0.OooOO0o() ? objOooO : C1736hE.OooO00o;
    }

    @Override // com.ninja.engine.D8
    public boolean OooO0OO() {
        while (true) {
            Object obj = this._state;
            if (obj instanceof C3748oOOooOOO) {
                return ((C3748oOOooOOO) obj).OooO00o != F8.OooO0Oo;
            }
            if (obj instanceof C0535OooO0Oo) {
                return true;
            }
            if (!(obj instanceof AbstractC1995kc)) {
                throw new IllegalStateException(("Illegal state " + obj).toString());
            }
            ((AbstractC1995kc) obj).OooO0OO(this);
        }
    }

    @Override // com.ninja.engine.D8
    public void OooO0Oo(@InterfaceC0687Ja Object obj) {
        while (true) {
            Object obj2 = this._state;
            if (obj2 instanceof C3748oOOooOOO) {
                C3748oOOooOOO c3748oOOooOOO = (C3748oOOooOOO) obj2;
                if (obj == null) {
                    if (c3748oOOooOOO.OooO00o == F8.OooO0Oo) {
                        throw new IllegalStateException("Mutex is not locked".toString());
                    }
                } else if (c3748oOOooOOO.OooO00o != obj) {
                    throw new IllegalStateException(("Mutex is locked by " + c3748oOOooOOO.OooO00o + " but expected " + obj).toString());
                }
                if (C0902Oooo0o.OooO00o(OooOOoo, this, obj2, F8.OooO0o)) {
                    return;
                }
            } else if (obj2 instanceof AbstractC1995kc) {
                ((AbstractC1995kc) obj2).OooO0OO(this);
            } else {
                if (!(obj2 instanceof C0535OooO0Oo)) {
                    throw new IllegalStateException(("Illegal state " + obj2).toString());
                }
                if (obj != null) {
                    C0535OooO0Oo c0535OooO0Oo = (C0535OooO0Oo) obj2;
                    if (c0535OooO0Oo.owner != obj) {
                        throw new IllegalStateException(("Mutex is locked by " + c0535OooO0Oo.owner + " but expected " + obj).toString());
                    }
                }
                C0535OooO0Oo c0535OooO0Oo2 = (C0535OooO0Oo) obj2;
                OoO00 ooO00O0000oo = c0535OooO0Oo2.o0000oo();
                if (ooO00O0000oo == null) {
                    OooO0o oooO0o = new OooO0o(c0535OooO0Oo2);
                    if (C0902Oooo0o.OooO00o(OooOOoo, this, obj2, oooO0o) && oooO0o.OooO0OO(this) == null) {
                        return;
                    }
                } else {
                    OooO0OO oooO0OO = (OooO0OO) ooO00O0000oo;
                    if (oooO0OO.o0000OO()) {
                        Object obj3 = oooO0OO.OooOo0O;
                        if (obj3 == null) {
                            obj3 = F8.OooO0OO;
                        }
                        c0535OooO0Oo2.owner = obj3;
                        oooO0OO.o0000O();
                        return;
                    }
                }
            }
        }
    }

    @Override // com.ninja.engine.D8
    public boolean OooO0o0(@InterfaceC1993ka Object obj) {
        Object obj2 = this._state;
        if (obj2 instanceof C3748oOOooOOO) {
            if (((C3748oOOooOOO) obj2).OooO00o == obj) {
                return true;
            }
        } else if ((obj2 instanceof C0535OooO0Oo) && ((C0535OooO0Oo) obj2).owner == obj) {
            return true;
        }
        return false;
    }

    public final boolean OooO0oo() {
        Object obj = this._state;
        return (obj instanceof C0535OooO0Oo) && ((C0535OooO0Oo) obj).o0000OO0();
    }

    @Override // com.ninja.engine.InterfaceC0758Lp
    public <R> void OooOo(@InterfaceC1993ka InterfaceC0787Mp<? super R> interfaceC0787Mp, @InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super D8, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4244oo0OO0oo) {
        while (!interfaceC0787Mp.Oooo0O0()) {
            Object obj2 = this._state;
            if (obj2 instanceof C3748oOOooOOO) {
                C3748oOOooOOO c3748oOOooOOO = (C3748oOOooOOO) obj2;
                if (c3748oOOooOOO.OooO00o != F8.OooO0Oo) {
                    C0902Oooo0o.OooO00o(OooOOoo, this, obj2, new C0535OooO0Oo(c3748oOOooOOO.OooO00o));
                } else {
                    Object objOooOO0o = interfaceC0787Mp.OooOO0o(new C0536OooO0o0(this, obj));
                    if (objOooOO0o == null) {
                        C1464dE.OooO0Oo(interfaceC4244oo0OO0oo, this, interfaceC0787Mp.Oooo());
                        return;
                    }
                    if (objOooOO0o == C0934Op.OooO0Oo()) {
                        return;
                    }
                    if (objOooOO0o != F8.OooO00o && objOooOO0o != C2954o0oO0Ooo.OooO0O0) {
                        throw new IllegalStateException(("performAtomicTrySelect(TryLockDesc) returned " + objOooOO0o).toString());
                    }
                }
            } else if (obj2 instanceof C0535OooO0Oo) {
                C0535OooO0Oo c0535OooO0Oo = (C0535OooO0Oo) obj2;
                if (c0535OooO0Oo.owner == obj) {
                    throw new IllegalStateException(("Already locked by " + obj).toString());
                }
                OooO0O0 oooO0O0 = new OooO0O0(obj, interfaceC0787Mp, interfaceC4244oo0OO0oo);
                c0535OooO0Oo.o0ooOoO(oooO0O0);
                if (this._state == obj2 || !oooO0O0.o0000OO0()) {
                    interfaceC0787Mp.OooOoOO(oooO0O0);
                    return;
                }
            } else {
                if (!(obj2 instanceof AbstractC1995kc)) {
                    throw new IllegalStateException(("Illegal state " + obj2).toString());
                }
                ((AbstractC1995kc) obj2).OooO0OO(this);
            }
        }
    }

    @InterfaceC1993ka
    public String toString() {
        StringBuilder sb;
        Object obj;
        while (true) {
            Object obj2 = this._state;
            if (obj2 instanceof C3748oOOooOOO) {
                sb = new StringBuilder();
                sb.append("Mutex[");
                obj = ((C3748oOOooOOO) obj2).OooO00o;
                break;
            }
            if (!(obj2 instanceof AbstractC1995kc)) {
                if (obj2 instanceof C0535OooO0Oo) {
                    sb = new StringBuilder();
                    sb.append("Mutex[");
                    obj = ((C0535OooO0Oo) obj2).owner;
                    break;
                }
                throw new IllegalStateException(("Illegal state " + obj2).toString());
            }
            ((AbstractC1995kc) obj2).OooO0OO(this);
        }
        sb.append(obj);
        sb.append(']');
        return sb.toString();
    }

    @Override // com.ninja.engine.D8
    @InterfaceC1993ka
    public InterfaceC0758Lp<Object, D8> OooO0o() {
        return this;
    }
}
