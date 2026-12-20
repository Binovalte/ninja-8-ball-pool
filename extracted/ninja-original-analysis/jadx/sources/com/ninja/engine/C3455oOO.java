package com.ninja.engine;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: com.ninja.engine.oOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3455oOO<T> extends AbstractC3623oOOOoO<T> implements InterfaceC3365oO0o0O, InterfaceC3787oOo00OOO<T> {
    public static final /* synthetic */ AtomicReferenceFieldUpdater OooOoO = AtomicReferenceFieldUpdater.newUpdater(C3455oOO.class, Object.class, "_reusableCancellableContinuation");

    @InterfaceC0687Ja
    @InterfaceC4816oooOoo0
    public Object OooOo;

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public final AbstractC3343oO0Ooo OooOo0O;

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public final InterfaceC3787oOo00OOO<T> OooOo0o;

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public final Object OooOoO0;

    @InterfaceC1993ka
    private volatile /* synthetic */ Object _reusableCancellableContinuation;

    /* JADX WARN: Multi-variable type inference failed */
    public C3455oOO(@InterfaceC1993ka AbstractC3343oO0Ooo abstractC3343oO0Ooo, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO) {
        super(-1);
        this.OooOo0O = abstractC3343oO0Ooo;
        this.OooOo0o = interfaceC3787oOo00OOO;
        this.OooOo = C3558oOOO000.OooO00o;
        this.OooOoO0 = Xy.OooO0O0(OooO());
        this._reusableCancellableContinuation = null;
    }

    @Override // com.ninja.engine.InterfaceC3787oOo00OOO
    @InterfaceC1993ka
    public InterfaceC3333oO0OoO OooO() {
        return this.OooOo0o.OooO();
    }

    @Override // com.ninja.engine.AbstractC3623oOOOoO
    public void OooO0O0(@InterfaceC0687Ja Object obj, @InterfaceC1993ka Throwable th) {
        if (obj instanceof C4584ooOOoOOo) {
            ((C4584ooOOoOOo) obj).OooO0O0.OooOoO(th);
        }
    }

    @Override // com.ninja.engine.AbstractC3623oOOOoO
    @InterfaceC0687Ja
    public Object OooOO0() {
        Object obj = this.OooOo;
        this.OooOo = C3558oOOO000.OooO00o;
        return obj;
    }

    public final void OooOO0O() {
        while (this._reusableCancellableContinuation == C3558oOOO000.OooO0O0) {
        }
    }

    @InterfaceC0687Ja
    public final C2897o0o00o0<T> OooOO0o() {
        while (true) {
            Object obj = this._reusableCancellableContinuation;
            if (obj == null) {
                this._reusableCancellableContinuation = C3558oOOO000.OooO0O0;
                return null;
            }
            if (obj instanceof C2897o0o00o0) {
                if (C0902Oooo0o.OooO00o(OooOoO, this, obj, C3558oOOO000.OooO0O0)) {
                    return (C2897o0o00o0) obj;
                }
            } else if (obj != C3558oOOO000.OooO0O0 && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
    }

    public final void OooOOOO(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, T t) {
        this.OooOo = t;
        this.OooOo0 = 1;
        this.OooOo0O.o0000Oo0(interfaceC3333oO0OoO, this);
    }

    public final C2897o0o00o0<?> OooOOo0() {
        Object obj = this._reusableCancellableContinuation;
        if (obj instanceof C2897o0o00o0) {
            return (C2897o0o00o0) obj;
        }
        return null;
    }

    public final boolean OooOOoo() {
        return this._reusableCancellableContinuation != null;
    }

    public final void OooOo(@InterfaceC1993ka Object obj, @InterfaceC0687Ja InterfaceC4234oo0OO00<? super Throwable, C1736hE> interfaceC4234oo0OO00) {
        Object objOooO0OO = C3204oO00OOoo.OooO0OO(obj, interfaceC4234oo0OO00);
        if (this.OooOo0O.o0000Oo(OooO())) {
            this.OooOo = objOooO0OO;
            this.OooOo0 = 1;
            this.OooOo0O.o0000OOo(OooO(), this);
            return;
        }
        AbstractC3818oOoO abstractC3818oOoOOooO0O0 = Zy.OooO00o.OooO0O0();
        if (abstractC3818oOoOOooO0O0.o000()) {
            this.OooOo = objOooO0OO;
            this.OooOo0 = 1;
            abstractC3818oOoOOooO0O0.o0000oO0(this);
            return;
        }
        abstractC3818oOoOOooO0O0.o0000oOo(true);
        try {
            InterfaceC4709oooO interfaceC4709oooO = (InterfaceC4709oooO) OooO().OooO0O0(InterfaceC4709oooO.OooOO0O);
            if (interfaceC4709oooO == null || interfaceC4709oooO.OooO0o0()) {
                InterfaceC3787oOo00OOO<T> interfaceC3787oOo00OOO = this.OooOo0o;
                Object obj2 = this.OooOoO0;
                InterfaceC3333oO0OoO interfaceC3333oO0OoOOooO = interfaceC3787oOo00OOO.OooO();
                Object objOooO0OO2 = Xy.OooO0OO(interfaceC3333oO0OoOOooO, obj2);
                C1393cE<?> c1393cEOooO0oO = objOooO0OO2 != Xy.OooO00o ? C3344oO0Ooo0.OooO0oO(interfaceC3787oOo00OOO, interfaceC3333oO0OoOOooO, objOooO0OO2) : null;
                try {
                    this.OooOo0o.OooOo0O(obj);
                    C1736hE c1736hE = C1736hE.OooO00o;
                    C4631ooOoO000.OooO0Oo(1);
                    if (c1393cEOooO0oO == null || c1393cEOooO0oO.o000Oo()) {
                        Xy.OooO00o(interfaceC3333oO0OoOOooO, objOooO0OO2);
                    }
                    C4631ooOoO000.OooO0OO(1);
                } finally {
                    C4631ooOoO000.OooO0Oo(1);
                    if (c1393cEOooO0oO == null || c1393cEOooO0oO.o000Oo()) {
                        Xy.OooO00o(interfaceC3333oO0OoOOooO, objOooO0OO2);
                    }
                    C4631ooOoO000.OooO0OO(1);
                }
            } else {
                CancellationException cancellationExceptionOoooO0O = interfaceC4709oooO.OoooO0O();
                OooO0O0(objOooO0OO, cancellationExceptionOoooO0O);
                C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
                OooOo0O(C1241Zm.OooO0O0(C1301an.OooO00o(cancellationExceptionOoooO0O)));
            }
            while (abstractC3818oOoOOooO0O0.o000O0o()) {
            }
        } catch (Throwable th) {
            try {
                OooO0oo(th, null);
            } finally {
                C4631ooOoO000.OooO0Oo(1);
                abstractC3818oOoOOooO0O0.o0000o0O(true);
                C4631ooOoO000.OooO0OO(1);
            }
        }
    }

    public final boolean OooOo0(@InterfaceC1993ka Throwable th) {
        while (true) {
            Object obj = this._reusableCancellableContinuation;
            C1514dx c1514dx = C3558oOOO000.OooO0O0;
            if (C4897ooooo0.OooO0oO(obj, c1514dx)) {
                if (C0902Oooo0o.OooO00o(OooOoO, this, c1514dx, th)) {
                    return true;
                }
            } else {
                if (obj instanceof Throwable) {
                    return true;
                }
                if (C0902Oooo0o.OooO00o(OooOoO, this, obj, null)) {
                    return false;
                }
            }
        }
    }

    @Override // com.ninja.engine.InterfaceC3365oO0o0O
    @InterfaceC0687Ja
    public InterfaceC3365oO0o0O OooOo00() {
        InterfaceC3787oOo00OOO<T> interfaceC3787oOo00OOO = this.OooOo0o;
        if (interfaceC3787oOo00OOO instanceof InterfaceC3365oO0o0O) {
            return (InterfaceC3365oO0o0O) interfaceC3787oOo00OOO;
        }
        return null;
    }

    @Override // com.ninja.engine.InterfaceC3787oOo00OOO
    public void OooOo0O(@InterfaceC1993ka Object obj) {
        InterfaceC3333oO0OoO interfaceC3333oO0OoOOooO = this.OooOo0o.OooO();
        Object objOooO0Oo = C3204oO00OOoo.OooO0Oo(obj, null, 1, null);
        if (this.OooOo0O.o0000Oo(interfaceC3333oO0OoOOooO)) {
            this.OooOo = objOooO0Oo;
            this.OooOo0 = 0;
            this.OooOo0O.o0000OOo(interfaceC3333oO0OoOOooO, this);
            return;
        }
        AbstractC3818oOoO abstractC3818oOoOOooO0O0 = Zy.OooO00o.OooO0O0();
        if (abstractC3818oOoOOooO0O0.o000()) {
            this.OooOo = objOooO0Oo;
            this.OooOo0 = 0;
            abstractC3818oOoOOooO0O0.o0000oO0(this);
            return;
        }
        abstractC3818oOoOOooO0O0.o0000oOo(true);
        try {
            InterfaceC3333oO0OoO interfaceC3333oO0OoOOooO2 = OooO();
            Object objOooO0OO = Xy.OooO0OO(interfaceC3333oO0OoOOooO2, this.OooOoO0);
            try {
                this.OooOo0o.OooOo0O(obj);
                C1736hE c1736hE = C1736hE.OooO00o;
                Xy.OooO00o(interfaceC3333oO0OoOOooO2, objOooO0OO);
                while (abstractC3818oOoOOooO0O0.o000O0o()) {
                }
            } catch (Throwable th) {
                Xy.OooO00o(interfaceC3333oO0OoOOooO2, objOooO0OO);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                OooO0oo(th2, null);
            } finally {
                abstractC3818oOoOOooO0O0.o0000o0O(true);
            }
        }
    }

    public final void OooOo0o() {
        OooOO0O();
        C2897o0o00o0<?> c2897o0o00o0OooOOo0 = OooOOo0();
        if (c2897o0o00o0OooOOo0 != null) {
            c2897o0o00o0OooOOo0.OooOo0();
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0029 A[DONT_GENERATE] */
    public final void OooOoO(@InterfaceC1993ka Object obj) {
        InterfaceC3787oOo00OOO<T> interfaceC3787oOo00OOO = this.OooOo0o;
        Object obj2 = this.OooOoO0;
        InterfaceC3333oO0OoO interfaceC3333oO0OoOOooO = interfaceC3787oOo00OOO.OooO();
        Object objOooO0OO = Xy.OooO0OO(interfaceC3333oO0OoOOooO, obj2);
        C1393cE<?> c1393cEOooO0oO = objOooO0OO != Xy.OooO00o ? C3344oO0Ooo0.OooO0oO(interfaceC3787oOo00OOO, interfaceC3333oO0OoOOooO, objOooO0OO) : null;
        try {
            this.OooOo0o.OooOo0O(obj);
            C1736hE c1736hE = C1736hE.OooO00o;
        } finally {
            C4631ooOoO000.OooO0Oo(1);
            if (c1393cEOooO0oO == null || c1393cEOooO0oO.o000Oo()) {
                Xy.OooO00o(interfaceC3333oO0OoOOooO, objOooO0OO);
            }
            C4631ooOoO000.OooO0OO(1);
        }
    }

    public final boolean OooOoO0(@InterfaceC0687Ja Object obj) {
        InterfaceC4709oooO interfaceC4709oooO = (InterfaceC4709oooO) OooO().OooO0O0(InterfaceC4709oooO.OooOO0O);
        if (interfaceC4709oooO == null || interfaceC4709oooO.OooO0o0()) {
            return false;
        }
        CancellationException cancellationExceptionOoooO0O = interfaceC4709oooO.OoooO0O();
        OooO0O0(obj, cancellationExceptionOoooO0O);
        C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
        OooOo0O(C1241Zm.OooO0O0(C1301an.OooO00o(cancellationExceptionOoooO0O)));
        return true;
    }

    @InterfaceC0687Ja
    public final Throwable OooOoOO(@InterfaceC1993ka InterfaceC2898o0o00o00<?> interfaceC2898o0o00o00) {
        C1514dx c1514dx;
        do {
            Object obj = this._reusableCancellableContinuation;
            c1514dx = C3558oOOO000.OooO0O0;
            if (obj != c1514dx) {
                if (obj instanceof Throwable) {
                    if (C0902Oooo0o.OooO00o(OooOoO, this, obj, null)) {
                        return (Throwable) obj;
                    }
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        } while (!C0902Oooo0o.OooO00o(OooOoO, this, c1514dx, interfaceC2898o0o00o00));
        return null;
    }

    @Override // com.ninja.engine.InterfaceC3365oO0o0O
    @InterfaceC0687Ja
    public StackTraceElement Oooo0OO() {
        return null;
    }

    @InterfaceC1993ka
    public String toString() {
        return "DispatchedContinuation[" + this.OooOo0O + ", " + C3453oO0oooo0.OooO0OO(this.OooOo0o) + ']';
    }

    public static /* synthetic */ void OooOOo() {
    }

    @Override // com.ninja.engine.AbstractC3623oOOOoO
    @InterfaceC1993ka
    public InterfaceC3787oOo00OOO<T> OooO0Oo() {
        return this;
    }
}
