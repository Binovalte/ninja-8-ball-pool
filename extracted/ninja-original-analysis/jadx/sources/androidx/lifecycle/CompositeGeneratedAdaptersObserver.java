package androidx.lifecycle;

import com.ninja.engine.C4897ooooo0;
import com.ninja.engine.C5090ra;
import com.ninja.engine.C5392w6;
import com.ninja.engine.ExecutorServiceC4317oo0o0OOO;
import com.ninja.engine.InterfaceC1993ka;
import com.ninja.engine.O0O000O;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/lifecycle/CompositeGeneratedAdaptersObserver;", "Landroidx/lifecycle/OooOO0O;", "", "Landroidx/lifecycle/OooO0o;", "generatedAdapters", "<init>", "([Landroidx/lifecycle/OooO0o;)V", "Lcom/ninja/engine/O0O000O;", ExecutorServiceC4317oo0o0OOO.OooOo00, "Landroidx/lifecycle/OooO0oo$OooO00o;", C5090ra.o00000O, "Lcom/ninja/engine/hE;", "OooO0Oo", "(Lcom/ninja/engine/O0O000O;Landroidx/lifecycle/OooO0oo$OooO00o;)V", "OooOOoo", "[Landroidx/lifecycle/OooO0o;", "lifecycle-common"}, k = 1, mv = {1, 8, 0})
public final class CompositeGeneratedAdaptersObserver implements OooOO0O {

    /* JADX INFO: renamed from: OooOOoo, reason: from kotlin metadata */
    @InterfaceC1993ka
    public final OooO0o[] generatedAdapters;

    public CompositeGeneratedAdaptersObserver(@InterfaceC1993ka OooO0o[] oooO0oArr) {
        C4897ooooo0.OooOOOo(oooO0oArr, "generatedAdapters");
        this.generatedAdapters = oooO0oArr;
    }

    @Override // androidx.lifecycle.OooOO0O
    public void OooO0Oo(@InterfaceC1993ka O0O000O source, @InterfaceC1993ka AbstractC0265OooO0oo.OooO00o event) {
        C4897ooooo0.OooOOOo(source, ExecutorServiceC4317oo0o0OOO.OooOo00);
        C4897ooooo0.OooOOOo(event, C5090ra.o00000O);
        C5392w6 c5392w6 = new C5392w6();
        for (OooO0o oooO0o : this.generatedAdapters) {
            oooO0o.OooO00o(source, event, false, c5392w6);
        }
        for (OooO0o oooO0o2 : this.generatedAdapters) {
            oooO0o2.OooO00o(source, event, true, c5392w6);
        }
    }
}
