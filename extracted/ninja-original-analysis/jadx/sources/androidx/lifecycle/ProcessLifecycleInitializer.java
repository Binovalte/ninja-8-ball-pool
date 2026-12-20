package androidx.lifecycle;

import android.content.Context;
import com.ninja.engine.C2529o00oOOoO;
import com.ninja.engine.C3114o0oooOoO;
import com.ninja.engine.C4897ooooo0;
import com.ninja.engine.InterfaceC1993ka;
import com.ninja.engine.InterfaceC4624ooOo0oOO;
import com.ninja.engine.O0O000O;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00010\n0\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/lifecycle/ProcessLifecycleInitializer;", "Lcom/ninja/engine/ooOo0oOO;", "Lcom/ninja/engine/O0O000O;", "<init>", "()V", "Landroid/content/Context;", "context", "OooO0OO", "(Landroid/content/Context;)Lcom/ninja/engine/O0O000O;", "", "Ljava/lang/Class;", "OooO00o", "()Ljava/util/List;", "lifecycle-process_release"}, k = 1, mv = {1, 8, 0})
public final class ProcessLifecycleInitializer implements InterfaceC4624ooOo0oOO<O0O000O> {
    @Override // com.ninja.engine.InterfaceC4624ooOo0oOO
    @InterfaceC1993ka
    public List<Class<? extends InterfaceC4624ooOo0oOO<?>>> OooO00o() {
        return C3114o0oooOoO.Oooo00o();
    }

    @Override // com.ninja.engine.InterfaceC4624ooOo0oOO
    @InterfaceC1993ka
    /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
    public O0O000O OooO0O0(@InterfaceC1993ka Context context) {
        C4897ooooo0.OooOOOo(context, "context");
        C2529o00oOOoO c2529o00oOOoOOooO0o0 = C2529o00oOOoO.OooO0o0(context);
        C4897ooooo0.OooOOOO(c2529o00oOOoOOooO0o0, "getInstance(context)");
        if (!c2529o00oOOoOOooO0o0.OooO0oO(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml".toString());
        }
        OooOO0.OooO00o(context);
        C0267OooOOOo.OooO0O0 oooO0O0 = C0267OooOOOo.OooOoOO;
        oooO0O0.OooO0OO(context);
        return oooO0O0.OooO00o();
    }
}
