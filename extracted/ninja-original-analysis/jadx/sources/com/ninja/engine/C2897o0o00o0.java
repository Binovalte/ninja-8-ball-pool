package com.ninja.engine;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: com.ninja.engine.o0o00o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC5299ui
public class C2897o0o00o0<T> extends AbstractC3623oOOOoO<T> implements InterfaceC2898o0o00o00<T>, InterfaceC3365oO0o0O {

    @InterfaceC0687Ja
    public oOOO0OO0 OooOo;

    @InterfaceC1993ka
    public final InterfaceC3787oOo00OOO<T> OooOo0O;

    @InterfaceC1993ka
    public final InterfaceC3333oO0OoO OooOo0o;

    @InterfaceC1993ka
    private volatile /* synthetic */ int _decision;

    @InterfaceC1993ka
    private volatile /* synthetic */ Object _state;
    public static final /* synthetic */ AtomicIntegerFieldUpdater OooOoO0 = AtomicIntegerFieldUpdater.newUpdater(C2897o0o00o0.class, "_decision");
    public static final /* synthetic */ AtomicReferenceFieldUpdater OooOoO = AtomicReferenceFieldUpdater.newUpdater(C2897o0o00o0.class, Object.class, "_state");

    /* JADX WARN: Multi-variable type inference failed */
    public C2897o0o00o0(@InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO, int i) {
        super(i);
        this.OooOo0O = interfaceC3787oOo00OOO;
        this.OooOo0o = interfaceC3787oOo00OOO.OooO();
        this._decision = 0;
        this._state = C2817o0OoO0o.OooOOoo;
    }

    private final boolean OooOooO() {
        return C3557oOOO00.OooO0Oo(this.OooOo0) && ((C3455oOO) this.OooOo0O).OooOOoo();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void Oooo0oo(C2897o0o00o0 c2897o0o00o0, Object obj, int i, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i2, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
        }
        if ((i2 & 4) != 0) {
            interfaceC4234oo0OO00 = null;
        }
        c2897o0o00o0.Oooo0oO(obj, i, interfaceC4234oo0OO00);
    }

    private final boolean OoooO00() {
        do {
            int i = this._decision;
            if (i != 0) {
                if (i == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed".toString());
            }
        } while (!OooOoO0.compareAndSet(this, 0, 2));
        return true;
    }

    private final boolean OoooOO0() {
        do {
            int i = this._decision;
            if (i != 0) {
                if (i == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended".toString());
            }
        } while (!OooOoO0.compareAndSet(this, 0, 1));
        return true;
    }

    @Override // com.ninja.engine.InterfaceC3787oOo00OOO
    @InterfaceC1993ka
    public InterfaceC3333oO0OoO OooO() {
        return this.OooOo0o;
    }

    @Override // com.ninja.engine.AbstractC3623oOOOoO
    public void OooO0O0(@InterfaceC0687Ja Object obj, @InterfaceC1993ka Throwable th) {
        while (true) {
            Object obj2 = this._state;
            if (obj2 instanceof InterfaceC1821ia) {
                throw new IllegalStateException("Not completed".toString());
            }
            if (obj2 instanceof C3790oOo00Oo0) {
                return;
            }
            if (obj2 instanceof C3200oO00OOO) {
                C3200oO00OOO c3200oO00OOO = (C3200oO00OOO) obj2;
                if (!(!c3200oO00OOO.OooO0oo())) {
                    throw new IllegalStateException("Must be called at most once".toString());
                }
                if (C0902Oooo0o.OooO00o(OooOoO, this, obj2, C3200oO00OOO.OooO0oO(c3200oO00OOO, null, null, null, null, th, 15, null))) {
                    c3200oO00OOO.OooO(this, th);
                    return;
                }
            } else if (C0902Oooo0o.OooO00o(OooOoO, this, obj2, new C3200oO00OOO(obj2, null, null, null, th, 14, null))) {
                return;
            }
        }
    }

    @Override // com.ninja.engine.InterfaceC2898o0o00o00
    public boolean OooO0OO(@InterfaceC0687Ja Throwable th) {
        Object obj;
        boolean z;
        do {
            obj = this._state;
            if (!(obj instanceof InterfaceC1821ia)) {
                return false;
            }
            z = obj instanceof AbstractC2890o0o00OOO;
        } while (!C0902Oooo0o.OooO00o(OooOoO, this, obj, new C2904o0o00oo(this, th, z)));
        AbstractC2890o0o00OOO abstractC2890o0o00OOO = z ? (AbstractC2890o0o00OOO) obj : null;
        if (abstractC2890o0o00OOO != null) {
            OooOO0o(abstractC2890o0o00OOO, th);
        }
        OooOo0o();
        OooOo(this.OooOo0);
        return true;
    }

    @Override // com.ninja.engine.AbstractC3623oOOOoO
    @InterfaceC1993ka
    public final InterfaceC3787oOo00OOO<T> OooO0Oo() {
        return this.OooOo0O;
    }

    @Override // com.ninja.engine.AbstractC3623oOOOoO
    @InterfaceC0687Ja
    public Throwable OooO0o(@InterfaceC0687Ja Object obj) {
        Throwable thOooO0o = super.OooO0o(obj);
        if (thOooO0o != null) {
            return thOooO0o;
        }
        return null;
    }

    @Override // com.ninja.engine.InterfaceC2898o0o00o00
    public boolean OooO0o0() {
        return OooOoOO() instanceof InterfaceC1821ia;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ninja.engine.AbstractC3623oOOOoO
    public <T> T OooO0oO(@InterfaceC0687Ja Object obj) {
        return obj instanceof C3200oO00OOO ? (T) ((C3200oO00OOO) obj).OooO00o : obj;
    }

    @Override // com.ninja.engine.AbstractC3623oOOOoO
    @InterfaceC0687Ja
    public Object OooOO0() {
        return OooOoOO();
    }

    public final Void OooOO0O(Object obj) {
        throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
    }

    public final void OooOO0o(@InterfaceC1993ka AbstractC2890o0o00OOO abstractC2890o0o00OOO, @InterfaceC0687Ja Throwable th) {
        try {
            abstractC2890o0o00OOO.OooO0OO(th);
        } catch (Throwable th2) {
            C3361oO0o0000.OooO0O0(OooO(), new C3406oO0oOOO0("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    @Override // com.ninja.engine.InterfaceC2898o0o00o00
    public void OooOOO(@InterfaceC1993ka InterfaceC4234oo0OO00<? super Throwable, C1736hE> interfaceC4234oo0OO00) {
        AbstractC2890o0o00OOO abstractC2890o0o00OOOOooOooo = OooOooo(interfaceC4234oo0OO00);
        while (true) {
            Object obj = this._state;
            if (obj instanceof C2817o0OoO0o) {
                if (C0902Oooo0o.OooO00o(OooOoO, this, obj, abstractC2890o0o00OOOOooOooo)) {
                    return;
                }
            } else if (obj instanceof AbstractC2890o0o00OOO) {
                Oooo000(interfaceC4234oo0OO00, obj);
            } else {
                if (obj instanceof C3790oOo00Oo0) {
                    C3790oOo00Oo0 c3790oOo00Oo0 = (C3790oOo00Oo0) obj;
                    if (!c3790oOo00Oo0.OooO0O0()) {
                        Oooo000(interfaceC4234oo0OO00, obj);
                    }
                    if (obj instanceof C2904o0o00oo) {
                        if (!(obj instanceof C3790oOo00Oo0)) {
                            c3790oOo00Oo0 = null;
                        }
                        OooOOOO(interfaceC4234oo0OO00, c3790oOo00Oo0 != null ? c3790oOo00Oo0.OooO00o : null);
                        return;
                    }
                    return;
                }
                if (obj instanceof C3200oO00OOO) {
                    C3200oO00OOO c3200oO00OOO = (C3200oO00OOO) obj;
                    if (c3200oO00OOO.OooO0O0 != null) {
                        Oooo000(interfaceC4234oo0OO00, obj);
                    }
                    if (abstractC2890o0o00OOOOooOooo instanceof o0OOO00) {
                        return;
                    }
                    if (c3200oO00OOO.OooO0oo()) {
                        OooOOOO(interfaceC4234oo0OO00, c3200oO00OOO.OooO0o0);
                        return;
                    } else {
                        if (C0902Oooo0o.OooO00o(OooOoO, this, obj, C3200oO00OOO.OooO0oO(c3200oO00OOO, null, abstractC2890o0o00OOOOooOooo, null, null, null, 29, null))) {
                            return;
                        }
                    }
                } else {
                    if (abstractC2890o0o00OOOOooOooo instanceof o0OOO00) {
                        return;
                    }
                    if (C0902Oooo0o.OooO00o(OooOoO, this, obj, new C3200oO00OOO(obj, abstractC2890o0o00OOOOooOooo, null, null, null, 28, null))) {
                        return;
                    }
                }
            }
        }
    }

    @Override // com.ninja.engine.InterfaceC2898o0o00o00
    public boolean OooOOO0() {
        return !(OooOoOO() instanceof InterfaceC1821ia);
    }

    public final void OooOOOO(InterfaceC4234oo0OO00<? super Throwable, C1736hE> interfaceC4234oo0OO00, Throwable th) {
        try {
            interfaceC4234oo0OO00.OooOoO(th);
        } catch (Throwable th2) {
            C3361oO0o0000.OooO0O0(OooO(), new C3406oO0oOOO0("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    @Override // com.ninja.engine.InterfaceC2898o0o00o00
    @InterfaceC0687Ja
    public Object OooOOOo(T t, @InterfaceC0687Ja Object obj) {
        return OoooO0O(t, obj, null);
    }

    public final void OooOOo(@InterfaceC1993ka InterfaceC4234oo0OO00<? super Throwable, C1736hE> interfaceC4234oo0OO00, @InterfaceC1993ka Throwable th) {
        try {
            interfaceC4234oo0OO00.OooOoO(th);
        } catch (Throwable th2) {
            C3361oO0o0000.OooO0O0(OooO(), new C3406oO0oOOO0("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void OooOOo0(InterfaceC4236oo0OO00o<C1736hE> interfaceC4236oo0OO00o) {
        try {
            interfaceC4236oo0OO00o.OooOO0O();
        } catch (Throwable th) {
            C3361oO0o0000.OooO0O0(OooO(), new C3406oO0oOOO0("Exception in invokeOnCancellation handler for " + this, th));
        }
    }

    public final boolean OooOOoo(Throwable th) {
        if (OooOooO()) {
            return ((C3455oOO) this.OooOo0O).OooOo0(th);
        }
        return false;
    }

    public final void OooOo(int i) {
        if (OoooO00()) {
            return;
        }
        C3557oOOO00.OooO00o(this, i);
    }

    public final void OooOo0() {
        oOOO0OO0 oooo0oo0 = this.OooOo;
        if (oooo0oo0 == null) {
            return;
        }
        oooo0oo0.OooO0Oo();
        this.OooOo = C1346ba.OooOOoo;
    }

    @Override // com.ninja.engine.InterfaceC3365oO0o0O
    @InterfaceC0687Ja
    public InterfaceC3365oO0o0O OooOo00() {
        InterfaceC3787oOo00OOO<T> interfaceC3787oOo00OOO = this.OooOo0O;
        if (interfaceC3787oOo00OOO instanceof InterfaceC3365oO0o0O) {
            return (InterfaceC3365oO0o0O) interfaceC3787oOo00OOO;
        }
        return null;
    }

    @Override // com.ninja.engine.InterfaceC3787oOo00OOO
    public void OooOo0O(@InterfaceC1993ka Object obj) {
        Oooo0oo(this, C3204oO00OOoo.OooO0O0(obj, this), this.OooOo0, null, 4, null);
    }

    public final void OooOo0o() {
        if (OooOooO()) {
            return;
        }
        OooOo0();
    }

    @InterfaceC0687Ja
    @InterfaceC5299ui
    public final Object OooOoO() {
        InterfaceC4709oooO interfaceC4709oooO;
        boolean zOooOooO = OooOooO();
        if (OoooOO0()) {
            if (this.OooOo == null) {
                OooOoo();
            }
            if (zOooOooO) {
                Oooo0O0();
            }
            return C4721oooO00O0.OooOO0o();
        }
        if (zOooOooO) {
            Oooo0O0();
        }
        Object objOooOoOO = OooOoOO();
        if (objOooOoOO instanceof C3790oOo00Oo0) {
            throw ((C3790oOo00Oo0) objOooOoOO).OooO00o;
        }
        if (!C3557oOOO00.OooO0OO(this.OooOo0) || (interfaceC4709oooO = (InterfaceC4709oooO) OooO().OooO0O0(InterfaceC4709oooO.OooOO0O)) == null || interfaceC4709oooO.OooO0o0()) {
            return OooO0oO(objOooOoOO);
        }
        CancellationException cancellationExceptionOoooO0O = interfaceC4709oooO.OoooO0O();
        OooO0O0(objOooOoOO, cancellationExceptionOoooO0O);
        throw cancellationExceptionOoooO0O;
    }

    @InterfaceC1993ka
    public Throwable OooOoO0(@InterfaceC1993ka InterfaceC4709oooO interfaceC4709oooO) {
        return interfaceC4709oooO.OoooO0O();
    }

    @InterfaceC0687Ja
    public final Object OooOoOO() {
        return this._state;
    }

    public final oOOO0OO0 OooOoo() {
        InterfaceC4709oooO interfaceC4709oooO = (InterfaceC4709oooO) OooO().OooO0O0(InterfaceC4709oooO.OooOO0O);
        if (interfaceC4709oooO == null) {
            return null;
        }
        oOOO0OO0 oooo0oo0OooO0o = InterfaceC4709oooO.OooO00o.OooO0o(interfaceC4709oooO, true, false, new C3031o0oo00O0(this), 2, null);
        this.OooOo = oooo0oo0OooO0o;
        return oooo0oo0OooO0o;
    }

    public final String OooOoo0() {
        Object objOooOoOO = OooOoOO();
        if (objOooOoOO instanceof InterfaceC1821ia) {
            return "Active";
        }
        return objOooOoOO instanceof C2904o0o00oo ? "Cancelled" : "Completed";
    }

    public final AbstractC2890o0o00OOO OooOooo(InterfaceC4234oo0OO00<? super Throwable, C1736hE> interfaceC4234oo0OO00) {
        return interfaceC4234oo0OO00 instanceof AbstractC2890o0o00OOO ? (AbstractC2890o0o00OOO) interfaceC4234oo0OO00 : new C4723oooO00Oo(interfaceC4234oo0OO00);
    }

    public final Object Oooo(InterfaceC1821ia interfaceC1821ia, Object obj, int i, InterfaceC4234oo0OO00<? super Throwable, C1736hE> interfaceC4234oo0OO00, Object obj2) {
        if (obj instanceof C3790oOo00Oo0) {
            return obj;
        }
        if (!C3557oOOO00.OooO0OO(i) && obj2 == null) {
            return obj;
        }
        if (interfaceC4234oo0OO00 != null || (((interfaceC1821ia instanceof AbstractC2890o0o00OOO) && !(interfaceC1821ia instanceof o0OOO00)) || obj2 != null)) {
            return new C3200oO00OOO(obj, interfaceC1821ia instanceof AbstractC2890o0o00OOO ? (AbstractC2890o0o00OOO) interfaceC1821ia : null, interfaceC4234oo0OO00, obj2, null, 16, null);
        }
        return obj;
    }

    @Override // com.ninja.engine.InterfaceC2898o0o00o00
    @InterfaceC0687Ja
    public Object Oooo0(T t, @InterfaceC0687Ja Object obj, @InterfaceC0687Ja InterfaceC4234oo0OO00<? super Throwable, C1736hE> interfaceC4234oo0OO00) {
        return OoooO0O(t, obj, interfaceC4234oo0OO00);
    }

    public final void Oooo000(InterfaceC4234oo0OO00<? super Throwable, C1736hE> interfaceC4234oo0OO00, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + interfaceC4234oo0OO00 + ", already has " + obj).toString());
    }

    @InterfaceC1993ka
    public String Oooo00O() {
        return "CancellableContinuation";
    }

    public final void Oooo00o(@InterfaceC1993ka Throwable th) {
        if (OooOOoo(th)) {
            return;
        }
        OooO0OO(th);
        OooOo0o();
    }

    public final void Oooo0O0() {
        Throwable thOooOoOO;
        InterfaceC3787oOo00OOO<T> interfaceC3787oOo00OOO = this.OooOo0O;
        C3455oOO c3455oOO = interfaceC3787oOo00OOO instanceof C3455oOO ? (C3455oOO) interfaceC3787oOo00OOO : null;
        if (c3455oOO == null || (thOooOoOO = c3455oOO.OooOoOO(this)) == null) {
            return;
        }
        OooOo0();
        OooO0OO(thOooOoOO);
    }

    @Override // com.ninja.engine.InterfaceC3365oO0o0O
    @InterfaceC0687Ja
    public StackTraceElement Oooo0OO() {
        return null;
    }

    @Override // com.ninja.engine.InterfaceC2898o0o00o00
    @InterfaceC0687Ja
    public Object Oooo0o(@InterfaceC1993ka Throwable th) {
        return OoooO0O(new C3790oOo00Oo0(th, false, 2, null), null, null);
    }

    @InterfaceC4821oooOooO0(name = "resetStateReusable")
    public final boolean Oooo0o0() {
        Object obj = this._state;
        if ((obj instanceof C3200oO00OOO) && ((C3200oO00OOO) obj).OooO0Oo != null) {
            OooOo0();
            return false;
        }
        this._decision = 0;
        this._state = C2817o0OoO0o.OooOOoo;
        return true;
    }

    public final void Oooo0oO(Object obj, int i, InterfaceC4234oo0OO00<? super Throwable, C1736hE> interfaceC4234oo0OO00) {
        Object obj2;
        do {
            obj2 = this._state;
            if (!(obj2 instanceof InterfaceC1821ia)) {
                if (obj2 instanceof C2904o0o00oo) {
                    C2904o0o00oo c2904o0o00oo = (C2904o0o00oo) obj2;
                    if (c2904o0o00oo.OooO0OO()) {
                        if (interfaceC4234oo0OO00 != null) {
                            OooOOo(interfaceC4234oo0OO00, c2904o0o00oo.OooO00o);
                            return;
                        }
                        return;
                    }
                }
                OooOO0O(obj);
                throw new O000000O();
            }
        } while (!C0902Oooo0o.OooO00o(OooOoO, this, obj2, Oooo((InterfaceC1821ia) obj2, obj, i, interfaceC4234oo0OO00, null)));
        OooOo0o();
        OooOo(i);
    }

    @Override // com.ninja.engine.InterfaceC2898o0o00o00
    public void OoooO() {
        oOOO0OO0 oooo0oo0OooOoo = OooOoo();
        if (oooo0oo0OooOoo != null && OooOOO0()) {
            oooo0oo0OooOoo.OooO0Oo();
            this.OooOo = C1346ba.OooOOoo;
        }
    }

    @Override // com.ninja.engine.InterfaceC2898o0o00o00
    public void OoooO0(T t, @InterfaceC0687Ja InterfaceC4234oo0OO00<? super Throwable, C1736hE> interfaceC4234oo0OO00) {
        Oooo0oO(t, this.OooOo0, interfaceC4234oo0OO00);
    }

    public final C1514dx OoooO0O(Object obj, Object obj2, InterfaceC4234oo0OO00<? super Throwable, C1736hE> interfaceC4234oo0OO00) {
        Object obj3;
        do {
            obj3 = this._state;
            if (!(obj3 instanceof InterfaceC1821ia)) {
                if ((obj3 instanceof C3200oO00OOO) && obj2 != null && ((C3200oO00OOO) obj3).OooO0Oo == obj2) {
                    return C2899o0o00o0O.OooO0Oo;
                }
                return null;
            }
        } while (!C0902Oooo0o.OooO00o(OooOoO, this, obj3, Oooo((InterfaceC1821ia) obj3, obj, this.OooOo0, interfaceC4234oo0OO00, obj2)));
        OooOo0o();
        return C2899o0o00o0O.OooO0Oo;
    }

    @Override // com.ninja.engine.InterfaceC2898o0o00o00
    public void Oooooo0(@InterfaceC1993ka AbstractC3343oO0Ooo abstractC3343oO0Ooo, T t) {
        InterfaceC3787oOo00OOO<T> interfaceC3787oOo00OOO = this.OooOo0O;
        C3455oOO c3455oOO = interfaceC3787oOo00OOO instanceof C3455oOO ? (C3455oOO) interfaceC3787oOo00OOO : null;
        Oooo0oo(this, t, (c3455oOO != null ? c3455oOO.OooOo0O : null) == abstractC3343oO0Ooo ? 4 : this.OooOo0, null, 4, null);
    }

    @Override // com.ninja.engine.InterfaceC2898o0o00o00
    public boolean isCancelled() {
        return OooOoOO() instanceof C2904o0o00oo;
    }

    @Override // com.ninja.engine.InterfaceC2898o0o00o00
    public void o00O0O(@InterfaceC1993ka AbstractC3343oO0Ooo abstractC3343oO0Ooo, @InterfaceC1993ka Throwable th) {
        InterfaceC3787oOo00OOO<T> interfaceC3787oOo00OOO = this.OooOo0O;
        C3455oOO c3455oOO = interfaceC3787oOo00OOO instanceof C3455oOO ? (C3455oOO) interfaceC3787oOo00OOO : null;
        Oooo0oo(this, new C3790oOo00Oo0(th, false, 2, null), (c3455oOO != null ? c3455oOO.OooOo0O : null) == abstractC3343oO0Ooo ? 4 : this.OooOo0, null, 4, null);
    }

    @Override // com.ninja.engine.InterfaceC2898o0o00o00
    public void o00oO0O(@InterfaceC1993ka Object obj) {
        OooOo(this.OooOo0);
    }

    @InterfaceC1993ka
    public String toString() {
        return Oooo00O() + '(' + C3453oO0oooo0.OooO0OO(this.OooOo0O) + "){" + OooOoo0() + "}@" + C3453oO0oooo0.OooO0O0(this);
    }
}
