package androidx.recyclerview.widget;

import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1485da;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class OooO0OO<T> {

    @InterfaceC0711Ka
    public final Executor OooO00o;

    @InterfaceC1485da
    public final Executor OooO0O0;

    @InterfaceC1485da
    public final OooO.OooO0o<T> OooO0OO;

    public static final class OooO00o<T> {
        public static final Object OooO0Oo = new Object();
        public static Executor OooO0o0;

        @InterfaceC0711Ka
        public Executor OooO00o;
        public Executor OooO0O0;
        public final OooO.OooO0o<T> OooO0OO;

        public OooO00o(@InterfaceC1485da OooO.OooO0o<T> oooO0o) {
            this.OooO0OO = oooO0o;
        }

        @InterfaceC1485da
        public OooO0OO<T> OooO00o() {
            if (this.OooO0O0 == null) {
                synchronized (OooO0Oo) {
                    try {
                        if (OooO0o0 == null) {
                            OooO0o0 = Executors.newFixedThreadPool(2);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                this.OooO0O0 = OooO0o0;
            }
            return new OooO0OO<>(this.OooO00o, this.OooO0O0, this.OooO0OO);
        }

        @InterfaceC1485da
        public OooO00o<T> OooO0O0(@InterfaceC0711Ka Executor executor) {
            this.OooO0O0 = executor;
            return this;
        }

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
        @InterfaceC1485da
        public OooO00o<T> OooO0OO(@InterfaceC0711Ka Executor executor) {
            this.OooO00o = executor;
            return this;
        }
    }

    public OooO0OO(@InterfaceC0711Ka Executor executor, @InterfaceC1485da Executor executor2, @InterfaceC1485da OooO.OooO0o<T> oooO0o) {
        this.OooO00o = executor;
        this.OooO0O0 = executor2;
        this.OooO0OO = oooO0o;
    }

    @InterfaceC1485da
    public Executor OooO00o() {
        return this.OooO0O0;
    }

    @InterfaceC1485da
    public OooO.OooO0o<T> OooO0O0() {
        return this.OooO0OO;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @InterfaceC0711Ka
    public Executor OooO0OO() {
        return this.OooO00o;
    }
}
