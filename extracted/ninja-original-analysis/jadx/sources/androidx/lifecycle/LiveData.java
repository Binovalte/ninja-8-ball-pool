package androidx.lifecycle;

import com.ninja.engine.C1363bo;
import com.ninja.engine.C2549o00oo0Oo;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC5202t0;
import com.ninja.engine.InterfaceC5480xb;
import com.ninja.engine.O0O000O;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class LiveData<T> {
    public static final int OooOO0O = -1;
    public static final Object OooOO0o = new Object();
    public boolean OooO;
    public final Object OooO00o;
    public C1363bo<InterfaceC5480xb<? super T>, LiveData<T>.OooO0OO> OooO0O0;
    public int OooO0OO;
    public boolean OooO0Oo;
    public volatile Object OooO0o;
    public volatile Object OooO0o0;
    public int OooO0oO;
    public boolean OooO0oo;
    public final Runnable OooOO0;

    public class LifecycleBoundObserver extends LiveData<T>.OooO0OO implements OooOO0O {

        @InterfaceC1485da
        public final O0O000O OooOo0o;

        public LifecycleBoundObserver(O0O000O o0o000o, InterfaceC5480xb<? super T> interfaceC5480xb) {
            super(interfaceC5480xb);
            this.OooOo0o = o0o000o;
        }

        @Override // androidx.lifecycle.OooOO0O
        public void OooO0Oo(@InterfaceC1485da O0O000O o0o000o, @InterfaceC1485da AbstractC0265OooO0oo.OooO00o oooO00o) {
            AbstractC0265OooO0oo.OooO0O0 OooO0O0 = this.OooOo0o.OooO00o().OooO0O0();
            if (OooO0O0 == AbstractC0265OooO0oo.OooO0O0.DESTROYED) {
                LiveData.this.OooOOOo(this.OooOOoo);
                return;
            }
            AbstractC0265OooO0oo.OooO0O0 oooO0O0 = null;
            while (oooO0O0 != OooO0O0) {
                OooO0o0(OooO0oo());
                oooO0O0 = OooO0O0;
                OooO0O0 = this.OooOo0o.OooO00o().OooO0O0();
            }
        }

        @Override // androidx.lifecycle.LiveData.OooO0OO
        public void OooO0o() {
            this.OooOo0o.OooO00o().OooO0Oo(this);
        }

        @Override // androidx.lifecycle.LiveData.OooO0OO
        public boolean OooO0oO(O0O000O o0o000o) {
            return this.OooOo0o == o0o000o;
        }

        @Override // androidx.lifecycle.LiveData.OooO0OO
        public boolean OooO0oo() {
            return this.OooOo0o.OooO00o().OooO0O0().OooO0Oo(AbstractC0265OooO0oo.OooO0O0.STARTED);
        }
    }

    public class OooO00o implements Runnable {
        public OooO00o() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            synchronized (LiveData.this.OooO00o) {
                obj = LiveData.this.OooO0o;
                LiveData.this.OooO0o = LiveData.OooOO0o;
            }
            LiveData.this.OooOOo(obj);
        }
    }

    public class OooO0O0 extends LiveData<T>.OooO0OO {
        public OooO0O0(InterfaceC5480xb<? super T> interfaceC5480xb) {
            super(interfaceC5480xb);
        }

        @Override // androidx.lifecycle.LiveData.OooO0OO
        public boolean OooO0oo() {
            return true;
        }
    }

    public abstract class OooO0OO {
        public final InterfaceC5480xb<? super T> OooOOoo;
        public int OooOo0 = -1;
        public boolean OooOo00;

        public OooO0OO(InterfaceC5480xb<? super T> interfaceC5480xb) {
            this.OooOOoo = interfaceC5480xb;
        }

        public void OooO0o() {
        }

        public void OooO0o0(boolean z) {
            if (z == this.OooOo00) {
                return;
            }
            this.OooOo00 = z;
            LiveData.this.OooO0OO(z ? 1 : -1);
            if (this.OooOo00) {
                LiveData.this.OooO0o0(this);
            }
        }

        public boolean OooO0oO(O0O000O o0o000o) {
            return false;
        }

        public abstract boolean OooO0oo();
    }

    public LiveData() {
        this.OooO00o = new Object();
        this.OooO0O0 = new C1363bo<>();
        this.OooO0OO = 0;
        Object obj = OooOO0o;
        this.OooO0o = obj;
        this.OooOO0 = new OooO00o();
        this.OooO0o0 = obj;
        this.OooO0oO = -1;
    }

    public static void OooO0O0(String str) {
        if (C2549o00oo0Oo.OooO0oo().OooO0OO()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    public boolean OooO() {
        return this.OooO0O0.size() > 0;
    }

    @InterfaceC5202t0
    public void OooO0OO(int i) {
        int i2 = this.OooO0OO;
        this.OooO0OO = i + i2;
        if (this.OooO0Oo) {
            return;
        }
        this.OooO0Oo = true;
        while (true) {
            try {
                int i3 = this.OooO0OO;
                if (i2 == i3) {
                    this.OooO0Oo = false;
                    return;
                }
                boolean z = i2 == 0 && i3 > 0;
                boolean z2 = i2 > 0 && i3 == 0;
                if (z) {
                    OooOOO0();
                } else if (z2) {
                    OooOOO();
                }
                i2 = i3;
            } catch (Throwable th) {
                this.OooO0Oo = false;
                throw th;
            }
        }
    }

    public final void OooO0Oo(LiveData<T>.OooO0OO oooO0OO) {
        if (oooO0OO.OooOo00) {
            if (!oooO0OO.OooO0oo()) {
                oooO0OO.OooO0o0(false);
                return;
            }
            int i = oooO0OO.OooOo0;
            int i2 = this.OooO0oO;
            if (i >= i2) {
                return;
            }
            oooO0OO.OooOo0 = i2;
            oooO0OO.OooOOoo.OooO0O0((Object) this.OooO0o0);
        }
    }

    @InterfaceC0711Ka
    public T OooO0o() {
        T t = (T) this.OooO0o0;
        if (t != OooOO0o) {
            return t;
        }
        return null;
    }

    public void OooO0o0(@InterfaceC0711Ka LiveData<T>.OooO0OO oooO0OO) {
        if (this.OooO0oo) {
            this.OooO = true;
            return;
        }
        this.OooO0oo = true;
        do {
            this.OooO = false;
            if (oooO0OO != null) {
                OooO0Oo(oooO0OO);
                oooO0OO = null;
            } else {
                C1363bo<InterfaceC5480xb<? super T>, LiveData<T>.OooO0OO>.C1364OooO0Oo c1364OooO0OoOooO0Oo = this.OooO0O0.OooO0Oo();
                while (c1364OooO0OoOooO0Oo.hasNext()) {
                    OooO0Oo((OooO0OO) c1364OooO0OoOooO0Oo.next().getValue());
                    if (this.OooO) {
                        break;
                    }
                }
            }
        } while (this.OooO);
        this.OooO0oo = false;
    }

    public int OooO0oO() {
        return this.OooO0oO;
    }

    public boolean OooO0oo() {
        return this.OooO0OO > 0;
    }

    public boolean OooOO0() {
        return this.OooO0o0 != OooOO0o;
    }

    @InterfaceC5202t0
    public void OooOO0O(@InterfaceC1485da O0O000O o0o000o, @InterfaceC1485da InterfaceC5480xb<? super T> interfaceC5480xb) {
        OooO0O0("observe");
        if (o0o000o.OooO00o().OooO0O0() == AbstractC0265OooO0oo.OooO0O0.DESTROYED) {
            return;
        }
        LifecycleBoundObserver lifecycleBoundObserver = new LifecycleBoundObserver(o0o000o, interfaceC5480xb);
        LiveData<T>.OooO0OO OooO0oO = this.OooO0O0.OooO0oO(interfaceC5480xb, lifecycleBoundObserver);
        if (OooO0oO != null && !OooO0oO.OooO0oO(o0o000o)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (OooO0oO != null) {
            return;
        }
        o0o000o.OooO00o().OooO00o(lifecycleBoundObserver);
    }

    @InterfaceC5202t0
    public void OooOO0o(@InterfaceC1485da InterfaceC5480xb<? super T> interfaceC5480xb) {
        OooO0O0("observeForever");
        OooO0O0 oooO0O0 = new OooO0O0(interfaceC5480xb);
        LiveData<T>.OooO0OO OooO0oO = this.OooO0O0.OooO0oO(interfaceC5480xb, oooO0O0);
        if (OooO0oO instanceof LifecycleBoundObserver) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (OooO0oO != null) {
            return;
        }
        oooO0O0.OooO0o0(true);
    }

    public void OooOOO() {
    }

    public void OooOOO0() {
    }

    public void OooOOOO(T t) {
        boolean z;
        synchronized (this.OooO00o) {
            z = this.OooO0o == OooOO0o;
            this.OooO0o = t;
        }
        if (z) {
            C2549o00oo0Oo.OooO0oo().OooO0Oo(this.OooOO0);
        }
    }

    @InterfaceC5202t0
    public void OooOOOo(@InterfaceC1485da InterfaceC5480xb<? super T> interfaceC5480xb) {
        OooO0O0("removeObserver");
        LiveData<T>.OooO0OO OooO0oo = this.OooO0O0.OooO0oo(interfaceC5480xb);
        if (OooO0oo == null) {
            return;
        }
        OooO0oo.OooO0o();
        OooO0oo.OooO0o0(false);
    }

    @InterfaceC5202t0
    public void OooOOo(T t) {
        OooO0O0("setValue");
        this.OooO0oO++;
        this.OooO0o0 = t;
        OooO0o0(null);
    }

    @InterfaceC5202t0
    public void OooOOo0(@InterfaceC1485da O0O000O o0o000o) {
        OooO0O0("removeObservers");
        for (Map.Entry<InterfaceC5480xb<? super T>, LiveData<T>.OooO0OO> entry : this.OooO0O0) {
            if (entry.getValue().OooO0oO(o0o000o)) {
                OooOOOo(entry.getKey());
            }
        }
    }

    public LiveData(T t) {
        this.OooO00o = new Object();
        this.OooO0O0 = new C1363bo<>();
        this.OooO0OO = 0;
        this.OooO0o = OooOO0o;
        this.OooOO0 = new OooO00o();
        this.OooO0o0 = t;
        this.OooO0oO = 0;
    }
}
