package androidx.recyclerview.widget;

import android.os.Handler;
import android.os.Looper;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.O0OOO;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: androidx.recyclerview.widget.OooO0Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0283OooO0Oo<T> {
    public static final Executor OooO0oo = new OooO0OO();
    public final O0OOO OooO00o;
    public final androidx.recyclerview.widget.OooO0OO<T> OooO0O0;
    public Executor OooO0OO;
    public final List<OooO0O0<T>> OooO0Oo;

    @InterfaceC1485da
    public List<T> OooO0o;

    @InterfaceC0711Ka
    public List<T> OooO0o0;
    public int OooO0oO;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooO0Oo$OooO00o */
    public class OooO00o implements Runnable {
        public final /* synthetic */ List OooOOoo;
        public final /* synthetic */ int OooOo0;
        public final /* synthetic */ List OooOo00;
        public final /* synthetic */ Runnable OooOo0O;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.OooO0Oo$OooO00o$OooO00o, reason: collision with other inner class name */
        public class C0028OooO00o extends OooO.OooO0O0 {
            public C0028OooO00o() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.recyclerview.widget.OooO.OooO0O0
            public boolean OooO00o(int i, int i2) {
                Object obj = OooO00o.this.OooOOoo.get(i);
                Object obj2 = OooO00o.this.OooOo00.get(i2);
                if (obj != null && obj2 != null) {
                    return C0283OooO0Oo.this.OooO0O0.OooO0O0().OooO00o(obj, obj2);
                }
                if (obj == null && obj2 == null) {
                    return true;
                }
                throw new AssertionError();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.recyclerview.widget.OooO.OooO0O0
            public boolean OooO0O0(int i, int i2) {
                Object obj = OooO00o.this.OooOOoo.get(i);
                Object obj2 = OooO00o.this.OooOo00.get(i2);
                if (obj == null || obj2 == null) {
                    return obj == null && obj2 == null;
                }
                return C0283OooO0Oo.this.OooO0O0.OooO0O0().OooO0O0(obj, obj2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.recyclerview.widget.OooO.OooO0O0
            @InterfaceC0711Ka
            public Object OooO0OO(int i, int i2) {
                Object obj = OooO00o.this.OooOOoo.get(i);
                Object obj2 = OooO00o.this.OooOo00.get(i2);
                if (obj == null || obj2 == null) {
                    throw new AssertionError();
                }
                return C0283OooO0Oo.this.OooO0O0.OooO0O0().OooO0OO(obj, obj2);
            }

            @Override // androidx.recyclerview.widget.OooO.OooO0O0
            public int OooO0Oo() {
                return OooO00o.this.OooOo00.size();
            }

            @Override // androidx.recyclerview.widget.OooO.OooO0O0
            public int OooO0o0() {
                return OooO00o.this.OooOOoo.size();
            }
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.OooO0Oo$OooO00o$OooO0O0 */
        public class OooO0O0 implements Runnable {
            public final /* synthetic */ OooO.C0280OooO0o0 OooOOoo;

            public OooO0O0(OooO.C0280OooO0o0 c0280OooO0o0) {
                this.OooOOoo = c0280OooO0o0;
            }

            @Override // java.lang.Runnable
            public void run() {
                OooO00o oooO00o = OooO00o.this;
                C0283OooO0Oo c0283OooO0Oo = C0283OooO0Oo.this;
                if (c0283OooO0Oo.OooO0oO == oooO00o.OooOo0) {
                    c0283OooO0Oo.OooO0OO(oooO00o.OooOo00, this.OooOOoo, oooO00o.OooOo0O);
                }
            }
        }

        public OooO00o(List list, List list2, int i, Runnable runnable) {
            this.OooOOoo = list;
            this.OooOo00 = list2;
            this.OooOo0 = i;
            this.OooOo0O = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0283OooO0Oo.this.OooO0OO.execute(new OooO0O0(OooO.OooO0O0(new C0028OooO00o())));
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooO0Oo$OooO0O0 */
    public interface OooO0O0<T> {
        void OooO00o(@InterfaceC1485da List<T> list, @InterfaceC1485da List<T> list2);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooO0Oo$OooO0OO */
    public static class OooO0OO implements Executor {
        public final Handler OooOOoo = new Handler(Looper.getMainLooper());

        @Override // java.util.concurrent.Executor
        public void execute(@InterfaceC1485da Runnable runnable) {
            this.OooOOoo.post(runnable);
        }
    }

    public C0283OooO0Oo(@InterfaceC1485da RecyclerView.AbstractC0314OooO0oo abstractC0314OooO0oo, @InterfaceC1485da OooO.OooO0o<T> oooO0o) {
        this(new androidx.recyclerview.widget.OooO0O0(abstractC0314OooO0oo), new androidx.recyclerview.widget.OooO0OO.OooO00o(oooO0o).OooO00o());
    }

    public void OooO00o(@InterfaceC1485da OooO0O0<T> oooO0O0) {
        this.OooO0Oo.add(oooO0O0);
    }

    @InterfaceC1485da
    public List<T> OooO0O0() {
        return this.OooO0o;
    }

    public void OooO0OO(@InterfaceC1485da List<T> list, @InterfaceC1485da OooO.C0280OooO0o0 c0280OooO0o0, @InterfaceC0711Ka Runnable runnable) {
        List<T> list2 = this.OooO0o;
        this.OooO0o0 = list;
        this.OooO0o = Collections.unmodifiableList(list);
        c0280OooO0o0.OooO0o0(this.OooO00o);
        OooO0Oo(list2, runnable);
    }

    public final void OooO0Oo(@InterfaceC1485da List<T> list, @InterfaceC0711Ka Runnable runnable) {
        Iterator<OooO0O0<T>> it = this.OooO0Oo.iterator();
        while (it.hasNext()) {
            it.next().OooO00o(list, this.OooO0o);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public void OooO0o(@InterfaceC0711Ka List<T> list) {
        OooO0oO(list, null);
    }

    public void OooO0o0(@InterfaceC1485da OooO0O0<T> oooO0O0) {
        this.OooO0Oo.remove(oooO0O0);
    }

    public void OooO0oO(@InterfaceC0711Ka List<T> list, @InterfaceC0711Ka Runnable runnable) {
        int i = this.OooO0oO + 1;
        this.OooO0oO = i;
        List<T> list2 = this.OooO0o0;
        if (list == list2) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        List<T> list3 = this.OooO0o;
        if (list == null) {
            int size = list2.size();
            this.OooO0o0 = null;
            this.OooO0o = Collections.emptyList();
            this.OooO00o.OooO0OO(0, size);
            OooO0Oo(list3, runnable);
            return;
        }
        if (list2 != null) {
            this.OooO0O0.OooO00o().execute(new OooO00o(list2, list, i, runnable));
            return;
        }
        this.OooO0o0 = list;
        this.OooO0o = Collections.unmodifiableList(list);
        this.OooO00o.OooO0O0(0, list.size());
        OooO0Oo(list3, runnable);
    }

    public C0283OooO0Oo(@InterfaceC1485da O0OOO o0ooo, @InterfaceC1485da androidx.recyclerview.widget.OooO0OO<T> oooO0OO) {
        this.OooO0Oo = new CopyOnWriteArrayList();
        this.OooO0o = Collections.emptyList();
        this.OooO00o = o0ooo;
        this.OooO0O0 = oooO0OO;
        this.OooO0OO = oooO0OO.OooO0OO() != null ? oooO0OO.OooO0OO() : OooO0oo;
    }
}
