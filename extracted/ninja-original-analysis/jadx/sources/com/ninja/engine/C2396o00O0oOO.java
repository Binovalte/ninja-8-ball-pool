package com.ninja.engine;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ninja.engine.o00O0oOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2396o00O0oOO {
    public static final long OooO0oO = 10;
    public static final ThreadLocal<C2396o00O0oOO> OooO0oo = new ThreadLocal<>();
    public OooO0OO OooO0Oo;
    public final C1714gt<OooO0O0, Long> OooO00o = new C1714gt<>();
    public final ArrayList<OooO0O0> OooO0O0 = new ArrayList<>();
    public final OooO00o OooO0OO = new OooO00o();
    public long OooO0o0 = 0;
    public boolean OooO0o = false;

    /* JADX INFO: renamed from: com.ninja.engine.o00O0oOO$OooO00o */
    public class OooO00o {
        public OooO00o() {
        }

        public void OooO00o() {
            C2396o00O0oOO.this.OooO0o0 = SystemClock.uptimeMillis();
            C2396o00O0oOO c2396o00O0oOO = C2396o00O0oOO.this;
            c2396o00O0oOO.OooO0OO(c2396o00O0oOO.OooO0o0);
            if (C2396o00O0oOO.this.OooO0O0.size() > 0) {
                C2396o00O0oOO.this.OooO0o().OooO00o();
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00O0oOO$OooO0O0 */
    public interface OooO0O0 {
        boolean OooO00o(long j);
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00O0oOO$OooO0OO */
    public static abstract class OooO0OO {
        public final OooO00o OooO00o;

        public OooO0OO(OooO00o oooO00o) {
            this.OooO00o = oooO00o;
        }

        public abstract void OooO00o();
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00O0oOO$OooO0Oo, reason: case insensitive filesystem */
    public static class C2397OooO0Oo extends OooO0OO {
        public final Runnable OooO0O0;
        public final Handler OooO0OO;
        public long OooO0Oo;

        /* JADX INFO: renamed from: com.ninja.engine.o00O0oOO$OooO0Oo$OooO00o */
        public class OooO00o implements Runnable {
            public OooO00o() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C2397OooO0Oo.this.OooO0Oo = SystemClock.uptimeMillis();
                C2397OooO0Oo.this.OooO00o.OooO00o();
            }
        }

        public C2397OooO0Oo(OooO00o oooO00o) {
            super(oooO00o);
            this.OooO0Oo = -1L;
            this.OooO0O0 = new OooO00o();
            this.OooO0OO = new Handler(Looper.myLooper());
        }

        @Override // com.ninja.engine.C2396o00O0oOO.OooO0OO
        public void OooO00o() {
            this.OooO0OO.postDelayed(this.OooO0O0, Math.max(10 - (SystemClock.uptimeMillis() - this.OooO0Oo), 0L));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00O0oOO$OooO0o0, reason: case insensitive filesystem */
    @InterfaceC1300am(16)
    public static class C2398OooO0o0 extends OooO0OO {
        public final Choreographer OooO0O0;
        public final Choreographer.FrameCallback OooO0OO;

        /* JADX INFO: renamed from: com.ninja.engine.o00O0oOO$OooO0o0$OooO00o */
        public class OooO00o implements Choreographer.FrameCallback {
            public OooO00o() {
            }

            @Override // android.view.Choreographer.FrameCallback
            public void doFrame(long j) {
                C2398OooO0o0.this.OooO00o.OooO00o();
            }
        }

        public C2398OooO0o0(OooO00o oooO00o) {
            super(oooO00o);
            this.OooO0O0 = Choreographer.getInstance();
            this.OooO0OO = new OooO00o();
        }

        @Override // com.ninja.engine.C2396o00O0oOO.OooO0OO
        public void OooO00o() {
            this.OooO0O0.postFrameCallback(this.OooO0OO);
        }
    }

    public static long OooO0Oo() {
        ThreadLocal<C2396o00O0oOO> threadLocal = OooO0oo;
        if (threadLocal.get() == null) {
            return 0L;
        }
        return threadLocal.get().OooO0o0;
    }

    public static C2396o00O0oOO OooO0o0() {
        ThreadLocal<C2396o00O0oOO> threadLocal = OooO0oo;
        if (threadLocal.get() == null) {
            threadLocal.set(new C2396o00O0oOO());
        }
        return threadLocal.get();
    }

    public void OooO(OooO0OO oooO0OO) {
        this.OooO0Oo = oooO0OO;
    }

    public void OooO00o(OooO0O0 oooO0O0, long j) {
        if (this.OooO0O0.size() == 0) {
            OooO0o().OooO00o();
        }
        if (!this.OooO0O0.contains(oooO0O0)) {
            this.OooO0O0.add(oooO0O0);
        }
        if (j > 0) {
            this.OooO00o.put(oooO0O0, Long.valueOf(SystemClock.uptimeMillis() + j));
        }
    }

    public final void OooO0O0() {
        if (this.OooO0o) {
            for (int size = this.OooO0O0.size() - 1; size >= 0; size--) {
                if (this.OooO0O0.get(size) == null) {
                    this.OooO0O0.remove(size);
                }
            }
            this.OooO0o = false;
        }
    }

    public void OooO0OO(long j) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        for (int i = 0; i < this.OooO0O0.size(); i++) {
            OooO0O0 oooO0O0 = this.OooO0O0.get(i);
            if (oooO0O0 != null && OooO0oO(oooO0O0, jUptimeMillis)) {
                oooO0O0.OooO00o(j);
            }
        }
        OooO0O0();
    }

    public OooO0OO OooO0o() {
        if (this.OooO0Oo == null) {
            this.OooO0Oo = new C2398OooO0o0(this.OooO0OO);
        }
        return this.OooO0Oo;
    }

    public final boolean OooO0oO(OooO0O0 oooO0O0, long j) {
        Long l = this.OooO00o.get(oooO0O0);
        if (l == null) {
            return true;
        }
        if (l.longValue() >= j) {
            return false;
        }
        this.OooO00o.remove(oooO0O0);
        return true;
    }

    public void OooO0oo(OooO0O0 oooO0O0) {
        this.OooO00o.remove(oooO0O0);
        int iIndexOf = this.OooO0O0.indexOf(oooO0O0);
        if (iIndexOf >= 0) {
            this.OooO0O0.set(iIndexOf, null);
            this.OooO0o = true;
        }
    }
}
