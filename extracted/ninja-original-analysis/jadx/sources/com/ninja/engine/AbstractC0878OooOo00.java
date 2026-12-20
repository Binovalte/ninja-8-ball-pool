package com.ninja.engine;

import java.util.ArrayList;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: com.ninja.engine.OooOo00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0878OooOo00<E> extends AbstractC0908Oooo0oO<E> implements InterfaceC2944o0o0OoO<E> {

    /* JADX INFO: renamed from: com.ninja.engine.OooOo00$OooO */
    public static final class OooO implements InterfaceC0727Kp<E> {
        public final /* synthetic */ AbstractC0878OooOo00<E> OooOOoo;

        public OooO(AbstractC0878OooOo00<E> abstractC0878OooOo00) {
            this.OooOOoo = abstractC0878OooOo00;
        }

        @Override // com.ninja.engine.InterfaceC0727Kp
        public <R> void OooOooo(@InterfaceC1993ka InterfaceC0787Mp<? super R> interfaceC0787Mp, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super E, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4244oo0OO0oo) throws Throwable {
            this.OooOOoo.oo000o(interfaceC0787Mp, 0, interfaceC4244oo0OO0oo);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.OooOo00$OooO00o */
    public static final class OooO00o<E> implements InterfaceC2967o0oOOooo<E> {

        @InterfaceC1993ka
        @InterfaceC4816oooOoo0
        public final AbstractC0878OooOo00<E> OooO00o;

        @InterfaceC0687Ja
        public Object OooO0O0 = C0877OooOo0.OooO0o;

        public OooO00o(@InterfaceC1993ka AbstractC0878OooOo00<E> abstractC0878OooOo00) {
            this.OooO00o = abstractC0878OooOo00;
        }

        @Override // com.ninja.engine.InterfaceC2967o0oOOooo
        @InterfaceC0687Ja
        public Object OooO00o(@InterfaceC1993ka InterfaceC3787oOo00OOO<? super Boolean> interfaceC3787oOo00OOO) {
            Object objO00Ooo = this.OooO0O0;
            C1514dx c1514dx = C0877OooOo0.OooO0o;
            if (objO00Ooo == c1514dx) {
                objO00Ooo = this.OooO00o.o00Ooo();
                this.OooO0O0 = objO00Ooo;
                if (objO00Ooo == c1514dx) {
                    return OooO0o(interfaceC3787oOo00OOO);
                }
            }
            return C2971o0oOo000.OooO00o(OooO0o0(objO00Ooo));
        }

        @Override // com.ninja.engine.InterfaceC2967o0oOOooo
        @InterfaceC4821oooOooO0(name = "next")
        @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.HIDDEN, message = "Since 1.3.0, binary compatibility with versions <= 1.2.x")
        public /* synthetic */ Object OooO0O0(InterfaceC3787oOo00OOO interfaceC3787oOo00OOO) {
            return InterfaceC2967o0oOOooo.OooO00o.OooO00o(this, interfaceC3787oOo00OOO);
        }

        @InterfaceC0687Ja
        public final Object OooO0Oo() {
            return this.OooO0O0;
        }

        public final Object OooO0o(InterfaceC3787oOo00OOO<? super Boolean> interfaceC3787oOo00OOO) {
            Object objOooO00o;
            C2897o0o00o0 c2897o0o00o0OooO0O0 = C2896o0o00o.OooO0O0(C4711oooO00.OooO0o0(interfaceC3787oOo00OOO));
            C0879OooO0Oo c0879OooO0Oo = new C0879OooO0Oo(this, c2897o0o00o0OooO0O0);
            while (true) {
                if (this.OooO00o.OooooO0(c0879OooO0Oo)) {
                    this.OooO00o.o00oO0o(c2897o0o00o0OooO0O0, c0879OooO0Oo);
                    break;
                }
                Object objO00Ooo = this.OooO00o.o00Ooo();
                OooO0oO(objO00Ooo);
                if (objO00Ooo instanceof C3082o0ooOO0O) {
                    C3082o0ooOO0O c3082o0ooOO0O = (C3082o0ooOO0O) objO00Ooo;
                    if (c3082o0ooOO0O.OooOo0O == null) {
                        C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
                        objOooO00o = C2971o0oOo000.OooO00o(false);
                    } else {
                        C1241Zm.OooO00o oooO00o2 = C1241Zm.OooOo00;
                        objOooO00o = C1301an.OooO00o(c3082o0ooOO0O.o0000OoO());
                    }
                    c2897o0o00o0OooO0O0.OooOo0O(C1241Zm.OooO0O0(objOooO00o));
                    break;
                }
                if (objO00Ooo != C0877OooOo0.OooO0o) {
                    Boolean boolOooO00o = C2971o0oOo000.OooO00o(true);
                    InterfaceC4234oo0OO00<E, C1736hE> interfaceC4234oo0OO00 = this.OooO00o.OooOOoo;
                    c2897o0o00o0OooO0O0.OoooO0(boolOooO00o, interfaceC4234oo0OO00 != null ? C1562ec.OooO00o(interfaceC4234oo0OO00, objO00Ooo, c2897o0o00o0OooO0O0.OooO()) : null);
                    break;
                }
            }
            Object objOooOoO = c2897o0o00o0OooO0O0.OooOoO();
            if (objOooOoO == C4721oooO00O0.OooOO0o()) {
                C3773oOo000OO.OooO0OO(interfaceC3787oOo00OOO);
            }
            return objOooOoO;
        }

        public final boolean OooO0o0(Object obj) throws Throwable {
            if (!(obj instanceof C3082o0ooOO0O)) {
                return true;
            }
            C3082o0ooOO0O c3082o0ooOO0O = (C3082o0ooOO0O) obj;
            if (c3082o0ooOO0O.OooOo0O == null) {
                return false;
            }
            throw Qu.OooOOOo(c3082o0ooOO0O.o0000OoO());
        }

        public final void OooO0oO(@InterfaceC0687Ja Object obj) {
            this.OooO0O0 = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.ninja.engine.InterfaceC2967o0oOOooo
        public E next() throws Throwable {
            E e = (E) this.OooO0O0;
            if (e instanceof C3082o0ooOO0O) {
                throw Qu.OooOOOo(((C3082o0ooOO0O) e).o0000OoO());
            }
            C1514dx c1514dx = C0877OooOo0.OooO0o;
            if (e == c1514dx) {
                throw new IllegalStateException("'hasNext' should be called prior to 'next' invocation");
            }
            this.OooO0O0 = c1514dx;
            return e;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.OooOo00$OooO0O0 */
    public static class OooO0O0<E> extends AbstractC1103Uk<E> {

        @InterfaceC1993ka
        @InterfaceC4816oooOoo0
        public final InterfaceC2898o0o00o00<Object> OooOo0O;

        @InterfaceC4816oooOoo0
        public final int OooOo0o;

        public OooO0O0(@InterfaceC1993ka InterfaceC2898o0o00o00<Object> interfaceC2898o0o00o00, int i) {
            this.OooOo0O = interfaceC2898o0o00o00;
            this.OooOo0o = i;
        }

        @Override // com.ninja.engine.InterfaceC1152Wk
        @InterfaceC0687Ja
        public C1514dx OoooOoO(E e, @InterfaceC0687Ja OoO00.C0856OooO0Oo c0856OooO0Oo) {
            if (this.OooOo0O.Oooo0(o0000OOO(e), c0856OooO0Oo != null ? c0856OooO0Oo.OooO0OO : null, o0000OO0(e)) == null) {
                return null;
            }
            if (c0856OooO0Oo != null) {
                c0856OooO0Oo.OooO0Oo();
            }
            return C2899o0o00o0O.OooO0Oo;
        }

        @Override // com.ninja.engine.InterfaceC1152Wk
        public void OoooOoo(E e) {
            this.OooOo0O.o00oO0O(C2899o0o00o0O.OooO0Oo);
        }

        @Override // com.ninja.engine.AbstractC1103Uk
        public void o0000OO(@InterfaceC1993ka C3082o0ooOO0O<?> c3082o0ooOO0O) {
            InterfaceC2898o0o00o00<Object> interfaceC2898o0o00o00;
            Object objOooO00o;
            if (this.OooOo0o == 1) {
                interfaceC2898o0o00o00 = this.OooOo0O;
                objOooO00o = C2969o0oOo0.OooO0O0(C2969o0oOo0.OooO0O0.OooO00o(c3082o0ooOO0O.OooOo0O));
                C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
            } else {
                interfaceC2898o0o00o00 = this.OooOo0O;
                C1241Zm.OooO00o oooO00o2 = C1241Zm.OooOo00;
                objOooO00o = C1301an.OooO00o(c3082o0ooOO0O.o0000OoO());
            }
            interfaceC2898o0o00o00.OooOo0O(C1241Zm.OooO0O0(objOooO00o));
        }

        @InterfaceC0687Ja
        public final Object o0000OOO(E e) {
            return this.OooOo0o == 1 ? C2969o0oOo0.OooO0O0(C2969o0oOo0.OooO0O0.OooO0OO(e)) : e;
        }

        @Override // com.ninja.engine.OoO00
        @InterfaceC1993ka
        public String toString() {
            return "ReceiveElement@" + C3453oO0oooo0.OooO0O0(this) + "[receiveMode=" + this.OooOo0o + ']';
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.OooOo00$OooO0OO */
    public static final class OooO0OO<E> extends OooO0O0<E> {

        @InterfaceC1993ka
        @InterfaceC4816oooOoo0
        public final InterfaceC4234oo0OO00<E, C1736hE> OooOo;

        /* JADX WARN: Multi-variable type inference failed */
        public OooO0OO(@InterfaceC1993ka InterfaceC2898o0o00o00<Object> interfaceC2898o0o00o00, int i, @InterfaceC1993ka InterfaceC4234oo0OO00<? super E, C1736hE> interfaceC4234oo0OO00) {
            super(interfaceC2898o0o00o00, i);
            this.OooOo = interfaceC4234oo0OO00;
        }

        @Override // com.ninja.engine.AbstractC1103Uk
        @InterfaceC0687Ja
        public InterfaceC4234oo0OO00<Throwable, C1736hE> o0000OO0(E e) {
            return C1562ec.OooO00o(this.OooOo, e, this.OooOo0O.OooO());
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.OooOo00$OooO0Oo, reason: case insensitive filesystem */
    public static class C0879OooO0Oo<E> extends AbstractC1103Uk<E> {

        @InterfaceC1993ka
        @InterfaceC4816oooOoo0
        public final OooO00o<E> OooOo0O;

        @InterfaceC1993ka
        @InterfaceC4816oooOoo0
        public final InterfaceC2898o0o00o00<Boolean> OooOo0o;

        /* JADX WARN: Multi-variable type inference failed */
        public C0879OooO0Oo(@InterfaceC1993ka OooO00o<E> oooO00o, @InterfaceC1993ka InterfaceC2898o0o00o00<? super Boolean> interfaceC2898o0o00o00) {
            this.OooOo0O = oooO00o;
            this.OooOo0o = interfaceC2898o0o00o00;
        }

        @Override // com.ninja.engine.InterfaceC1152Wk
        @InterfaceC0687Ja
        public C1514dx OoooOoO(E e, @InterfaceC0687Ja OoO00.C0856OooO0Oo c0856OooO0Oo) {
            if (this.OooOo0o.Oooo0(Boolean.TRUE, c0856OooO0Oo != null ? c0856OooO0Oo.OooO0OO : null, o0000OO0(e)) == null) {
                return null;
            }
            if (c0856OooO0Oo != null) {
                c0856OooO0Oo.OooO0Oo();
            }
            return C2899o0o00o0O.OooO0Oo;
        }

        @Override // com.ninja.engine.InterfaceC1152Wk
        public void OoooOoo(E e) {
            this.OooOo0O.OooO0oO(e);
            this.OooOo0o.o00oO0O(C2899o0o00o0O.OooO0Oo);
        }

        @Override // com.ninja.engine.AbstractC1103Uk
        public void o0000OO(@InterfaceC1993ka C3082o0ooOO0O<?> c3082o0ooOO0O) {
            Object objOooO0O0 = c3082o0ooOO0O.OooOo0O == null ? InterfaceC2898o0o00o00.OooO00o.OooO0O0(this.OooOo0o, Boolean.FALSE, null, 2, null) : this.OooOo0o.Oooo0o(c3082o0ooOO0O.o0000OoO());
            if (objOooO0O0 != null) {
                this.OooOo0O.OooO0oO(c3082o0ooOO0O);
                this.OooOo0o.o00oO0O(objOooO0O0);
            }
        }

        @Override // com.ninja.engine.AbstractC1103Uk
        @InterfaceC0687Ja
        public InterfaceC4234oo0OO00<Throwable, C1736hE> o0000OO0(E e) {
            InterfaceC4234oo0OO00<E, C1736hE> interfaceC4234oo0OO00 = this.OooOo0O.OooO00o.OooOOoo;
            if (interfaceC4234oo0OO00 != null) {
                return C1562ec.OooO00o(interfaceC4234oo0OO00, e, this.OooOo0o.OooO());
            }
            return null;
        }

        @Override // com.ninja.engine.OoO00
        @InterfaceC1993ka
        public String toString() {
            return "ReceiveHasNext@" + C3453oO0oooo0.OooO0O0(this);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.OooOo00$OooO0o */
    public final class OooO0o extends o0OOO00 {

        @InterfaceC1993ka
        public final AbstractC1103Uk<?> OooOOoo;

        public OooO0o(AbstractC1103Uk<?> abstractC1103Uk) {
            this.OooOOoo = abstractC1103Uk;
        }

        @Override // com.ninja.engine.AbstractC2891o0o00OOo
        public void OooO0OO(@InterfaceC0687Ja Throwable th) {
            if (this.OooOOoo.o0000()) {
                AbstractC0878OooOo00.this.o00O0O();
            }
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ C1736hE OooOoO(Throwable th) {
            OooO0OO(th);
            return C1736hE.OooO00o;
        }

        @InterfaceC1993ka
        public String toString() {
            return "RemoveReceiveOnCancel[" + this.OooOOoo + ']';
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.OooOo00$OooO0o0, reason: case insensitive filesystem */
    public static final class C0880OooO0o0<R, E> extends AbstractC1103Uk<E> implements oOOO0OO0 {

        @InterfaceC1993ka
        @InterfaceC4816oooOoo0
        public final InterfaceC4244oo0OO0oo<Object, InterfaceC3787oOo00OOO<? super R>, Object> OooOo;

        @InterfaceC1993ka
        @InterfaceC4816oooOoo0
        public final AbstractC0878OooOo00<E> OooOo0O;

        @InterfaceC1993ka
        @InterfaceC4816oooOoo0
        public final InterfaceC0787Mp<R> OooOo0o;

        @InterfaceC4816oooOoo0
        public final int OooOoO0;

        /* JADX WARN: Multi-variable type inference failed */
        public C0880OooO0o0(@InterfaceC1993ka AbstractC0878OooOo00<E> abstractC0878OooOo00, @InterfaceC1993ka InterfaceC0787Mp<? super R> interfaceC0787Mp, @InterfaceC1993ka InterfaceC4244oo0OO0oo<Object, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4244oo0OO0oo, int i) {
            this.OooOo0O = abstractC0878OooOo00;
            this.OooOo0o = interfaceC0787Mp;
            this.OooOo = interfaceC4244oo0OO0oo;
            this.OooOoO0 = i;
        }

        @Override // com.ninja.engine.oOOO0OO0
        public void OooO0Oo() {
            if (o0000()) {
                this.OooOo0O.o00O0O();
            }
        }

        @Override // com.ninja.engine.InterfaceC1152Wk
        @InterfaceC0687Ja
        public C1514dx OoooOoO(E e, @InterfaceC0687Ja OoO00.C0856OooO0Oo c0856OooO0Oo) {
            return (C1514dx) this.OooOo0o.o00ooo(c0856OooO0Oo);
        }

        @Override // com.ninja.engine.InterfaceC1152Wk
        public void OoooOoo(E e) throws Throwable {
            C2902o0o00oOO.OooO0o0(this.OooOo, this.OooOoO0 == 1 ? C2969o0oOo0.OooO0O0(C2969o0oOo0.OooO0O0.OooO0OO(e)) : e, this.OooOo0o.Oooo(), o0000OO0(e));
        }

        @Override // com.ninja.engine.AbstractC1103Uk
        public void o0000OO(@InterfaceC1993ka C3082o0ooOO0O<?> c3082o0ooOO0O) throws Throwable {
            if (this.OooOo0o.OooOooo()) {
                int i = this.OooOoO0;
                if (i == 0) {
                    this.OooOo0o.OooooO0(c3082o0ooOO0O.o0000OoO());
                } else {
                    if (i != 1) {
                        return;
                    }
                    C2902o0o00oOO.OooO0o(this.OooOo, C2969o0oOo0.OooO0O0(C2969o0oOo0.OooO0O0.OooO00o(c3082o0ooOO0O.OooOo0O)), this.OooOo0o.Oooo(), null, 4, null);
                }
            }
        }

        @Override // com.ninja.engine.AbstractC1103Uk
        @InterfaceC0687Ja
        public InterfaceC4234oo0OO00<Throwable, C1736hE> o0000OO0(E e) {
            InterfaceC4234oo0OO00<E, C1736hE> interfaceC4234oo0OO00 = this.OooOo0O.OooOOoo;
            if (interfaceC4234oo0OO00 != null) {
                return C1562ec.OooO00o(interfaceC4234oo0OO00, e, this.OooOo0o.Oooo().OooO());
            }
            return null;
        }

        @Override // com.ninja.engine.OoO00
        @InterfaceC1993ka
        public String toString() {
            return "ReceiveSelect@" + C3453oO0oooo0.OooO0O0(this) + '[' + this.OooOo0o + ",receiveMode=" + this.OooOoO0 + ']';
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.OooOo00$OooO0oO, reason: case insensitive filesystem */
    public static final class C0881OooO0oO<E> extends OoO00.C0857OooO0o0<AbstractC1137Vp> {
        public C0881OooO0oO(@InterfaceC1993ka OOo oOo) {
            super(oOo);
        }

        @Override // com.ninja.engine.OoO00.C0857OooO0o0, com.ninja.engine.OoO00.OooO00o
        @InterfaceC0687Ja
        public Object OooO0o0(@InterfaceC1993ka OoO00 ooO00) {
            if (ooO00 instanceof C3082o0ooOO0O) {
                return ooO00;
            }
            if (ooO00 instanceof AbstractC1137Vp) {
                return null;
            }
            return C0877OooOo0.OooO0o;
        }

        @Override // com.ninja.engine.OoO00.OooO00o
        @InterfaceC0687Ja
        public Object OooOO0(@InterfaceC1993ka OoO00.C0856OooO0Oo c0856OooO0Oo) {
            C1514dx c1514dxO0000OOO = ((AbstractC1137Vp) c0856OooO0Oo.OooO00o).o0000OOO(c0856OooO0Oo);
            if (c1514dxO0000OOO == null) {
                return OOO000.OooO00o;
            }
            Object obj = C2954o0oO0Ooo.OooO0O0;
            if (c1514dxO0000OOO == obj) {
                return obj;
            }
            return null;
        }

        @Override // com.ninja.engine.OoO00.OooO00o
        public void OooOO0O(@InterfaceC1993ka OoO00 ooO00) {
            ((AbstractC1137Vp) ooO00).o0000OOo();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.OooOo00$OooO0oo, reason: case insensitive filesystem */
    public static final class C0882OooO0oo extends OoO00.OooO0OO {
        public final /* synthetic */ AbstractC0878OooOo00 OooO0Oo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0882OooO0oo(OoO00 ooO00, AbstractC0878OooOo00 abstractC0878OooOo00) {
            super(ooO00);
            this.OooO0Oo = abstractC0878OooOo00;
        }

        @Override // com.ninja.engine.AbstractC2614o0O00OoO
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
        public Object OooO(@InterfaceC1993ka OoO00 ooO00) {
            if (this.OooO0Oo.OoooooO()) {
                return null;
            }
            return OOO0.OooO00o();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.OooOo00$OooOO0 */
    public static final class OooOO0 implements InterfaceC0727Kp<C2969o0oOo0<? extends E>> {
        public final /* synthetic */ AbstractC0878OooOo00<E> OooOOoo;

        public OooOO0(AbstractC0878OooOo00<E> abstractC0878OooOo00) {
            this.OooOOoo = abstractC0878OooOo00;
        }

        @Override // com.ninja.engine.InterfaceC0727Kp
        public <R> void OooOooo(@InterfaceC1993ka InterfaceC0787Mp<? super R> interfaceC0787Mp, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super C2969o0oOo0<? extends E>, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4244oo0OO0oo) throws Throwable {
            this.OooOOoo.oo000o(interfaceC0787Mp, 1, interfaceC4244oo0OO0oo);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.OooOo00$OooOO0O */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.channels.AbstractChannel", f = "AbstractChannel.kt", i = {}, l = {633}, m = "receiveCatching-JP2dKIU", n = {}, s = {})
    public static final class OooOO0O extends AbstractC3293oO0O0ooO {
        public int OooOo;
        public /* synthetic */ Object OooOo0O;
        public final /* synthetic */ AbstractC0878OooOo00<E> OooOo0o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooOO0O(AbstractC0878OooOo00<E> abstractC0878OooOo00, InterfaceC3787oOo00OOO<? super OooOO0O> interfaceC3787oOo00OOO) {
            super(interfaceC3787oOo00OOO);
            this.OooOo0o = abstractC0878OooOo00;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            this.OooOo0O = obj;
            this.OooOo |= Integer.MIN_VALUE;
            Object objOooOoo = this.OooOo0o.OooOoo(this);
            return objOooOoo == C4721oooO00O0.OooOO0o() ? objOooOoo : C2969o0oOo0.OooO0O0(objOooOoo);
        }
    }

    public AbstractC0878OooOo00(@InterfaceC0687Ja InterfaceC4234oo0OO00<? super E, C1736hE> interfaceC4234oo0OO00) {
        super(interfaceC4234oo0OO00);
    }

    @Override // com.ninja.engine.InterfaceC1132Vk
    public final void OooO0Oo(@InterfaceC0687Ja CancellationException cancellationException) {
        if (OooO0oO()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new CancellationException(C3453oO0oooo0.OooO00o(this) + " was cancelled");
        }
        OooO0OO(cancellationException);
    }

    @Override // com.ninja.engine.InterfaceC1132Vk
    public boolean OooO0oO() {
        return OooOOOo() != null && OoooooO();
    }

    @Override // com.ninja.engine.InterfaceC1132Vk
    @InterfaceC1993ka
    public final InterfaceC0727Kp<E> OooOOo0() {
        return new OooO(this);
    }

    @Override // com.ninja.engine.InterfaceC1132Vk
    @InterfaceC1993ka
    public final InterfaceC0727Kp<C2969o0oOo0<E>> OooOo0() {
        return new OooOO0(this);
    }

    @Override // com.ninja.engine.InterfaceC1132Vk
    @InterfaceC1993ka
    public InterfaceC0727Kp<E> OooOo0o() {
        return InterfaceC2944o0o0OoO.OooO00o.OooO0O0(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ninja.engine.InterfaceC1132Vk
    @InterfaceC1993ka
    public final Object OooOoO() {
        Object objO00Ooo = o00Ooo();
        if (objO00Ooo == C0877OooOo0.OooO0o) {
            return C2969o0oOo0.OooO0O0.OooO0O0();
        }
        return objO00Ooo instanceof C3082o0ooOO0O ? C2969o0oOo0.OooO0O0.OooO00o(((C3082o0ooOO0O) objO00Ooo).OooOo0O) : C2969o0oOo0.OooO0O0.OooO0OO(objO00Ooo);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ninja.engine.InterfaceC1132Vk
    @InterfaceC0687Ja
    public final Object OooOoo(@InterfaceC1993ka InterfaceC3787oOo00OOO<? super C2969o0oOo0<? extends E>> interfaceC3787oOo00OOO) {
        OooOO0O oooOO0O;
        if (interfaceC3787oOo00OOO instanceof OooOO0O) {
            oooOO0O = (OooOO0O) interfaceC3787oOo00OOO;
            int i = oooOO0O.OooOo;
            if ((i & Integer.MIN_VALUE) != 0) {
                oooOO0O.OooOo = i - Integer.MIN_VALUE;
            } else {
                oooOO0O = new OooOO0O(this, interfaceC3787oOo00OOO);
            }
        } else {
            oooOO0O = new OooOO0O(this, interfaceC3787oOo00OOO);
        }
        Object objO00ooo = oooOO0O.OooOo0O;
        Object objOooOO0o = C4721oooO00O0.OooOO0o();
        int i2 = oooOO0O.OooOo;
        if (i2 == 0) {
            C1301an.OooOOO(objO00ooo);
            Object objO00Ooo = o00Ooo();
            if (objO00Ooo != C0877OooOo0.OooO0o) {
                return objO00Ooo instanceof C3082o0ooOO0O ? C2969o0oOo0.OooO0O0.OooO00o(((C3082o0ooOO0O) objO00Ooo).OooOo0O) : C2969o0oOo0.OooO0O0.OooO0OO(objO00Ooo);
            }
            oooOO0O.OooOo = 1;
            objO00ooo = o00ooo(1, oooOO0O);
            if (objO00ooo == objOooOO0o) {
                return objOooOO0o;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C1301an.OooOOO(objO00ooo);
        }
        return ((C2969o0oOo0) objO00ooo).OooOOOO();
    }

    @Override // com.ninja.engine.InterfaceC1132Vk
    @G
    @InterfaceC0687Ja
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Deprecated in favor of 'receiveCatching'. Please note that the provided replacement does not rethrow channel's close cause as 'receiveOrNull' did, for the detailed replacement please refer to the 'receiveOrNull' documentation", replaceWith = @InterfaceC0661Il(expression = "receiveCatching().getOrNull()", imports = {}))
    public Object OooOooO(@InterfaceC1993ka InterfaceC3787oOo00OOO<? super E> interfaceC3787oOo00OOO) {
        return InterfaceC2944o0o0OoO.OooO00o.OooO0o0(this, interfaceC3787oOo00OOO);
    }

    @Override // com.ninja.engine.InterfaceC1132Vk
    @InterfaceC0687Ja
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Deprecated in the favour of 'tryReceive'. Please note that the provided replacement does not rethrow channel's close cause as 'poll' did, for the precise replacement please refer to the 'poll' documentation", replaceWith = @InterfaceC0661Il(expression = "tryReceive().getOrNull()", imports = {}))
    public E Oooo0oO() {
        return (E) InterfaceC2944o0o0OoO.OooO00o.OooO0Oo(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ninja.engine.InterfaceC1132Vk
    @InterfaceC0687Ja
    public final Object OoooO00(@InterfaceC1993ka InterfaceC3787oOo00OOO<? super E> interfaceC3787oOo00OOO) {
        Object objO00Ooo = o00Ooo();
        return (objO00Ooo == C0877OooOo0.OooO0o || (objO00Ooo instanceof C3082o0ooOO0O)) ? o00ooo(0, interfaceC3787oOo00OOO) : objO00Ooo;
    }

    @Override // com.ninja.engine.AbstractC0908Oooo0oO
    @InterfaceC0687Ja
    public InterfaceC1152Wk<E> OoooOO0() {
        InterfaceC1152Wk<E> interfaceC1152WkOoooOO0 = super.OoooOO0();
        if (interfaceC1152WkOoooOO0 != null && !(interfaceC1152WkOoooOO0 instanceof C3082o0ooOO0O)) {
            o00O0O();
        }
        return interfaceC1152WkOoooOO0;
    }

    @Override // com.ninja.engine.InterfaceC1132Vk
    /* JADX INFO: renamed from: Ooooo00, reason: merged with bridge method [inline-methods] */
    public final boolean OooO0OO(@InterfaceC0687Ja Throwable th) {
        boolean zOooo00o = Oooo00o(th);
        o0OoOo0(zOooo00o);
        return zOooo00o;
    }

    @InterfaceC1993ka
    public final C0881OooO0oO<E> Ooooo0o() {
        return new C0881OooO0oO<>(OooOOoo());
    }

    public final boolean OooooO0(AbstractC1103Uk<? super E> abstractC1103Uk) {
        boolean zOooooOO = OooooOO(abstractC1103Uk);
        if (zOooooOO) {
            o00Oo0();
        }
        return zOooooOO;
    }

    public boolean OooooOO(@InterfaceC1993ka AbstractC1103Uk<? super E> abstractC1103Uk) {
        int iO0000O0O;
        OoO00 ooO00O00000OO;
        if (!Oooooo()) {
            OoO00 ooO00OooOOoo = OooOOoo();
            C0882OooO0oo c0882OooO0oo = new C0882OooO0oo(abstractC1103Uk, this);
            do {
                OoO00 ooO00O00000OO2 = ooO00OooOOoo.o00000OO();
                if (!(!(ooO00O00000OO2 instanceof AbstractC1137Vp))) {
                    return false;
                }
                iO0000O0O = ooO00O00000OO2.o0000O0O(abstractC1103Uk, ooO00OooOOoo, c0882OooO0oo);
                if (iO0000O0O != 1) {
                }
            } while (iO0000O0O != 2);
            return false;
        }
        OoO00 ooO00OooOOoo2 = OooOOoo();
        do {
            ooO00O00000OO = ooO00OooOOoo2.o00000OO();
            if (!(!(ooO00O00000OO instanceof AbstractC1137Vp))) {
                return false;
            }
        } while (!ooO00O00000OO.oo0o0Oo(abstractC1103Uk, ooO00OooOOoo2));
        return true;
    }

    public final <R> boolean OooooOo(InterfaceC0787Mp<? super R> interfaceC0787Mp, InterfaceC4244oo0OO0oo<Object, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4244oo0OO0oo, int i) {
        C0880OooO0o0 c0880OooO0o0 = new C0880OooO0o0(this, interfaceC0787Mp, interfaceC4244oo0OO0oo, i);
        boolean zOooooO0 = OooooO0(c0880OooO0o0);
        if (zOooooO0) {
            interfaceC0787Mp.OooOoOO(c0880OooO0o0);
        }
        return zOooooO0;
    }

    public abstract boolean Oooooo();

    public final boolean Oooooo0() {
        return OooOOoo().o00000O() instanceof InterfaceC1152Wk;
    }

    public abstract boolean OoooooO();

    public final boolean Ooooooo() {
        return !(OooOOoo().o00000O() instanceof AbstractC1137Vp) && OoooooO();
    }

    @Override // com.ninja.engine.InterfaceC1132Vk
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public /* synthetic */ void cancel() {
        OooO0Oo(null);
    }

    @Override // com.ninja.engine.InterfaceC1132Vk
    public boolean isEmpty() {
        return Ooooooo();
    }

    @Override // com.ninja.engine.InterfaceC1132Vk
    @InterfaceC1993ka
    public final InterfaceC2967o0oOOooo<E> iterator() {
        return new OooO00o(this);
    }

    @InterfaceC0687Ja
    public Object o00Ooo() {
        while (true) {
            AbstractC1137Vp abstractC1137VpO000oOoO = o000oOoO();
            if (abstractC1137VpO000oOoO == null) {
                return C0877OooOo0.OooO0o;
            }
            if (abstractC1137VpO000oOoO.o0000OOO(null) != null) {
                abstractC1137VpO000oOoO.o0000O();
                return abstractC1137VpO000oOoO.o0000OO0();
            }
            abstractC1137VpO000oOoO.o0000OOo();
        }
    }

    @InterfaceC0687Ja
    public Object o00o0O(@InterfaceC1993ka InterfaceC0787Mp<?> interfaceC0787Mp) {
        C0881OooO0oO<E> c0881OooO0oOOoooo0o = Ooooo0o();
        Object objOooOO0o = interfaceC0787Mp.OooOO0o(c0881OooO0oOOoooo0o);
        if (objOooOO0o != null) {
            return objOooOO0o;
        }
        c0881OooO0oOOoooo0o.OooOOOO().o0000O();
        return c0881OooO0oOOoooo0o.OooOOOO().o0000OO0();
    }

    public final <R> void o00oO0O(InterfaceC4244oo0OO0oo<Object, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4244oo0OO0oo, InterfaceC0787Mp<? super R> interfaceC0787Mp, int i, Object obj) throws Throwable {
        C2969o0oOo0.OooO0O0 oooO0O0;
        Object objOooO0OO;
        boolean z = obj instanceof C3082o0ooOO0O;
        if (!z) {
            if (i != 1) {
                C1464dE.OooO0Oo(interfaceC4244oo0OO0oo, obj, interfaceC0787Mp.Oooo());
                return;
            }
            oooO0O0 = C2969o0oOo0.OooO0O0;
            if (!z) {
                objOooO0OO = oooO0O0.OooO0OO(obj);
            }
            C1464dE.OooO0Oo(interfaceC4244oo0OO0oo, C2969o0oOo0.OooO0O0(objOooO0OO), interfaceC0787Mp.Oooo());
        }
        if (i == 0) {
            throw Qu.OooOOOo(((C3082o0ooOO0O) obj).o0000OoO());
        }
        if (i != 1 || !interfaceC0787Mp.OooOooo()) {
            return;
        } else {
            oooO0O0 = C2969o0oOo0.OooO0O0;
        }
        objOooO0OO = oooO0O0.OooO00o(((C3082o0ooOO0O) obj).OooOo0O);
        C1464dE.OooO0Oo(interfaceC4244oo0OO0oo, C2969o0oOo0.OooO0O0(objOooO0OO), interfaceC0787Mp.Oooo());
    }

    public final void o00oO0o(InterfaceC2898o0o00o00<?> interfaceC2898o0o00o00, AbstractC1103Uk<?> abstractC1103Uk) {
        interfaceC2898o0o00o00.OooOOO(new OooO0o(abstractC1103Uk));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> Object o00ooo(int i, InterfaceC3787oOo00OOO<? super R> interfaceC3787oOo00OOO) {
        C2897o0o00o0 c2897o0o00o0OooO0O0 = C2896o0o00o.OooO0O0(C4711oooO00.OooO0o0(interfaceC3787oOo00OOO));
        OooO0O0 oooO0O0 = this.OooOOoo == null ? new OooO0O0(c2897o0o00o0OooO0O0, i) : new OooO0OO(c2897o0o00o0OooO0O0, i, this.OooOOoo);
        while (true) {
            if (OooooO0(oooO0O0)) {
                o00oO0o(c2897o0o00o0OooO0O0, oooO0O0);
                break;
            }
            Object objO00Ooo = o00Ooo();
            if (objO00Ooo instanceof C3082o0ooOO0O) {
                oooO0O0.o0000OO((C3082o0ooOO0O) objO00Ooo);
                break;
            }
            if (objO00Ooo != C0877OooOo0.OooO0o) {
                c2897o0o00o0OooO0O0.OoooO0(oooO0O0.o0000OOO(objO00Ooo), oooO0O0.o0000OO0(objO00Ooo));
                break;
            }
        }
        Object objOooOoO = c2897o0o00o0OooO0O0.OooOoO();
        if (objOooOoO == C4721oooO00O0.OooOO0o()) {
            C3773oOo000OO.OooO0OO(interfaceC3787oOo00OOO);
        }
        return objOooOoO;
    }

    public void o0OoOo0(boolean z) {
        C3082o0ooOO0O<?> c3082o0ooOO0OOooOOo = OooOOo();
        if (c3082o0ooOO0OOooOOo == null) {
            throw new IllegalStateException("Cannot happen".toString());
        }
        Object objOooO0OO = C4628ooOo0ooo.OooO0OO(null, 1, null);
        while (true) {
            OoO00 ooO00O00000OO = c3082o0ooOO0OOooOOo.o00000OO();
            if (ooO00O00000OO instanceof OOo) {
                ooOO(objOooO0OO, c3082o0ooOO0OOooOOo);
                return;
            } else if (ooO00O00000OO.o0000()) {
                objOooO0OO = C4628ooOo0ooo.OooO0oo(objOooO0OO, (AbstractC1137Vp) ooO00O00000OO);
            } else {
                ooO00O00000OO.o00000Oo();
            }
        }
    }

    public final <R> void oo000o(InterfaceC0787Mp<? super R> interfaceC0787Mp, int i, InterfaceC4244oo0OO0oo<Object, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4244oo0OO0oo) throws Throwable {
        while (!interfaceC0787Mp.Oooo0O0()) {
            if (!Ooooooo()) {
                Object objO00o0O = o00o0O(interfaceC0787Mp);
                if (objO00o0O == C0934Op.OooO0Oo()) {
                    return;
                }
                if (objO00o0O != C0877OooOo0.OooO0o && objO00o0O != C2954o0oO0Ooo.OooO0O0) {
                    o00oO0O(interfaceC4244oo0OO0oo, interfaceC0787Mp, i, objO00o0O);
                }
            } else if (OooooOo(interfaceC0787Mp, interfaceC4244oo0OO0oo, i)) {
                return;
            }
        }
    }

    public void ooOO(@InterfaceC1993ka Object obj, @InterfaceC1993ka C3082o0ooOO0O<?> c3082o0ooOO0O) {
        if (obj == null) {
            return;
        }
        if (!(obj instanceof ArrayList)) {
            ((AbstractC1137Vp) obj).o0000OO(c3082o0ooOO0O);
            return;
        }
        ArrayList arrayList = (ArrayList) obj;
        int size = arrayList.size();
        while (true) {
            size--;
            if (-1 >= size) {
                return;
            } else {
                ((AbstractC1137Vp) arrayList.get(size)).o0000OO(c3082o0ooOO0O);
            }
        }
    }

    public void o00O0O() {
    }

    public void o00Oo0() {
    }
}
