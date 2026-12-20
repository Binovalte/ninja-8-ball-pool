package com.ninja.engine;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: com.ninja.engine.oooOOO0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "This is internal API and may be removed in the future releases")
public class C4779oooOOO0O implements InterfaceC4709oooO, InterfaceC3033o0oo00Oo, InterfaceC5614zd, InterfaceC0702Jp {
    public static final /* synthetic */ AtomicReferenceFieldUpdater OooOOoo = AtomicReferenceFieldUpdater.newUpdater(C4779oooOOO0O.class, Object.class, "_state");

    @InterfaceC1993ka
    private volatile /* synthetic */ Object _parentHandle;

    @InterfaceC1993ka
    private volatile /* synthetic */ Object _state;

    /* JADX INFO: renamed from: com.ninja.engine.oooOOO0O$OooO00o */
    public static final class OooO00o<T> extends C2897o0o00o0<T> {

        @InterfaceC1993ka
        public final C4779oooOOO0O OooOoOO;

        public OooO00o(@InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO, @InterfaceC1993ka C4779oooOOO0O c4779oooOOO0O) {
            super(interfaceC3787oOo00OOO, 1);
            this.OooOoOO = c4779oooOOO0O;
        }

        @Override // com.ninja.engine.C2897o0o00o0
        @InterfaceC1993ka
        public Throwable OooOoO0(@InterfaceC1993ka InterfaceC4709oooO interfaceC4709oooO) {
            Throwable thOooO0Oo;
            Object objO0000O0O = this.OooOoOO.o0000O0O();
            if (!(objO0000O0O instanceof OooO0OO) || (thOooO0Oo = ((OooO0OO) objO0000O0O).OooO0Oo()) == null) {
                return objO0000O0O instanceof C3790oOo00Oo0 ? ((C3790oOo00Oo0) objO0000O0O).OooO00o : interfaceC4709oooO.OoooO0O();
            }
            return thOooO0Oo;
        }

        @Override // com.ninja.engine.C2897o0o00o0
        @InterfaceC1993ka
        public String Oooo00O() {
            return "AwaitContinuation";
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oooOOO0O$OooO0O0 */
    public static final class OooO0O0 extends AbstractC4777oooOOO0 {

        @InterfaceC1993ka
        public final OooO0OO OooOo;

        @InterfaceC1993ka
        public final C4779oooOOO0O OooOo0o;

        @InterfaceC0687Ja
        public final Object OooOoO;

        @InterfaceC1993ka
        public final C3032o0oo00OO OooOoO0;

        public OooO0O0(@InterfaceC1993ka C4779oooOOO0O c4779oooOOO0O, @InterfaceC1993ka OooO0OO oooO0OO, @InterfaceC1993ka C3032o0oo00OO c3032o0oo00OO, @InterfaceC0687Ja Object obj) {
            this.OooOo0o = c4779oooOOO0O;
            this.OooOo = oooO0OO;
            this.OooOoO0 = c3032o0oo00OO;
            this.OooOoO = obj;
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ C1736hE OooOoO(Throwable th) {
            o0000O(th);
            return C1736hE.OooO00o;
        }

        @Override // com.ninja.engine.AbstractC3202oO00OOo0
        public void o0000O(@InterfaceC0687Ja Throwable th) {
            this.OooOo0o.o000OOo(this.OooOo, this.OooOoO0, this.OooOoO);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oooOOO0O$OooO0OO */
    public static final class OooO0OO implements InterfaceC4604ooOo000 {

        @InterfaceC1993ka
        public final Z9 OooOOoo;

        @InterfaceC1993ka
        private volatile /* synthetic */ Object _exceptionsHolder = null;

        @InterfaceC1993ka
        private volatile /* synthetic */ int _isCompleting;

        @InterfaceC1993ka
        private volatile /* synthetic */ Object _rootCause;

        public OooO0OO(@InterfaceC1993ka Z9 z9, boolean z, @InterfaceC0687Ja Throwable th) {
            this.OooOOoo = z9;
            this._isCompleting = z ? 1 : 0;
            this._rootCause = th;
        }

        @InterfaceC1993ka
        public final List<Throwable> OooO(@InterfaceC0687Ja Throwable th) {
            ArrayList<Throwable> arrayListOooO0O0;
            Object objOooO0OO = OooO0OO();
            if (objOooO0OO == null) {
                arrayListOooO0O0 = OooO0O0();
            } else if (objOooO0OO instanceof Throwable) {
                ArrayList<Throwable> arrayListOooO0O1 = OooO0O0();
                arrayListOooO0O1.add(objOooO0OO);
                arrayListOooO0O0 = arrayListOooO0O1;
            } else {
                if (!(objOooO0OO instanceof ArrayList)) {
                    throw new IllegalStateException(("State is " + objOooO0OO).toString());
                }
                arrayListOooO0O0 = (ArrayList) objOooO0OO;
            }
            Throwable thOooO0Oo = OooO0Oo();
            if (thOooO0Oo != null) {
                arrayListOooO0O0.add(0, thOooO0Oo);
            }
            if (th != null && !C4897ooooo0.OooO0oO(th, thOooO0Oo)) {
                arrayListOooO0O0.add(th);
            }
            OooOO0O(C4782oooOOO0o.OooO0oo);
            return arrayListOooO0O0;
        }

        public final void OooO00o(@InterfaceC1993ka Throwable th) {
            Throwable thOooO0Oo = OooO0Oo();
            if (thOooO0Oo == null) {
                OooOO0o(th);
                return;
            }
            if (th == thOooO0Oo) {
                return;
            }
            Object objOooO0OO = OooO0OO();
            if (objOooO0OO == null) {
                OooOO0O(th);
                return;
            }
            if (objOooO0OO instanceof Throwable) {
                if (th == objOooO0OO) {
                    return;
                }
                ArrayList<Throwable> arrayListOooO0O0 = OooO0O0();
                arrayListOooO0O0.add(objOooO0OO);
                arrayListOooO0O0.add(th);
                OooOO0O(arrayListOooO0O0);
                return;
            }
            if (objOooO0OO instanceof ArrayList) {
                ((ArrayList) objOooO0OO).add(th);
                return;
            }
            throw new IllegalStateException(("State is " + objOooO0OO).toString());
        }

        public final ArrayList<Throwable> OooO0O0() {
            return new ArrayList<>(4);
        }

        public final Object OooO0OO() {
            return this._exceptionsHolder;
        }

        @InterfaceC0687Ja
        public final Throwable OooO0Oo() {
            return (Throwable) this._rootCause;
        }

        public final boolean OooO0o() {
            return OooO0Oo() != null;
        }

        @Override // com.ninja.engine.InterfaceC4604ooOo000
        public boolean OooO0o0() {
            return OooO0Oo() == null;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
        public final boolean OooO0oO() {
            return this._isCompleting;
        }

        public final boolean OooO0oo() {
            return OooO0OO() == C4782oooOOO0o.OooO0oo;
        }

        public final void OooOO0(boolean z) {
            this._isCompleting = z ? 1 : 0;
        }

        public final void OooOO0O(Object obj) {
            this._exceptionsHolder = obj;
        }

        public final void OooOO0o(@InterfaceC0687Ja Throwable th) {
            this._rootCause = th;
        }

        @Override // com.ninja.engine.InterfaceC4604ooOo000
        @InterfaceC1993ka
        public Z9 getList() {
            return this.OooOOoo;
        }

        @InterfaceC1993ka
        public String toString() {
            return "Finishing[cancelling=" + OooO0o() + ", completing=" + OooO0oO() + ", rootCause=" + OooO0Oo() + ", exceptions=" + OooO0OO() + ", list=" + getList() + ']';
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oooOOO0O$OooO0Oo, reason: case insensitive filesystem */
    public static final class C4780OooO0Oo extends OoO00.OooO0OO {
        public final /* synthetic */ C4779oooOOO0O OooO0Oo;
        public final /* synthetic */ Object OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4780OooO0Oo(OoO00 ooO00, C4779oooOOO0O c4779oooOOO0O, Object obj) {
            super(ooO00);
            this.OooO0Oo = c4779oooOOO0O;
            this.OooO0o0 = obj;
        }

        @Override // com.ninja.engine.AbstractC2614o0O00OoO
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
        public Object OooO(@InterfaceC1993ka OoO00 ooO00) {
            if (this.OooO0Oo.o0000O0O() == this.OooO0o0) {
                return null;
            }
            return OOO0.OooO00o();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oooOOO0O$OooO0o0, reason: case insensitive filesystem */
    @InterfaceC3445oO0oooO0(c = "kotlinx.coroutines.JobSupport$children$1", f = "JobSupport.kt", i = {1, 1, 1}, l = {952, 954}, m = "invokeSuspend", n = {"$this$sequence", "this_$iv", "cur$iv"}, s = {"L$0", "L$1", "L$2"})
    public static final class C4781OooO0o0 extends AbstractC1176Xm implements InterfaceC4244oo0OO0oo<AbstractC1505dq<? super InterfaceC4709oooO>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public Object OooOo0;
        public Object OooOo0O;
        public int OooOo0o;

        public C4781OooO0o0(InterfaceC3787oOo00OOO<? super C4781OooO0o0> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            C4781OooO0o0 c4781OooO0o0 = C4779oooOOO0O.this.new C4781OooO0o0(interfaceC3787oOo00OOO);
            c4781OooO0o0.OooOo = obj;
            return c4781OooO0o0;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0064  */
        /* JADX WARN: Code duplicated, block: B:24:0x0068  */
        /* JADX WARN: Code duplicated, block: B:26:0x007b A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0066 -> B:27:0x007c). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0079 -> B:27:0x007c). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @com.ninja.engine.InterfaceC0687Ja
        public final java.lang.Object Oooo00O(@com.ninja.engine.InterfaceC1993ka java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = com.ninja.engine.C4886ooooOo.OooOO0o()
                int r1 = r6.OooOo0o
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L2a
                if (r1 == r3) goto L26
                if (r1 != r2) goto L1e
                java.lang.Object r1 = r6.OooOo0O
                com.ninja.engine.OoO00 r1 = (com.ninja.engine.OoO00) r1
                java.lang.Object r3 = r6.OooOo0
                com.ninja.engine.OOo r3 = (com.ninja.engine.OOo) r3
                java.lang.Object r4 = r6.OooOo
                com.ninja.engine.dq r4 = (com.ninja.engine.AbstractC1505dq) r4
                com.ninja.engine.C1301an.OooOOO(r7)
                goto L7c
            L1e:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L26:
                com.ninja.engine.C1301an.OooOOO(r7)
                goto L81
            L2a:
                com.ninja.engine.C1301an.OooOOO(r7)
                java.lang.Object r7 = r6.OooOo
                com.ninja.engine.dq r7 = (com.ninja.engine.AbstractC1505dq) r7
                com.ninja.engine.oooOOO0O r1 = com.ninja.engine.C4779oooOOO0O.this
                java.lang.Object r1 = r1.o0000O0O()
                boolean r4 = r1 instanceof com.ninja.engine.C3032o0oo00OO
                if (r4 == 0) goto L48
                com.ninja.engine.o0oo00OO r1 = (com.ninja.engine.C3032o0oo00OO) r1
                com.ninja.engine.o0oo00Oo r1 = r1.OooOo0o
                r6.OooOo0o = r3
                java.lang.Object r7 = r7.OooO00o(r1, r6)
                if (r7 != r0) goto L81
                return r0
            L48:
                boolean r3 = r1 instanceof com.ninja.engine.InterfaceC4604ooOo000
                if (r3 == 0) goto L81
                com.ninja.engine.ooOo000 r1 = (com.ninja.engine.InterfaceC4604ooOo000) r1
                com.ninja.engine.Z9 r1 = r1.getList()
                if (r1 == 0) goto L81
                java.lang.Object r3 = r1.o00000O0()
                com.ninja.engine.OoO00 r3 = (com.ninja.engine.OoO00) r3
                r4 = r7
                r5 = r3
                r3 = r1
                r1 = r5
            L5e:
                boolean r7 = com.ninja.engine.C4897ooooo0.OooO0oO(r1, r3)
                if (r7 != 0) goto L81
                boolean r7 = r1 instanceof com.ninja.engine.C3032o0oo00OO
                if (r7 == 0) goto L7c
                r7 = r1
                com.ninja.engine.o0oo00OO r7 = (com.ninja.engine.C3032o0oo00OO) r7
                com.ninja.engine.o0oo00Oo r7 = r7.OooOo0o
                r6.OooOo = r4
                r6.OooOo0 = r3
                r6.OooOo0O = r1
                r6.OooOo0o = r2
                java.lang.Object r7 = r4.OooO00o(r7, r6)
                if (r7 != r0) goto L7c
                return r0
            L7c:
                com.ninja.engine.OoO00 r1 = r1.o00000O()
                goto L5e
            L81:
                com.ninja.engine.hE r7 = com.ninja.engine.C1736hE.OooO00o
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C4779oooOOO0O.C4781OooO0o0.Oooo00O(java.lang.Object):java.lang.Object");
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo0oo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka AbstractC1505dq<? super InterfaceC4709oooO> abstractC1505dq, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((C4781OooO0o0) OooOooo(abstractC1505dq, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }
    }

    public C4779oooOOO0O(boolean z) {
        this._state = z ? C4782oooOOO0o.OooOO0 : C4782oooOOO0o.OooO;
        this._parentHandle = null;
    }

    public static /* synthetic */ C4822oooOooOO o000000o(C4779oooOOO0O c4779oooOOO0O, String str, Throwable th, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: defaultCancellationException");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            th = null;
        }
        if (str == null) {
            str = c4779oooOOO0O.o0OOO0o();
        }
        return new C4822oooOooOO(str, th, c4779oooOOO0O);
    }

    public static /* synthetic */ CancellationException o000O0o0(C4779oooOOO0O c4779oooOOO0O, Throwable th, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        return c4779oooOOO0O.o000O0O0(th, str);
    }

    @Override // com.ninja.engine.InterfaceC3333oO0OoO.OooO0O0, com.ninja.engine.InterfaceC3333oO0OoO
    @InterfaceC1993ka
    public InterfaceC3333oO0OoO OooO00o(@InterfaceC1993ka InterfaceC3333oO0OoO.OooO0OO<?> oooO0OO) {
        return InterfaceC4709oooO.OooO00o.OooO0oO(this, oooO0OO);
    }

    @Override // com.ninja.engine.InterfaceC3333oO0OoO.OooO0O0, com.ninja.engine.InterfaceC3333oO0OoO
    @InterfaceC0687Ja
    public <E extends InterfaceC3333oO0OoO.OooO0O0> E OooO0O0(@InterfaceC1993ka InterfaceC3333oO0OoO.OooO0OO<E> oooO0OO) {
        return (E) InterfaceC4709oooO.OooO00o.OooO0o0(this, oooO0OO);
    }

    @Override // com.ninja.engine.InterfaceC4709oooO
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.HIDDEN, message = "Added since 1.2.0 for binary compatibility with versions <= 1.1.x")
    public /* synthetic */ boolean OooO0OO(Throwable th) throws Throwable {
        Throwable c4822oooOooOO;
        if (th == null || (c4822oooOooOO = o000O0o0(this, th, null, 1, null)) == null) {
            c4822oooOooOO = new C4822oooOooOO(o0OOO0o(), null, this);
        }
        o0ooOO0(c4822oooOooOO);
        return true;
    }

    @Override // com.ninja.engine.InterfaceC4709oooO
    public void OooO0Oo(@InterfaceC0687Ja CancellationException cancellationException) throws Throwable {
        if (cancellationException == null) {
            cancellationException = new C4822oooOooOO(o0OOO0o(), null, this);
        }
        o0ooOO0(cancellationException);
    }

    @Override // com.ninja.engine.InterfaceC4709oooO
    public boolean OooO0o0() {
        Object objO0000O0O = o0000O0O();
        return (objO0000O0O instanceof InterfaceC4604ooOo000) && ((InterfaceC4604ooOo000) objO0000O0O).OooO0o0();
    }

    @Override // com.ninja.engine.InterfaceC3333oO0OoO.OooO0O0, com.ninja.engine.InterfaceC3333oO0OoO
    public <R> R OooOO0o(R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super R, ? super InterfaceC3333oO0OoO.OooO0O0, ? extends R> interfaceC4244oo0OO0oo) {
        return (R) InterfaceC4709oooO.OooO00o.OooO0Oo(this, r, interfaceC4244oo0OO0oo);
    }

    @Override // com.ninja.engine.InterfaceC4709oooO
    public final boolean OooOOO0() {
        return !(o0000O0O() instanceof InterfaceC4604ooOo000);
    }

    @Override // com.ninja.engine.InterfaceC3033o0oo00Oo
    public final void OooOOoo(@InterfaceC1993ka InterfaceC5614zd interfaceC5614zd) throws Throwable {
        o00Ooo(interfaceC5614zd);
    }

    @Override // com.ninja.engine.InterfaceC4709oooO
    @InterfaceC1993ka
    public final InterfaceC1367bq<InterfaceC4709oooO> OooOoOO() {
        return C1639fq.OooO0O0(new C4781OooO0o0(null));
    }

    @InterfaceC0687Ja
    public final Throwable OooOoo0() {
        Object objO0000O0O = o0000O0O();
        if (!(objO0000O0O instanceof InterfaceC4604ooOo000)) {
            return o00000oO(objO0000O0O);
        }
        throw new IllegalStateException("This job has not completed yet".toString());
    }

    @Override // com.ninja.engine.InterfaceC0702Jp
    public final <R> void Oooo000(@InterfaceC1993ka InterfaceC0787Mp<? super R> interfaceC0787Mp, @InterfaceC1993ka InterfaceC4234oo0OO00<? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4234oo0OO00) {
        Object objO0000O0O;
        do {
            objO0000O0O = o0000O0O();
            if (interfaceC0787Mp.Oooo0O0()) {
                return;
            }
            if (!(objO0000O0O instanceof InterfaceC4604ooOo000)) {
                if (interfaceC0787Mp.OooOooo()) {
                    C1464dE.OooO0OO(interfaceC4234oo0OO00, interfaceC0787Mp.Oooo());
                    return;
                }
                return;
            }
        } while (o000O0Oo(objO0000O0O) != 0);
        interfaceC0787Mp.OooOoOO(OoooOo0(new C0817Np(interfaceC0787Mp, interfaceC4234oo0OO00)));
    }

    @Override // com.ninja.engine.InterfaceC4709oooO
    @InterfaceC1993ka
    public final oOOO0OO0 Oooo0O0(boolean z, boolean z2, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Throwable, C1736hE> interfaceC4234oo0OO00) {
        AbstractC4777oooOOO0 abstractC4777oooOOO0O0000oO0 = o0000oO0(interfaceC4234oo0OO00, z);
        while (true) {
            Object objO0000O0O = o0000O0O();
            if (objO0000O0O instanceof C3749oOOooOOo) {
                C3749oOOooOOo c3749oOOooOOo = (C3749oOOooOOo) objO0000O0O;
                if (!c3749oOOooOOo.OooO0o0()) {
                    o000Ooo(c3749oOOooOOo);
                } else if (C0902Oooo0o.OooO00o(OooOOoo, this, objO0000O0O, abstractC4777oooOOO0O0000oO0)) {
                    return abstractC4777oooOOO0O0000oO0;
                }
            } else {
                Throwable thOooO0Oo = null;
                if (!(objO0000O0O instanceof InterfaceC4604ooOo000)) {
                    if (z2) {
                        C3790oOo00Oo0 c3790oOo00Oo0 = objO0000O0O instanceof C3790oOo00Oo0 ? (C3790oOo00Oo0) objO0000O0O : null;
                        interfaceC4234oo0OO00.OooOoO(c3790oOo00Oo0 != null ? c3790oOo00Oo0.OooO00o : null);
                    }
                    return C1346ba.OooOOoo;
                }
                Z9 list = ((InterfaceC4604ooOo000) objO0000O0O).getList();
                if (list != null) {
                    oOOO0OO0 oooo0oo0 = C1346ba.OooOOoo;
                    if (z && (objO0000O0O instanceof OooO0OO)) {
                        synchronized (objO0000O0O) {
                            try {
                                thOooO0Oo = ((OooO0OO) objO0000O0O).OooO0Oo();
                                if (thOooO0Oo == null || ((interfaceC4234oo0OO00 instanceof C3032o0oo00OO) && !((OooO0OO) objO0000O0O).OooO0oO())) {
                                    if (OooooO0(objO0000O0O, list, abstractC4777oooOOO0O0000oO0)) {
                                        if (thOooO0Oo == null) {
                                            return abstractC4777oooOOO0O0000oO0;
                                        }
                                        oooo0oo0 = abstractC4777oooOOO0O0000oO0;
                                    }
                                }
                                C1736hE c1736hE = C1736hE.OooO00o;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    if (thOooO0Oo != null) {
                        if (z2) {
                            interfaceC4234oo0OO00.OooOoO(thOooO0Oo);
                        }
                        return oooo0oo0;
                    }
                    if (OooooO0(objO0000O0O, list, abstractC4777oooOOO0O0000oO0)) {
                        return abstractC4777oooOOO0O0000oO0;
                    }
                } else {
                    if (objO0000O0O == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    }
                    o000O0O((AbstractC4777oooOOO0) objO0000O0O);
                }
            }
        }
    }

    @Override // com.ninja.engine.InterfaceC4709oooO
    @InterfaceC1993ka
    public final CancellationException OoooO0O() {
        Object objO0000O0O = o0000O0O();
        if (!(objO0000O0O instanceof OooO0OO)) {
            if (objO0000O0O instanceof InterfaceC4604ooOo000) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (objO0000O0O instanceof C3790oOo00Oo0) {
                return o000O0o0(this, ((C3790oOo00Oo0) objO0000O0O).OooO00o, null, 1, null);
            }
            return new C4822oooOooOO(C3453oO0oooo0.OooO00o(this) + " has completed normally", null, this);
        }
        Throwable thOooO0Oo = ((OooO0OO) objO0000O0O).OooO0Oo();
        if (thOooO0Oo != null) {
            CancellationException cancellationExceptionO000O0O0 = o000O0O0(thOooO0Oo, C3453oO0oooo0.OooO00o(this) + " is cancelling");
            if (cancellationExceptionO000O0O0 != null) {
                return cancellationExceptionO000O0O0;
            }
        }
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    }

    @Override // com.ninja.engine.InterfaceC3333oO0OoO
    @InterfaceC1993ka
    public InterfaceC3333oO0OoO OoooOO0(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        return InterfaceC4709oooO.OooO00o.OooO0oo(this, interfaceC3333oO0OoO);
    }

    @Override // com.ninja.engine.InterfaceC4709oooO
    @InterfaceC1993ka
    public final oOOO0OO0 OoooOo0(@InterfaceC1993ka InterfaceC4234oo0OO00<? super Throwable, C1736hE> interfaceC4234oo0OO00) {
        return Oooo0O0(false, true, interfaceC4234oo0OO00);
    }

    public final boolean OooooO0(Object obj, Z9 z9, AbstractC4777oooOOO0 abstractC4777oooOOO0) {
        int iO0000O0O;
        C4780OooO0Oo c4780OooO0Oo = new C4780OooO0Oo(abstractC4777oooOOO0, this, obj);
        do {
            iO0000O0O = z9.o00000OO().o0000O0O(abstractC4777oooOOO0, z9, c4780OooO0Oo);
            if (iO0000O0O == 1) {
                return true;
            }
        } while (iO0000O0O != 2);
        return false;
    }

    public final void OooooOO(Throwable th, List<? extends Throwable> list) {
        if (list.size() <= 1) {
            return;
        }
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(list.size()));
        for (Throwable th2 : list) {
            if (th2 != th && th2 != th && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                C3844oOoOOOO0.OooO00o(th, th2);
            }
        }
    }

    @Override // com.ninja.engine.InterfaceC4709oooO
    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
    public InterfaceC4709oooO OooooOo(@InterfaceC1993ka InterfaceC4709oooO interfaceC4709oooO) {
        return InterfaceC4709oooO.OooO00o.OooO(this, interfaceC4709oooO);
    }

    @Override // com.ninja.engine.InterfaceC4709oooO
    @InterfaceC0687Ja
    public final Object Oooooo(@InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        if (o0000Oo()) {
            Object objO0000OoO = o0000OoO(interfaceC3787oOo00OOO);
            return objO0000OoO == C4721oooO00O0.OooOO0o() ? objO0000OoO : C1736hE.OooO00o;
        }
        C4775oooOO0oo.OooOoO(interfaceC3787oOo00OOO.OooO());
        return C1736hE.OooO00o;
    }

    @InterfaceC0687Ja
    public final Object Ooooooo(@InterfaceC1993ka InterfaceC3787oOo00OOO<Object> interfaceC3787oOo00OOO) throws Throwable {
        Object objO0000O0O;
        do {
            objO0000O0O = o0000O0O();
            if (!(objO0000O0O instanceof InterfaceC4604ooOo000)) {
                if (objO0000O0O instanceof C3790oOo00Oo0) {
                    throw ((C3790oOo00Oo0) objO0000O0O).OooO00o;
                }
                return C4782oooOOO0o.OooOOOO(objO0000O0O);
            }
        } while (o000O0Oo(objO0000O0O) < 0);
        return o0OoOo0(interfaceC3787oOo00OOO);
    }

    @Override // com.ninja.engine.InterfaceC4709oooO
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public /* synthetic */ void cancel() {
        OooO0Oo(null);
    }

    @Override // com.ninja.engine.InterfaceC3333oO0OoO.OooO0O0
    @InterfaceC1993ka
    public final InterfaceC3333oO0OoO.OooO0OO<?> getKey() {
        return InterfaceC4709oooO.OooOO0O;
    }

    @Override // com.ninja.engine.InterfaceC4709oooO
    public final boolean isCancelled() {
        Object objO0000O0O = o0000O0O();
        return (objO0000O0O instanceof C3790oOo00Oo0) || ((objO0000O0O instanceof OooO0OO) && ((OooO0OO) objO0000O0O).OooO0o());
    }

    public final /* synthetic */ <T extends AbstractC4777oooOOO0> void o000(Z9 z9, Throwable th) throws Throwable {
        C3406oO0oOOO0 c3406oO0oOOO0 = null;
        for (OoO00 ooO00O00000O = (OoO00) z9.o00000O0(); !C4897ooooo0.OooO0oO(ooO00O00000O, z9); ooO00O00000O = ooO00O00000O.o00000O()) {
            C4897ooooo0.OooOoO0(3, C3854oOoOOo0o.o00o0ooo);
            if (ooO00O00000O instanceof OoO00) {
                AbstractC4777oooOOO0 abstractC4777oooOOO0 = (AbstractC4777oooOOO0) ooO00O00000O;
                try {
                    abstractC4777oooOOO0.o0000O(th);
                } catch (Throwable th2) {
                    if (c3406oO0oOOO0 != null) {
                        C3844oOoOOOO0.OooO00o(c3406oO0oOOO0, th2);
                    } else {
                        c3406oO0oOOO0 = new C3406oO0oOOO0("Exception in completion handler " + abstractC4777oooOOO0 + " for " + this, th2);
                        C1736hE c1736hE = C1736hE.OooO00o;
                    }
                }
            }
        }
        if (c3406oO0oOOO0 != null) {
            o0000OO0(c3406oO0oOOO0);
        }
    }

    public final Throwable o0000(OooO0OO oooO0OO, List<? extends Throwable> list) {
        Object next;
        Object obj = null;
        if (list.isEmpty()) {
            if (oooO0OO.OooO0o()) {
                return new C4822oooOooOO(o0OOO0o(), null, this);
            }
            return null;
        }
        List<? extends Throwable> list2 = list;
        Iterator<T> it = list2.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(!(((Throwable) next) instanceof CancellationException)));
        Throwable th = (Throwable) next;
        if (th != null) {
            return th;
        }
        Throwable th2 = list.get(0);
        if (th2 instanceof Jz) {
            for (Object obj2 : list2) {
                Throwable th3 = (Throwable) obj2;
                if (th3 != th2 && (th3 instanceof Jz)) {
                    obj = obj2;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    public final Object o00000(OooO0OO oooO0OO, Object obj) throws Throwable {
        boolean zOooO0o;
        Throwable thO0000;
        C3790oOo00Oo0 c3790oOo00Oo0 = obj instanceof C3790oOo00Oo0 ? (C3790oOo00Oo0) obj : null;
        Throwable th = c3790oOo00Oo0 != null ? c3790oOo00Oo0.OooO00o : null;
        synchronized (oooO0OO) {
            zOooO0o = oooO0OO.OooO0o();
            List<Throwable> listOooO = oooO0OO.OooO(th);
            thO0000 = o0000(oooO0OO, listOooO);
            if (thO0000 != null) {
                OooooOO(thO0000, listOooO);
            }
        }
        if (thO0000 != null && thO0000 != th) {
            obj = new C3790oOo00Oo0(thO0000, false, 2, null);
        }
        if (thO0000 != null && (o0ooOoO(thO0000) || o000OO(thO0000))) {
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            }
            ((C3790oOo00Oo0) obj).OooO0O0();
        }
        if (!zOooO0o) {
            o000O000(thO0000);
        }
        o000OoO(obj);
        C0902Oooo0o.OooO00o(OooOOoo, this, oooO0OO, C4782oooOOO0o.OooO0oO(obj));
        o0O0O00(oooO0OO, obj);
        return obj;
    }

    public final Throwable o000000(Object obj) {
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th = (Throwable) obj;
            return th == null ? new C4822oooOooOO(o0OOO0o(), null, this) : th;
        }
        if (obj != null) {
            return ((InterfaceC5614zd) obj).o00000O();
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
    }

    @InterfaceC1993ka
    public final C4822oooOooOO o000000O(@InterfaceC0687Ja String str, @InterfaceC0687Ja Throwable th) {
        if (str == null) {
            str = o0OOO0o();
        }
        return new C4822oooOooOO(str, th, this);
    }

    @Override // com.ninja.engine.InterfaceC5614zd
    @InterfaceC1993ka
    public CancellationException o00000O() {
        Throwable thOooO0Oo;
        Object objO0000O0O = o0000O0O();
        if (objO0000O0O instanceof OooO0OO) {
            thOooO0Oo = ((OooO0OO) objO0000O0O).OooO0Oo();
        } else if (objO0000O0O instanceof C3790oOo00Oo0) {
            thOooO0Oo = ((C3790oOo00Oo0) objO0000O0O).OooO00o;
        } else {
            if (objO0000O0O instanceof InterfaceC4604ooOo000) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + objO0000O0O).toString());
            }
            thOooO0Oo = null;
        }
        CancellationException cancellationException = thOooO0Oo instanceof CancellationException ? (CancellationException) thOooO0Oo : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        return new C4822oooOooOO("Parent job is " + o000OO0O(objO0000O0O), thOooO0Oo, this);
    }

    public final C3032o0oo00OO o00000O0(InterfaceC4604ooOo000 interfaceC4604ooOo000) {
        C3032o0oo00OO c3032o0oo00OO = interfaceC4604ooOo000 instanceof C3032o0oo00OO ? (C3032o0oo00OO) interfaceC4604ooOo000 : null;
        if (c3032o0oo00OO != null) {
            return c3032o0oo00OO;
        }
        Z9 list = interfaceC4604ooOo000.getList();
        if (list != null) {
            return o0000oOo(list);
        }
        return null;
    }

    @InterfaceC0687Ja
    public final Object o00000OO() throws Throwable {
        Object objO0000O0O = o0000O0O();
        if (!(!(objO0000O0O instanceof InterfaceC4604ooOo000))) {
            throw new IllegalStateException("This job has not completed yet".toString());
        }
        if (objO0000O0O instanceof C3790oOo00Oo0) {
            throw ((C3790oOo00Oo0) objO0000O0O).OooO00o;
        }
        return C4782oooOOO0o.OooOOOO(objO0000O0O);
    }

    @InterfaceC0687Ja
    public final Throwable o00000Oo() {
        Object objO0000O0O = o0000O0O();
        if (objO0000O0O instanceof OooO0OO) {
            Throwable thOooO0Oo = ((OooO0OO) objO0000O0O).OooO0Oo();
            if (thOooO0Oo != null) {
                return thOooO0Oo;
            }
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        if (!(objO0000O0O instanceof InterfaceC4604ooOo000)) {
            if (objO0000O0O instanceof C3790oOo00Oo0) {
                return ((C3790oOo00Oo0) objO0000O0O).OooO00o;
            }
            return null;
        }
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    }

    public final boolean o00000o0() {
        Object objO0000O0O = o0000O0O();
        return (objO0000O0O instanceof C3790oOo00Oo0) && ((C3790oOo00Oo0) objO0000O0O).OooO00o();
    }

    public final Throwable o00000oO(Object obj) {
        C3790oOo00Oo0 c3790oOo00Oo0 = obj instanceof C3790oOo00Oo0 ? (C3790oOo00Oo0) obj : null;
        if (c3790oOo00Oo0 != null) {
            return c3790oOo00Oo0.OooO00o;
        }
        return null;
    }

    @InterfaceC0687Ja
    public final InterfaceC3030o0oo00O o0000O0() {
        return (InterfaceC3030o0oo00O) this._parentHandle;
    }

    public boolean o0000O00() {
        return true;
    }

    @InterfaceC0687Ja
    public final Object o0000O0O() {
        while (true) {
            Object obj = this._state;
            if (!(obj instanceof AbstractC1995kc)) {
                return obj;
            }
            ((AbstractC1995kc) obj).OooO0OO(this);
        }
    }

    public final void o0000OO(@InterfaceC0687Ja InterfaceC4709oooO interfaceC4709oooO) {
        if (interfaceC4709oooO == null) {
            o000O0(C1346ba.OooOOoo);
            return;
        }
        interfaceC4709oooO.start();
        InterfaceC3030o0oo00O interfaceC3030o0oo00OO00o0O = interfaceC4709oooO.o00o0O(this);
        o000O0(interfaceC3030o0oo00OO00o0O);
        if (OooOOO0()) {
            interfaceC3030o0oo00OO00o0O.OooO0Oo();
            o000O0(C1346ba.OooOOoo);
        }
    }

    public final boolean o0000OOO(InterfaceC4604ooOo000 interfaceC4604ooOo000) {
        return (interfaceC4604ooOo000 instanceof OooO0OO) && ((OooO0OO) interfaceC4604ooOo000).OooO0o();
    }

    public final boolean o0000OOo() {
        return o0000O0O() instanceof C3790oOo00Oo0;
    }

    public final boolean o0000Oo() {
        Object objO0000O0O;
        do {
            objO0000O0O = o0000O0O();
            if (!(objO0000O0O instanceof InterfaceC4604ooOo000)) {
                return false;
            }
        } while (o000O0Oo(objO0000O0O) < 0);
        return true;
    }

    public boolean o0000Oo0() {
        return false;
    }

    public final Object o0000OoO(InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
        C2897o0o00o0 c2897o0o00o0 = new C2897o0o00o0(C4711oooO00.OooO0o0(interfaceC3787oOo00OOO), 1);
        c2897o0o00o0.OoooO();
        C2896o0o00o.OooO00o(c2897o0o00o0, OoooOo0(new C1503dn(c2897o0o00o0)));
        Object objOooOoO = c2897o0o00o0.OooOoO();
        if (objOooOoO == C4721oooO00O0.OooOO0o()) {
            C3773oOo000OO.OooO0OO(interfaceC3787oOo00OOO);
        }
        return objOooOoO == C4721oooO00O0.OooOO0o() ? objOooOoO : C1736hE.OooO00o;
    }

    @InterfaceC0687Ja
    public final Object o0000o(@InterfaceC0687Ja Object obj) {
        Object objO000OO00;
        do {
            objO000OO00 = o000OO00(o0000O0O(), obj);
            if (objO000OO00 == C4782oooOOO0o.OooO00o) {
                throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + obj, o00000oO(obj));
            }
        } while (objO000OO00 == C4782oooOOO0o.OooO0OO);
        return objO000OO00;
    }

    public final Void o0000o0(InterfaceC4234oo0OO00<Object, C1736hE> interfaceC4234oo0OO00) {
        while (true) {
            interfaceC4234oo0OO00.OooOoO(o0000O0O());
        }
    }

    public final Object o0000o0O(Object obj) throws Throwable {
        Throwable thO000000 = null;
        while (true) {
            Object objO0000O0O = o0000O0O();
            if (objO0000O0O instanceof OooO0OO) {
                synchronized (objO0000O0O) {
                    if (((OooO0OO) objO0000O0O).OooO0oo()) {
                        return C4782oooOOO0o.OooO0Oo;
                    }
                    boolean zOooO0o = ((OooO0OO) objO0000O0O).OooO0o();
                    if (obj != null || !zOooO0o) {
                        if (thO000000 == null) {
                            thO000000 = o000000(obj);
                        }
                        ((OooO0OO) objO0000O0O).OooO00o(thO000000);
                    }
                    Throwable thOooO0Oo = zOooO0o ^ true ? ((OooO0OO) objO0000O0O).OooO0Oo() : null;
                    if (thOooO0Oo != null) {
                        o0000oo0(((OooO0OO) objO0000O0O).getList(), thOooO0Oo);
                    }
                    return C4782oooOOO0o.OooO00o;
                }
            }
            if (!(objO0000O0O instanceof InterfaceC4604ooOo000)) {
                return C4782oooOOO0o.OooO0Oo;
            }
            if (thO000000 == null) {
                thO000000 = o000000(obj);
            }
            InterfaceC4604ooOo000 interfaceC4604ooOo000 = (InterfaceC4604ooOo000) objO0000O0O;
            if (!interfaceC4604ooOo000.OooO0o0()) {
                Object objO000OO00 = o000OO00(objO0000O0O, new C3790oOo00Oo0(thO000000, false, 2, null));
                if (objO000OO00 == C4782oooOOO0o.OooO00o) {
                    throw new IllegalStateException(("Cannot happen in " + objO0000O0O).toString());
                }
                if (objO000OO00 != C4782oooOOO0o.OooO0OO) {
                    return objO000OO00;
                }
            } else if (o000O(interfaceC4604ooOo000, thO000000)) {
                return C4782oooOOO0o.OooO00o;
            }
        }
    }

    public final boolean o0000o0o(@InterfaceC0687Ja Object obj) {
        Object objO000OO00;
        do {
            objO000OO00 = o000OO00(o0000O0O(), obj);
            if (objO000OO00 == C4782oooOOO0o.OooO00o) {
                return false;
            }
            if (objO000OO00 == C4782oooOOO0o.OooO0O0) {
                return true;
            }
        } while (objO000OO00 == C4782oooOOO0o.OooO0OO);
        OoooooO(objO000OO00);
        return true;
    }

    public final Z9 o0000oO(InterfaceC4604ooOo000 interfaceC4604ooOo000) {
        Z9 list = interfaceC4604ooOo000.getList();
        if (list != null) {
            return list;
        }
        if (interfaceC4604ooOo000 instanceof C3749oOOooOOo) {
            return new Z9();
        }
        if (interfaceC4604ooOo000 instanceof AbstractC4777oooOOO0) {
            o000O0O((AbstractC4777oooOOO0) interfaceC4604ooOo000);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + interfaceC4604ooOo000).toString());
    }

    public final AbstractC4777oooOOO0 o0000oO0(InterfaceC4234oo0OO00<? super Throwable, C1736hE> interfaceC4234oo0OO00, boolean z) {
        AbstractC4777oooOOO0 c4724oooO00o;
        if (z) {
            c4724oooO00o = interfaceC4234oo0OO00 instanceof AbstractC4762oooOO00 ? (AbstractC4762oooOO00) interfaceC4234oo0OO00 : null;
            if (c4724oooO00o == null) {
                c4724oooO00o = new C4722oooO00OO(interfaceC4234oo0OO00);
            }
        } else {
            c4724oooO00o = interfaceC4234oo0OO00 instanceof AbstractC4777oooOOO0 ? (AbstractC4777oooOOO0) interfaceC4234oo0OO00 : null;
            if (c4724oooO00o == null) {
                c4724oooO00o = new C4724oooO00o(interfaceC4234oo0OO00);
            }
        }
        c4724oooO00o.o0000OO(this);
        return c4724oooO00o;
    }

    @InterfaceC1993ka
    public String o0000oOO() {
        return C3453oO0oooo0.OooO00o(this);
    }

    public final C3032o0oo00OO o0000oOo(OoO00 ooO00) {
        while (ooO00.o0000Ooo()) {
            ooO00 = ooO00.o00000OO();
        }
        while (true) {
            ooO00 = ooO00.o00000O();
            if (!ooO00.o0000Ooo()) {
                if (ooO00 instanceof C3032o0oo00OO) {
                    return (C3032o0oo00OO) ooO00;
                }
                if (ooO00 instanceof Z9) {
                    return null;
                }
            }
        }
    }

    public boolean o0000oo() {
        return false;
    }

    public final void o0000oo0(Z9 z9, Throwable th) throws Throwable {
        o000O000(th);
        C3406oO0oOOO0 c3406oO0oOOO0 = null;
        for (OoO00 ooO00O00000O = (OoO00) z9.o00000O0(); !C4897ooooo0.OooO0oO(ooO00O00000O, z9); ooO00O00000O = ooO00O00000O.o00000O()) {
            if (ooO00O00000O instanceof AbstractC4762oooOO00) {
                AbstractC4777oooOOO0 abstractC4777oooOOO0 = (AbstractC4777oooOOO0) ooO00O00000O;
                try {
                    abstractC4777oooOOO0.o0000O(th);
                } catch (Throwable th2) {
                    if (c3406oO0oOOO0 != null) {
                        C3844oOoOOOO0.OooO00o(c3406oO0oOOO0, th2);
                    } else {
                        c3406oO0oOOO0 = new C3406oO0oOOO0("Exception in completion handler " + abstractC4777oooOOO0 + " for " + this, th2);
                        C1736hE c1736hE = C1736hE.OooO00o;
                    }
                }
            }
        }
        if (c3406oO0oOOO0 != null) {
            o0000OO0(c3406oO0oOOO0);
        }
        o0ooOoO(th);
    }

    public final void o0000ooO(Z9 z9, Throwable th) throws Throwable {
        C3406oO0oOOO0 c3406oO0oOOO0 = null;
        for (OoO00 ooO00O00000O = (OoO00) z9.o00000O0(); !C4897ooooo0.OooO0oO(ooO00O00000O, z9); ooO00O00000O = ooO00O00000O.o00000O()) {
            if (ooO00O00000O instanceof AbstractC4777oooOOO0) {
                AbstractC4777oooOOO0 abstractC4777oooOOO0 = (AbstractC4777oooOOO0) ooO00O00000O;
                try {
                    abstractC4777oooOOO0.o0000O(th);
                } catch (Throwable th2) {
                    if (c3406oO0oOOO0 != null) {
                        C3844oOoOOOO0.OooO00o(c3406oO0oOOO0, th2);
                    } else {
                        c3406oO0oOOO0 = new C3406oO0oOOO0("Exception in completion handler " + abstractC4777oooOOO0 + " for " + this, th2);
                        C1736hE c1736hE = C1736hE.OooO00o;
                    }
                }
            }
        }
        if (c3406oO0oOOO0 != null) {
            o0000OO0(c3406oO0oOOO0);
        }
    }

    public final boolean o000O(InterfaceC4604ooOo000 interfaceC4604ooOo000, Throwable th) throws Throwable {
        Z9 z9O0000oO = o0000oO(interfaceC4604ooOo000);
        if (z9O0000oO == null) {
            return false;
        }
        if (!C0902Oooo0o.OooO00o(OooOOoo, this, interfaceC4604ooOo000, new OooO0OO(z9O0000oO, false, th))) {
            return false;
        }
        o0000oo0(z9O0000oO, th);
        return true;
    }

    public final void o000O0(@InterfaceC0687Ja InterfaceC3030o0oo00O interfaceC3030o0oo00O) {
        this._parentHandle = interfaceC3030o0oo00O;
    }

    public final void o000O00(@InterfaceC1993ka AbstractC4777oooOOO0 abstractC4777oooOOO0) {
        Object objO0000O0O;
        do {
            objO0000O0O = o0000O0O();
            if (!(objO0000O0O instanceof AbstractC4777oooOOO0)) {
                if (!(objO0000O0O instanceof InterfaceC4604ooOo000) || ((InterfaceC4604ooOo000) objO0000O0O).getList() == null) {
                    return;
                }
                abstractC4777oooOOO0.o0000();
                return;
            }
            if (objO0000O0O != abstractC4777oooOOO0) {
                return;
            }
        } while (!C0902Oooo0o.OooO00o(OooOOoo, this, objO0000O0O, C4782oooOOO0o.OooOO0));
    }

    public final <T, R> void o000O00O(@InterfaceC1993ka InterfaceC0787Mp<? super R> interfaceC0787Mp, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super T, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4244oo0OO0oo) throws Throwable {
        Object objO0000O0O = o0000O0O();
        if (objO0000O0O instanceof C3790oOo00Oo0) {
            interfaceC0787Mp.OooooO0(((C3790oOo00Oo0) objO0000O0O).OooO00o);
        } else {
            C2902o0o00oOO.OooO0o(interfaceC4244oo0OO0oo, C4782oooOOO0o.OooOOOO(objO0000O0O), interfaceC0787Mp.Oooo(), null, 4, null);
        }
    }

    public final void o000O0O(AbstractC4777oooOOO0 abstractC4777oooOOO0) {
        abstractC4777oooOOO0.o0O0O00(new Z9());
        C0902Oooo0o.OooO00o(OooOOoo, this, abstractC4777oooOOO0, abstractC4777oooOOO0.o00000O());
    }

    @InterfaceC1993ka
    public final CancellationException o000O0O0(@InterfaceC1993ka Throwable th, @InterfaceC0687Ja String str) {
        CancellationException c4822oooOooOO = th instanceof CancellationException ? (CancellationException) th : null;
        if (c4822oooOooOO == null) {
            if (str == null) {
                str = o0OOO0o();
            }
            c4822oooOooOO = new C4822oooOooOO(str, th, this);
        }
        return c4822oooOooOO;
    }

    public final int o000O0Oo(Object obj) {
        if (obj instanceof C3749oOOooOOo) {
            if (((C3749oOOooOOo) obj).OooO0o0()) {
                return 0;
            }
            if (!C0902Oooo0o.OooO00o(OooOOoo, this, obj, C4782oooOOO0o.OooOO0)) {
                return -1;
            }
            o000O0o();
            return 1;
        }
        if (!(obj instanceof C4601ooOOoooo)) {
            return 0;
        }
        if (!C0902Oooo0o.OooO00o(OooOOoo, this, obj, ((C4601ooOOoooo) obj).getList())) {
            return -1;
        }
        o000O0o();
        return 1;
    }

    @InterfaceC1993ka
    @InterfaceC4717oooO0000
    public final String o000O0oO() {
        return o0000oOO() + '{' + o000OO0O(o0000O0O()) + '}';
    }

    public final boolean o000O0oo(InterfaceC4604ooOo000 interfaceC4604ooOo000, Object obj) throws Throwable {
        if (!C0902Oooo0o.OooO00o(OooOOoo, this, interfaceC4604ooOo000, C4782oooOOO0o.OooO0oO(obj))) {
            return false;
        }
        o000O000(null);
        o000OoO(obj);
        o0O0O00(interfaceC4604ooOo000, obj);
        return true;
    }

    public boolean o000OO(@InterfaceC1993ka Throwable th) {
        return false;
    }

    public final Object o000OO00(Object obj, Object obj2) {
        if (!(obj instanceof InterfaceC4604ooOo000)) {
            return C4782oooOOO0o.OooO00o;
        }
        if ((!(obj instanceof C3749oOOooOOo) && !(obj instanceof AbstractC4777oooOOO0)) || (obj instanceof C3032o0oo00OO) || (obj2 instanceof C3790oOo00Oo0)) {
            return o0OoO0o((InterfaceC4604ooOo000) obj, obj2);
        }
        return o000O0oo((InterfaceC4604ooOo000) obj, obj2) ? obj2 : C4782oooOOO0o.OooO0OO;
    }

    public final String o000OO0O(Object obj) {
        if (!(obj instanceof OooO0OO)) {
            if (obj instanceof InterfaceC4604ooOo000) {
                return ((InterfaceC4604ooOo000) obj).OooO0o0() ? "Active" : "New";
            }
            return obj instanceof C3790oOo00Oo0 ? "Cancelled" : "Completed";
        }
        OooO0OO oooO0OO = (OooO0OO) obj;
        if (oooO0OO.OooO0o()) {
            return "Cancelling";
        }
        return oooO0OO.OooO0oO() ? "Completing" : "Active";
    }

    public final boolean o000OO0o(OooO0OO oooO0OO, C3032o0oo00OO c3032o0oo00OO, Object obj) {
        while (InterfaceC4709oooO.OooO00o.OooO0o(c3032o0oo00OO.OooOo0o, false, false, new OooO0O0(this, oooO0OO, c3032o0oo00OO, obj), 1, null) == C1346ba.OooOOoo) {
            c3032o0oo00OO = o0000oOo(c3032o0oo00OO);
            if (c3032o0oo00OO == null) {
                return false;
            }
        }
        return true;
    }

    public final void o000OOo(OooO0OO oooO0OO, C3032o0oo00OO c3032o0oo00OO, Object obj) {
        C3032o0oo00OO c3032o0oo00OOO0000oOo = o0000oOo(c3032o0oo00OO);
        if (c3032o0oo00OOO0000oOo == null || !o000OO0o(oooO0OO, c3032o0oo00OOO0000oOo, obj)) {
            OoooooO(o00000(oooO0OO, obj));
        }
    }

    public final <T, R> void o000Oo0(@InterfaceC1993ka InterfaceC0787Mp<? super R> interfaceC0787Mp, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super T, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> interfaceC4244oo0OO0oo) {
        Object objO0000O0O;
        do {
            objO0000O0O = o0000O0O();
            if (interfaceC0787Mp.Oooo0O0()) {
                return;
            }
            if (!(objO0000O0O instanceof InterfaceC4604ooOo000)) {
                if (interfaceC0787Mp.OooOooo()) {
                    if (objO0000O0O instanceof C3790oOo00Oo0) {
                        interfaceC0787Mp.OooooO0(((C3790oOo00Oo0) objO0000O0O).OooO00o);
                        return;
                    } else {
                        C1464dE.OooO0Oo(interfaceC4244oo0OO0oo, C4782oooOOO0o.OooOOOO(objO0000O0O), interfaceC0787Mp.Oooo());
                        return;
                    }
                }
                return;
            }
        } while (o000O0Oo(objO0000O0O) != 0);
        interfaceC0787Mp.OooOoOO(OoooOo0(new C0604Gp(interfaceC0787Mp, interfaceC4244oo0OO0oo)));
    }

    public final void o000Ooo(C3749oOOooOOo c3749oOOooOOo) {
        Z9 z9 = new Z9();
        Object c4601ooOOoooo = z9;
        if (!c3749oOOooOOo.OooO0o0()) {
            c4601ooOOoooo = new C4601ooOOoooo(z9);
        }
        C0902Oooo0o.OooO00o(OooOOoo, this, c3749oOOooOOo, c4601ooOOoooo);
    }

    public final boolean o00Ooo(@InterfaceC0687Ja Object obj) throws Throwable {
        Object objO0000o0O = C4782oooOOO0o.OooO00o;
        if (o0000oo() && (objO0000o0O = o0ooOOo(obj)) == C4782oooOOO0o.OooO0O0) {
            return true;
        }
        if (objO0000o0O == C4782oooOOO0o.OooO00o) {
            objO0000o0O = o0000o0O(obj);
        }
        if (objO0000o0O == C4782oooOOO0o.OooO00o || objO0000o0O == C4782oooOOO0o.OooO0O0) {
            return true;
        }
        if (objO0000o0O == C4782oooOOO0o.OooO0Oo) {
            return false;
        }
        OoooooO(objO0000o0O);
        return true;
    }

    @Override // com.ninja.engine.InterfaceC4709oooO
    @InterfaceC1993ka
    public final InterfaceC3030o0oo00O o00o0O(@InterfaceC1993ka InterfaceC3033o0oo00Oo interfaceC3033o0oo00Oo) {
        return (InterfaceC3030o0oo00O) InterfaceC4709oooO.OooO00o.OooO0o(this, true, false, new C3032o0oo00OO(interfaceC3033o0oo00Oo), 2, null);
    }

    public final void o0O0O00(InterfaceC4604ooOo000 interfaceC4604ooOo000, Object obj) throws Throwable {
        InterfaceC3030o0oo00O interfaceC3030o0oo00OO0000O0 = o0000O0();
        if (interfaceC3030o0oo00OO0000O0 != null) {
            interfaceC3030o0oo00OO0000O0.OooO0Oo();
            o000O0(C1346ba.OooOOoo);
        }
        C3790oOo00Oo0 c3790oOo00Oo0 = obj instanceof C3790oOo00Oo0 ? (C3790oOo00Oo0) obj : null;
        Throwable th = c3790oOo00Oo0 != null ? c3790oOo00Oo0.OooO00o : null;
        if (!(interfaceC4604ooOo000 instanceof AbstractC4777oooOOO0)) {
            Z9 list = interfaceC4604ooOo000.getList();
            if (list != null) {
                o0000ooO(list, th);
                return;
            }
            return;
        }
        try {
            ((AbstractC4777oooOOO0) interfaceC4604ooOo000).o0000O(th);
        } catch (Throwable th2) {
            o0000OO0(new C3406oO0oOOO0("Exception in completion handler " + interfaceC4604ooOo000 + " for " + this, th2));
        }
    }

    @InterfaceC1993ka
    public String o0OOO0o() {
        return "Job was cancelled";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public final Object o0OoO0o(InterfaceC4604ooOo000 interfaceC4604ooOo000, Object obj) throws Throwable {
        Z9 z9O0000oO = o0000oO(interfaceC4604ooOo000);
        if (z9O0000oO == null) {
            return C4782oooOOO0o.OooO0OO;
        }
        OooO0OO oooO0OO = interfaceC4604ooOo000 instanceof OooO0OO ? (OooO0OO) interfaceC4604ooOo000 : null;
        if (oooO0OO == null) {
            oooO0OO = new OooO0OO(z9O0000oO, false, null);
        }
        C1702gl.C1706OooO0oo c1706OooO0oo = new C1702gl.C1706OooO0oo();
        synchronized (oooO0OO) {
            if (oooO0OO.OooO0oO()) {
                return C4782oooOOO0o.OooO00o;
            }
            oooO0OO.OooOO0(true);
            if (oooO0OO != interfaceC4604ooOo000 && !C0902Oooo0o.OooO00o(OooOOoo, this, interfaceC4604ooOo000, oooO0OO)) {
                return C4782oooOOO0o.OooO0OO;
            }
            boolean zOooO0o = oooO0OO.OooO0o();
            C3790oOo00Oo0 c3790oOo00Oo0 = obj instanceof C3790oOo00Oo0 ? (C3790oOo00Oo0) obj : null;
            if (c3790oOo00Oo0 != null) {
                oooO0OO.OooO00o(c3790oOo00Oo0.OooO00o);
            }
            ?? OooO0Oo = true ^ zOooO0o ? oooO0OO.OooO0Oo() : 0;
            c1706OooO0oo.OooOOoo = OooO0Oo;
            C1736hE c1736hE = C1736hE.OooO00o;
            if (OooO0Oo != 0) {
                o0000oo0(z9O0000oO, OooO0Oo);
            }
            C3032o0oo00OO c3032o0oo00OOO00000O0 = o00000O0(interfaceC4604ooOo000);
            return (c3032o0oo00OOO00000O0 == null || !o000OO0o(oooO0OO, c3032o0oo00OOO00000O0, obj)) ? o00000(oooO0OO, obj) : C4782oooOOO0o.OooO0O0;
        }
    }

    public final Object o0OoOo0(InterfaceC3787oOo00OOO<Object> interfaceC3787oOo00OOO) {
        OooO00o oooO00o = new OooO00o(C4711oooO00.OooO0o0(interfaceC3787oOo00OOO), this);
        oooO00o.OoooO();
        C2896o0o00o.OooO00o(oooO00o, OoooOo0(new C1432cn(oooO00o)));
        Object objOooOoO = oooO00o.OooOoO();
        if (objOooOoO == C4721oooO00O0.OooOO0o()) {
            C3773oOo000OO.OooO0OO(interfaceC3787oOo00OOO);
        }
        return objOooOoO;
    }

    public void o0ooOO0(@InterfaceC1993ka Throwable th) throws Throwable {
        o00Ooo(th);
    }

    public final Object o0ooOOo(Object obj) {
        Object objO000OO00;
        do {
            Object objO0000O0O = o0000O0O();
            if (!(objO0000O0O instanceof InterfaceC4604ooOo000) || ((objO0000O0O instanceof OooO0OO) && ((OooO0OO) objO0000O0O).OooO0oO())) {
                return C4782oooOOO0o.OooO00o;
            }
            objO000OO00 = o000OO00(objO0000O0O, new C3790oOo00Oo0(o000000(obj), false, 2, null));
        } while (objO000OO00 == C4782oooOOO0o.OooO0OO);
        return objO000OO00;
    }

    public final boolean o0ooOoO(Throwable th) {
        if (o0000Oo0()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        InterfaceC3030o0oo00O interfaceC3030o0oo00OO0000O0 = o0000O0();
        if (interfaceC3030o0oo00OO0000O0 == null || interfaceC3030o0oo00OO0000O0 == C1346ba.OooOOoo) {
            return z;
        }
        return interfaceC3030o0oo00OO0000O0.Oooo000(th) || z;
    }

    public boolean oo0o0Oo(@InterfaceC1993ka Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return o00Ooo(th) && o0000O00();
    }

    public final boolean ooOO(@InterfaceC0687Ja Throwable th) {
        return o00Ooo(th);
    }

    @Override // com.ninja.engine.InterfaceC4709oooO
    public final boolean start() {
        int iO000O0Oo;
        do {
            iO000O0Oo = o000O0Oo(o0000O0O());
            if (iO000O0Oo == 0) {
                return false;
            }
        } while (iO000O0Oo != 1);
        return true;
    }

    @InterfaceC1993ka
    public String toString() {
        return o000O0oO() + '@' + C3453oO0oooo0.OooO0O0(this);
    }

    public void OoooooO(@InterfaceC0687Ja Object obj) {
    }

    public void o0000OO0(@InterfaceC1993ka Throwable th) throws Throwable {
        throw th;
    }

    public void o000O000(@InterfaceC0687Ja Throwable th) {
    }

    public void o000OoO(@InterfaceC0687Ja Object obj) {
    }

    public void o000O0o() {
    }

    @Override // com.ninja.engine.InterfaceC4709oooO
    @InterfaceC1993ka
    public final InterfaceC0702Jp o0Oo0oo() {
        return this;
    }
}
