package androidx.lifecycle;

import com.ninja.engine.C1167Xf;
import com.ninja.engine.C4897ooooo0;
import com.ninja.engine.C5090ra;
import com.ninja.engine.ExecutorServiceC4317oo0o0OOO;
import com.ninja.engine.InterfaceC1585eu;
import com.ninja.engine.InterfaceC1993ka;
import com.ninja.engine.O0O000O;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nSavedStateHandleController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateHandleController.kt\nandroidx/lifecycle/SavedStateHandleController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,41:1\n1#2:42\n*E\n"})
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR$\u0010!\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Landroidx/lifecycle/SavedStateHandleController;", "Landroidx/lifecycle/OooOO0O;", "", C1167Xf.OooOO0, "Landroidx/lifecycle/OooOOo;", "handle", "<init>", "(Ljava/lang/String;Landroidx/lifecycle/OooOOo;)V", "Landroidx/savedstate/OooO00o;", "registry", "Landroidx/lifecycle/OooO0oo;", "lifecycle", "Lcom/ninja/engine/hE;", "OooO0o0", "(Landroidx/savedstate/OooO00o;Landroidx/lifecycle/OooO0oo;)V", "Lcom/ninja/engine/O0O000O;", ExecutorServiceC4317oo0o0OOO.OooOo00, "Landroidx/lifecycle/OooO0oo$OooO00o;", C5090ra.o00000O, "OooO0Oo", "(Lcom/ninja/engine/O0O000O;Landroidx/lifecycle/OooO0oo$OooO00o;)V", "OooOOoo", "Ljava/lang/String;", "OooOo00", "Landroidx/lifecycle/OooOOo;", "OooO0o", "()Landroidx/lifecycle/OooOOo;", "", "<set-?>", "OooOo0", "Z", "OooO0oO", "()Z", "isAttached", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {1, 8, 0})
public final class SavedStateHandleController implements OooOO0O {

    /* JADX INFO: renamed from: OooOOoo, reason: from kotlin metadata */
    @InterfaceC1993ka
    public final String key;

    /* JADX INFO: renamed from: OooOo0, reason: from kotlin metadata */
    public boolean isAttached;

    /* JADX INFO: renamed from: OooOo00, reason: from kotlin metadata */
    @InterfaceC1993ka
    public final C0269OooOOo handle;

    public SavedStateHandleController(@InterfaceC1993ka String str, @InterfaceC1993ka C0269OooOOo c0269OooOOo) {
        C4897ooooo0.OooOOOo(str, C1167Xf.OooOO0);
        C4897ooooo0.OooOOOo(c0269OooOOo, "handle");
        this.key = str;
        this.handle = c0269OooOOo;
    }

    @Override // androidx.lifecycle.OooOO0O
    public void OooO0Oo(@InterfaceC1993ka O0O000O source, @InterfaceC1993ka AbstractC0265OooO0oo.OooO00o event) {
        C4897ooooo0.OooOOOo(source, ExecutorServiceC4317oo0o0OOO.OooOo00);
        C4897ooooo0.OooOOOo(event, C5090ra.o00000O);
        if (event == AbstractC0265OooO0oo.OooO00o.ON_DESTROY) {
            this.isAttached = false;
            source.OooO00o().OooO0Oo(this);
        }
    }

    @InterfaceC1993ka
    /* JADX INFO: renamed from: OooO0o, reason: from getter */
    public final C0269OooOOo getHandle() {
        return this.handle;
    }

    public final void OooO0o0(@InterfaceC1993ka androidx.savedstate.OooO00o registry, @InterfaceC1993ka AbstractC0265OooO0oo lifecycle) {
        C4897ooooo0.OooOOOo(registry, "registry");
        C4897ooooo0.OooOOOo(lifecycle, "lifecycle");
        if (!(!this.isAttached)) {
            throw new IllegalStateException("Already attached to lifecycleOwner".toString());
        }
        this.isAttached = true;
        lifecycle.OooO00o(this);
        registry.OooOO0(this.key, this.handle.OooOOOO());
    }

    /* JADX INFO: renamed from: OooO0oO, reason: from getter */
    public final boolean getIsAttached() {
        return this.isAttached;
    }
}
