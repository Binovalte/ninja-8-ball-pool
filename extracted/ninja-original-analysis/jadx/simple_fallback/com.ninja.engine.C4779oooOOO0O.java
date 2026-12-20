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
@InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.OooOo00, message = "This is internal API and may be removed in the future releases")
public class C4779oooOOO0O implements InterfaceC4709oooO, InterfaceC3033o0oo00Oo, InterfaceC5614zd, InterfaceC0702Jp {
    public static final /* synthetic */ AtomicReferenceFieldUpdater OooOOoo = null;

    @InterfaceC1993ka
    private volatile /* synthetic */ Object _parentHandle;

    @InterfaceC1993ka
    private volatile /* synthetic */ Object _state;

    /* JADX INFO: renamed from: com.ninja.engine.oooOOO0O$OooO00o */
    public static final class OooO00o<T> extends C2897o0o00o0<T> {

        @InterfaceC1993ka
        public final C4779oooOOO0O OooOoOO;

        public OooO00o(@InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> r2, @InterfaceC1993ka C4779oooOOO0O r3) {
            super(r2, 1);
            this.OooOoOO = r3;
        }

        @Override // com.ninja.engine.C2897o0o00o0
        @InterfaceC1993ka
        public Throwable OooOoO0(@InterfaceC1993ka InterfaceC4709oooO r3) {
            Object r0 = this.OooOoOO.o0000O0O();
            if ((r0 instanceof OooO0OO) == false) goto L8;
            Throwable r1 = ((OooO0OO) r0).OooO0Oo();
            if (r1 == null) goto L8;
            return r1;
        L8:
            if ((r0 instanceof C3790oOo00Oo0) == false) goto L12;
            return ((C3790oOo00Oo0) r0).OooO00o;
        L12:
            return r3.OoooO0O();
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

        public OooO0O0(@InterfaceC1993ka C4779oooOOO0O r1, @InterfaceC1993ka OooO0OO r2, @InterfaceC1993ka C3032o0oo00OO r3, @InterfaceC0687Ja Object r4) {
            this.OooOo0o = r1;
            this.OooOo = r2;
            this.OooOoO0 = r3;
            this.OooOoO = r4;
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ C1736hE OooOoO(Throwable r1) {
            o0000O(r1);
            return C1736hE.OooO00o;
        }

        @Override // com.ninja.engine.AbstractC3202oO00OOo0
        public void o0000O(@InterfaceC0687Ja Throwable r4) {
            C4779oooOOO0O.Ooooo00(this.OooOo0o, this.OooOo, this.OooOoO0, this.OooOoO);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oooOOO0O$OooO0OO */
    public static final class OooO0OO implements InterfaceC4604ooOo000 {

        @InterfaceC1993ka
        public final Z9 OooOOoo;

        @InterfaceC1993ka
        private volatile /* synthetic */ Object _exceptionsHolder;

        @InterfaceC1993ka
        private volatile /* synthetic */ int _isCompleting;

        @InterfaceC1993ka
        private volatile /* synthetic */ Object _rootCause;

        public OooO0OO(@InterfaceC1993ka Z9 r1, boolean r2, @InterfaceC0687Ja Throwable r3) {
            this.OooOOoo = r1;
            this._isCompleting = r2 ? 1 : 0;
            this._rootCause = r3;
            this._exceptionsHolder = null;
        }

        @InterfaceC1993ka
        public final List<Throwable> OooO(@InterfaceC0687Ja Throwable r4) {
            Object r0 = OooO0OO();
            if (r0 != null) goto L6;
            ArrayList<Throwable> r1 = OooO0O0();
        L11:
            Throwable r2 = OooO0Oo();
            if (r2 == null) goto L14;
            r1.add(0, r2);
        L14:
            if (r4 != null) goto L16;
        L18:
            OooOO0O(C4782oooOOO0o.OooO0o0());
            return r1;
        L16:
            if (C4897ooooo0.OooO0oO(r4, r2) == true) goto L18;
            r1.add(r4);
            goto L18
        L6:
            if ((r0 instanceof Throwable) == false) goto L9;
            ArrayList<Throwable> r3 = OooO0O0();
            r3.add(r0);
            r1 = r3;
            goto L11
        L9:
            if ((r0 instanceof ArrayList) == false) goto L21;
            r1 = (ArrayList) r0;
            goto L11
        L21:
            throw new IllegalStateException(("State is " + r0).toString());
        }

        public final void OooO00o(@InterfaceC1993ka Throwable r4) {
            Throwable r0 = OooO0Oo();
            if (r0 != null) goto L6;
            OooOO0o(r4);
            return;
        L6:
            if (r4 != r0) goto L8;
            return;
        L8:
            Object r1 = OooO0OO();
            if (r1 != null) goto L12;
            OooOO0O(r4);
            return;
        L12:
            if ((r1 instanceof Throwable) == false) goto L17;
            if (r4 != r1) goto L15;
            return;
        L15:
            ArrayList<Throwable> r2 = OooO0O0();
            r2.add(r1);
            r2.add(r4);
            OooOO0O(r2);
            return;
        L17:
            if ((r1 instanceof ArrayList) == false) goto L21;
            ((ArrayList) r1).add(r4);
            return;
        L21:
            throw new IllegalStateException(("State is " + r1).toString());
        }

        public final ArrayList<Throwable> OooO0O0() {
            return new ArrayList(4);
        }

        public final Object OooO0OO() {
            return this._exceptionsHolder;
        }

        @InterfaceC0687Ja
        public final Throwable OooO0Oo() {
            return (Throwable) this._rootCause;
        }

        public final boolean OooO0o() {
            if (OooO0Oo() == null) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.ninja.engine.InterfaceC4604ooOo000
        public boolean OooO0o0() {
            if (OooO0Oo() != null) goto L5;
            return true;
        L5:
            return false;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
        public final boolean OooO0oO() {
            return this._isCompleting;
        }

        public final boolean OooO0oo() {
            if (OooO0OO() != C4782oooOOO0o.OooO0o0()) goto L5;
            return true;
        L5:
            return false;
        }

        public final void OooOO0(boolean r1) {
            this._isCompleting = r1 ? 1 : 0;
        }

        public final void OooOO0O(Object r1) {
            this._exceptionsHolder = r1;
        }

        public final void OooOO0o(@InterfaceC0687Ja Throwable r1) {
            this._rootCause = r1;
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

        public C4780OooO0Oo(OoO00 r1, C4779oooOOO0O r2, Object r3) {
            this.OooO0Oo = r2;
            this.OooO0o0 = r3;
            super(r1);
        }

        @Override // com.ninja.engine.AbstractC2614o0O00OoO
        public /* bridge */ /* synthetic */ Object OooO(OoO00 r1) {
            return OooOO0O(r1);
        }

        @InterfaceC0687Ja
        public Object OooOO0O(@InterfaceC1993ka OoO00 r2) {
            if (this.OooO0Oo.o0000O0O() != this.OooO0o0) goto L6;
            return null;
        L6:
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
        public final /* synthetic */ C4779oooOOO0O OooOoO0;

        public C4781OooO0o0(C4779oooOOO0O r1, InterfaceC3787oOo00OOO<? super C4781OooO0o0> r2) {
            this.OooOoO0 = r1;
            super(2, r2);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object r3, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> r4) {
            C4781OooO0o0 r0 = new C4781OooO0o0(this.OooOoO0, r4);
            r0.OooOo = r3;
            return r0;
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0066 -> B:27:0x007c). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0079 -> B:27:0x007c). Please report as a decompilation issue!!! */
        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object r7) {
            Object r0 = C4886ooooOo.OooOO0o();
            int r1 = this.OooOo0o;
            if (r1 == 0) goto L10;
            if (r1 == 1) goto L9;
            if (r1 != 2) goto L8;
            OoO00 r2 = (OoO00) this.OooOo0O;
            OOo r3 = (OOo) this.OooOo0;
            AbstractC1505dq r4 = (AbstractC1505dq) this.OooOo;
            C1301an.OooOOO(r7);
        L27:
            r2 = r2.o00000O();
        L21:
            if (C4897ooooo0.OooO0oO(r2, r3) == true) goto L29;
            if ((r2 instanceof C3032o0oo00OO) == false) goto L27;
            InterfaceC3033o0oo00Oo r8 = ((C3032o0oo00OO) r2).OooOo0o;
            this.OooOo = r4;
            this.OooOo0 = r3;
            this.OooOo0O = r2;
            this.OooOo0o = 2;
            if (r4.OooO00o(r8, this) != r0) goto L27;
            return r0;
        L29:
            return C1736hE.OooO00o;
        L8:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L9:
            C1301an.OooOOO(r7);
            goto L29
        L10:
            C1301an.OooOOO(r7);
            AbstractC1505dq r9 = (AbstractC1505dq) this.OooOo;
            Object r5 = this.OooOoO0.o0000O0O();
            if ((r5 instanceof C3032o0oo00OO) == false) goto L16;
            InterfaceC3033o0oo00Oo r6 = ((C3032o0oo00OO) r5).OooOo0o;
            this.OooOo0o = 1;
            if (r9.OooO00o(r6, this) != r0) goto L29;
            return r0;
        L16:
            if ((r5 instanceof InterfaceC4604ooOo000) == false) goto L29;
            Z9 r10 = ((InterfaceC4604ooOo000) r5).getList();
            if (r10 == null) goto L29;
            OoO00 r11 = (OoO00) r10.o00000O0();
            r4 = r9;
            r3 = r10;
            r2 = r11;
            goto L21
        }

        @InterfaceC0687Ja
        public final Object Oooo0oo(@InterfaceC1993ka AbstractC1505dq<? super InterfaceC4709oooO> r1, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return ((C4781OooO0o0) OooOooo(r1, r2)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        public /* bridge */ /* synthetic */ Object Ooooo00(AbstractC1505dq<? super InterfaceC4709oooO> r1, InterfaceC3787oOo00OOO<? super C1736hE> r2) {
            return Oooo0oo(r1, r2);
        }
    }

    static {
        OooOOoo = AtomicReferenceFieldUpdater.newUpdater(C4779oooOOO0O.class, Object.class, "_state");
    }

    public C4779oooOOO0O(boolean r1) {
        if (r1 == false) goto L5;
        C3749oOOooOOo r2 = C4782oooOOO0o.OooO0OO();
    L6:
        this._state = r2;
        this._parentHandle = null;
        return;
    L5:
        r2 = C4782oooOOO0o.OooO0Oo();
        goto L6
    }

    public static final /* synthetic */ Object OoooOoO(C4779oooOOO0O r0, InterfaceC3787oOo00OOO r1) {
        return r0.o0OoOo0(r1);
    }

    public static final /* synthetic */ String OoooOoo(C4779oooOOO0O r0) {
        return r0.o0OOO0o();
    }

    public static final /* synthetic */ void Ooooo00(C4779oooOOO0O r0, OooO0OO r1, C3032o0oo00OO r2, Object r3) {
        r0.o000OOo(r1, r2, r3);
    }

    public static final /* synthetic */ Object Ooooo0o(C4779oooOOO0O r0, InterfaceC3787oOo00OOO r1) {
        return r0.o0000OoO(r1);
    }

    public static /* synthetic */ C4822oooOooOO o000000o(C4779oooOOO0O r1, String r2, Throwable r3, int r4, Object r5) {
        if (r5 != null) goto L15;
        if ((r4 & 1) == 0) goto L7;
        r2 = null;
    L7:
        if ((r4 & 2) == 0) goto L10;
        r3 = null;
    L10:
        if (r2 != null) goto L13;
        r2 = OoooOoo(r1);
    L13:
        return new C4822oooOooOO(r2, r3, r1);
    L15:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: defaultCancellationException");
    }

    public static /* synthetic */ CancellationException o000O0o0(C4779oooOOO0O r0, Throwable r1, String r2, int r3, Object r4) {
        if (r4 != null) goto L9;
        if ((r3 & 1) == 0) goto L7;
        r2 = null;
    L7:
        return r0.o000O0O0(r1, r2);
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
    }

    @Override // com.ninja.engine.InterfaceC3333oO0OoO.OooO0O0, com.ninja.engine.InterfaceC3333oO0OoO
    @InterfaceC1993ka
    public InterfaceC3333oO0OoO OooO00o(@InterfaceC1993ka InterfaceC3333oO0OoO.OooO0OO<?> r1) {
        return InterfaceC4709oooO.OooO00o.OooO0oO(this, r1);
    }

    @Override // com.ninja.engine.InterfaceC3333oO0OoO.OooO0O0, com.ninja.engine.InterfaceC3333oO0OoO
    @InterfaceC0687Ja
    public <E extends InterfaceC3333oO0OoO.OooO0O0> E OooO0O0(@InterfaceC1993ka InterfaceC3333oO0OoO.OooO0OO<E> r1) {
        return (E) InterfaceC4709oooO.OooO00o.OooO0o0(this, r1);
    }

    @Override // com.ninja.engine.InterfaceC4709oooO
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.OooOo0, message = "Added since 1.2.0 for binary compatibility with versions <= 1.1.x")
    public /* synthetic */ boolean OooO0OO(Throwable r4) {
        if (r4 == null) goto L6;
        Throwable r5 = o000O0o0(this, r4, null, 1, null);
        if (r5 == null) goto L6;
    L7:
        o0ooOO0(r5);
        return true;
    L6:
        r5 = new C4822oooOooOO(OoooOoo(this), null, this);
        goto L7
    }

    @Override // com.ninja.engine.InterfaceC4709oooO
    public void OooO0Oo(@InterfaceC0687Ja CancellationException r3) {
        if (r3 != null) goto L4;
        r3 = new C4822oooOooOO(OoooOoo(this), null, this);
    L4:
        o0ooOO0(r3);
    }

    @Override // com.ninja.engine.InterfaceC4709oooO
    public boolean OooO0o0() {
        Object r0 = o0000O0O();
        if ((r0 instanceof InterfaceC4604ooOo000) == true) goto L5;
    L7:
        return false;
    L5:
        if (((InterfaceC4604ooOo000) r0).OooO0o0() == false) goto L7;
        return true;
    }

    @Override // com.ninja.engine.InterfaceC3333oO0OoO.OooO0O0, com.ninja.engine.InterfaceC3333oO0OoO
    public <R> R OooOO0o(R r1, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super R, ? super InterfaceC3333oO0OoO.OooO0O0, ? extends R> r2) {
        return (R) InterfaceC4709oooO.OooO00o.OooO0Oo(this, r1, r2);
    }

    @Override // com.ninja.engine.InterfaceC4709oooO
    public final boolean OooOOO0() {
        return !(o0000O0O() instanceof InterfaceC4604ooOo000);
    }

    @Override // com.ninja.engine.InterfaceC3033o0oo00Oo
    public final void OooOOoo(@InterfaceC1993ka InterfaceC5614zd r1) {
        o00Ooo(r1);
    }

    @Override // com.ninja.engine.InterfaceC4709oooO
    @InterfaceC1993ka
    public final InterfaceC1367bq<InterfaceC4709oooO> OooOoOO() {
        return C1581eq.OooO0O0(new C4781OooO0o0(this, null));
    }

    @InterfaceC0687Ja
    public final Throwable OooOoo0() {
        Object r0 = o0000O0O();
        if ((!(r0 instanceof InterfaceC4604ooOo000)) == false) goto L7;
        return o00000oO(r0);
    L7:
        throw new IllegalStateException("This job has not completed yet".toString());
    }

    @Override // com.ninja.engine.InterfaceC0702Jp
    public final <R> void Oooo000(@InterfaceC1993ka InterfaceC0787Mp<? super R> r3, @InterfaceC1993ka InterfaceC4234oo0OO00<? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> r4) {
    L2:
        Object r0 = o0000O0O();
        if (r3.Oooo0O0() == true) goto L4;
        if ((r0 instanceof InterfaceC4604ooOo000) == false) goto L8;
        if (o000O0Oo(r0) != 0) goto L2;
        r3.OooOoOO(OoooOo0(new C0817Np(r3, r4)));
        return;
    L8:
        if (r3.OooOooo() == false) goto L19;
        C1464dE.OooO0OO(r4, r3.Oooo());
        return;
    L19:
        return;
    }

    @Override // com.ninja.engine.InterfaceC4709oooO
    @InterfaceC1993ka
    public final oOOO0OO0 Oooo0O0(boolean r7, boolean r8, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Throwable, C1736hE> r9) {
        AbstractC4777oooOOO0 r0 = o0000oO0(r9, r7);
    L3:
        Object r1 = o0000O0O();
        if ((r1 instanceof C3749oOOooOOo) == true) goto L5;
        Throwable r3 = null;
        if ((r1 instanceof InterfaceC4604ooOo000) == false) goto L53;
        Z9 r2 = ((InterfaceC4604ooOo000) r1).getList();
        if (r2 == null) goto L15;
        oOOO0OO0 r4 = C1346ba.OooOOoo;
        if (r7 == false) goto L46;
        if ((r1 instanceof OooO0OO) == false) goto L46;
        monitor-enter(r1);
        r3 = ((OooO0OO) r1).OooO0Oo();     // Catch: Throwable -> L31
        if (r3 == null) goto L34;
        if ((r9 instanceof C3032o0oo00OO) == false) goto L41;
        if (((OooO0OO) r1).OooO0oO() == false) goto L34;
    L41:
        C1736hE r5 = C1736hE.OooO00o;     // Catch: Throwable -> L31
        monitor-exit(r1);
    L34:
        if (OooooO0(r1, r2, r0) == false) goto L35;
        if (r3 == null) goto L38;
        r4 = r0;
        goto L41
    L38:
        monitor-exit(r1);
        return r0;
    L35:
        monitor-exit(r1);
    L31:
        th = move-exception;
        throw th;
    L46:
        if (r3 != null) goto L47;
        if (OooooO0(r1, r2, r0) == false) goto L3;
        return r0;
    L47:
        if (r8 == false) goto L49;
        r9.OooOoO(r3);
    L49:
        return r4;
    L15:
        if (r1 == null) goto L18;
        o000O0O((AbstractC4777oooOOO0) r1);
        goto L3
    L18:
        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.JobNode");
    L53:
        if (r8 == false) goto L62;
        if ((r1 instanceof C3790oOo00Oo0) == false) goto L57;
        C3790oOo00Oo0 r6 = (C3790oOo00Oo0) r1;
    L58:
        if (r6 == null) goto L60;
        r3 = r6.OooO00o;
    L60:
        r9.OooOoO(r3);
        goto L62
    L57:
        r6 = null;
    L62:
        return C1346ba.OooOOoo;
    L5:
        C3749oOOooOOo r10 = (C3749oOOooOOo) r1;
        if (r10.OooO0o0() == true) goto L8;
        o000Ooo(r10);
        goto L3
    L8:
        if (C0902Oooo0o.OooO00o(OooOOoo, this, r1, r0) == false) goto L3;
        return r0;
    }

    @Override // com.ninja.engine.InterfaceC4709oooO
    @InterfaceC1993ka
    public final CancellationException OoooO0O() {
        Object r0 = o0000O0O();
        if ((r0 instanceof OooO0OO) == false) goto L12;
        Throwable r1 = ((OooO0OO) r0).OooO0Oo();
        if (r1 == null) goto L10;
        CancellationException r2 = o000O0O0(r1, C3453oO0oooo0.OooO00o(this) + " is cancelling");
        if (r2 == null) goto L10;
        return r2;
    L10:
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    L12:
        if ((r0 instanceof InterfaceC4604ooOo000) == true) goto L19;
        if ((r0 instanceof C3790oOo00Oo0) == false) goto L17;
        return o000O0o0(this, ((C3790oOo00Oo0) r0).OooO00o, null, 1, null);
    L17:
        return new C4822oooOooOO(C3453oO0oooo0.OooO00o(this) + " has completed normally", null, this);
    L19:
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    }

    @Override // com.ninja.engine.InterfaceC3333oO0OoO
    @InterfaceC1993ka
    public InterfaceC3333oO0OoO OoooOO0(@InterfaceC1993ka InterfaceC3333oO0OoO r1) {
        return InterfaceC4709oooO.OooO00o.OooO0oo(this, r1);
    }

    @Override // com.ninja.engine.InterfaceC4709oooO
    @InterfaceC1993ka
    public final oOOO0OO0 OoooOo0(@InterfaceC1993ka InterfaceC4234oo0OO00<? super Throwable, C1736hE> r3) {
        return Oooo0O0(false, true, r3);
    }

    public final boolean OooooO0(Object r3, Z9 r4, AbstractC4777oooOOO0 r5) {
        C4780OooO0Oo r0 = new C4780OooO0Oo(r5, this, r3);
    L3:
        int r6 = r4.o00000OO().o0000O0O(r5, r4, r0);
        if (r6 == 1) goto L13;
        if (r6 != 2) goto L3;
        return false;
    L13:
        return true;
    }

    public final void OooooOO(Throwable r4, List<? extends Throwable> r5) {
        if (r5.size() > 1) goto L5;
        return;
    L5:
        Set r0 = Collections.newSetFromMap(new IdentityHashMap(r5.size()));
        Iterator<? extends Throwable> r6 = r5.iterator();
    L7:
        if (r6.hasNext() == false) goto L16;
        Throwable r1 = r6.next();
        if (r1 == r4) goto L7;
        if (r1 == r4) goto L7;
        if ((r1 instanceof CancellationException) == true) goto L7;
        if (r0.add(r1) == false) goto L7;
        C3835oOoOOO.OooO00o(r4, r1);
        goto L7
    }

    @Override // com.ninja.engine.InterfaceC4709oooO
    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.OooOo00, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
    public InterfaceC4709oooO OooooOo(@InterfaceC1993ka InterfaceC4709oooO r1) {
        return InterfaceC4709oooO.OooO00o.OooO(this, r1);
    }

    @Override // com.ninja.engine.InterfaceC4709oooO
    @InterfaceC0687Ja
    public final Object Oooooo(@InterfaceC1993ka InterfaceC3787oOo00OOO<? super C1736hE> r2) {
        if (o0000Oo() == true) goto L6;
        C4775oooOO0oo.OooOoO(r2.OooO());
        return C1736hE.OooO00o;
    L6:
        Object r3 = o0000OoO(r2);
        if (r3 != C4886ooooOo.OooOO0o()) goto L10;
        return r3;
    L10:
        return C1736hE.OooO00o;
    }

    @InterfaceC0687Ja
    public final Object Ooooooo(@InterfaceC1993ka InterfaceC3787oOo00OOO<Object> r3) {
    L2:
        Object r0 = o0000O0O();
        if ((r0 instanceof InterfaceC4604ooOo000) == false) goto L5;
        if (o000O0Oo(r0) < 0) goto L2;
        return o0OoOo0(r3);
    L5:
        if ((r0 instanceof C3790oOo00Oo0) == true) goto L9;
        return C4782oooOOO0o.OooOOOO(r0);
    L9:
        throw ((C3790oOo00Oo0) r0).OooO00o;
    }

    @Override // com.ninja.engine.InterfaceC4709oooO
    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.OooOo0, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public /* synthetic */ void cancel() {
        InterfaceC4709oooO.OooO00o.OooO00o(this);
    }

    @Override // com.ninja.engine.InterfaceC3333oO0OoO.OooO0O0
    @InterfaceC1993ka
    public final InterfaceC3333oO0OoO.OooO0OO<?> getKey() {
        return InterfaceC4709oooO.OooOO0O;
    }

    @Override // com.ninja.engine.InterfaceC4709oooO
    public final boolean isCancelled() {
        Object r0 = o0000O0O();
        if ((r0 instanceof C3790oOo00Oo0) == false) goto L5;
    L10:
        return true;
    L5:
        if ((r0 instanceof OooO0OO) == true) goto L7;
    L9:
        return false;
    L7:
        if (((OooO0OO) r0).OooO0o() == false) goto L9;
        goto L9
    }

    public final /* synthetic */ <T extends AbstractC4777oooOOO0> void o000(Z9 r7, Throwable r8) {
        OoO00 r0 = (OoO00) r7.o00000O0();
        C3406oO0oOOO0 r1 = null;
    L4:
        if (C4897ooooo0.OooO0oO(r0, r7) == true) goto L15;
        C4897ooooo0.OooOoO0(3, C3854oOoOOo0o.o00o0ooo);
        if ((r0 instanceof OoO00) == false) goto L14;
        AbstractC4777oooOOO0 r2 = (AbstractC4777oooOOO0) r0;
        r2.o0000O(r8);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        if (r1 == null) goto L13;
        C3835oOoOOO.OooO00o(r1, th);
        goto L14
    L13:
        r1 = new C3406oO0oOOO0("Exception in completion handler " + r2 + " for " + this, th);
        C1736hE r3 = C1736hE.OooO00o;
    L14:
        r0 = r0.o00000O();
        goto L4
    L15:
        if (r1 == null) goto L25;
        o0000OO0(r1);
        return;
    }

    public final Throwable o0000(OooO0OO r5, List<? extends Throwable> r6) {
        Object r1 = null;
        if (r6.isEmpty() == true) goto L5;
        List<? extends Throwable> r7 = r6;
        Iterator<T> r0 = r7.iterator();
    L11:
        if (r0.hasNext() == false) goto L15;
        Object r2 = r0.next();
        if ((!(((Throwable) r2) instanceof CancellationException)) == false) goto L11;
    L16:
        Throwable r3 = (Throwable) r2;
        if (r3 == null) goto L19;
        return r3;
    L19:
        Throwable r8 = r6.get(0);
        if ((r8 instanceof Jz) == false) goto L32;
        Iterator<T> r9 = r7.iterator();
    L23:
        if (r9.hasNext() == false) goto L29;
        Object r4 = r9.next();
        Throwable r10 = (Throwable) r4;
        if (r10 == r8) goto L23;
        if ((r10 instanceof Jz) == false) goto L23;
        r1 = r4;
    L29:
        Throwable r11 = (Throwable) r1;
        if (r11 == null) goto L32;
        return r11;
    L32:
        return r8;
    L15:
        r2 = null;
        goto L16
    L5:
        if (r5.OooO0o() == true) goto L7;
        return null;
    L7:
        return new C4822oooOooOO(OoooOoo(this), null, this);
    }

    public final Object o00000(OooO0OO r6, Object r7) {
        C3469oOO000oo r1 = null;
        if ((r7 instanceof C3790oOo00Oo0) == false) goto L5;
        C3790oOo00Oo0 r0 = (C3790oOo00Oo0) r7;
    L6:
        if (r0 == null) goto L8;
        Throwable r2 = r0.OooO00o;
    L9:
        monitor-enter(r6);
        boolean r3 = r6.OooO0o();     // Catch: Throwable -> L14
        List<Throwable> r4 = r6.OooO(r2);     // Catch: Throwable -> L14
        Throwable r5 = o0000(r6, r4);     // Catch: Throwable -> L14
        if (r5 == null) goto L16;
        OooooOO(r5, r4);     // Catch: Throwable -> L14
    L16:
        monitor-exit(r6);
        if (r5 == null) goto L22;
        if (r5 == r2) goto L22;
        r7 = new C3790oOo00Oo0(r5, false, 2, r1);
    L22:
        if (r5 != null) goto L24;
    L31:
        if (r3 == true) goto L33;
        o000O000(r5);
    L33:
        o000OoO(r7);
        C0902Oooo0o.OooO00o(OooOOoo, this, r6, C4782oooOOO0o.OooO0oO(r7));
        o0O0O00(r6, r7);
        return r7;
    L24:
        if (o0ooOoO(r5) == false) goto L26;
    L27:
        if (r7 == null) goto L30;
        ((C3790oOo00Oo0) r7).OooO0O0();
        goto L31
    L30:
        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
    L26:
        if (o000OO(r5) == false) goto L31;
    L14:
        th = move-exception;
        throw th;
    L8:
        r2 = null;
        goto L9
    L5:
        r0 = null;
        goto L6
    }

    public final Throwable o000000(Object r3) {
        if (r3 != null) goto L4;
        boolean r0 = true;
    L5:
        if (r0 == false) goto L9;
        Throwable r4 = (Throwable) r3;
        if (r4 == null) goto L15;
        return r4;
    L15:
        return new C4822oooOooOO(OoooOoo(this), null, this);
    L9:
        if (r3 == null) goto L13;
        return ((InterfaceC5614zd) r3).o00000O();
    L13:
        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
    L4:
        r0 = r3 instanceof Throwable;
        goto L5
    }

    @InterfaceC1993ka
    public final C4822oooOooOO o000000O(@InterfaceC0687Ja String r2, @InterfaceC0687Ja Throwable r3) {
        if (r2 != null) goto L6;
        r2 = OoooOoo(this);
    L6:
        return new C4822oooOooOO(r2, r3, this);
    }

    @Override // com.ninja.engine.InterfaceC5614zd
    @InterfaceC1993ka
    public CancellationException o00000O() {
        Object r0 = o0000O0O();
        CancellationException r2 = null;
        if ((r0 instanceof OooO0OO) == false) goto L6;
        Throwable r1 = ((OooO0OO) r0).OooO0Oo();
    L12:
        if ((r1 instanceof CancellationException) == false) goto L14;
        r2 = (CancellationException) r1;
    L14:
        if (r2 == null) goto L16;
        return r2;
    L16:
        return new C4822oooOooOO("Parent job is " + o000OO0O(r0), r1, this);
    L6:
        if ((r0 instanceof C3790oOo00Oo0) == false) goto L9;
        r1 = ((C3790oOo00Oo0) r0).OooO00o;
        goto L12
    L9:
        if ((r0 instanceof InterfaceC4604ooOo000) == true) goto L18;
        r1 = null;
        goto L12
    L18:
        throw new IllegalStateException(("Cannot be cancelling child in this state: " + r0).toString());
    }

    public final C3032o0oo00OO o00000O0(InterfaceC4604ooOo000 r3) {
        if ((r3 instanceof C3032o0oo00OO) == false) goto L5;
        C3032o0oo00OO r0 = (C3032o0oo00OO) r3;
    L6:
        if (r0 != null) goto L11;
        Z9 r4 = r3.getList();
        if (r4 != null) goto L13;
        return null;
    L13:
        return o0000oOo(r4);
    L11:
        return r0;
    L5:
        r0 = null;
        goto L6
    }

    @InterfaceC0687Ja
    public final Object o00000OO() {
        Object r0 = o0000O0O();
        if ((!(r0 instanceof InterfaceC4604ooOo000)) == false) goto L11;
        if ((r0 instanceof C3790oOo00Oo0) == true) goto L9;
        return C4782oooOOO0o.OooOOOO(r0);
    L9:
        throw ((C3790oOo00Oo0) r0).OooO00o;
    L11:
        throw new IllegalStateException("This job has not completed yet".toString());
    }

    @InterfaceC0687Ja
    public final Throwable o00000Oo() {
        Object r0 = o0000O0O();
        if ((r0 instanceof OooO0OO) == false) goto L10;
        Throwable r1 = ((OooO0OO) r0).OooO0Oo();
        if (r1 == null) goto L8;
        return r1;
    L8:
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    L10:
        if ((r0 instanceof InterfaceC4604ooOo000) == true) goto L17;
        if ((r0 instanceof C3790oOo00Oo0) == true) goto L18;
        return null;
    L18:
        return ((C3790oOo00Oo0) r0).OooO00o;
    L17:
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    }

    public final boolean o00000o0() {
        Object r0 = o0000O0O();
        if ((r0 instanceof C3790oOo00Oo0) == true) goto L5;
    L7:
        return false;
    L5:
        if (((C3790oOo00Oo0) r0).OooO00o() == false) goto L7;
        return true;
    }

    public final Throwable o00000oO(Object r3) {
        if ((r3 instanceof C3790oOo00Oo0) == false) goto L5;
        C3790oOo00Oo0 r4 = (C3790oOo00Oo0) r3;
    L6:
        if (r4 != null) goto L8;
        return null;
    L8:
        return r4.OooO00o;
    L5:
        r4 = null;
        goto L6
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
    L2:
        Object r0 = this._state;
        if ((r0 instanceof AbstractC1995kc) == false) goto L4;
        ((AbstractC1995kc) r0).OooO0OO(this);
        goto L2
    L4:
        return r0;
    }

    public final void o0000OO(@InterfaceC0687Ja InterfaceC4709oooO r2) {
        if (r2 != null) goto L5;
        o000O0(C1346ba.OooOOoo);
        return;
    L5:
        r2.start();
        InterfaceC3030o0oo00O r3 = r2.o00o0O(this);
        o000O0(r3);
        if (OooOOO0() == false) goto L9;
        r3.OooO0Oo();
        o000O0(C1346ba.OooOOoo);
        return;
    }

    public final boolean o0000OOO(InterfaceC4604ooOo000 r2) {
        if ((r2 instanceof OooO0OO) == true) goto L5;
    L7:
        return false;
    L5:
        if (((OooO0OO) r2).OooO0o() == false) goto L7;
        return true;
    }

    public final boolean o0000OOo() {
        return o0000O0O() instanceof C3790oOo00Oo0;
    }

    public final boolean o0000Oo() {
    L2:
        Object r0 = o0000O0O();
        if ((r0 instanceof InterfaceC4604ooOo000) == false) goto L4;
        if (o000O0Oo(r0) < 0) goto L2;
        return true;
    L4:
        return false;
    }

    public boolean o0000Oo0() {
        return false;
    }

    public final Object o0000OoO(InterfaceC3787oOo00OOO<? super C1736hE> r4) {
        C2897o0o00o0 r0 = new C2897o0o00o0(C4886ooooOo.OooO0o0(r4), 1);
        r0.OoooO();
        C2896o0o00o.OooO00o(r0, OoooOo0(new C1503dn(r0)));
        Object r1 = r0.OooOoO();
        if (r1 != C4886ooooOo.OooOO0o()) goto L6;
        C3773oOo000OO.OooO0OO(r4);
    L6:
        if (r1 != C4886ooooOo.OooOO0o()) goto L9;
        return r1;
    L9:
        return C1736hE.OooO00o;
    }

    @InterfaceC0687Ja
    public final Object o0000o(@InterfaceC0687Ja Object r4) {
    L2:
        Object r0 = o000OO00(o0000O0O(), r4);
        if (r0 == C4782oooOOO0o.OooO00o()) goto L8;
        if (r0 == C4782oooOOO0o.OooO0O0()) goto L2;
        return r0;
    L8:
        throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + r4, o00000oO(r4));
    }

    public final Void o0000o0(InterfaceC4234oo0OO00<Object, C1736hE> r2) {
    L2:
        r2.OooOoO(o0000O0O());
        goto L2
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object o0000o0O(Object r7) {
        Throwable r0 = null;
        Object[] r1 = 0;
        Throwable r2 = null;
    L3:
        Object r3 = o0000O0O();
        if ((r3 instanceof OooO0OO) == true) goto L5;
        if ((r3 instanceof InterfaceC4604ooOo000) == false) goto L48;
        if (r2 != null) goto L34;
        r2 = o000000(r7);
    L34:
        InterfaceC4604ooOo000 r4 = (InterfaceC4604ooOo000) r3;
        if (r4.OooO0o0() == true) goto L37;
        Object r5 = o000OO00(r3, new C3790oOo00Oo0(r2, false, 2, r1 == true ? 1 : 0));
        if (r5 == C4782oooOOO0o.OooO00o()) goto L46;
        if (r5 == C4782oooOOO0o.OooO0O0()) goto L3;
        return r5;
    L46:
        throw new IllegalStateException(("Cannot happen in " + r3).toString());
    L37:
        if (o000O(r4, r2) == false) goto L3;
        return C4782oooOOO0o.OooO00o();
    L48:
        return C4782oooOOO0o.OooO0o();
    L5:
        monitor-enter(r3);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (((OooO0OO) r3).OooO0oo() == false) goto L13;
        C1514dx r8 = C4782oooOOO0o.OooO0o();     // Catch: Throwable -> L11
        monitor-exit(r3);
        return r8;
    L13:
        boolean r6 = ((OooO0OO) r3).OooO0o();     // Catch: Throwable -> L11
        if (r7 != null) goto L16;
        if (r6 == false) goto L16;
    L19:
        Throwable r9 = ((OooO0OO) r3).OooO0Oo();     // Catch: Throwable -> L11
        if ((!r6) == false) goto L23;
        r0 = r9;
    L23:
        monitor-exit(r3);
        if (r0 == null) goto L27;
        o0000oo0(((OooO0OO) r3).getList(), r0);
    L27:
        return C4782oooOOO0o.OooO00o();
    L16:
        if (r2 != null) goto L18;
        r2 = o000000(r7);     // Catch: Throwable -> L11
    L18:
        ((OooO0OO) r3).OooO00o(r2);     // Catch: Throwable -> L11
        goto L19
    }

    public final boolean o0000o0o(@InterfaceC0687Ja Object r4) {
    L2:
        Object r0 = o000OO00(o0000O0O(), r4);
        if (r0 == C4782oooOOO0o.OooO00o()) goto L4;
        if (r0 == C4782oooOOO0o.OooO0O0) goto L8;
        if (r0 == C4782oooOOO0o.OooO0O0()) goto L2;
        OoooooO(r0);
        return true;
    L8:
        return true;
    L4:
        return false;
    }

    public final Z9 o0000oO(InterfaceC4604ooOo000 r4) {
        Z9 r0 = r4.getList();
        if (r0 == null) goto L5;
        return r0;
    L5:
        if ((r4 instanceof C3749oOOooOOo) == false) goto L8;
        return new Z9();
    L8:
        if ((r4 instanceof AbstractC4777oooOOO0) == false) goto L11;
        o000O0O((AbstractC4777oooOOO0) r4);
        return null;
    L11:
        throw new IllegalStateException(("State should have list: " + r4).toString());
    }

    public final AbstractC4777oooOOO0 o0000oO0(InterfaceC4234oo0OO00<? super Throwable, C1736hE> r2, boolean r3) {
        AbstractC4777oooOOO0 r0 = null;
        if (r3 == false) goto L10;
        if ((r2 instanceof AbstractC4762oooOO00) == false) goto L7;
        r0 = (AbstractC4762oooOO00) r2;
    L7:
        if (r0 != null) goto L15;
        r0 = new C4722oooO00OO(r2);
    L15:
        r0.o0000OO(this);
        return r0;
    L10:
        if ((r2 instanceof AbstractC4777oooOOO0) == false) goto L12;
        r0 = (AbstractC4777oooOOO0) r2;
    L12:
        if (r0 != null) goto L15;
        r0 = new C4724oooO00o(r2);
        goto L15
    }

    @InterfaceC1993ka
    public String o0000oOO() {
        return C3453oO0oooo0.OooO00o(this);
    }

    public final C3032o0oo00OO o0000oOo(OoO00 r2) {
    L3:
        if (r2.o0000Ooo() == false) goto L5;
        r2 = r2.o00000OO();
    L5:
        r2 = r2.o00000O();
        if (r2.o0000Ooo() == true) goto L5;
        if ((r2 instanceof C3032o0oo00OO) == true) goto L10;
        if ((r2 instanceof Z9) == false) goto L5;
        return null;
    L10:
        return (C3032o0oo00OO) r2;
    }

    public boolean o0000oo() {
        return false;
    }

    public final void o0000oo0(Z9 r7, Throwable r8) {
        o000O000(r8);
        OoO00 r0 = (OoO00) r7.o00000O0();
        C3406oO0oOOO0 r1 = null;
    L4:
        if (C4897ooooo0.OooO0oO(r0, r7) == true) goto L15;
        if ((r0 instanceof AbstractC4762oooOO00) == false) goto L14;
        AbstractC4777oooOOO0 r2 = (AbstractC4777oooOOO0) r0;
        r2.o0000O(r8);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        if (r1 == null) goto L13;
        C3835oOoOOO.OooO00o(r1, th);
        goto L14
    L13:
        r1 = new C3406oO0oOOO0("Exception in completion handler " + r2 + " for " + this, th);
        C1736hE r3 = C1736hE.OooO00o;
    L14:
        r0 = r0.o00000O();
        goto L4
    L15:
        if (r1 == null) goto L17;
        o0000OO0(r1);
    L17:
        o0ooOoO(r8);
    }

    public final void o0000ooO(Z9 r7, Throwable r8) {
        OoO00 r0 = (OoO00) r7.o00000O0();
        C3406oO0oOOO0 r1 = null;
    L4:
        if (C4897ooooo0.OooO0oO(r0, r7) == true) goto L15;
        if ((r0 instanceof AbstractC4777oooOOO0) == false) goto L14;
        AbstractC4777oooOOO0 r2 = (AbstractC4777oooOOO0) r0;
        r2.o0000O(r8);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        if (r1 == null) goto L13;
        C3835oOoOOO.OooO00o(r1, th);
        goto L14
    L13:
        r1 = new C3406oO0oOOO0("Exception in completion handler " + r2 + " for " + this, th);
        C1736hE r3 = C1736hE.OooO00o;
    L14:
        r0 = r0.o00000O();
        goto L4
    L15:
        if (r1 == null) goto L25;
        o0000OO0(r1);
        return;
    }

    public final boolean o000O(InterfaceC4604ooOo000 r5, Throwable r6) {
        Z9 r0 = o0000oO(r5);
        if (r0 != null) goto L5;
        return false;
    L5:
        OooO0OO r2 = new OooO0OO(r0, false, r6);
        if (C0902Oooo0o.OooO00o(OooOOoo, this, r5, r2) == true) goto L8;
        return false;
    L8:
        o0000oo0(r0, r6);
        return true;
    }

    public final void o000O0(@InterfaceC0687Ja InterfaceC3030o0oo00O r1) {
        this._parentHandle = r1;
    }

    public final void o000O00(@InterfaceC1993ka AbstractC4777oooOOO0 r4) {
    L2:
        Object r0 = o0000O0O();
        if ((r0 instanceof AbstractC4777oooOOO0) == false) goto L10;
        if (r0 != r4) goto L5;
        if (C0902Oooo0o.OooO00o(OooOOoo, this, r0, C4782oooOOO0o.OooO0OO()) == false) goto L2;
        return;
    L5:
        return;
    L10:
        if ((r0 instanceof InterfaceC4604ooOo000) == true) goto L12;
        return;
    L12:
        if (((InterfaceC4604ooOo000) r0).getList() == null) goto L20;
        r4.o0000();
        return;
    }

    public final <T, R> void o000O00O(@InterfaceC1993ka InterfaceC0787Mp<? super R> r7, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super T, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> r8) {
        Object r0 = o0000O0O();
        if ((r0 instanceof C3790oOo00Oo0) == false) goto L5;
        r7.OooooO0(((C3790oOo00Oo0) r0).OooO00o);
        return;
    L5:
        C2902o0o00oOO.OooO0o(r8, C4782oooOOO0o.OooOOOO(r0), r7.Oooo(), null, 4, null);
    }

    public final void o000O0O(AbstractC4777oooOOO0 r3) {
        r3.o0O0O00(new Z9());
        OoO00 r0 = r3.o00000O();
        C0902Oooo0o.OooO00o(OooOOoo, this, r3, r0);
    }

    @InterfaceC1993ka
    public final CancellationException o000O0O0(@InterfaceC1993ka Throwable r2, @InterfaceC0687Ja String r3) {
        if ((r2 instanceof CancellationException) == false) goto L5;
        CancellationException r0 = (CancellationException) r2;
    L6:
        if (r0 == null) goto L8;
    L11:
        return r0;
    L8:
        if (r3 != null) goto L10;
        r3 = OoooOoo(this);
    L10:
        r0 = new C4822oooOooOO(r3, r2, this);
        goto L11
    L5:
        r0 = null;
        goto L6
    }

    public final int o000O0Oo(Object r5) {
        if ((r5 instanceof C3749oOOooOOo) == false) goto L13;
        if (((C3749oOOooOOo) r5).OooO0o0() == false) goto L8;
        return 0;
    L8:
        if (C0902Oooo0o.OooO00o(OooOOoo, this, r5, C4782oooOOO0o.OooO0OO()) == true) goto L10;
        return -1;
    L10:
        o000O0o();
        return 1;
    L13:
        if ((r5 instanceof C4601ooOOoooo) == true) goto L15;
        return 0;
    L15:
        if (C0902Oooo0o.OooO00o(OooOOoo, this, r5, ((C4601ooOOoooo) r5).getList()) == true) goto L17;
        return -1;
    L17:
        o000O0o();
        return 1;
    }

    @InterfaceC1993ka
    @InterfaceC4717oooO0000
    public final String o000O0oO() {
        return o0000oOO() + '{' + o000OO0O(o0000O0O()) + '}';
    }

    public final boolean o000O0oo(InterfaceC4604ooOo000 r3, Object r4) {
        if (C0902Oooo0o.OooO00o(OooOOoo, this, r3, C4782oooOOO0o.OooO0oO(r4)) == true) goto L6;
        return false;
    L6:
        o000O000(null);
        o000OoO(r4);
        o0O0O00(r3, r4);
        return true;
    }

    public boolean o000OO(@InterfaceC1993ka Throwable r1) {
        return false;
    }

    public final Object o000OO00(Object r2, Object r3) {
        if ((r2 instanceof InterfaceC4604ooOo000) == true) goto L7;
        return C4782oooOOO0o.OooO00o();
    L7:
        if ((r2 instanceof C3749oOOooOOo) == true) goto L11;
        if ((r2 instanceof AbstractC4777oooOOO0) == true) goto L11;
    L20:
        return o0OoO0o((InterfaceC4604ooOo000) r2, r3);
    L11:
        if ((r2 instanceof C3032o0oo00OO) == true) goto L20;
        if ((r3 instanceof C3790oOo00Oo0) == true) goto L20;
        if (o000O0oo((InterfaceC4604ooOo000) r2, r3) == false) goto L18;
        return r3;
    L18:
        return C4782oooOOO0o.OooO0O0();
    }

    public final String o000OO0O(Object r3) {
        if ((r3 instanceof OooO0OO) == false) goto L11;
        OooO0OO r4 = (OooO0OO) r3;
        if (r4.OooO0o() == false) goto L8;
        return "Cancelling";
    L8:
        if (r4.OooO0oO() == false) goto L22;
        return "Completing";
    L22:
        return "Active";
    L11:
        if ((r3 instanceof InterfaceC4604ooOo000) == false) goto L17;
        if (((InterfaceC4604ooOo000) r3).OooO0o0() == true) goto L26;
        return "New";
    L26:
        return "Active";
    L17:
        if ((r3 instanceof C3790oOo00Oo0) == false) goto L19;
        return "Cancelled";
    L19:
        return "Completed";
    }

    public final boolean o000OO0o(OooO0OO r7, C3032o0oo00OO r8, Object r9) {
    L3:
        if (InterfaceC4709oooO.OooO00o.OooO0o(r8.OooOo0o, false, false, new OooO0O0(this, r7, r8, r9), 1, null) != C1346ba.OooOOoo) goto L4;
        r8 = o0000oOo(r8);
        if (r8 != null) goto L3;
        return false;
    L4:
        return true;
    }

    public final void o000OOo(OooO0OO r1, C3032o0oo00OO r2, Object r3) {
        C3032o0oo00OO r4 = o0000oOo(r2);
        if (r4 != null) goto L5;
    L7:
        OoooooO(o00000(r1, r3));
        return;
    L5:
        if (o000OO0o(r1, r4, r3) == false) goto L7;
    }

    public final <T, R> void o000Oo0(@InterfaceC1993ka InterfaceC0787Mp<? super R> r3, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super T, ? super InterfaceC3787oOo00OOO<? super R>, ? extends Object> r4) {
    L2:
        Object r0 = o0000O0O();
        if (r3.Oooo0O0() == true) goto L4;
        if ((r0 instanceof InterfaceC4604ooOo000) == false) goto L8;
        if (o000O0Oo(r0) != 0) goto L2;
        r3.OooOoOO(OoooOo0(new C0604Gp(r3, r4)));
        return;
    L8:
        if (r3.OooOooo() == true) goto L10;
        return;
    L10:
        if ((r0 instanceof C3790oOo00Oo0) == false) goto L12;
        r3.OooooO0(((C3790oOo00Oo0) r0).OooO00o);
        return;
    L12:
        C1464dE.OooO0Oo(r4, C4782oooOOO0o.OooOOOO(r0), r3.Oooo());
        return;
    }

    public final void o000Ooo(C3749oOOooOOo r3) {
        Z9 r0 = new Z9();
        Object r1 = r0;
        if (r3.OooO0o0() == true) goto L6;
        r1 = new C4601ooOOoooo(r0);
    L6:
        C0902Oooo0o.OooO00o(OooOOoo, this, r3, r1);
    }

    public final boolean o00Ooo(@InterfaceC0687Ja Object r4) {
        Object r0 = C4782oooOOO0o.OooO00o();
        if (o0000oo() == false) goto L8;
        r0 = o0ooOOo(r4);
        if (r0 != C4782oooOOO0o.OooO0O0) goto L8;
        return true;
    L8:
        if (r0 != C4782oooOOO0o.OooO00o()) goto L11;
        r0 = o0000o0O(r4);
    L11:
        if (r0 != C4782oooOOO0o.OooO00o()) goto L14;
        return true;
    L14:
        if (r0 != C4782oooOOO0o.OooO0O0) goto L17;
        return true;
    L17:
        if (r0 != C4782oooOOO0o.OooO0o()) goto L19;
        return false;
    L19:
        OoooooO(r0);
        return true;
    }

    @Override // com.ninja.engine.InterfaceC4709oooO
    @InterfaceC1993ka
    public final InterfaceC3030o0oo00O o00o0O(@InterfaceC1993ka InterfaceC3033o0oo00Oo r7) {
        return (InterfaceC3030o0oo00O) InterfaceC4709oooO.OooO00o.OooO0o(this, true, false, new C3032o0oo00OO(r7), 2, null);
    }

    public final void o0O0O00(InterfaceC4604ooOo000 r4, Object r5) {
        InterfaceC3030o0oo00O r0 = o0000O0();
        if (r0 == null) goto L5;
        r0.OooO0Oo();
        o000O0(C1346ba.OooOOoo);
    L5:
        Throwable r1 = null;
        if ((r5 instanceof C3790oOo00Oo0) == false) goto L8;
        C3790oOo00Oo0 r6 = (C3790oOo00Oo0) r5;
    L9:
        if (r6 == null) goto L12;
        r1 = r6.OooO00o;
    L12:
        if ((r4 instanceof AbstractC4777oooOOO0) == true) goto L21;
        Z9 r7 = r4.getList();
        if (r7 == null) goto L24;
        o0000ooO(r7, r1);
        return;
    L24:
        return;
    L21:
        ((AbstractC4777oooOOO0) r4).o0000O(r1);     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        o0000OO0(new C3406oO0oOOO0("Exception in completion handler " + r4 + " for " + this, th));
        return;
    L8:
        r6 = null;
        goto L9
    }

    @InterfaceC1993ka
    public String o0OOO0o() {
        return "Job was cancelled";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public final Object o0OoO0o(InterfaceC4604ooOo000 r8, Object r9) {
        Z9 r0 = o0000oO(r8);
        if (r0 == null) goto L5;
        ?? r2 = 0;
        if ((r8 instanceof OooO0OO) == false) goto L9;
        OooO0OO r1 = (OooO0OO) r8;
    L11:
        if (r1 != null) goto L13;
        r1 = new OooO0OO(r0, false, null);
    L13:
        C1702gl.C1706OooO0oo r3 = new C1702gl.C1706OooO0oo();
        monitor-enter(r1);
    L20:
        th = move-exception;
        throw th;
    L16:
        if (r1.OooO0oO() == false) goto L23;
        C1514dx r10 = C4782oooOOO0o.OooO00o();     // Catch: Throwable -> L20
        monitor-exit(r1);
        return r10;
    L23:
        r1.OooOO0(true);     // Catch: Throwable -> L20
        if (r1 != r8) goto L26;
    L30:
        boolean r5 = r1.OooO0o();     // Catch: Throwable -> L20
        if ((r9 instanceof C3790oOo00Oo0) == false) goto L33;
        C3790oOo00Oo0 r6 = (C3790oOo00Oo0) r9;     // Catch: Throwable -> L20
    L34:
        if (r6 == null) goto L36;
        r1.OooO00o(r6.OooO00o);     // Catch: Throwable -> L20
    L36:
        Throwable r7 = r1.OooO0Oo();     // Catch: Throwable -> L20
        if ((true ^ r5) == false) goto L39;
        r2 = r7;
    L39:
        r3.OooOOoo = r2;     // Catch: Throwable -> L20
        C1736hE r4 = C1736hE.OooO00o;     // Catch: Throwable -> L20
        monitor-exit(r1);
        if (r2 == 0) goto L43;
        o0000oo0(r0, r2);
    L43:
        C3032o0oo00OO r11 = o00000O0(r8);
        if (r11 == null) goto L50;
        if (o000OO0o(r1, r11, r9) == false) goto L50;
        return C4782oooOOO0o.OooO0O0;
    L50:
        return o00000(r1, r9);
    L33:
        r6 = null;
        goto L34
    L26:
        if (C0902Oooo0o.OooO00o(OooOOoo, this, r8, r1) == true) goto L30;
        C1514dx r12 = C4782oooOOO0o.OooO0O0();     // Catch: Throwable -> L20
        monitor-exit(r1);
        return r12;
    L9:
        r1 = null;
        goto L11
    L5:
        return C4782oooOOO0o.OooO0O0();
    }

    public final Object o0OoOo0(InterfaceC3787oOo00OOO<Object> r3) {
        OooO00o r0 = new OooO00o(C4886ooooOo.OooO0o0(r3), this);
        r0.OoooO();
        C2896o0o00o.OooO00o(r0, OoooOo0(new C1432cn(r0)));
        Object r1 = r0.OooOoO();
        if (r1 != C4886ooooOo.OooOO0o()) goto L5;
        C3773oOo000OO.OooO0OO(r3);
    L5:
        return r1;
    }

    public void o0ooOO0(@InterfaceC1993ka Throwable r1) {
        o00Ooo(r1);
    }

    public final Object o0ooOOo(Object r7) {
    L2:
        Object r0 = o0000O0O();
        if ((r0 instanceof InterfaceC4604ooOo000) == false) goto L13;
        if ((r0 instanceof OooO0OO) == true) goto L7;
    L9:
        boolean r5 = false;
        Object r1 = o000OO00(r0, new C3790oOo00Oo0(o000000(r7), r5, 2, null));
        if (r1 == C4782oooOOO0o.OooO0O0()) goto L2;
        return r1;
    L7:
        if (((OooO0OO) r0).OooO0oO() == false) goto L9;
    L13:
        return C4782oooOOO0o.OooO00o();
    }

    public final boolean o0ooOoO(Throwable r5) {
        if (o0000Oo0() == false) goto L5;
        return true;
    L5:
        boolean r0 = r5 instanceof CancellationException;
        InterfaceC3030o0oo00O r2 = o0000O0();
        if (r2 != null) goto L8;
    L16:
        return r0;
    L8:
        if (r2 == C1346ba.OooOOoo) goto L16;
        if (r2.Oooo000(r5) == true) goto L17;
        if (r0 == true) goto L18;
        return false;
    L18:
        return true;
    L17:
        return true;
    }

    public boolean oo0o0Oo(@InterfaceC1993ka Throwable r3) {
        if ((r3 instanceof CancellationException) == false) goto L6;
        return true;
    L6:
        if (o00Ooo(r3) == true) goto L8;
    L10:
        return false;
    L8:
        if (o0000O00() == false) goto L10;
        return true;
    }

    public final boolean ooOO(@InterfaceC0687Ja Throwable r1) {
        return o00Ooo(r1);
    }

    @Override // com.ninja.engine.InterfaceC4709oooO
    public final boolean start() {
    L2:
        int r0 = o000O0Oo(o0000O0O());
        if (r0 == 0) goto L8;
        if (r0 != 1) goto L2;
        return true;
    L8:
        return false;
    }

    @InterfaceC1993ka
    public String toString() {
        return o000O0oO() + '@' + C3453oO0oooo0.OooO0O0(this);
    }

    public void OoooooO(@InterfaceC0687Ja Object r1) {
    }

    public void o0000OO0(@InterfaceC1993ka Throwable r1) {
        throw r1;
    }

    public void o000O000(@InterfaceC0687Ja Throwable r1) {
    }

    public void o000OoO(@InterfaceC0687Ja Object r1) {
    }

    public void o000O0o() {
    }

    @Override // com.ninja.engine.InterfaceC4709oooO
    @InterfaceC1993ka
    public final InterfaceC0702Jp o0Oo0oo() {
        return this;
    }
}
