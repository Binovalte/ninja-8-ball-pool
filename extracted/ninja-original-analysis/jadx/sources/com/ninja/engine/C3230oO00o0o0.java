package com.ninja.engine;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: com.ninja.engine.oO00o0o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC5546yb
public final class C3230oO00o0o0<E> implements InterfaceC2792o0Oo0OOO<E> {

    @InterfaceC1993ka
    @Deprecated
    public static final C1514dx OooOo;
    public static final /* synthetic */ AtomicIntegerFieldUpdater OooOo0;
    public static final /* synthetic */ AtomicReferenceFieldUpdater OooOo00;
    public static final /* synthetic */ AtomicReferenceFieldUpdater OooOo0O;

    @InterfaceC1993ka
    @Deprecated
    public static final OooO0OO<Object> OooOoO0;

    @InterfaceC1993ka
    private volatile /* synthetic */ Object _state;

    @InterfaceC1993ka
    private volatile /* synthetic */ int _updating;

    @InterfaceC1993ka
    private volatile /* synthetic */ Object onCloseHandler;

    @InterfaceC1993ka
    public static final OooO0O0 OooOOoo = new OooO0O0(null);

    @InterfaceC1993ka
    @Deprecated
    public static final OooO00o OooOo0o = new OooO00o(null);

    /* JADX INFO: renamed from: com.ninja.engine.oO00o0o0$OooO00o */
    public static final class OooO00o {

        @InterfaceC0687Ja
        @InterfaceC4816oooOoo0
        public final Throwable OooO00o;

        public OooO00o(@InterfaceC0687Ja Throwable th) {
            this.OooO00o = th;
        }

        @InterfaceC1993ka
        public final Throwable OooO00o() {
            Throwable th = this.OooO00o;
            return th == null ? new C3094o0ooo0(C2973o0oOo0O.OooO00o) : th;
        }

        @InterfaceC1993ka
        public final Throwable OooO0O0() {
            Throwable th = this.OooO00o;
            return th == null ? new IllegalStateException(C2973o0oOo0O.OooO00o) : th;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO00o0o0$OooO0O0 */
    public static final class OooO0O0 {
        public OooO0O0() {
        }

        public /* synthetic */ OooO0O0(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO00o0o0$OooO0OO */
    public static final class OooO0OO<E> {

        @InterfaceC0687Ja
        @InterfaceC4816oooOoo0
        public final Object OooO00o;

        @InterfaceC0687Ja
        @InterfaceC4816oooOoo0
        public final C3231OooO0Oo<E>[] OooO0O0;

        public OooO0OO(@InterfaceC0687Ja Object obj, @InterfaceC0687Ja C3231OooO0Oo<E>[] c3231OooO0OoArr) {
            this.OooO00o = obj;
            this.OooO0O0 = c3231OooO0OoArr;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO00o0o0$OooO0Oo, reason: case insensitive filesystem */
    public static final class C3231OooO0Oo<E> extends C3229oO00o0o<E> implements InterfaceC1132Vk<E> {

        @InterfaceC1993ka
        public final C3230oO00o0o0<E> OooOo;

        public C3231OooO0Oo(@InterfaceC1993ka C3230oO00o0o0<E> c3230oO00o0o0) {
            super(null);
            this.OooOo = c3230oO00o0o0;
        }

        @Override // com.ninja.engine.C3229oO00o0o, com.ninja.engine.AbstractC0908Oooo0oO
        @InterfaceC1993ka
        public Object Oooo0O0(E e) {
            return super.Oooo0O0(e);
        }

        @Override // com.ninja.engine.C3229oO00o0o, com.ninja.engine.AbstractC0878OooOo00
        public void o0OoOo0(boolean z) {
            if (z) {
                this.OooOo.OooO0oO(this);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO00o0o0$OooO0o0, reason: case insensitive filesystem */
    public static final class C3232OooO0o0 implements InterfaceC0758Lp<E, InterfaceC1157Wp<? super E>> {
        public final /* synthetic */ C3230oO00o0o0<E> OooOOoo;

        public C3232OooO0o0(C3230oO00o0o0<E> c3230oO00o0o0) {
            this.OooOOoo = c3230oO00o0o0;
        }

        @Override // com.ninja.engine.InterfaceC0758Lp
        public <R> void OooOo(@InterfaceC1993ka InterfaceC0787Mp<? super R> interfaceC0787Mp, E e, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super InterfaceC1157Wp<? super E>, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4244oo0OO0oo) {
            this.OooOOoo.OooOOO(interfaceC0787Mp, e, interfaceC4244oo0OO0oo);
        }
    }

    static {
        C1514dx c1514dx = new C1514dx("UNDEFINED");
        OooOo = c1514dx;
        OooOoO0 = new OooO0OO<>(c1514dx, null);
        OooOo00 = AtomicReferenceFieldUpdater.newUpdater(C3230oO00o0o0.class, Object.class, "_state");
        OooOo0 = AtomicIntegerFieldUpdater.newUpdater(C3230oO00o0o0.class, "_updating");
        OooOo0O = AtomicReferenceFieldUpdater.newUpdater(C3230oO00o0o0.class, Object.class, "onCloseHandler");
    }

    public C3230oO00o0o0() {
        this._state = OooOoO0;
        this._updating = 0;
        this.onCloseHandler = null;
    }

    private final void OooOO0o(Throwable th) {
        C1514dx c1514dx;
        Object obj = this.onCloseHandler;
        if (obj == null || obj == (c1514dx = C0877OooOo0.OooO0oo) || !C0902Oooo0o.OooO00o(OooOo0O, this, obj, c1514dx)) {
            return;
        }
        ((InterfaceC4234oo0OO00) YB.OooOOo0(obj, 1)).OooOoO(th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <R> void OooOOO(InterfaceC0787Mp<? super R> interfaceC0787Mp, E e, InterfaceC4244oo0OO0oo<? super InterfaceC1157Wp<? super E>, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4244oo0OO0oo) {
        if (interfaceC0787Mp.OooOooo()) {
            OooO00o oooO00oOooOOO0 = OooOOO0(e);
            if (oooO00oOooOOO0 != null) {
                interfaceC0787Mp.OooooO0(oooO00oOooOOO0.OooO00o());
            } else {
                C1464dE.OooO0Oo(interfaceC4244oo0OO0oo, this, interfaceC0787Mp.Oooo());
            }
        }
    }

    public final E OooO() throws Throwable {
        Object obj = this._state;
        if (obj instanceof OooO00o) {
            throw ((OooO00o) obj).OooO0O0();
        }
        if (obj instanceof OooO0OO) {
            E e = (E) ((OooO0OO) obj).OooO00o;
            if (e != OooOo) {
                return e;
            }
            throw new IllegalStateException("No value");
        }
        throw new IllegalStateException(("Invalid state " + obj).toString());
    }

    @Override // com.ninja.engine.InterfaceC2792o0Oo0OOO
    public void OooO0Oo(@InterfaceC0687Ja CancellationException cancellationException) {
        OooO0OO(cancellationException);
    }

    @Override // com.ninja.engine.InterfaceC1157Wp
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Deprecated in the favour of 'trySend' method", replaceWith = @InterfaceC0661Il(expression = "trySend(element).isSuccess", imports = {}))
    public boolean OooO0o(E e) {
        return InterfaceC2792o0Oo0OOO.OooO00o.OooO0OO(this, e);
    }

    public final C3231OooO0Oo<E>[] OooO0o0(C3231OooO0Oo<E>[] c3231OooO0OoArr, C3231OooO0Oo<E> c3231OooO0Oo) {
        return c3231OooO0OoArr == null ? new C3231OooO0Oo[]{c3231OooO0Oo} : (C3231OooO0Oo[]) C2602o0O000o0.o00OO(c3231OooO0OoArr, c3231OooO0Oo);
    }

    public final void OooO0oO(C3231OooO0Oo<E> c3231OooO0Oo) {
        Object obj;
        Object obj2;
        C3231OooO0Oo<E>[] c3231OooO0OoArr;
        do {
            obj = this._state;
            if (obj instanceof OooO00o) {
                return;
            }
            if (!(obj instanceof OooO0OO)) {
                throw new IllegalStateException(("Invalid state " + obj).toString());
            }
            OooO0OO oooO0OO = (OooO0OO) obj;
            obj2 = oooO0OO.OooO00o;
            c3231OooO0OoArr = oooO0OO.OooO0O0;
            C4897ooooo0.OooOOO0(c3231OooO0OoArr);
        } while (!C0902Oooo0o.OooO00o(OooOo00, this, obj, new OooO0OO(obj2, OooOOOo(c3231OooO0OoArr, c3231OooO0Oo))));
    }

    @InterfaceC0687Ja
    public final E OooOO0O() {
        Object obj = this._state;
        if (obj instanceof OooO00o) {
            return null;
        }
        if (!(obj instanceof OooO0OO)) {
            throw new IllegalStateException(("Invalid state " + obj).toString());
        }
        C1514dx c1514dx = OooOo;
        E e = (E) ((OooO0OO) obj).OooO00o;
        if (e == c1514dx) {
            return null;
        }
        return e;
    }

    public final OooO00o OooOOO0(E e) {
        Object obj;
        if (!OooOo0.compareAndSet(this, 0, 1)) {
            return null;
        }
        do {
            try {
                obj = this._state;
                if (obj instanceof OooO00o) {
                    OooO00o oooO00o = (OooO00o) obj;
                    this._updating = 0;
                    return oooO00o;
                }
                if (!(obj instanceof OooO0OO)) {
                    throw new IllegalStateException(("Invalid state " + obj).toString());
                }
            } catch (Throwable th) {
                this._updating = 0;
                throw th;
            }
        } while (!C0902Oooo0o.OooO00o(OooOo00, this, obj, new OooO0OO(e, ((OooO0OO) obj).OooO0O0)));
        C3231OooO0Oo<E>[] c3231OooO0OoArr = ((OooO0OO) obj).OooO0O0;
        if (c3231OooO0OoArr != null) {
            for (C3231OooO0Oo<E> c3231OooO0Oo : c3231OooO0OoArr) {
                c3231OooO0Oo.Oooo0O0(e);
            }
        }
        this._updating = 0;
        return null;
    }

    @Override // com.ninja.engine.InterfaceC1157Wp
    public void OooOOOO(@InterfaceC1993ka InterfaceC4234oo0OO00<? super Throwable, C1736hE> interfaceC4234oo0OO00) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = OooOo0O;
        if (C0902Oooo0o.OooO00o(atomicReferenceFieldUpdater, this, null, interfaceC4234oo0OO00)) {
            Object obj = this._state;
            if ((obj instanceof OooO00o) && C0902Oooo0o.OooO00o(atomicReferenceFieldUpdater, this, interfaceC4234oo0OO00, C0877OooOo0.OooO0oo)) {
                interfaceC4234oo0OO00.OooOoO(((OooO00o) obj).OooO00o);
                return;
            }
            return;
        }
        Object obj2 = this.onCloseHandler;
        if (obj2 == C0877OooOo0.OooO0oo) {
            throw new IllegalStateException("Another handler was already registered and successfully invoked");
        }
        throw new IllegalStateException("Another handler was already registered: " + obj2);
    }

    public final C3231OooO0Oo<E>[] OooOOOo(C3231OooO0Oo<E>[] c3231OooO0OoArr, C3231OooO0Oo<E> c3231OooO0Oo) {
        int length = c3231OooO0OoArr.length;
        int iOO000OOo = C2585o0O000o.oO000OOo(c3231OooO0OoArr, c3231OooO0Oo);
        if (length == 1) {
            return null;
        }
        C3231OooO0Oo<E>[] c3231OooO0OoArr2 = new C3231OooO0Oo[length - 1];
        C2602o0O000o0.o00000Oo(c3231OooO0OoArr, c3231OooO0OoArr2, 0, 0, iOO000OOo, 6, null);
        C2602o0O000o0.o00000Oo(c3231OooO0OoArr, c3231OooO0OoArr2, iOO000OOo, iOO000OOo + 1, 0, 8, null);
        return c3231OooO0OoArr2;
    }

    @Override // com.ninja.engine.InterfaceC1157Wp
    public boolean Oooo() {
        return this._state instanceof OooO00o;
    }

    @Override // com.ninja.engine.InterfaceC1157Wp
    @InterfaceC1993ka
    public InterfaceC0758Lp<E, InterfaceC1157Wp<E>> Oooo00O() {
        return new C3232OooO0o0(this);
    }

    @Override // com.ninja.engine.InterfaceC2792o0Oo0OOO
    /* JADX INFO: renamed from: Oooo00o, reason: merged with bridge method [inline-methods] */
    public boolean OooO0OO(@InterfaceC0687Ja Throwable th) {
        Object obj;
        int i;
        do {
            obj = this._state;
            if (obj instanceof OooO00o) {
                return false;
            }
            if (!(obj instanceof OooO0OO)) {
                throw new IllegalStateException(("Invalid state " + obj).toString());
            }
        } while (!C0902Oooo0o.OooO00o(OooOo00, this, obj, th == null ? OooOo0o : new OooO00o(th)));
        C3231OooO0Oo<E>[] c3231OooO0OoArr = ((OooO0OO) obj).OooO0O0;
        if (c3231OooO0OoArr != null) {
            for (C3231OooO0Oo<E> c3231OooO0Oo : c3231OooO0OoArr) {
                c3231OooO0Oo.OooO0OO(th);
            }
        }
        OooOO0o(th);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ninja.engine.InterfaceC2792o0Oo0OOO
    @InterfaceC1993ka
    public InterfaceC1132Vk<E> Oooo0o0() {
        Object obj;
        OooO0OO oooO0OO;
        C3231OooO0Oo c3231OooO0Oo = new C3231OooO0Oo(this);
        do {
            obj = this._state;
            if (obj instanceof OooO00o) {
                c3231OooO0Oo.OooO0OO(((OooO00o) obj).OooO00o);
                return c3231OooO0Oo;
            }
            if (!(obj instanceof OooO0OO)) {
                throw new IllegalStateException(("Invalid state " + obj).toString());
            }
            oooO0OO = (OooO0OO) obj;
            Object obj2 = oooO0OO.OooO00o;
            if (obj2 != OooOo) {
                c3231OooO0Oo.Oooo0O0(obj2);
            }
        } while (!C0902Oooo0o.OooO00o(OooOo00, this, obj, new OooO0OO(oooO0OO.OooO00o, OooO0o0(oooO0OO.OooO0O0, c3231OooO0Oo))));
        return c3231OooO0Oo;
    }

    @Override // com.ninja.engine.InterfaceC1157Wp
    @InterfaceC1993ka
    public Object Oooo0oo(E e) {
        OooO00o oooO00oOooOOO0 = OooOOO0(e);
        return oooO00oOooOOO0 != null ? C2969o0oOo0.OooO0O0.OooO00o(oooO00oOooOOO0.OooO00o()) : C2969o0oOo0.OooO0O0.OooO0OO(C1736hE.OooO00o);
    }

    @Override // com.ninja.engine.InterfaceC1157Wp
    @InterfaceC0687Ja
    public Object OoooOOo(E e, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) throws Throwable {
        OooO00o oooO00oOooOOO0 = OooOOO0(e);
        if (oooO00oOooOOO0 != null) {
            throw oooO00oOooOOO0.OooO00o();
        }
        if (C4721oooO00O0.OooOO0o() == null) {
            return null;
        }
        return C1736hE.OooO00o;
    }

    public C3230oO00o0o0(E e) {
        this();
        OooOo00.lazySet(this, new OooO0OO(e, null));
    }

    public static /* synthetic */ void OooOO0() {
    }
}
