package com.ninja.engine;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.os.AsyncTask;
import android.os.Build;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.ninja.engine.ut, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5312ut {
    public static volatile C5312ut OooO0Oo = null;
    public static final String OooO0o0 = "ConnectivityMonitor";
    public final OooO0OO OooO00o;

    @InterfaceC4385oo0ooo("this")
    public final Set<InterfaceC3233oO00o0oO.OooO00o> OooO0O0 = new HashSet();

    @InterfaceC4385oo0ooo("this")
    public boolean OooO0OO;

    /* JADX INFO: renamed from: com.ninja.engine.ut$OooO00o */
    public class OooO00o implements C4330oo0o0oO.OooO0O0<ConnectivityManager> {
        public final /* synthetic */ Context OooO00o;

        public OooO00o(Context context) {
            this.OooO00o = context;
        }

        @Override // com.ninja.engine.C4330oo0o0oO.OooO0O0
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public ConnectivityManager get() {
            return (ConnectivityManager) this.OooO00o.getSystemService("connectivity");
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ut$OooO0O0 */
    public class OooO0O0 implements InterfaceC3233oO00o0oO.OooO00o {
        public OooO0O0() {
        }

        @Override // com.ninja.engine.InterfaceC3233oO00o0oO.OooO00o
        public void OooO00o(boolean z) {
            ArrayList arrayList;
            C1465dF.OooO0O0();
            synchronized (C5312ut.this) {
                arrayList = new ArrayList(C5312ut.this.OooO0O0);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC3233oO00o0oO.OooO00o) it.next()).OooO00o(z);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ut$OooO0OO */
    public interface OooO0OO {
        boolean OooO00o();

        void OooO0O0();
    }

    /* JADX INFO: renamed from: com.ninja.engine.ut$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC1300am(24)
    public static final class C5313OooO0Oo implements OooO0OO {
        public boolean OooO00o;
        public final InterfaceC3233oO00o0oO.OooO00o OooO0O0;
        public final C4330oo0o0oO.OooO0O0<ConnectivityManager> OooO0OO;
        public final ConnectivityManager.NetworkCallback OooO0Oo = new OooO00o();

        /* JADX INFO: renamed from: com.ninja.engine.ut$OooO0Oo$OooO00o */
        public class OooO00o extends ConnectivityManager.NetworkCallback {

            /* JADX INFO: renamed from: com.ninja.engine.ut$OooO0Oo$OooO00o$OooO00o, reason: collision with other inner class name */
            public class RunnableC0145OooO00o implements Runnable {
                public final /* synthetic */ boolean OooOOoo;

                public RunnableC0145OooO00o(boolean z) {
                    this.OooOOoo = z;
                }

                @Override // java.lang.Runnable
                public void run() {
                    OooO00o.this.OooO00o(this.OooOOoo);
                }
            }

            public OooO00o() {
            }

            public void OooO00o(boolean z) {
                C1465dF.OooO0O0();
                C5313OooO0Oo c5313OooO0Oo = C5313OooO0Oo.this;
                boolean z2 = c5313OooO0Oo.OooO00o;
                c5313OooO0Oo.OooO00o = z;
                if (z2 != z) {
                    c5313OooO0Oo.OooO0O0.OooO00o(z);
                }
            }

            public final void OooO0O0(boolean z) {
                C1465dF.OooOoO0(new RunnableC0145OooO00o(z));
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(@InterfaceC1485da Network network) {
                OooO0O0(true);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(@InterfaceC1485da Network network) {
                OooO0O0(false);
            }
        }

        public C5313OooO0Oo(C4330oo0o0oO.OooO0O0<ConnectivityManager> oooO0O0, InterfaceC3233oO00o0oO.OooO00o oooO00o) {
            this.OooO0OO = oooO0O0;
            this.OooO0O0 = oooO00o;
        }

        @Override // com.ninja.engine.C5312ut.OooO0OO
        @SuppressLint({"MissingPermission"})
        public boolean OooO00o() {
            this.OooO00o = this.OooO0OO.get().getActiveNetwork() != null;
            try {
                this.OooO0OO.get().registerDefaultNetworkCallback(this.OooO0Oo);
                return true;
            } catch (RuntimeException unused) {
                Log.isLoggable("ConnectivityMonitor", 5);
                return false;
            }
        }

        @Override // com.ninja.engine.C5312ut.OooO0OO
        public void OooO0O0() {
            this.OooO0OO.get().unregisterNetworkCallback(this.OooO0Oo);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ut$OooO0o0, reason: case insensitive filesystem */
    public static final class C5314OooO0o0 implements OooO0OO {
        public static final Executor OooO0oO = AsyncTask.SERIAL_EXECUTOR;
        public final Context OooO00o;
        public final InterfaceC3233oO00o0oO.OooO00o OooO0O0;
        public final C4330oo0o0oO.OooO0O0<ConnectivityManager> OooO0OO;
        public volatile boolean OooO0Oo;
        public final BroadcastReceiver OooO0o = new OooO00o();
        public volatile boolean OooO0o0;

        /* JADX INFO: renamed from: com.ninja.engine.ut$OooO0o0$OooO00o */
        public class OooO00o extends BroadcastReceiver {
            public OooO00o() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(@InterfaceC1485da Context context, Intent intent) {
                C5314OooO0o0.this.OooO0o0();
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.ut$OooO0o0$OooO0O0 */
        public class OooO0O0 implements Runnable {
            public OooO0O0() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C5314OooO0o0 c5314OooO0o0 = C5314OooO0o0.this;
                c5314OooO0o0.OooO0Oo = c5314OooO0o0.OooO0OO();
                try {
                    C5314OooO0o0 c5314OooO0o1 = C5314OooO0o0.this;
                    c5314OooO0o1.OooO00o.registerReceiver(c5314OooO0o1.OooO0o, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                    C5314OooO0o0.this.OooO0o0 = true;
                } catch (SecurityException unused) {
                    Log.isLoggable("ConnectivityMonitor", 5);
                    C5314OooO0o0.this.OooO0o0 = false;
                }
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.ut$OooO0o0$OooO0OO */
        public class OooO0OO implements Runnable {
            public OooO0OO() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (C5314OooO0o0.this.OooO0o0) {
                    C5314OooO0o0.this.OooO0o0 = false;
                    C5314OooO0o0 c5314OooO0o0 = C5314OooO0o0.this;
                    c5314OooO0o0.OooO00o.unregisterReceiver(c5314OooO0o0.OooO0o);
                }
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.ut$OooO0o0$OooO0Oo, reason: case insensitive filesystem */
        public class RunnableC5315OooO0Oo implements Runnable {
            public RunnableC5315OooO0Oo() {
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean z = C5314OooO0o0.this.OooO0Oo;
                C5314OooO0o0 c5314OooO0o0 = C5314OooO0o0.this;
                c5314OooO0o0.OooO0Oo = c5314OooO0o0.OooO0OO();
                if (z != C5314OooO0o0.this.OooO0Oo) {
                    if (Log.isLoggable("ConnectivityMonitor", 3)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("connectivity changed, isConnected: ");
                        sb.append(C5314OooO0o0.this.OooO0Oo);
                    }
                    C5314OooO0o0 c5314OooO0o1 = C5314OooO0o0.this;
                    c5314OooO0o1.OooO0Oo(c5314OooO0o1.OooO0Oo);
                }
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.ut$OooO0o0$OooO0o0, reason: collision with other inner class name */
        public class RunnableC0146OooO0o0 implements Runnable {
            public final /* synthetic */ boolean OooOOoo;

            public RunnableC0146OooO0o0(boolean z) {
                this.OooOOoo = z;
            }

            @Override // java.lang.Runnable
            public void run() {
                C5314OooO0o0.this.OooO0O0.OooO00o(this.OooOOoo);
            }
        }

        public C5314OooO0o0(Context context, C4330oo0o0oO.OooO0O0<ConnectivityManager> oooO0O0, InterfaceC3233oO00o0oO.OooO00o oooO00o) {
            this.OooO00o = context.getApplicationContext();
            this.OooO0OO = oooO0O0;
            this.OooO0O0 = oooO00o;
        }

        @Override // com.ninja.engine.C5312ut.OooO0OO
        public boolean OooO00o() {
            OooO0oO.execute(new OooO0O0());
            return true;
        }

        @Override // com.ninja.engine.C5312ut.OooO0OO
        public void OooO0O0() {
            OooO0oO.execute(new OooO0OO());
        }

        @SuppressLint({"MissingPermission"})
        public boolean OooO0OO() {
            try {
                NetworkInfo activeNetworkInfo = this.OooO0OO.get().getActiveNetworkInfo();
                return activeNetworkInfo != null && activeNetworkInfo.isConnected();
            } catch (RuntimeException unused) {
                Log.isLoggable("ConnectivityMonitor", 5);
                return true;
            }
        }

        public void OooO0Oo(boolean z) {
            C1465dF.OooOoO0(new RunnableC0146OooO0o0(z));
        }

        public void OooO0o0() {
            OooO0oO.execute(new RunnableC5315OooO0Oo());
        }
    }

    public C5312ut(@InterfaceC1485da Context context) {
        C4330oo0o0oO.OooO0O0 oooO0O0OooO00o = C4330oo0o0oO.OooO00o(new OooO00o(context));
        OooO0O0 oooO0O0 = new OooO0O0();
        this.OooO00o = Build.VERSION.SDK_INT >= 24 ? new C5313OooO0Oo(oooO0O0OooO00o, oooO0O0) : new C5314OooO0o0(context, oooO0O0OooO00o, oooO0O0);
    }

    public static C5312ut OooO00o(@InterfaceC1485da Context context) {
        if (OooO0Oo == null) {
            synchronized (C5312ut.class) {
                try {
                    if (OooO0Oo == null) {
                        OooO0Oo = new C5312ut(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return OooO0Oo;
    }

    @PH
    public static void OooO0o0() {
        OooO0Oo = null;
    }

    @InterfaceC4385oo0ooo("this")
    public final void OooO0O0() {
        if (this.OooO0OO || this.OooO0O0.isEmpty()) {
            return;
        }
        this.OooO0OO = this.OooO00o.OooO00o();
    }

    @InterfaceC4385oo0ooo("this")
    public final void OooO0OO() {
        if (this.OooO0OO && this.OooO0O0.isEmpty()) {
            this.OooO00o.OooO0O0();
            this.OooO0OO = false;
        }
    }

    public synchronized void OooO0Oo(InterfaceC3233oO00o0oO.OooO00o oooO00o) {
        this.OooO0O0.add(oooO00o);
        OooO0O0();
    }

    public synchronized void OooO0o(InterfaceC3233oO00o0oO.OooO00o oooO00o) {
        this.OooO0O0.remove(oooO00o);
        OooO0OO();
    }
}
