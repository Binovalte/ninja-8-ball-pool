package com.ninja.engine;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
@InterfaceC4717oooO0000
public class OoO00 {

    @InterfaceC1993ka
    volatile /* synthetic */ Object _next = this;

    @InterfaceC1993ka
    volatile /* synthetic */ Object _prev = this;

    @InterfaceC1993ka
    private volatile /* synthetic */ Object _removedRef = null;
    public static final /* synthetic */ AtomicReferenceFieldUpdater OooOOoo = AtomicReferenceFieldUpdater.newUpdater(OoO00.class, Object.class, "_next");
    public static final /* synthetic */ AtomicReferenceFieldUpdater OooOo00 = AtomicReferenceFieldUpdater.newUpdater(OoO00.class, Object.class, "_prev");
    public static final /* synthetic */ AtomicReferenceFieldUpdater OooOo0 = AtomicReferenceFieldUpdater.newUpdater(OoO00.class, Object.class, "_removedRef");

    public static class OooO0O0<T extends OoO00> extends OooO00o {
        public static final /* synthetic */ AtomicReferenceFieldUpdater OooO0Oo = AtomicReferenceFieldUpdater.newUpdater(OooO0O0.class, Object.class, "_affectedNode");

        @InterfaceC1993ka
        @InterfaceC4816oooOoo0
        public final OoO00 OooO0O0;

        @InterfaceC1993ka
        @InterfaceC4816oooOoo0
        public final T OooO0OO;

        @InterfaceC1993ka
        private volatile /* synthetic */ Object _affectedNode = null;

        public OooO0O0(@InterfaceC1993ka OoO00 ooO00, @InterfaceC1993ka T t) {
            this.OooO0O0 = ooO00;
            this.OooO0OO = t;
        }

        @Override // com.ninja.engine.OoO00.OooO00o
        @InterfaceC1993ka
        public final OoO00 OooO() {
            return this.OooO0O0;
        }

        @Override // com.ninja.engine.OoO00.OooO00o
        public void OooO0o(@InterfaceC1993ka OoO00 ooO00, @InterfaceC1993ka OoO00 ooO01) {
            this.OooO0OO.o00000(this.OooO0O0);
        }

        @Override // com.ninja.engine.OoO00.OooO00o
        public void OooO0oO(@InterfaceC1993ka C0856OooO0Oo c0856OooO0Oo) {
            C0902Oooo0o.OooO00o(OooO0Oo, this, null, c0856OooO0Oo.OooO00o);
        }

        @Override // com.ninja.engine.OoO00.OooO00o
        @InterfaceC0687Ja
        public final OoO00 OooO0oo() {
            return (OoO00) this._affectedNode;
        }

        @Override // com.ninja.engine.OoO00.OooO00o
        public boolean OooOO0o(@InterfaceC1993ka OoO00 ooO00, @InterfaceC1993ka Object obj) {
            return obj != this.OooO0O0;
        }

        @Override // com.ninja.engine.OoO00.OooO00o
        @InterfaceC1993ka
        public Object OooOOO(@InterfaceC1993ka OoO00 ooO00, @InterfaceC1993ka OoO00 ooO01) {
            T t = this.OooO0OO;
            C0902Oooo0o.OooO00o(OoO00.OooOo00, t, t, ooO00);
            T t2 = this.OooO0OO;
            C0902Oooo0o.OooO00o(OoO00.OooOOoo, t2, t2, this.OooO0O0);
            return this.OooO0OO;
        }

        @Override // com.ninja.engine.OoO00.OooO00o
        @InterfaceC0687Ja
        public final OoO00 OooOOO0(@InterfaceC1993ka AbstractC1995kc abstractC1995kc) {
            return this.OooO0O0.o000OOo(abstractC1995kc);
        }
    }

    @InterfaceC5299ui
    public static abstract class OooO0OO extends AbstractC2614o0O00OoO<OoO00> {

        @InterfaceC1993ka
        @InterfaceC4816oooOoo0
        public final OoO00 OooO0O0;

        @InterfaceC0687Ja
        @InterfaceC4816oooOoo0
        public OoO00 OooO0OO;

        public OooO0OO(@InterfaceC1993ka OoO00 ooO00) {
            this.OooO0O0 = ooO00;
        }

        @Override // com.ninja.engine.AbstractC2614o0O00OoO
        /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
        public void OooO0Oo(@InterfaceC1993ka OoO00 ooO00, @InterfaceC0687Ja Object obj) {
            boolean z = obj == null;
            OoO00 ooO01 = z ? this.OooO0O0 : this.OooO0OO;
            if (ooO01 != null && C0902Oooo0o.OooO00o(OoO00.OooOOoo, ooO00, this, ooO01) && z) {
                OoO00 ooO02 = this.OooO0O0;
                OoO00 ooO03 = this.OooO0OO;
                C4897ooooo0.OooOOO0(ooO03);
                ooO02.o00000(ooO03);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.OoO00$OooO0Oo, reason: case insensitive filesystem */
    public static final class C0856OooO0Oo extends AbstractC1995kc {

        @InterfaceC1993ka
        @InterfaceC4816oooOoo0
        public final OoO00 OooO00o;

        @InterfaceC1993ka
        @InterfaceC4816oooOoo0
        public final OoO00 OooO0O0;

        @InterfaceC1993ka
        @InterfaceC4816oooOoo0
        public final OooO00o OooO0OO;

        public C0856OooO0Oo(@InterfaceC1993ka OoO00 ooO00, @InterfaceC1993ka OoO00 ooO01, @InterfaceC1993ka OooO00o oooO00o) {
            this.OooO00o = ooO00;
            this.OooO0O0 = ooO01;
            this.OooO0OO = oooO00o;
        }

        @Override // com.ninja.engine.AbstractC1995kc
        @InterfaceC1993ka
        public AbstractC2614o0O00OoO<?> OooO00o() {
            return this.OooO0OO.OooO0O0();
        }

        @Override // com.ninja.engine.AbstractC1995kc
        @InterfaceC0687Ja
        public Object OooO0OO(@InterfaceC0687Ja Object obj) {
            Object objOooOOO;
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
            }
            OoO00 ooO00 = (OoO00) obj;
            Object objOooOO0 = this.OooO0OO.OooOO0(this);
            Object obj2 = OOO000.OooO00o;
            if (objOooOO0 == obj2) {
                OoO00 ooO01 = this.OooO0O0;
                if (C0902Oooo0o.OooO00o(OoO00.OooOOoo, ooO00, this, ooO01.o0000O0())) {
                    this.OooO0OO.OooOO0O(ooO00);
                    ooO01.o000OOo(null);
                }
                return obj2;
            }
            Object objOooO0o0 = objOooOO0 != null ? OooO00o().OooO0o0(objOooOO0) : OooO00o().OooO0o();
            if (objOooO0o0 == C2954o0oO0Ooo.OooO00o) {
                objOooOOO = OooO00o();
            } else {
                objOooOOO = objOooO0o0 == null ? this.OooO0OO.OooOOO(ooO00, this.OooO0O0) : this.OooO0O0;
            }
            C0902Oooo0o.OooO00o(OoO00.OooOOoo, ooO00, this, objOooOOO);
            return null;
        }

        public final void OooO0Oo() {
            this.OooO0OO.OooO0oO(this);
        }

        @Override // com.ninja.engine.AbstractC1995kc
        @InterfaceC1993ka
        public String toString() {
            return "PrepareOp(op=" + OooO00o() + ')';
        }
    }

    public static final class OooO0o extends OooO0OO {
        public final /* synthetic */ InterfaceC4236oo0OO00o<Boolean> OooO0Oo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0o(OoO00 ooO00, InterfaceC4236oo0OO00o<Boolean> interfaceC4236oo0OO00o) {
            super(ooO00);
            this.OooO0Oo = interfaceC4236oo0OO00o;
        }

        @Override // com.ninja.engine.AbstractC2614o0O00OoO
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
        public Object OooO(@InterfaceC1993ka OoO00 ooO00) {
            if (this.OooO0Oo.OooOO0O().booleanValue()) {
                return null;
            }
            return OOO0.OooO00o();
        }
    }

    public boolean o0000() {
        return o0000oO() == null;
    }

    public final void o00000(OoO00 ooO00) {
        OoO00 ooO01;
        do {
            ooO01 = (OoO00) ooO00._prev;
            if (o00000O0() != ooO00) {
                return;
            }
        } while (!C0902Oooo0o.OooO00o(OooOo00, ooO00, ooO01, this));
        if (o0000Ooo()) {
            ooO00.o000OOo(null);
        }
    }

    @InterfaceC1993ka
    public final <T extends OoO00> OooO0O0<T> o000000(@InterfaceC1993ka T t) {
        return new OooO0O0<>(this, t);
    }

    @InterfaceC1993ka
    public final C0857OooO0o0<OoO00> o000000O() {
        return new C0857OooO0o0<>(this);
    }

    public final OoO00 o000000o(OoO00 ooO00) {
        while (ooO00.o0000Ooo()) {
            ooO00 = (OoO00) ooO00._prev;
        }
        return ooO00;
    }

    @InterfaceC1993ka
    public final OoO00 o00000O() {
        return OOO0.OooO0oo(o00000O0());
    }

    @InterfaceC1993ka
    public final Object o00000O0() {
        while (true) {
            Object obj = this._next;
            if (!(obj instanceof AbstractC1995kc)) {
                return obj;
            }
            ((AbstractC1995kc) obj).OooO0OO(this);
        }
    }

    @InterfaceC1993ka
    public final OoO00 o00000OO() {
        OoO00 ooO00O000OOo = o000OOo(null);
        return ooO00O000OOo == null ? o000000o((OoO00) this._prev) : ooO00O000OOo;
    }

    public final void o00000Oo() {
        ((C0452Al) o00000O0()).OooO00o.o00000o0();
    }

    @InterfaceC5299ui
    public final void o00000o0() {
        OoO00 ooO00 = this;
        while (true) {
            Object objO00000O0 = ooO00.o00000O0();
            if (!(objO00000O0 instanceof C0452Al)) {
                ooO00.o000OOo(null);
                return;
            }
            ooO00 = ((C0452Al) objO00000O0).OooO00o;
        }
    }

    @InterfaceC1993ka
    @InterfaceC5299ui
    public final OooO0OO o00000oO(@InterfaceC1993ka OoO00 ooO00, @InterfaceC1993ka InterfaceC4236oo0OO00o<Boolean> interfaceC4236oo0OO00o) {
        return new OooO0o(ooO00, interfaceC4236oo0OO00o);
    }

    @InterfaceC0687Ja
    public OoO00 o00000oo() {
        Object objO00000O0 = o00000O0();
        C0452Al c0452Al = objO00000O0 instanceof C0452Al ? (C0452Al) objO00000O0 : null;
        if (c0452Al != null) {
            return c0452Al.OooO00o;
        }
        return null;
    }

    public final C0452Al o0000O0() {
        C0452Al c0452Al = (C0452Al) this._removedRef;
        if (c0452Al != null) {
            return c0452Al;
        }
        C0452Al c0452Al2 = new C0452Al(this);
        OooOo0.lazySet(this, c0452Al2);
        return c0452Al2;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, com.ninja.engine.OoO00, java.lang.Object] */
    public final /* synthetic */ <T> T o0000O00(InterfaceC4234oo0OO00<? super T, Boolean> interfaceC4234oo0OO00) {
        while (true) {
            OoO00 ooO00 = (OoO00) o00000O0();
            if (ooO00 == this) {
                return null;
            }
            C4897ooooo0.OooOoO0(3, C3854oOoOOo0o.o00o0ooo);
            if (!(ooO00 instanceof Object)) {
                return null;
            }
            if (interfaceC4234oo0OO00.OooOoO(ooO00).booleanValue() && !ooO00.o0000Ooo()) {
                return ooO00;
            }
            OoO00 ooO00O0000oO = ooO00.o0000oO();
            if (ooO00O0000oO == null) {
                return ooO00;
            }
            ooO00O0000oO.o00000o0();
        }
    }

    @InterfaceC5299ui
    public final int o0000O0O(@InterfaceC1993ka OoO00 ooO00, @InterfaceC1993ka OoO00 ooO01, @InterfaceC1993ka OooO0OO oooO0OO) {
        OooOo00.lazySet(ooO00, this);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = OooOOoo;
        atomicReferenceFieldUpdater.lazySet(ooO00, ooO01);
        oooO0OO.OooO0OO = ooO01;
        if (C0902Oooo0o.OooO00o(atomicReferenceFieldUpdater, this, ooO01, oooO0OO)) {
            return oooO0OO.OooO0OO(this) == null ? 1 : 2;
        }
        return 0;
    }

    public boolean o0000Ooo() {
        return o00000O0() instanceof C0452Al;
    }

    @InterfaceC0687Ja
    @InterfaceC5299ui
    public final OoO00 o0000oO() {
        Object objO00000O0;
        OoO00 ooO00;
        do {
            objO00000O0 = o00000O0();
            if (objO00000O0 instanceof C0452Al) {
                return ((C0452Al) objO00000O0).OooO00o;
            }
            if (objO00000O0 == this) {
                return (OoO00) objO00000O0;
            }
            ooO00 = (OoO00) objO00000O0;
        } while (!C0902Oooo0o.OooO00o(OooOOoo, this, objO00000O0, ooO00.o0000O0()));
        ooO00.o000OOo(null);
        return null;
    }

    @InterfaceC0687Ja
    public final OoO00 o0000oo() {
        while (true) {
            OoO00 ooO00 = (OoO00) o00000O0();
            if (ooO00 == this) {
                return null;
            }
            if (ooO00.o0000()) {
                return ooO00;
            }
            ooO00.o00000Oo();
        }
    }

    public final OoO00 o000OOo(AbstractC1995kc abstractC1995kc) {
        Object obj;
        while (true) {
            OoO00 ooO00 = (OoO00) this._prev;
            OoO00 ooO01 = ooO00;
            while (true) {
                OoO00 ooO02 = null;
                while (true) {
                    obj = ooO01._next;
                    if (obj == this) {
                        if (ooO00 == ooO01) {
                            return ooO01;
                        }
                        if (!C0902Oooo0o.OooO00o(OooOo00, this, ooO00, ooO01)) {
                            break;
                        }
                        return ooO01;
                    }
                    if (o0000Ooo()) {
                        return null;
                    }
                    if (obj == abstractC1995kc) {
                        return ooO01;
                    }
                    if (obj instanceof AbstractC1995kc) {
                        if (abstractC1995kc != null && abstractC1995kc.OooO0O0((AbstractC1995kc) obj)) {
                            return null;
                        }
                        ((AbstractC1995kc) obj).OooO0OO(ooO01);
                        break;
                    }
                    if (!(obj instanceof C0452Al)) {
                        ooO02 = ooO01;
                        ooO01 = (OoO00) obj;
                    } else {
                        if (ooO02 != null) {
                            break;
                        }
                        ooO01 = (OoO00) ooO01._prev;
                    }
                }
                if (!C0902Oooo0o.OooO00o(OooOOoo, ooO02, ooO01, ((C0452Al) obj).OooO00o)) {
                    break;
                }
                ooO01 = ooO02;
            }
        }
    }

    public final boolean o0O0O00(@InterfaceC1993ka OoO00 ooO00) {
        OooOo00.lazySet(ooO00, this);
        OooOOoo.lazySet(ooO00, this);
        while (o00000O0() == this) {
            if (C0902Oooo0o.OooO00o(OooOOoo, this, this, ooO00)) {
                ooO00.o00000(this);
                return true;
            }
        }
        return false;
    }

    public final boolean o0OO00O(@InterfaceC1993ka OoO00 ooO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super OoO00, Boolean> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4236oo0OO00o<Boolean> interfaceC4236oo0OO00o) {
        int iO0000O0O;
        OooO0o oooO0o = new OooO0o(ooO00, interfaceC4236oo0OO00o);
        do {
            OoO00 ooO00O00000OO = o00000OO();
            if (!interfaceC4234oo0OO00.OooOoO(ooO00O00000OO).booleanValue()) {
                return false;
            }
            iO0000O0O = ooO00O00000OO.o0000O0O(ooO00, this, oooO0o);
            if (iO0000O0O == 1) {
                return true;
            }
        } while (iO0000O0O != 2);
        return false;
    }

    public final boolean o0OOO0o(@InterfaceC1993ka OoO00 ooO00, @InterfaceC1993ka InterfaceC4236oo0OO00o<Boolean> interfaceC4236oo0OO00o) {
        int iO0000O0O;
        OooO0o oooO0o = new OooO0o(ooO00, interfaceC4236oo0OO00o);
        do {
            iO0000O0O = o00000OO().o0000O0O(ooO00, this, oooO0o);
            if (iO0000O0O == 1) {
                return true;
            }
        } while (iO0000O0O != 2);
        return false;
    }

    public final boolean o0Oo0oo(@InterfaceC1993ka OoO00 ooO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super OoO00, Boolean> interfaceC4234oo0OO00) {
        OoO00 ooO00O00000OO;
        do {
            ooO00O00000OO = o00000OO();
            if (!interfaceC4234oo0OO00.OooOoO(ooO00O00000OO).booleanValue()) {
                return false;
            }
        } while (!ooO00O00000OO.oo0o0Oo(ooO00, this));
        return true;
    }

    public final void o0ooOoO(@InterfaceC1993ka OoO00 ooO00) {
        while (!o00000OO().oo0o0Oo(ooO00, this)) {
        }
    }

    @InterfaceC5299ui
    public final boolean oo0o0Oo(@InterfaceC1993ka OoO00 ooO00, @InterfaceC1993ka OoO00 ooO01) {
        OooOo00.lazySet(ooO00, this);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = OooOOoo;
        atomicReferenceFieldUpdater.lazySet(ooO00, ooO01);
        if (!C0902Oooo0o.OooO00o(atomicReferenceFieldUpdater, this, ooO01, ooO00)) {
            return false;
        }
        ooO00.o00000(ooO01);
        return true;
    }

    @InterfaceC1993ka
    public String toString() {
        return new C1903ji(this) { // from class: com.ninja.engine.OoO00.OooO0oO
            @Override // com.ninja.engine.C1903ji, com.ninja.engine.InterfaceC4863ooooO0
            @InterfaceC0687Ja
            public Object get() {
                return C3453oO0oooo0.OooO00o(this.OooOo00);
            }
        } + '@' + C3453oO0oooo0.OooO0O0(this);
    }

    public static abstract class OooO00o extends AbstractC2611o0O00OO {
        @InterfaceC0687Ja
        public abstract OoO00 OooO();

        @Override // com.ninja.engine.AbstractC2611o0O00OO
        public final void OooO00o(@InterfaceC1993ka AbstractC2614o0O00OoO<?> abstractC2614o0O00OoO, @InterfaceC0687Ja Object obj) {
            OoO00 ooO00OooO;
            boolean z = obj == null;
            OoO00 ooO00OooO0oo = OooO0oo();
            if (ooO00OooO0oo == null || (ooO00OooO = OooO()) == null) {
                return;
            }
            if (C0902Oooo0o.OooO00o(OoO00.OooOOoo, ooO00OooO0oo, abstractC2614o0O00OoO, z ? OooOOO(ooO00OooO0oo, ooO00OooO) : ooO00OooO) && z) {
                OooO0o(ooO00OooO0oo, ooO00OooO);
            }
        }

        @Override // com.ninja.engine.AbstractC2611o0O00OO
        @InterfaceC0687Ja
        public final Object OooO0OO(@InterfaceC1993ka AbstractC2614o0O00OoO<?> abstractC2614o0O00OoO) {
            while (true) {
                OoO00 ooO00OooOOO0 = OooOOO0(abstractC2614o0O00OoO);
                if (ooO00OooOOO0 == null) {
                    return C2954o0oO0Ooo.OooO0O0;
                }
                Object obj = ooO00OooOOO0._next;
                if (obj == abstractC2614o0O00OoO || abstractC2614o0O00OoO.OooO0oo()) {
                    return null;
                }
                if (obj instanceof AbstractC1995kc) {
                    AbstractC1995kc abstractC1995kc = (AbstractC1995kc) obj;
                    if (abstractC2614o0O00OoO.OooO0O0(abstractC1995kc)) {
                        return C2954o0oO0Ooo.OooO0O0;
                    }
                    abstractC1995kc.OooO0OO(ooO00OooOOO0);
                } else {
                    Object objOooO0o0 = OooO0o0(ooO00OooOOO0);
                    if (objOooO0o0 != null) {
                        return objOooO0o0;
                    }
                    if (OooOO0o(ooO00OooOOO0, obj)) {
                        continue;
                    } else {
                        C0856OooO0Oo c0856OooO0Oo = new C0856OooO0Oo(ooO00OooOOO0, (OoO00) obj, this);
                        if (C0902Oooo0o.OooO00o(OoO00.OooOOoo, ooO00OooOOO0, obj, c0856OooO0Oo)) {
                            try {
                                if (c0856OooO0Oo.OooO0OO(ooO00OooOOO0) != OOO000.OooO00o) {
                                    return null;
                                }
                            } catch (Throwable th) {
                                C0902Oooo0o.OooO00o(OoO00.OooOOoo, ooO00OooOOO0, c0856OooO0Oo, obj);
                                throw th;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
        }

        public abstract void OooO0o(@InterfaceC1993ka OoO00 ooO00, @InterfaceC1993ka OoO00 ooO01);

        @InterfaceC0687Ja
        public Object OooO0o0(@InterfaceC1993ka OoO00 ooO00) {
            return null;
        }

        public abstract void OooO0oO(@InterfaceC1993ka C0856OooO0Oo c0856OooO0Oo);

        @InterfaceC0687Ja
        public abstract OoO00 OooO0oo();

        @InterfaceC0687Ja
        public Object OooOO0(@InterfaceC1993ka C0856OooO0Oo c0856OooO0Oo) {
            OooO0oO(c0856OooO0Oo);
            return null;
        }

        public boolean OooOO0o(@InterfaceC1993ka OoO00 ooO00, @InterfaceC1993ka Object obj) {
            return false;
        }

        @InterfaceC1993ka
        public abstract Object OooOOO(@InterfaceC1993ka OoO00 ooO00, @InterfaceC1993ka OoO00 ooO01);

        @InterfaceC0687Ja
        public OoO00 OooOOO0(@InterfaceC1993ka AbstractC1995kc abstractC1995kc) {
            OoO00 ooO00OooO0oo = OooO0oo();
            C4897ooooo0.OooOOO0(ooO00OooO0oo);
            return ooO00OooO0oo;
        }

        public void OooOO0O(@InterfaceC1993ka OoO00 ooO00) {
        }
    }

    public final void o000OO(@InterfaceC1993ka OoO00 ooO00, @InterfaceC1993ka OoO00 ooO01) {
    }

    /* JADX INFO: renamed from: com.ninja.engine.OoO00$OooO0o0, reason: case insensitive filesystem */
    public static class C0857OooO0o0<T> extends OooO00o {
        public static final /* synthetic */ AtomicReferenceFieldUpdater OooO0OO = AtomicReferenceFieldUpdater.newUpdater(C0857OooO0o0.class, Object.class, "_affectedNode");
        public static final /* synthetic */ AtomicReferenceFieldUpdater OooO0Oo = AtomicReferenceFieldUpdater.newUpdater(C0857OooO0o0.class, Object.class, "_originalNext");

        @InterfaceC1993ka
        @InterfaceC4816oooOoo0
        public final OoO00 OooO0O0;

        @InterfaceC1993ka
        private volatile /* synthetic */ Object _affectedNode = null;

        @InterfaceC1993ka
        private volatile /* synthetic */ Object _originalNext = null;

        public C0857OooO0o0(@InterfaceC1993ka OoO00 ooO00) {
            this.OooO0O0 = ooO00;
        }

        @Override // com.ninja.engine.OoO00.OooO00o
        @InterfaceC0687Ja
        public final OoO00 OooO() {
            return (OoO00) this._originalNext;
        }

        @Override // com.ninja.engine.OoO00.OooO00o
        public final void OooO0o(@InterfaceC1993ka OoO00 ooO00, @InterfaceC1993ka OoO00 ooO01) {
            ooO01.o000OOo(null);
        }

        @Override // com.ninja.engine.OoO00.OooO00o
        @InterfaceC0687Ja
        public Object OooO0o0(@InterfaceC1993ka OoO00 ooO00) {
            if (ooO00 == this.OooO0O0) {
                return OOO0.OooO0Oo();
            }
            return null;
        }

        @Override // com.ninja.engine.OoO00.OooO00o
        public void OooO0oO(@InterfaceC1993ka C0856OooO0Oo c0856OooO0Oo) {
            C0902Oooo0o.OooO00o(OooO0OO, this, null, c0856OooO0Oo.OooO00o);
            C0902Oooo0o.OooO00o(OooO0Oo, this, null, c0856OooO0Oo.OooO0O0);
        }

        @Override // com.ninja.engine.OoO00.OooO00o
        @InterfaceC0687Ja
        public final OoO00 OooO0oo() {
            return (OoO00) this._affectedNode;
        }

        @Override // com.ninja.engine.OoO00.OooO00o
        public final boolean OooOO0o(@InterfaceC1993ka OoO00 ooO00, @InterfaceC1993ka Object obj) {
            if (!(obj instanceof C0452Al)) {
                return false;
            }
            ((C0452Al) obj).OooO00o.o00000o0();
            return true;
        }

        @Override // com.ninja.engine.OoO00.OooO00o
        @InterfaceC1993ka
        public final Object OooOOO(@InterfaceC1993ka OoO00 ooO00, @InterfaceC1993ka OoO00 ooO01) {
            return ooO01.o0000O0();
        }

        @Override // com.ninja.engine.OoO00.OooO00o
        @InterfaceC0687Ja
        public final OoO00 OooOOO0(@InterfaceC1993ka AbstractC1995kc abstractC1995kc) {
            OoO00 ooO00 = this.OooO0O0;
            while (true) {
                Object obj = ooO00._next;
                if (!(obj instanceof AbstractC1995kc)) {
                    return (OoO00) obj;
                }
                AbstractC1995kc abstractC1995kc2 = (AbstractC1995kc) obj;
                if (abstractC1995kc.OooO0O0(abstractC1995kc2)) {
                    return null;
                }
                abstractC1995kc2.OooO0OO(this.OooO0O0);
            }
        }

        public final T OooOOOO() {
            T t = (T) OooO0oo();
            C4897ooooo0.OooOOO0(t);
            return t;
        }

        public static /* synthetic */ void OooOOOo() {
        }
    }
}
