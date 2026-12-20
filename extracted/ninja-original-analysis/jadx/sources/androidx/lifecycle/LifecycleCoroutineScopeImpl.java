package androidx.lifecycle;

import com.ninja.engine.C1301an;
import com.ninja.engine.C1736hE;
import com.ninja.engine.C2819o0OoO0oO;
import com.ninja.engine.C3564oOOO00Oo;
import com.ninja.engine.C4721oooO00O0;
import com.ninja.engine.C4778oooOOO00;
import com.ninja.engine.C4897ooooo0;
import com.ninja.engine.C5090ra;
import com.ninja.engine.ExecutorServiceC4317oo0o0OOO;
import com.ninja.engine.InterfaceC0687Ja;
import com.ninja.engine.InterfaceC1993ka;
import com.ninja.engine.InterfaceC3333oO0OoO;
import com.ninja.engine.InterfaceC3366oO0o0O0;
import com.ninja.engine.InterfaceC3445oO0oooO0;
import com.ninja.engine.InterfaceC3787oOo00OOO;
import com.ninja.engine.InterfaceC4244oo0OO0oo;
import com.ninja.engine.O0O0;
import com.ninja.engine.O0O000O;
import com.ninja.engine.Zw;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00038\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Landroidx/lifecycle/LifecycleCoroutineScopeImpl;", "Lcom/ninja/engine/O0O0;", "Landroidx/lifecycle/OooOO0O;", "Landroidx/lifecycle/OooO0oo;", "lifecycle", "Lcom/ninja/engine/oO0OoO;", "coroutineContext", "<init>", "(Landroidx/lifecycle/OooO0oo;Lcom/ninja/engine/oO0OoO;)V", "Lcom/ninja/engine/hE;", "OooOO0", "()V", "Lcom/ninja/engine/O0O000O;", ExecutorServiceC4317oo0o0OOO.OooOo00, "Landroidx/lifecycle/OooO0oo$OooO00o;", C5090ra.o00000O, "OooO0Oo", "(Lcom/ninja/engine/O0O000O;Landroidx/lifecycle/OooO0oo$OooO00o;)V", "OooOOoo", "Landroidx/lifecycle/OooO0oo;", "OooO0o0", "()Landroidx/lifecycle/OooO0oo;", "OooOo00", "Lcom/ninja/engine/oO0OoO;", "o000oOoO", "()Lcom/ninja/engine/oO0OoO;", "lifecycle-common"}, k = 1, mv = {1, 8, 0})
public final class LifecycleCoroutineScopeImpl extends O0O0 implements OooOO0O {

    /* JADX INFO: renamed from: OooOOoo, reason: from kotlin metadata */
    @InterfaceC1993ka
    public final AbstractC0265OooO0oo lifecycle;

    /* JADX INFO: renamed from: OooOo00, reason: from kotlin metadata */
    @InterfaceC1993ka
    public final InterfaceC3333oO0OoO coroutineContext;

    @InterfaceC3445oO0oooO0(c = "androidx.lifecycle.LifecycleCoroutineScopeImpl$register$1", f = "Lifecycle.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class OooO00o extends Zw implements InterfaceC4244oo0OO0oo<InterfaceC3366oO0o0O0, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public /* synthetic */ Object OooOo;
        public int OooOo0o;

        public OooO00o(InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC1993ka
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(@InterfaceC0687Ja Object obj, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            OooO00o oooO00o = LifecycleCoroutineScopeImpl.this.new OooO00o(interfaceC3787oOo00OOO);
            oooO00o.OooOo = obj;
            return oooO00o;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(@InterfaceC1993ka InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0, @InterfaceC0687Ja InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((OooO00o) OooOooo(interfaceC3366oO0o0O0, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        @InterfaceC0687Ja
        public final Object Oooo00O(@InterfaceC1993ka Object obj) {
            C4721oooO00O0.OooOO0o();
            if (this.OooOo0o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C1301an.OooOOO(obj);
            InterfaceC3366oO0o0O0 interfaceC3366oO0o0O0 = (InterfaceC3366oO0o0O0) this.OooOo;
            if (LifecycleCoroutineScopeImpl.this.getLifecycle().OooO0O0().compareTo(AbstractC0265OooO0oo.OooO0O0.INITIALIZED) >= 0) {
                LifecycleCoroutineScopeImpl.this.getLifecycle().OooO00o(LifecycleCoroutineScopeImpl.this);
            } else {
                C4778oooOOO00.OooO(interfaceC3366oO0o0O0.getCoroutineContext(), null, 1, null);
            }
            return C1736hE.OooO00o;
        }
    }

    public LifecycleCoroutineScopeImpl(@InterfaceC1993ka AbstractC0265OooO0oo abstractC0265OooO0oo, @InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO) {
        C4897ooooo0.OooOOOo(abstractC0265OooO0oo, "lifecycle");
        C4897ooooo0.OooOOOo(interfaceC3333oO0OoO, "coroutineContext");
        this.lifecycle = abstractC0265OooO0oo;
        this.coroutineContext = interfaceC3333oO0OoO;
        if (getLifecycle().OooO0O0() == AbstractC0265OooO0oo.OooO0O0.DESTROYED) {
            C4778oooOOO00.OooO(getCoroutineContext(), null, 1, null);
        }
    }

    @Override // androidx.lifecycle.OooOO0O
    public void OooO0Oo(@InterfaceC1993ka O0O000O source, @InterfaceC1993ka AbstractC0265OooO0oo.OooO00o event) {
        C4897ooooo0.OooOOOo(source, ExecutorServiceC4317oo0o0OOO.OooOo00);
        C4897ooooo0.OooOOOo(event, C5090ra.o00000O);
        if (getLifecycle().OooO0O0().compareTo(AbstractC0265OooO0oo.OooO0O0.DESTROYED) <= 0) {
            getLifecycle().OooO0Oo(this);
            C4778oooOOO00.OooO(getCoroutineContext(), null, 1, null);
        }
    }

    @Override // com.ninja.engine.O0O0
    @InterfaceC1993ka
    /* JADX INFO: renamed from: OooO0o0, reason: from getter */
    public AbstractC0265OooO0oo getLifecycle() {
        return this.lifecycle;
    }

    public final void OooOO0() {
        C2819o0OoO0oO.OooO0o(this, C3564oOOO00Oo.OooO0o0().o0000o0O(), null, new OooO00o(null), 2, null);
    }

    @Override // com.ninja.engine.InterfaceC3366oO0o0O0
    @InterfaceC1993ka
    /* JADX INFO: renamed from: o000oOoO, reason: from getter */
    public InterfaceC3333oO0OoO getCoroutineContext() {
        return this.coroutineContext;
    }
}
