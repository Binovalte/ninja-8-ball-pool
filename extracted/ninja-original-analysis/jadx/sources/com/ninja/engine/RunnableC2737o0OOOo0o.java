package com.ninja.engine;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import java.security.MessageDigest;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.ninja.engine.o0OOOo0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2737o0OOOo0o implements Runnable {

    @PH
    public static final String OooOoOO = "PreFillRunner";
    public static final long OooOoo = 32;
    public static final long OooOooO = 40;
    public static final int OooOooo = 4;
    public final InterfaceC2734o0OOOo0 OooOOoo;
    public final Handler OooOo;
    public final C0593Gg OooOo0;
    public final T5 OooOo00;
    public final OooO00o OooOo0O;
    public final Set<C0622Hg> OooOo0o;
    public boolean OooOoO;
    public long OooOoO0;
    public static final OooO00o OooOoo0 = new OooO00o();
    public static final long Oooo000 = TimeUnit.SECONDS.toMillis(1);

    /* JADX INFO: renamed from: com.ninja.engine.o0OOOo0o$OooO00o */
    @PH
    public static class OooO00o {
        public long OooO00o() {
            return SystemClock.currentThreadTimeMillis();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0OOOo0o$OooO0O0 */
    public static final class OooO0O0 implements InterfaceC4889ooooOoO {
        @Override // com.ninja.engine.InterfaceC4889ooooOoO
        public void OooO0O0(@InterfaceC1485da MessageDigest messageDigest) {
            throw new UnsupportedOperationException();
        }
    }

    public RunnableC2737o0OOOo0o(InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0, T5 t5, C0593Gg c0593Gg) {
        this(interfaceC2734o0OOOo0, t5, c0593Gg, OooOoo0, new Handler(Looper.getMainLooper()));
    }

    @PH
    public boolean OooO00o() {
        Bitmap bitmapCreateBitmap;
        long jOooO00o = this.OooOo0O.OooO00o();
        while (!this.OooOo0.OooO0O0() && !OooO0o0(jOooO00o)) {
            C0622Hg c0622HgOooO0OO = this.OooOo0.OooO0OO();
            if (this.OooOo0o.contains(c0622HgOooO0OO)) {
                bitmapCreateBitmap = Bitmap.createBitmap(c0622HgOooO0OO.OooO0Oo(), c0622HgOooO0OO.OooO0O0(), c0622HgOooO0OO.OooO00o());
            } else {
                this.OooOo0o.add(c0622HgOooO0OO);
                bitmapCreateBitmap = this.OooOOoo.OooO0oO(c0622HgOooO0OO.OooO0Oo(), c0622HgOooO0OO.OooO0O0(), c0622HgOooO0OO.OooO00o());
            }
            int iOooO = C1465dF.OooO(bitmapCreateBitmap);
            if (OooO0OO() >= iOooO) {
                this.OooOo00.OooO0o(new OooO0O0(), C2739o0OOOoO0.OooO0o0(bitmapCreateBitmap, this.OooOOoo));
            } else {
                this.OooOOoo.OooO0Oo(bitmapCreateBitmap);
            }
            if (Log.isLoggable(OooOoOO, 3)) {
                StringBuilder sb = new StringBuilder();
                sb.append("allocated [");
                sb.append(c0622HgOooO0OO.OooO0Oo());
                sb.append("x");
                sb.append(c0622HgOooO0OO.OooO0O0());
                sb.append("] ");
                sb.append(c0622HgOooO0OO.OooO00o());
                sb.append(" size: ");
                sb.append(iOooO);
            }
        }
        return (this.OooOoO || this.OooOo0.OooO0O0()) ? false : true;
    }

    public void OooO0O0() {
        this.OooOoO = true;
    }

    public final long OooO0OO() {
        return this.OooOo00.OooO0o0() - this.OooOo00.OooO0Oo();
    }

    public final long OooO0Oo() {
        long j = this.OooOoO0;
        this.OooOoO0 = Math.min(4 * j, Oooo000);
        return j;
    }

    public final boolean OooO0o0(long j) {
        return this.OooOo0O.OooO00o() - j >= 32;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (OooO00o()) {
            this.OooOo.postDelayed(this, OooO0Oo());
        }
    }

    @PH
    public RunnableC2737o0OOOo0o(InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0, T5 t5, C0593Gg c0593Gg, OooO00o oooO00o, Handler handler) {
        this.OooOo0o = new HashSet();
        this.OooOoO0 = 40L;
        this.OooOOoo = interfaceC2734o0OOOo0;
        this.OooOo00 = t5;
        this.OooOo0 = c0593Gg;
        this.OooOo0O = oooO00o;
        this.OooOo = handler;
    }
}
