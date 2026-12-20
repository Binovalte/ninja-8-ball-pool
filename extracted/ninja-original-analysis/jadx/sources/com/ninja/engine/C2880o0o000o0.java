package com.ninja.engine;

import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: renamed from: com.ninja.engine.o0o000o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2880o0o000o0 {

    /* JADX INFO: renamed from: com.ninja.engine.o0o000o0$OooO00o */
    public static final class OooO00o<T> {
        public Object OooO00o;
        public C2881OooO0Oo<T> OooO0O0;
        public C5305um<Void> OooO0OO = C5305um.OooOo0O();
        public boolean OooO0Oo;

        public void OooO00o(@InterfaceC1485da Runnable runnable, @InterfaceC1485da Executor executor) {
            C5305um<Void> c5305um = this.OooO0OO;
            if (c5305um != null) {
                c5305um.OooO0OO(runnable, executor);
            }
        }

        public void OooO0O0() {
            this.OooO00o = null;
            this.OooO0O0 = null;
            this.OooO0OO.OooOOo0(null);
        }

        public boolean OooO0OO(T t) {
            this.OooO0Oo = true;
            C2881OooO0Oo<T> c2881OooO0Oo = this.OooO0O0;
            boolean z = c2881OooO0Oo != null && c2881OooO0Oo.OooO0O0(t);
            if (z) {
                OooO0o0();
            }
            return z;
        }

        public boolean OooO0Oo() {
            this.OooO0Oo = true;
            C2881OooO0Oo<T> c2881OooO0Oo = this.OooO0O0;
            boolean z = c2881OooO0Oo != null && c2881OooO0Oo.OooO00o(true);
            if (z) {
                OooO0o0();
            }
            return z;
        }

        public boolean OooO0o(@InterfaceC1485da Throwable th) {
            this.OooO0Oo = true;
            C2881OooO0Oo<T> c2881OooO0Oo = this.OooO0O0;
            boolean z = c2881OooO0Oo != null && c2881OooO0Oo.OooO0Oo(th);
            if (z) {
                OooO0o0();
            }
            return z;
        }

        public final void OooO0o0() {
            this.OooO00o = null;
            this.OooO0O0 = null;
            this.OooO0OO = null;
        }

        public void finalize() {
            C5305um<Void> c5305um;
            C2881OooO0Oo<T> c2881OooO0Oo = this.OooO0O0;
            if (c2881OooO0Oo != null && !c2881OooO0Oo.isDone()) {
                c2881OooO0Oo.OooO0Oo(new OooO0O0("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.OooO00o));
            }
            if (this.OooO0Oo || (c5305um = this.OooO0OO) == null) {
                return;
            }
            c5305um.OooOOo0(null);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0o000o0$OooO0O0 */
    public static final class OooO0O0 extends Throwable {
        public OooO0O0(String str) {
            super(str);
        }

        @Override // java.lang.Throwable
        public synchronized Throwable fillInStackTrace() {
            return this;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0o000o0$OooO0OO */
    public interface OooO0OO<T> {
        @InterfaceC0711Ka
        Object OooO00o(@InterfaceC1485da OooO00o<T> oooO00o) throws Exception;
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0o000o0$OooO0Oo, reason: case insensitive filesystem */
    public static final class C2881OooO0Oo<T> implements o0OOO000<T> {
        public final WeakReference<OooO00o<T>> OooOOoo;
        public final AbstractC0903Oooo0o0<T> OooOo00 = new OooO00o();

        /* JADX INFO: renamed from: com.ninja.engine.o0o000o0$OooO0Oo$OooO00o */
        public class OooO00o extends AbstractC0903Oooo0o0<T> {
            public OooO00o() {
            }

            @Override // com.ninja.engine.AbstractC0903Oooo0o0
            public String OooOOO() {
                OooO00o<T> oooO00o = C2881OooO0Oo.this.OooOOoo.get();
                if (oooO00o == null) {
                    return "Completer object has been garbage collected, future will fail soon";
                }
                return "tag=[" + oooO00o.OooO00o + "]";
            }
        }

        public C2881OooO0Oo(OooO00o<T> oooO00o) {
            this.OooOOoo = new WeakReference<>(oooO00o);
        }

        public boolean OooO00o(boolean z) {
            return this.OooOo00.cancel(z);
        }

        public boolean OooO0O0(T t) {
            return this.OooOo00.OooOOo0(t);
        }

        @Override // com.ninja.engine.o0OOO000
        public void OooO0OO(@InterfaceC1485da Runnable runnable, @InterfaceC1485da Executor executor) {
            this.OooOo00.OooO0OO(runnable, executor);
        }

        public boolean OooO0Oo(Throwable th) {
            return this.OooOo00.OooOOo(th);
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z) {
            OooO00o<T> oooO00o = this.OooOOoo.get();
            boolean zCancel = this.OooOo00.cancel(z);
            if (zCancel && oooO00o != null) {
                oooO00o.OooO0O0();
            }
            return zCancel;
        }

        @Override // java.util.concurrent.Future
        public T get() throws ExecutionException, InterruptedException {
            return this.OooOo00.get();
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.OooOo00.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.OooOo00.isDone();
        }

        public String toString() {
            return this.OooOo00.toString();
        }

        @Override // java.util.concurrent.Future
        public T get(long j, @InterfaceC1485da TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            return this.OooOo00.get(j, timeUnit);
        }
    }

    @InterfaceC1485da
    public static <T> o0OOO000<T> OooO00o(@InterfaceC1485da OooO0OO<T> oooO0OO) {
        OooO00o<T> oooO00o = new OooO00o<>();
        C2881OooO0Oo<T> c2881OooO0Oo = new C2881OooO0Oo<>(oooO00o);
        oooO00o.OooO0O0 = c2881OooO0Oo;
        oooO00o.OooO00o = oooO0OO.getClass();
        try {
            Object objOooO00o = oooO0OO.OooO00o(oooO00o);
            if (objOooO00o != null) {
                oooO00o.OooO00o = objOooO00o;
            }
        } catch (Exception e) {
            c2881OooO0Oo.OooO0Oo(e);
        }
        return c2881OooO0Oo;
    }
}
