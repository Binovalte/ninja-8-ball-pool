package androidx.lifecycle;

import com.ninja.engine.C4897ooooo0;
import com.ninja.engine.C5090ra;
import com.ninja.engine.ExecutorServiceC4317oo0o0OOO;
import com.ninja.engine.InterfaceC0687Ja;
import com.ninja.engine.InterfaceC1993ka;
import com.ninja.engine.InterfaceC4892ooooOoOo;
import com.ninja.engine.O0O000O;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/lifecycle/DefaultLifecycleObserverAdapter;", "Landroidx/lifecycle/OooOO0O;", "Lcom/ninja/engine/ooooOoOo;", "defaultLifecycleObserver", "lifecycleEventObserver", "<init>", "(Lcom/ninja/engine/ooooOoOo;Landroidx/lifecycle/OooOO0O;)V", "Lcom/ninja/engine/O0O000O;", ExecutorServiceC4317oo0o0OOO.OooOo00, "Landroidx/lifecycle/OooO0oo$OooO00o;", C5090ra.o00000O, "Lcom/ninja/engine/hE;", "OooO0Oo", "(Lcom/ninja/engine/O0O000O;Landroidx/lifecycle/OooO0oo$OooO00o;)V", "OooOOoo", "Lcom/ninja/engine/ooooOoOo;", "OooOo00", "Landroidx/lifecycle/OooOO0O;", "lifecycle-common"}, k = 1, mv = {1, 8, 0})
public final class DefaultLifecycleObserverAdapter implements OooOO0O {

    /* JADX INFO: renamed from: OooOOoo, reason: from kotlin metadata */
    @InterfaceC1993ka
    public final InterfaceC4892ooooOoOo defaultLifecycleObserver;

    /* JADX INFO: renamed from: OooOo00, reason: from kotlin metadata */
    @InterfaceC0687Ja
    public final OooOO0O lifecycleEventObserver;

    public /* synthetic */ class OooO00o {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[AbstractC0265OooO0oo.OooO00o.values().length];
            try {
                iArr[AbstractC0265OooO0oo.OooO00o.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AbstractC0265OooO0oo.OooO00o.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AbstractC0265OooO0oo.OooO00o.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AbstractC0265OooO0oo.OooO00o.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AbstractC0265OooO0oo.OooO00o.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AbstractC0265OooO0oo.OooO00o.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AbstractC0265OooO0oo.OooO00o.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            OooO00o = iArr;
        }
    }

    public DefaultLifecycleObserverAdapter(@InterfaceC1993ka InterfaceC4892ooooOoOo interfaceC4892ooooOoOo, @InterfaceC0687Ja OooOO0O oooOO0O) {
        C4897ooooo0.OooOOOo(interfaceC4892ooooOoOo, "defaultLifecycleObserver");
        this.defaultLifecycleObserver = interfaceC4892ooooOoOo;
        this.lifecycleEventObserver = oooOO0O;
    }

    @Override // androidx.lifecycle.OooOO0O
    public void OooO0Oo(@InterfaceC1993ka O0O000O source, @InterfaceC1993ka AbstractC0265OooO0oo.OooO00o event) {
        C4897ooooo0.OooOOOo(source, ExecutorServiceC4317oo0o0OOO.OooOo00);
        C4897ooooo0.OooOOOo(event, C5090ra.o00000O);
        switch (OooO00o.OooO00o[event.ordinal()]) {
            case 1:
                this.defaultLifecycleObserver.OooO0OO(source);
                break;
            case 2:
                this.defaultLifecycleObserver.onStart(source);
                break;
            case 3:
                this.defaultLifecycleObserver.OooO0O0(source);
                break;
            case 4:
                this.defaultLifecycleObserver.OooO00o(source);
                break;
            case 5:
                this.defaultLifecycleObserver.onStop(source);
                break;
            case 6:
                this.defaultLifecycleObserver.onDestroy(source);
                break;
            case 7:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        OooOO0O oooOO0O = this.lifecycleEventObserver;
        if (oooOO0O != null) {
            oooOO0O.OooO0Oo(source, event);
        }
    }
}
