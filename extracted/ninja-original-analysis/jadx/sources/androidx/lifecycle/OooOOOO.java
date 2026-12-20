package androidx.lifecycle;

import com.ninja.engine.C0655If;
import com.ninja.engine.C1301an;
import com.ninja.engine.C1736hE;
import com.ninja.engine.C2816o0OoO0Oo;
import com.ninja.engine.C3564oOOO00Oo;
import com.ninja.engine.C4721oooO00O0;
import com.ninja.engine.InterfaceC0687Ja;
import com.ninja.engine.InterfaceC1993ka;
import com.ninja.engine.InterfaceC3366oO0o0O0;
import com.ninja.engine.InterfaceC3445oO0oooO0;
import com.ninja.engine.InterfaceC3495oOO0O0o;
import com.ninja.engine.InterfaceC3787oOo00OOO;
import com.ninja.engine.InterfaceC4244oo0OO0oo;
import com.ninja.engine.InterfaceC4709oooO;
import com.ninja.engine.O0O000O;
import com.ninja.engine.Zw;

/* JADX INFO: loaded from: classes.dex */
public final class OooOOOO {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @InterfaceC3445oO0oooO0(c = "androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2", f = "PausingDispatcher.kt", i = {0}, l = {203}, m = "invokeSuspend", n = {"controller"}, s = {"L$0"})
    public static final class OooO00o<T> extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC3366oO0o0O0, InterfaceC3787oOo00OOO<? super T>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;
        public final /* synthetic */ AbstractC0265OooO0oo.OooO0O0 OooOoO;
        public final /* synthetic */ AbstractC0265OooO0oo OooOoO0;
        public final /* synthetic */ InterfaceC4244oo0OO0oo<InterfaceC3366oO0o0O0, InterfaceC3787oOo00OOO<? super T>, Object> OooOoOO;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OooO00o(AbstractC0265OooO0oo abstractC0265OooO0oo, AbstractC0265OooO0oo.OooO0O0 oooO0O0, InterfaceC4244oo0OO0oo<? super InterfaceC3366oO0o0O0, ? super InterfaceC3787oOo00OOO<? super T>, ? extends Object> interfaceC4244oo0OO0oo, InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOoO0 = abstractC0265OooO0oo;
            this.OooOoO = oooO0O0;
            this.OooOoOO = interfaceC4244oo0OO0oo;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            OooO00o oooO00o = new OooO00o(this.OooOoO0, this.OooOoO, this.OooOoOO, interfaceC3787oOo00OOO);
            oooO00o.OooOo = obj;
            return oooO00o;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO) {
            return ((OooO00o) OooOooo(interfaceC3366oO0o0O0, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) throws Throwable {
            OooO oooO;
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i = this.OooOo0o;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                oooO = (OooO) this.OooOo;
                try {
                    C1301an.OooOOO(obj);
                    oooO.OooO0O0();
                    return obj;
                } catch (Throwable th) {
                    th = th;
                    oooO.OooO0O0();
                    throw th;
                }
            }
            C1301an.OooOOO(obj);
            InterfaceC4709oooO interfaceC4709oooO = (InterfaceC4709oooO) ((InterfaceC3366oO0o0O0) this.OooOo).getCoroutineContext().OooO0O0(InterfaceC4709oooO.OooOO0O);
            if (interfaceC4709oooO == null) {
                throw new IllegalStateException("when[State] methods should have a parent job".toString());
            }
            C0655If c0655If = new C0655If();
            OooO oooO2 = new OooO(this.OooOoO0, this.OooOoO, c0655If.OooOo0, interfaceC4709oooO);
            try {
                InterfaceC4244oo0OO0oo<InterfaceC3366oO0o0O0, InterfaceC3787oOo00OOO<? super T>, Object> interfaceC4244oo0OO0oo = this.OooOoOO;
                this.OooOo = oooO2;
                this.OooOo0o = 1;
                obj = C2816o0OoO0Oo.OooO0oo(c0655If, interfaceC4244oo0OO0oo, this);
                if (obj == objOooOO0o) {
                    return objOooOO0o;
                }
                oooO = oooO2;
                oooO.OooO0O0();
                return obj;
            } catch (Throwable th2) {
                th = th2;
                oooO = oooO2;
                oooO.OooO0O0();
                throw th;
            }
        }
    }

    @InterfaceC0687Ja
    @InterfaceC3495oOO0O0o(message = "whenCreated has been deprecated because it runs the block on a pausing dispatcher that suspends, rather than cancels work when the lifecycle state goes below the given state. Use withCreated for non-suspending work that needs to run only once when the Lifecycle changes.")
    public static final <T> Object OooO00o(@InterfaceC1993ka AbstractC0265OooO0oo abstractC0265OooO0oo, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super InterfaceC3366oO0o0O0, ? super InterfaceC3787oOo00OOO<? super T>, ? extends Object> interfaceC4244oo0OO0oo, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO) {
        return OooO0oO(abstractC0265OooO0oo, AbstractC0265OooO0oo.OooO0O0.CREATED, interfaceC4244oo0OO0oo, interfaceC3787oOo00OOO);
    }

    @InterfaceC0687Ja
    @InterfaceC3495oOO0O0o(message = "whenCreated has been deprecated because it runs the block on a pausing dispatcher that suspends, rather than cancels work when the lifecycle state goes below the given state. Use withCreated for non-suspending work that needs to run only once when the Lifecycle changes.")
    public static final <T> Object OooO0O0(@InterfaceC1993ka O0O000O o0o000o, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super InterfaceC3366oO0o0O0, ? super InterfaceC3787oOo00OOO<? super T>, ? extends Object> interfaceC4244oo0OO0oo, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO) {
        return OooO00o(o0o000o.OooO00o(), interfaceC4244oo0OO0oo, interfaceC3787oOo00OOO);
    }

    @InterfaceC0687Ja
    @InterfaceC3495oOO0O0o(message = "whenResumed has been deprecated because it runs the block on a pausing dispatcher that suspends, rather than cancels work when the lifecycle state goes below the given state. Use withResumed for non-suspending work that needs to run only once when the Lifecycle changes.")
    public static final <T> Object OooO0OO(@InterfaceC1993ka AbstractC0265OooO0oo abstractC0265OooO0oo, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super InterfaceC3366oO0o0O0, ? super InterfaceC3787oOo00OOO<? super T>, ? extends Object> interfaceC4244oo0OO0oo, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO) {
        return OooO0oO(abstractC0265OooO0oo, AbstractC0265OooO0oo.OooO0O0.RESUMED, interfaceC4244oo0OO0oo, interfaceC3787oOo00OOO);
    }

    @InterfaceC0687Ja
    @InterfaceC3495oOO0O0o(message = "whenResumed has been deprecated because it runs the block on a pausing dispatcher that suspends, rather than cancels work when the lifecycle state goes below the given state. Use withResumed for non-suspending work that needs to run only once when the Lifecycle changes.")
    public static final <T> Object OooO0Oo(@InterfaceC1993ka O0O000O o0o000o, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super InterfaceC3366oO0o0O0, ? super InterfaceC3787oOo00OOO<? super T>, ? extends Object> interfaceC4244oo0OO0oo, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO) {
        return OooO0OO(o0o000o.OooO00o(), interfaceC4244oo0OO0oo, interfaceC3787oOo00OOO);
    }

    @InterfaceC0687Ja
    @InterfaceC3495oOO0O0o(message = "whenStarted has been deprecated because it runs the block on a pausing dispatcher that suspends, rather than cancels work when the lifecycle state goes below the given state. Use withStarted for non-suspending work that needs to run only once when the Lifecycle changes.")
    public static final <T> Object OooO0o(@InterfaceC1993ka O0O000O o0o000o, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super InterfaceC3366oO0o0O0, ? super InterfaceC3787oOo00OOO<? super T>, ? extends Object> interfaceC4244oo0OO0oo, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO) {
        return OooO0o0(o0o000o.OooO00o(), interfaceC4244oo0OO0oo, interfaceC3787oOo00OOO);
    }

    @InterfaceC0687Ja
    @InterfaceC3495oOO0O0o(message = "whenStarted has been deprecated because it runs the block on a pausing dispatcher that suspends, rather than cancels work when the lifecycle state goes below the given state. Use withStarted for non-suspending work that needs to run only once when the Lifecycle changes.")
    public static final <T> Object OooO0o0(@InterfaceC1993ka AbstractC0265OooO0oo abstractC0265OooO0oo, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super InterfaceC3366oO0o0O0, ? super InterfaceC3787oOo00OOO<? super T>, ? extends Object> interfaceC4244oo0OO0oo, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO) {
        return OooO0oO(abstractC0265OooO0oo, AbstractC0265OooO0oo.OooO0O0.STARTED, interfaceC4244oo0OO0oo, interfaceC3787oOo00OOO);
    }

    @InterfaceC0687Ja
    @InterfaceC3495oOO0O0o(message = "whenStateAtLeast has been deprecated because it runs the block on a pausing dispatcher that suspends, rather than cancels work when the lifecycle state goes below the given state. Use withStateAtLeast for non-suspending work that needs to run only once when the Lifecycle changes.")
    public static final <T> Object OooO0oO(@InterfaceC1993ka AbstractC0265OooO0oo abstractC0265OooO0oo, @InterfaceC1993ka AbstractC0265OooO0oo.OooO0O0 oooO0O0, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super InterfaceC3366oO0o0O0, ? super InterfaceC3787oOo00OOO<? super T>, ? extends Object> interfaceC4244oo0OO0oo, @InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO) {
        return C2816o0OoO0Oo.OooO0oo(C3564oOOO00Oo.OooO0o0().o0000o0O(), new OooO00o(abstractC0265OooO0oo, oooO0O0, interfaceC4244oo0OO0oo, null), interfaceC3787oOo00OOO);
    }
}
