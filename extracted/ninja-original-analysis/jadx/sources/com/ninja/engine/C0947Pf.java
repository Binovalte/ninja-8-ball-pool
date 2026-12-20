package com.ninja.engine;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import java.io.Closeable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: renamed from: com.ninja.engine.Pf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0947Pf {

    /* JADX INFO: renamed from: com.ninja.engine.Pf$OooO00o */
    @InterfaceC1300am(23)
    public static class OooO00o {
        public static void OooO00o(@InterfaceC1485da PendingIntent pendingIntent, @InterfaceC1485da Context context, int i, @InterfaceC1485da Intent intent, @InterfaceC0711Ka PendingIntent.OnFinished onFinished, @InterfaceC0711Ka Handler handler, @InterfaceC0711Ka String str, @InterfaceC0711Ka Bundle bundle) throws PendingIntent.CanceledException {
            pendingIntent.send(context, i, intent, onFinished, handler, str, bundle);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Pf$OooO0O0 */
    @InterfaceC1300am(26)
    public static class OooO0O0 {
        public static PendingIntent OooO00o(Context context, int i, Intent intent, int i2) {
            return PendingIntent.getForegroundService(context, i, intent, i2);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Pf$OooO0OO */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO0OO {
    }

    /* JADX INFO: renamed from: com.ninja.engine.Pf$OooO0Oo, reason: case insensitive filesystem */
    public static class C0948OooO0Oo implements Closeable {
        public final CountDownLatch OooOOoo = new CountDownLatch(1);
        public boolean OooOo0 = false;

        @InterfaceC0711Ka
        public PendingIntent.OnFinished OooOo00;

        public C0948OooO0Oo(@InterfaceC0711Ka PendingIntent.OnFinished onFinished) {
            this.OooOo00 = onFinished;
        }

        public void OooO0O0() {
            this.OooOo0 = true;
        }

        @InterfaceC0711Ka
        public PendingIntent.OnFinished OooO0OO() {
            if (this.OooOo00 == null) {
                return null;
            }
            return new PendingIntent.OnFinished() { // from class: com.ninja.engine.Qf
                @Override // android.app.PendingIntent.OnFinished
                public final void onSendFinished(PendingIntent pendingIntent, Intent intent, int i, String str, Bundle bundle) {
                    this.OooO00o.OooO0Oo(pendingIntent, intent, i, str, bundle);
                }
            };
        }

        public final void OooO0Oo(PendingIntent pendingIntent, Intent intent, int i, String str, Bundle bundle) {
            boolean z = false;
            while (true) {
                try {
                    this.OooOOoo.await();
                    break;
                } catch (InterruptedException unused) {
                    z = true;
                } catch (Throwable th) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
            PendingIntent.OnFinished onFinished = this.OooOo00;
            if (onFinished != null) {
                onFinished.onSendFinished(pendingIntent, intent, i, str, bundle);
                this.OooOo00 = null;
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!this.OooOo0) {
                this.OooOo00 = null;
            }
            this.OooOOoo.countDown();
        }
    }

    @SuppressLint({"LambdaLast"})
    public static void OooO(@InterfaceC1485da PendingIntent pendingIntent, int i, @InterfaceC0711Ka PendingIntent.OnFinished onFinished, @InterfaceC0711Ka Handler handler) throws PendingIntent.CanceledException {
        C0948OooO0Oo c0948OooO0Oo = new C0948OooO0Oo(onFinished);
        try {
            pendingIntent.send(i, c0948OooO0Oo.OooO0OO(), handler);
            c0948OooO0Oo.OooO0O0();
            c0948OooO0Oo.close();
        } catch (Throwable th) {
            try {
                c0948OooO0Oo.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static int OooO00o(boolean z, int i) {
        int i2;
        if (z) {
            if (Build.VERSION.SDK_INT < 31) {
                return i;
            }
            i2 = 33554432;
        } else {
            if (Build.VERSION.SDK_INT < 23) {
                return i;
            }
            i2 = 67108864;
        }
        return i | i2;
    }

    @InterfaceC1485da
    public static PendingIntent OooO0O0(@InterfaceC1485da Context context, int i, @InterfaceC1485da @SuppressLint({"ArrayReturn"}) Intent[] intentArr, int i2, @InterfaceC0711Ka Bundle bundle, boolean z) {
        return PendingIntent.getActivities(context, i, intentArr, OooO00o(z, i2), bundle);
    }

    @InterfaceC1485da
    public static PendingIntent OooO0OO(@InterfaceC1485da Context context, int i, @InterfaceC1485da @SuppressLint({"ArrayReturn"}) Intent[] intentArr, int i2, boolean z) {
        return PendingIntent.getActivities(context, i, intentArr, OooO00o(z, i2));
    }

    @InterfaceC0711Ka
    public static PendingIntent OooO0Oo(@InterfaceC1485da Context context, int i, @InterfaceC1485da Intent intent, int i2, @InterfaceC0711Ka Bundle bundle, boolean z) {
        return PendingIntent.getActivity(context, i, intent, OooO00o(z, i2), bundle);
    }

    @InterfaceC0711Ka
    public static PendingIntent OooO0o(@InterfaceC1485da Context context, int i, @InterfaceC1485da Intent intent, int i2, boolean z) {
        return PendingIntent.getBroadcast(context, i, intent, OooO00o(z, i2));
    }

    @InterfaceC0711Ka
    public static PendingIntent OooO0o0(@InterfaceC1485da Context context, int i, @InterfaceC1485da Intent intent, int i2, boolean z) {
        return PendingIntent.getActivity(context, i, intent, OooO00o(z, i2));
    }

    @InterfaceC1300am(26)
    @InterfaceC1485da
    public static PendingIntent OooO0oO(@InterfaceC1485da Context context, int i, @InterfaceC1485da Intent intent, int i2, boolean z) {
        return OooO0O0.OooO00o(context, i, intent, OooO00o(z, i2));
    }

    @InterfaceC0711Ka
    public static PendingIntent OooO0oo(@InterfaceC1485da Context context, int i, @InterfaceC1485da Intent intent, int i2, boolean z) {
        return PendingIntent.getService(context, i, intent, OooO00o(z, i2));
    }

    @SuppressLint({"LambdaLast"})
    public static void OooOO0(@InterfaceC1485da PendingIntent pendingIntent, @InterfaceC1485da @SuppressLint({"ContextFirst"}) Context context, int i, @InterfaceC1485da Intent intent, @InterfaceC0711Ka PendingIntent.OnFinished onFinished, @InterfaceC0711Ka Handler handler) throws PendingIntent.CanceledException {
        OooOO0O(pendingIntent, context, i, intent, onFinished, handler, null, null);
    }

    @SuppressLint({"LambdaLast"})
    public static void OooOO0O(@InterfaceC1485da PendingIntent pendingIntent, @InterfaceC1485da @SuppressLint({"ContextFirst"}) Context context, int i, @InterfaceC1485da Intent intent, @InterfaceC0711Ka PendingIntent.OnFinished onFinished, @InterfaceC0711Ka Handler handler, @InterfaceC0711Ka String str, @InterfaceC0711Ka Bundle bundle) throws PendingIntent.CanceledException {
        C0948OooO0Oo c0948OooO0Oo = new C0948OooO0Oo(onFinished);
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                OooO00o.OooO00o(pendingIntent, context, i, intent, onFinished, handler, str, bundle);
            } else {
                pendingIntent.send(context, i, intent, c0948OooO0Oo.OooO0OO(), handler, str);
            }
            c0948OooO0Oo.OooO0O0();
            c0948OooO0Oo.close();
        } catch (Throwable th) {
            try {
                c0948OooO0Oo.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
