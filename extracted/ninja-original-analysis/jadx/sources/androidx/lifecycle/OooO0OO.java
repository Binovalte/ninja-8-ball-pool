package androidx.lifecycle;

import com.ninja.engine.C2549o00oo0Oo;
import com.ninja.engine.C3469oOO000oo;
import com.ninja.engine.C4897ooooo0;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1612fK;
import com.ninja.engine.InterfaceC1993ka;
import com.ninja.engine.InterfaceC4816oooOoo0;
import com.ninja.engine.InterfaceC4823oooOooOo;
import com.ninja.engine.PH;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public abstract class OooO0OO<T> {

    @InterfaceC1993ka
    public final Executor OooO00o;

    @InterfaceC1993ka
    public final LiveData<T> OooO0O0;

    @InterfaceC1993ka
    public final LiveData<T> OooO0OO;

    @InterfaceC1993ka
    public final AtomicBoolean OooO0Oo;

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public final Runnable OooO0o;

    @InterfaceC1993ka
    public final AtomicBoolean OooO0o0;

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public final Runnable OooO0oO;

    public static final class OooO00o extends LiveData<T> {
        public final /* synthetic */ OooO0OO<T> OooOOO0;

        public OooO00o(OooO0OO<T> oooO0OO) {
            this.OooOOO0 = oooO0OO;
        }

        @Override // androidx.lifecycle.LiveData
        public void OooOOO0() {
            this.OooOOO0.OooO0o0().execute(this.OooOOO0.OooO0o);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC4823oooOooOo
    public OooO0OO() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @PH
    public static /* synthetic */ void OooO() {
    }

    @PH
    public static /* synthetic */ void OooO0oO() {
    }

    public static final void OooOO0O(OooO0OO oooO0OO) {
        C4897ooooo0.OooOOOo(oooO0OO, "this$0");
        boolean zOooO0oo = oooO0OO.OooO0oo().OooO0oo();
        if (oooO0OO.OooO0Oo.compareAndSet(false, true) && zOooO0oo) {
            oooO0OO.OooO00o.execute(oooO0OO.OooO0o);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void OooOO0o(OooO0OO oooO0OO) {
        C4897ooooo0.OooOOOo(oooO0OO, "this$0");
        do {
            boolean z = false;
            if (oooO0OO.OooO0o0.compareAndSet(false, true)) {
                Object objOooO0OO = null;
                boolean z2 = false;
                while (oooO0OO.OooO0Oo.compareAndSet(true, false)) {
                    try {
                        objOooO0OO = oooO0OO.OooO0OO();
                        z2 = true;
                    } catch (Throwable th) {
                        oooO0OO.OooO0o0.set(false);
                        throw th;
                    }
                }
                if (z2) {
                    oooO0OO.OooO0oo().OooOOOO(objOooO0OO);
                }
                oooO0OO.OooO0o0.set(false);
                z = z2;
            }
            if (!z) {
                return;
            }
        } while (oooO0OO.OooO0Oo.get());
    }

    @InterfaceC1612fK
    public abstract T OooO0OO();

    @InterfaceC1993ka
    public final AtomicBoolean OooO0Oo() {
        return this.OooO0o0;
    }

    @InterfaceC1993ka
    public final AtomicBoolean OooO0o() {
        return this.OooO0Oo;
    }

    @InterfaceC1993ka
    public final Executor OooO0o0() {
        return this.OooO00o;
    }

    @InterfaceC1993ka
    public LiveData<T> OooO0oo() {
        return this.OooO0OO;
    }

    public void OooOO0() {
        C2549o00oo0Oo.OooO0oo().OooO0O0(this.OooO0oO);
    }

    @InterfaceC4823oooOooOo
    public OooO0OO(@InterfaceC1993ka Executor executor) {
        C4897ooooo0.OooOOOo(executor, "executor");
        this.OooO00o = executor;
        OooO00o oooO00o = new OooO00o(this);
        this.OooO0O0 = oooO00o;
        this.OooO0OO = oooO00o;
        this.OooO0Oo = new AtomicBoolean(true);
        this.OooO0o0 = new AtomicBoolean(false);
        this.OooO0o = new Runnable() { // from class: com.ninja.engine.oO0OooOO
            @Override // java.lang.Runnable
            public final void run() {
                androidx.lifecycle.OooO0OO.OooOO0o(this.OooOOoo);
            }
        };
        this.OooO0oO = new Runnable() { // from class: com.ninja.engine.oO0OoOo0
            @Override // java.lang.Runnable
            public final void run() {
                androidx.lifecycle.OooO0OO.OooOO0O(this.OooOOoo);
            }
        };
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ OooO0OO(Executor executor, int i, C3469oOO000oo c3469oOO000oo) {
        if ((i & 1) != 0) {
            executor = C2549o00oo0Oo.OooO0oO();
            C4897ooooo0.OooOOOO(executor, "getIOThreadExecutor()");
        }
        this(executor);
    }
}
