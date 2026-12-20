package com.ninja.engine;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: com.ninja.engine.Oooo0oO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0908Oooo0oO<E> implements InterfaceC1157Wp<E> {
    public static final /* synthetic */ AtomicReferenceFieldUpdater OooOo0 = AtomicReferenceFieldUpdater.newUpdater(AbstractC0908Oooo0oO.class, Object.class, "onCloseHandler");

    @InterfaceC0687Ja
    @InterfaceC4816oooOoo0
    public final InterfaceC4234oo0OO00<E, C1736hE> OooOOoo;

    @InterfaceC1993ka
    public final OOo OooOo00 = new OOo();

    @InterfaceC1993ka
    private volatile /* synthetic */ Object onCloseHandler = null;

    /* JADX INFO: renamed from: com.ninja.engine.Oooo0oO$OooO0O0 */
    public static class OooO0O0<E> extends OoO00.OooO0O0<OooO00o<? extends E>> {
        public OooO0O0(@InterfaceC1993ka OOo oOo, E e) {
            super(oOo, new OooO00o(e));
        }

        @Override // com.ninja.engine.OoO00.OooO00o
        @InterfaceC0687Ja
        public Object OooO0o0(@InterfaceC1993ka OoO00 ooO00) {
            if (ooO00 instanceof C3082o0ooOO0O) {
                return ooO00;
            }
            if (ooO00 instanceof InterfaceC1152Wk) {
                return C0877OooOo0.OooO0o0;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Oooo0oO$OooO0OO */
    public static final class OooO0OO<E, R> extends AbstractC1137Vp implements oOOO0OO0 {

        @InterfaceC1993ka
        @InterfaceC4816oooOoo0
        public final InterfaceC0787Mp<R> OooOo;
        public final E OooOo0O;

        @InterfaceC1993ka
        @InterfaceC4816oooOoo0
        public final AbstractC0908Oooo0oO<E> OooOo0o;

        @InterfaceC1993ka
        @InterfaceC4816oooOoo0
        public final InterfaceC4244oo0OO0oo<InterfaceC1157Wp<? super E>, InterfaceC3787oOo00OOO<? super R>, Object> OooOoO0;

        /* JADX WARN: Multi-variable type inference failed */
        public OooO0OO(E e, @InterfaceC1993ka AbstractC0908Oooo0oO<E> abstractC0908Oooo0oO, @InterfaceC1993ka InterfaceC0787Mp<? super R> interfaceC0787Mp, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super InterfaceC1157Wp<? super E>, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4244oo0OO0oo) {
            this.OooOo0O = e;
            this.OooOo0o = abstractC0908Oooo0oO;
            this.OooOo = interfaceC0787Mp;
            this.OooOoO0 = interfaceC4244oo0OO0oo;
        }

        @Override // com.ninja.engine.oOOO0OO0
        public void OooO0Oo() {
            if (o0000()) {
                o0000OOo();
            }
        }

        @Override // com.ninja.engine.AbstractC1137Vp
        public void o0000O() throws Throwable {
            C2902o0o00oOO.OooO0o(this.OooOoO0, this.OooOo0o, this.OooOo.Oooo(), null, 4, null);
        }

        @Override // com.ninja.engine.AbstractC1137Vp
        public void o0000OO(@InterfaceC1993ka C3082o0ooOO0O<?> c3082o0ooOO0O) {
            if (this.OooOo.OooOooo()) {
                this.OooOo.OooooO0(c3082o0ooOO0O.o0000o0());
            }
        }

        @Override // com.ninja.engine.AbstractC1137Vp
        public E o0000OO0() {
            return this.OooOo0O;
        }

        @Override // com.ninja.engine.AbstractC1137Vp
        @InterfaceC0687Ja
        public C1514dx o0000OOO(@InterfaceC0687Ja OoO00.C0856OooO0Oo c0856OooO0Oo) {
            return (C1514dx) this.OooOo.o00ooo(c0856OooO0Oo);
        }

        @Override // com.ninja.engine.AbstractC1137Vp
        public void o0000OOo() {
            InterfaceC4234oo0OO00<E, C1736hE> interfaceC4234oo0OO00 = this.OooOo0o.OooOOoo;
            if (interfaceC4234oo0OO00 != null) {
                C1562ec.OooO0O0(interfaceC4234oo0OO00, o0000OO0(), this.OooOo.Oooo().OooO());
            }
        }

        @Override // com.ninja.engine.OoO00
        @InterfaceC1993ka
        public String toString() {
            return "SendSelect@" + C3453oO0oooo0.OooO0O0(this) + '(' + o0000OO0() + ")[" + this.OooOo0o + ", " + this.OooOo + ']';
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Oooo0oO$OooO0Oo, reason: case insensitive filesystem */
    public static final class C0909OooO0Oo<E> extends OoO00.C0857OooO0o0<InterfaceC1152Wk<? super E>> {

        @InterfaceC4816oooOoo0
        public final E OooO0o0;

        public C0909OooO0Oo(E e, @InterfaceC1993ka OOo oOo) {
            super(oOo);
            this.OooO0o0 = e;
        }

        @Override // com.ninja.engine.OoO00.C0857OooO0o0, com.ninja.engine.OoO00.OooO00o
        @InterfaceC0687Ja
        public Object OooO0o0(@InterfaceC1993ka OoO00 ooO00) {
            if (ooO00 instanceof C3082o0ooOO0O) {
                return ooO00;
            }
            if (ooO00 instanceof InterfaceC1152Wk) {
                return null;
            }
            return C0877OooOo0.OooO0o0;
        }

        @Override // com.ninja.engine.OoO00.OooO00o
        @InterfaceC0687Ja
        public Object OooOO0(@InterfaceC1993ka OoO00.C0856OooO0Oo c0856OooO0Oo) {
            C1514dx c1514dxOoooOoO = ((InterfaceC1152Wk) c0856OooO0Oo.OooO00o).OoooOoO(this.OooO0o0, c0856OooO0Oo);
            if (c1514dxOoooOoO == null) {
                return OOO000.OooO00o;
            }
            Object obj = C2954o0oO0Ooo.OooO0O0;
            if (c1514dxOoooOoO == obj) {
                return obj;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Oooo0oO$OooO0o */
    public static final class OooO0o implements InterfaceC0758Lp<E, InterfaceC1157Wp<? super E>> {
        public final /* synthetic */ AbstractC0908Oooo0oO<E> OooOOoo;

        public OooO0o(AbstractC0908Oooo0oO<E> abstractC0908Oooo0oO) {
            this.OooOOoo = abstractC0908Oooo0oO;
        }

        @Override // com.ninja.engine.InterfaceC0758Lp
        public <R> void OooOo(@InterfaceC1993ka InterfaceC0787Mp<? super R> interfaceC0787Mp, E e, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super InterfaceC1157Wp<? super E>, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4244oo0OO0oo) throws Throwable {
            this.OooOOoo.OoooO0(interfaceC0787Mp, e, interfaceC4244oo0OO0oo);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Oooo0oO$OooO0o0, reason: case insensitive filesystem */
    public static final class C0910OooO0o0 extends OoO00.OooO0OO {
        public final /* synthetic */ AbstractC0908Oooo0oO OooO0Oo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0910OooO0o0(OoO00 ooO00, AbstractC0908Oooo0oO abstractC0908Oooo0oO) {
            super(ooO00);
            this.OooO0Oo = abstractC0908Oooo0oO;
        }

        @Override // com.ninja.engine.AbstractC2614o0O00OoO
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
        public Object OooO(@InterfaceC1993ka OoO00 ooO00) {
            if (this.OooO0Oo.Oooo000()) {
                return null;
            }
            return OOO0.OooO00o();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC0908Oooo0oO(@InterfaceC0687Ja InterfaceC4234oo0OO00<? super E, C1736hE> interfaceC4234oo0OO00) {
        this.OooOOoo = interfaceC4234oo0OO00;
    }

    @Override // com.ninja.engine.InterfaceC1157Wp
    public boolean OooO0o(E e) {
        C1266aE c1266aEOooO0Oo;
        try {
            return InterfaceC1157Wp.OooO00o.OooO0OO(this, e);
        } catch (Throwable th) {
            InterfaceC4234oo0OO00<E, C1736hE> interfaceC4234oo0OO00 = this.OooOOoo;
            if (interfaceC4234oo0OO00 == null || (c1266aEOooO0Oo = C1562ec.OooO0Oo(interfaceC4234oo0OO00, e, null, 2, null)) == null) {
                throw th;
            }
            C3844oOoOOOO0.OooO00o(c1266aEOooO0Oo, th);
            throw c1266aEOooO0Oo;
        }
    }

    public final int OooOO0() {
        OOo oOo = this.OooOo00;
        int i = 0;
        for (OoO00 ooO00O00000O = (OoO00) oOo.o00000O0(); !C4897ooooo0.OooO0oO(ooO00O00000O, oOo); ooO00O00000O = ooO00O00000O.o00000O()) {
            if (ooO00O00000O instanceof OoO00) {
                i++;
            }
        }
        return i;
    }

    @InterfaceC1993ka
    public final OoO00.OooO0O0<?> OooOO0O(E e) {
        return new OooO0O0(this.OooOo00, e);
    }

    @InterfaceC1993ka
    public final C0909OooO0Oo<E> OooOO0o(E e) {
        return new C0909OooO0Oo<>(e, this.OooOo00);
    }

    @InterfaceC1993ka
    public String OooOOO() {
        return "";
    }

    @InterfaceC0687Ja
    public Object OooOOO0(@InterfaceC1993ka AbstractC1137Vp abstractC1137Vp) {
        int iO0000O0O;
        OoO00 ooO00O00000OO;
        if (OooOooo()) {
            OoO00 ooO00 = this.OooOo00;
            do {
                ooO00O00000OO = ooO00.o00000OO();
                if (ooO00O00000OO instanceof InterfaceC1152Wk) {
                    return ooO00O00000OO;
                }
            } while (!ooO00O00000OO.oo0o0Oo(abstractC1137Vp, ooO00));
            return null;
        }
        OoO00 ooO01 = this.OooOo00;
        C0910OooO0o0 c0910OooO0o0 = new C0910OooO0o0(abstractC1137Vp, this);
        do {
            OoO00 ooO00O00000OO2 = ooO01.o00000OO();
            if (ooO00O00000OO2 instanceof InterfaceC1152Wk) {
                return ooO00O00000OO2;
            }
            iO0000O0O = ooO00O00000OO2.o0000O0O(abstractC1137Vp, ooO01, c0910OooO0o0);
            if (iO0000O0O == 1) {
                return null;
            }
        } while (iO0000O0O != 2);
        return C0877OooOo0.OooO0oO;
    }

    @Override // com.ninja.engine.InterfaceC1157Wp
    public void OooOOOO(@InterfaceC1993ka InterfaceC4234oo0OO00<? super Throwable, C1736hE> interfaceC4234oo0OO00) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = OooOo0;
        if (C0902Oooo0o.OooO00o(atomicReferenceFieldUpdater, this, null, interfaceC4234oo0OO00)) {
            C3082o0ooOO0O<?> c3082o0ooOO0OOooOOo = OooOOo();
            if (c3082o0ooOO0OOooOOo == null || !C0902Oooo0o.OooO00o(atomicReferenceFieldUpdater, this, interfaceC4234oo0OO00, C0877OooOo0.OooO0oo)) {
                return;
            }
            interfaceC4234oo0OO00.OooOoO(c3082o0ooOO0OOooOOo.OooOo0O);
            return;
        }
        Object obj = this.onCloseHandler;
        if (obj == C0877OooOo0.OooO0oo) {
            throw new IllegalStateException("Another handler was already registered and successfully invoked");
        }
        throw new IllegalStateException("Another handler was already registered: " + obj);
    }

    @InterfaceC0687Ja
    public final C3082o0ooOO0O<?> OooOOOo() {
        OoO00 ooO00O00000O = this.OooOo00.o00000O();
        C3082o0ooOO0O<?> c3082o0ooOO0O = ooO00O00000O instanceof C3082o0ooOO0O ? (C3082o0ooOO0O) ooO00O00000O : null;
        if (c3082o0ooOO0O == null) {
            return null;
        }
        OooOo0O(c3082o0ooOO0O);
        return c3082o0ooOO0O;
    }

    @InterfaceC0687Ja
    public final C3082o0ooOO0O<?> OooOOo() {
        OoO00 ooO00O00000OO = this.OooOo00.o00000OO();
        C3082o0ooOO0O<?> c3082o0ooOO0O = ooO00O00000OO instanceof C3082o0ooOO0O ? (C3082o0ooOO0O) ooO00O00000OO : null;
        if (c3082o0ooOO0O == null) {
            return null;
        }
        OooOo0O(c3082o0ooOO0O);
        return c3082o0ooOO0O;
    }

    @InterfaceC1993ka
    public final OOo OooOOoo() {
        return this.OooOo00;
    }

    public final Throwable OooOo(C3082o0ooOO0O<?> c3082o0ooOO0O) {
        OooOo0O(c3082o0ooOO0O);
        return c3082o0ooOO0O.o0000o0();
    }

    public final String OooOo00() {
        String string;
        OoO00 ooO00O00000O = this.OooOo00.o00000O();
        if (ooO00O00000O == this.OooOo00) {
            return "EmptyQueue";
        }
        if (ooO00O00000O instanceof C3082o0ooOO0O) {
            string = ooO00O00000O.toString();
        } else if (ooO00O00000O instanceof AbstractC1103Uk) {
            string = "ReceiveQueued";
        } else if (ooO00O00000O instanceof AbstractC1137Vp) {
            string = "SendQueued";
        } else {
            string = "UNEXPECTED:" + ooO00O00000O;
        }
        OoO00 ooO00O00000OO = this.OooOo00.o00000OO();
        if (ooO00O00000OO == ooO00O00000O) {
            return string;
        }
        String str = string + ",queueSize=" + OooOO0();
        if (!(ooO00O00000OO instanceof C3082o0ooOO0O)) {
            return str;
        }
        return str + ",closedForSend=" + ooO00O00000OO;
    }

    public final void OooOo0O(C3082o0ooOO0O<?> c3082o0ooOO0O) {
        Object objOooO0OO = C4628ooOo0ooo.OooO0OO(null, 1, null);
        while (true) {
            OoO00 ooO00O00000OO = c3082o0ooOO0O.o00000OO();
            AbstractC1103Uk abstractC1103Uk = ooO00O00000OO instanceof AbstractC1103Uk ? (AbstractC1103Uk) ooO00O00000OO : null;
            if (abstractC1103Uk == null) {
                break;
            } else if (abstractC1103Uk.o0000()) {
                objOooO0OO = C4628ooOo0ooo.OooO0oo(objOooO0OO, abstractC1103Uk);
            } else {
                abstractC1103Uk.o00000Oo();
            }
        }
        if (objOooO0OO != null) {
            if (objOooO0OO instanceof ArrayList) {
                ArrayList arrayList = (ArrayList) objOooO0OO;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    ((AbstractC1103Uk) arrayList.get(size)).o0000OO(c3082o0ooOO0O);
                }
            } else {
                ((AbstractC1103Uk) objOooO0OO).o0000OO(c3082o0ooOO0O);
            }
        }
        Oooo0o(c3082o0ooOO0O);
    }

    public final Throwable OooOoO0(E e, C3082o0ooOO0O<?> c3082o0ooOO0O) {
        C1266aE c1266aEOooO0Oo;
        OooOo0O(c3082o0ooOO0O);
        InterfaceC4234oo0OO00<E, C1736hE> interfaceC4234oo0OO00 = this.OooOOoo;
        if (interfaceC4234oo0OO00 == null || (c1266aEOooO0Oo = C1562ec.OooO0Oo(interfaceC4234oo0OO00, e, null, 2, null)) == null) {
            return c3082o0ooOO0O.o0000o0();
        }
        C3844oOoOOOO0.OooO00o(c1266aEOooO0Oo, c3082o0ooOO0O.o0000o0());
        throw c1266aEOooO0Oo;
    }

    public final void OooOoOO(InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO, E e, C3082o0ooOO0O<?> c3082o0ooOO0O) {
        Object objOooO00o;
        C1266aE c1266aEOooO0Oo;
        OooOo0O(c3082o0ooOO0O);
        Throwable thO0000o0 = c3082o0ooOO0O.o0000o0();
        InterfaceC4234oo0OO00<E, C1736hE> interfaceC4234oo0OO00 = this.OooOOoo;
        if (interfaceC4234oo0OO00 == null || (c1266aEOooO0Oo = C1562ec.OooO0Oo(interfaceC4234oo0OO00, e, null, 2, null)) == null) {
            C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
            objOooO00o = C1301an.OooO00o(thO0000o0);
        } else {
            C3844oOoOOOO0.OooO00o(c1266aEOooO0Oo, thO0000o0);
            C1241Zm.OooO00o oooO00o2 = C1241Zm.OooOo00;
            objOooO00o = C1301an.OooO00o(c1266aEOooO0Oo);
        }
        interfaceC3787oOo00OOO.OooOo0O(C1241Zm.OooO0O0(objOooO00o));
    }

    public final void OooOoo0(Throwable th) {
        C1514dx c1514dx;
        Object obj = this.onCloseHandler;
        if (obj == null || obj == (c1514dx = C0877OooOo0.OooO0oo) || !C0902Oooo0o.OooO00o(OooOo0, this, obj, c1514dx)) {
            return;
        }
        ((InterfaceC4234oo0OO00) YB.OooOOo0(obj, 1)).OooOoO(th);
    }

    public abstract boolean OooOooo();

    @Override // com.ninja.engine.InterfaceC1157Wp
    public final boolean Oooo() {
        return OooOOo() != null;
    }

    public final boolean Oooo0() {
        return !(this.OooOo00.o00000O() instanceof InterfaceC1152Wk) && Oooo000();
    }

    public abstract boolean Oooo000();

    @Override // com.ninja.engine.InterfaceC1157Wp
    @InterfaceC1993ka
    public final InterfaceC0758Lp<E, InterfaceC1157Wp<E>> Oooo00O() {
        return new OooO0o(this);
    }

    @Override // com.ninja.engine.InterfaceC1157Wp
    /* JADX INFO: renamed from: Oooo00o */
    public boolean OooO0OO(@InterfaceC0687Ja Throwable th) {
        OoO00 ooO00O00000OO;
        boolean z;
        C3082o0ooOO0O<?> c3082o0ooOO0O = new C3082o0ooOO0O<>(th);
        OoO00 ooO00 = this.OooOo00;
        do {
            ooO00O00000OO = ooO00.o00000OO();
            z = true;
            if (!(!(ooO00O00000OO instanceof C3082o0ooOO0O))) {
                z = false;
                break;
            }
        } while (!ooO00O00000OO.oo0o0Oo(c3082o0ooOO0O, ooO00));
        if (!z) {
            c3082o0ooOO0O = (C3082o0ooOO0O) this.OooOo00.o00000OO();
        }
        OooOo0O(c3082o0ooOO0O);
        if (z) {
            OooOoo0(th);
        }
        return z;
    }

    @InterfaceC1993ka
    public Object Oooo0O0(E e) {
        InterfaceC1152Wk<E> interfaceC1152WkOoooOO0;
        do {
            interfaceC1152WkOoooOO0 = OoooOO0();
            if (interfaceC1152WkOoooOO0 == null) {
                return C0877OooOo0.OooO0o0;
            }
        } while (interfaceC1152WkOoooOO0.OoooOoO(e, null) == null);
        interfaceC1152WkOoooOO0.OoooOoo(e);
        return interfaceC1152WkOoooOO0.OooOo();
    }

    @InterfaceC1993ka
    public Object Oooo0OO(E e, @InterfaceC1993ka InterfaceC0787Mp<?> interfaceC0787Mp) {
        C0909OooO0Oo<E> c0909OooO0OoOooOO0o = OooOO0o(e);
        Object objOooOO0o = interfaceC0787Mp.OooOO0o(c0909OooO0OoOooOO0o);
        if (objOooOO0o != null) {
            return objOooOO0o;
        }
        InterfaceC1152Wk<? super E> interfaceC1152WkOooOOOO = c0909OooO0OoOooOO0o.OooOOOO();
        interfaceC1152WkOooOOOO.OoooOoo(e);
        return interfaceC1152WkOooOOOO.OooOo();
    }

    @Override // com.ninja.engine.InterfaceC1157Wp
    @InterfaceC1993ka
    public final Object Oooo0oo(E e) {
        C2969o0oOo0.OooO0O0 oooO0O0;
        C3082o0ooOO0O<?> c3082o0ooOO0OOooOOo;
        Object objOooo0O0 = Oooo0O0(e);
        if (objOooo0O0 == C0877OooOo0.OooO0Oo) {
            return C2969o0oOo0.OooO0O0.OooO0OO(C1736hE.OooO00o);
        }
        if (objOooo0O0 == C0877OooOo0.OooO0o0) {
            c3082o0ooOO0OOooOOo = OooOOo();
            if (c3082o0ooOO0OOooOOo == null) {
                return C2969o0oOo0.OooO0O0.OooO0O0();
            }
            oooO0O0 = C2969o0oOo0.OooO0O0;
        } else {
            if (!(objOooo0O0 instanceof C3082o0ooOO0O)) {
                throw new IllegalStateException(("trySend returned " + objOooo0O0).toString());
            }
            oooO0O0 = C2969o0oOo0.OooO0O0;
            c3082o0ooOO0OOooOOo = (C3082o0ooOO0O) objOooo0O0;
        }
        return oooO0O0.OooO00o(OooOo(c3082o0ooOO0OOooOOo));
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0073 A[EDGE_INSN: B:29:0x0073->B:30:0x0078 BREAK  A[LOOP:0: B:3:0x0008->B:45:?]] */
    /* JADX WARN: Code duplicated, block: B:38:0x008f  */
    /* JADX WARN: Code duplicated, block: B:43:0x005f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x006f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:? A[LOOP:0: B:3:0x0008->B:45:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:38:0x008f, please report this as an issue */
    public final Object OoooO(E e, InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        Object objOooo0O0;
        C2897o0o00o0 c2897o0o00o0OooO0O0 = C2896o0o00o.OooO0O0(C4711oooO00.OooO0o0(interfaceC3787oOo00OOO));
        while (true) {
            if (Oooo0()) {
                AbstractC1137Vp c1179Xp = this.OooOOoo == null ? new C1179Xp(e, c2897o0o00o0OooO0O0) : new C1218Yp(e, c2897o0o00o0OooO0O0, this.OooOOoo);
                Object objOooOOO0 = OooOOO0(c1179Xp);
                if (objOooOOO0 == null) {
                    C2896o0o00o.OooO0OO(c2897o0o00o0OooO0O0, c1179Xp);
                    break;
                }
                if (objOooOOO0 instanceof C3082o0ooOO0O) {
                    OooOoOO(c2897o0o00o0OooO0O0, e, (C3082o0ooOO0O) objOooOOO0);
                    break;
                }
                if (objOooOOO0 != C0877OooOo0.OooO0oO && !(objOooOOO0 instanceof AbstractC1103Uk)) {
                    throw new IllegalStateException(("enqueueSend returned " + objOooOOO0).toString());
                }
                objOooo0O0 = Oooo0O0(e);
                if (objOooo0O0 == C0877OooOo0.OooO0Oo) {
                    C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
                    c2897o0o00o0OooO0O0.OooOo0O(C1241Zm.OooO0O0(C1736hE.OooO00o));
                    break;
                }
                if (objOooo0O0 != C0877OooOo0.OooO0o0) {
                    if (objOooo0O0 instanceof C3082o0ooOO0O) {
                        OooOoOO(c2897o0o00o0OooO0O0, e, (C3082o0ooOO0O) objOooo0O0);
                        break;
                    }
                    throw new IllegalStateException(("offerInternal returned " + objOooo0O0).toString());
                }
            } else {
                objOooo0O0 = Oooo0O0(e);
                if (objOooo0O0 == C0877OooOo0.OooO0Oo) {
                    C1241Zm.OooO00o oooO00o2 = C1241Zm.OooOo00;
                    c2897o0o00o0OooO0O0.OooOo0O(C1241Zm.OooO0O0(C1736hE.OooO00o));
                    break;
                }
                if (objOooo0O0 != C0877OooOo0.OooO0o0) {
                    if (objOooo0O0 instanceof C3082o0ooOO0O) {
                        OooOoOO(c2897o0o00o0OooO0O0, e, (C3082o0ooOO0O) objOooo0O0);
                        break;
                    }
                    throw new IllegalStateException(("offerInternal returned " + objOooo0O0).toString());
                }
            }
        }
        Object objOooOoO = c2897o0o00o0OooO0O0.OooOoO();
        if (objOooOoO == C4721oooO00O0.OooOO0o()) {
            C3773oOo000OO.OooO0OO(interfaceC3787oOo00OOO);
        }
        return objOooOoO == C4721oooO00O0.OooOO0o() ? objOooOoO : C1736hE.OooO00o;
    }

    public final <R> void OoooO0(InterfaceC0787Mp<? super R> interfaceC0787Mp, E e, InterfaceC4244oo0OO0oo<? super InterfaceC1157Wp<? super E>, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4244oo0OO0oo) throws Throwable {
        while (!interfaceC0787Mp.Oooo0O0()) {
            if (Oooo0()) {
                OooO0OO oooO0OO = new OooO0OO(e, this, interfaceC0787Mp, interfaceC4244oo0OO0oo);
                Object objOooOOO0 = OooOOO0(oooO0OO);
                if (objOooOOO0 == null) {
                    interfaceC0787Mp.OooOoOO(oooO0OO);
                    return;
                }
                if (objOooOOO0 instanceof C3082o0ooOO0O) {
                    throw Qu.OooOOOo(OooOoO0(e, (C3082o0ooOO0O) objOooOOO0));
                }
                if (objOooOOO0 != C0877OooOo0.OooO0oO && !(objOooOOO0 instanceof AbstractC1103Uk)) {
                    throw new IllegalStateException(("enqueueSend returned " + objOooOOO0 + ' ').toString());
                }
            }
            Object objOooo0OO = Oooo0OO(e, interfaceC0787Mp);
            if (objOooo0OO == C0934Op.OooO0Oo()) {
                return;
            }
            if (objOooo0OO != C0877OooOo0.OooO0o0 && objOooo0OO != C2954o0oO0Ooo.OooO0O0) {
                if (objOooo0OO == C0877OooOo0.OooO0Oo) {
                    C1464dE.OooO0Oo(interfaceC4244oo0OO0oo, this, interfaceC0787Mp.Oooo());
                    return;
                } else {
                    if (objOooo0OO instanceof C3082o0ooOO0O) {
                        throw Qu.OooOOOo(OooOoO0(e, (C3082o0ooOO0O) objOooo0OO));
                    }
                    throw new IllegalStateException(("offerSelectInternal returned " + objOooo0OO).toString());
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC0687Ja
    public final InterfaceC1152Wk<?> OoooO0O(E e) {
        OoO00 ooO00O00000OO;
        OOo oOo = this.OooOo00;
        OooO00o oooO00o = new OooO00o(e);
        do {
            ooO00O00000OO = oOo.o00000OO();
            if (ooO00O00000OO instanceof InterfaceC1152Wk) {
                return (InterfaceC1152Wk) ooO00O00000OO;
            }
        } while (!ooO00O00000OO.oo0o0Oo(oooO00o, oOo));
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.ninja.engine.OoO00] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    @InterfaceC0687Ja
    public InterfaceC1152Wk<E> OoooOO0() {
        ?? r1;
        OoO00 ooO00O0000oO;
        OOo oOo = this.OooOo00;
        while (true) {
            r1 = (OoO00) oOo.o00000O0();
            if (r1 == oOo || !(r1 instanceof InterfaceC1152Wk)) {
                break;
            }
            if ((!(((InterfaceC1152Wk) r1) instanceof C3082o0ooOO0O) || r1.o0000Ooo()) && (ooO00O0000oO = r1.o0000oO()) != null) {
                ooO00O0000oO.o00000o0();
            }
            return (InterfaceC1152Wk) r1;
        }
        r1 = 0;
        return (InterfaceC1152Wk) r1;
    }

    @Override // com.ninja.engine.InterfaceC1157Wp
    @InterfaceC0687Ja
    public final Object OoooOOo(E e, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        if (Oooo0O0(e) == C0877OooOo0.OooO0Oo) {
            return C1736hE.OooO00o;
        }
        Object objOoooO = OoooO(e, interfaceC3787oOo00OOO);
        return objOoooO == C4721oooO00O0.OooOO0o() ? objOoooO : C1736hE.OooO00o;
    }

    @InterfaceC0687Ja
    public final AbstractC1137Vp o000oOoO() {
        OoO00 ooO00;
        OoO00 ooO00O0000oO;
        OOo oOo = this.OooOo00;
        while (true) {
            ooO00 = (OoO00) oOo.o00000O0();
            if (ooO00 == oOo || !(ooO00 instanceof AbstractC1137Vp)) {
                break;
            }
            if ((!(((AbstractC1137Vp) ooO00) instanceof C3082o0ooOO0O) || ooO00.o0000Ooo()) && (ooO00O0000oO = ooO00.o0000oO()) != null) {
                ooO00O0000oO.o00000o0();
            }
            return (AbstractC1137Vp) ooO00;
        }
        ooO00 = null;
        return (AbstractC1137Vp) ooO00;
    }

    @InterfaceC1993ka
    public String toString() {
        return C3453oO0oooo0.OooO00o(this) + '@' + C3453oO0oooo0.OooO0O0(this) + '{' + OooOo00() + '}' + OooOOO();
    }

    /* JADX INFO: renamed from: com.ninja.engine.Oooo0oO$OooO00o */
    public static final class OooO00o<E> extends AbstractC1137Vp {

        @InterfaceC4816oooOoo0
        public final E OooOo0O;

        public OooO00o(E e) {
            this.OooOo0O = e;
        }

        @Override // com.ninja.engine.AbstractC1137Vp
        @InterfaceC0687Ja
        public Object o0000OO0() {
            return this.OooOo0O;
        }

        @Override // com.ninja.engine.AbstractC1137Vp
        @InterfaceC0687Ja
        public C1514dx o0000OOO(@InterfaceC0687Ja OoO00.C0856OooO0Oo c0856OooO0Oo) {
            C1514dx c1514dx = C2899o0o00o0O.OooO0Oo;
            if (c0856OooO0Oo != null) {
                c0856OooO0Oo.OooO0Oo();
            }
            return c1514dx;
        }

        @Override // com.ninja.engine.OoO00
        @InterfaceC1993ka
        public String toString() {
            return "SendBuffered@" + C3453oO0oooo0.OooO0O0(this) + '(' + this.OooOo0O + ')';
        }

        @Override // com.ninja.engine.AbstractC1137Vp
        public void o0000OO(@InterfaceC1993ka C3082o0ooOO0O<?> c3082o0ooOO0O) {
        }

        @Override // com.ninja.engine.AbstractC1137Vp
        public void o0000O() {
        }
    }

    public void Oooo0o(@InterfaceC1993ka OoO00 ooO00) {
    }
}
