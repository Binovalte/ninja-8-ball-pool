package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import com.ninja.engine.C1827ih;
import com.ninja.engine.C3222oO00o00o;
import com.ninja.engine.C4153oo00Ooo;
import com.ninja.engine.C4173oo00oOOO;
import com.ninja.engine.C5333v7;
import com.ninja.engine.C5590zA;
import com.ninja.engine.CC;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1300am;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC1612fK;
import com.ninja.engine.InterfaceC4385oo0ooo;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: renamed from: androidx.emoji2.text.OooO0o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0236OooO0o0 extends androidx.emoji2.text.OooO0OO.OooO0Oo {
    public static final OooO0O0 OooOO0O = new OooO0O0();

    /* JADX INFO: renamed from: androidx.emoji2.text.OooO0o0$OooO00o */
    public static class OooO00o extends AbstractC0237OooO0Oo {
        public final long OooO00o;
        public long OooO0O0;

        public OooO00o(long j) {
            this.OooO00o = j;
        }

        @Override // androidx.emoji2.text.C0236OooO0o0.AbstractC0237OooO0Oo
        public long OooO00o() {
            long j = this.OooO0O0;
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (j == 0) {
                this.OooO0O0 = jUptimeMillis;
                return 0L;
            }
            long j2 = jUptimeMillis - this.OooO0O0;
            if (j2 > this.OooO00o) {
                return -1L;
            }
            return Math.min(Math.max(j2, 1000L), this.OooO00o - j2);
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.OooO0o0$OooO0O0 */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public static class OooO0O0 {
        @InterfaceC0711Ka
        public Typeface OooO00o(@InterfaceC1485da Context context, @InterfaceC1485da C4173oo00oOOO.OooO0OO oooO0OO) throws PackageManager.NameNotFoundException {
            return C4173oo00oOOO.OooO00o(context, null, new C4173oo00oOOO.OooO0OO[]{oooO0OO});
        }

        @InterfaceC1485da
        public C4173oo00oOOO.OooO0O0 OooO0O0(@InterfaceC1485da Context context, @InterfaceC1485da C4153oo00Ooo c4153oo00Ooo) throws PackageManager.NameNotFoundException {
            return C4173oo00oOOO.OooO0O0(context, null, c4153oo00Ooo);
        }

        public void OooO0OO(@InterfaceC1485da Context context, @InterfaceC1485da Uri uri, @InterfaceC1485da ContentObserver contentObserver) {
            context.getContentResolver().registerContentObserver(uri, false, contentObserver);
        }

        public void OooO0Oo(@InterfaceC1485da Context context, @InterfaceC1485da ContentObserver contentObserver) {
            context.getContentResolver().unregisterContentObserver(contentObserver);
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.OooO0o0$OooO0OO */
    public static class OooO0OO implements androidx.emoji2.text.OooO0OO.OooOO0 {
        public static final String OooOO0o = "EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface";

        @InterfaceC4385oo0ooo("mLock")
        @InterfaceC0711Ka
        public androidx.emoji2.text.OooO0OO.OooOO0O OooO;

        @InterfaceC1485da
        public final Context OooO00o;

        @InterfaceC1485da
        public final C4153oo00Ooo OooO0O0;

        @InterfaceC1485da
        public final OooO0O0 OooO0OO;

        @InterfaceC1485da
        public final Object OooO0Oo = new Object();

        @InterfaceC4385oo0ooo("mLock")
        @InterfaceC0711Ka
        public Executor OooO0o;

        @InterfaceC4385oo0ooo("mLock")
        @InterfaceC0711Ka
        public Handler OooO0o0;

        @InterfaceC4385oo0ooo("mLock")
        @InterfaceC0711Ka
        public ThreadPoolExecutor OooO0oO;

        @InterfaceC4385oo0ooo("mLock")
        @InterfaceC0711Ka
        public AbstractC0237OooO0Oo OooO0oo;

        @InterfaceC4385oo0ooo("mLock")
        @InterfaceC0711Ka
        public ContentObserver OooOO0;

        @InterfaceC4385oo0ooo("mLock")
        @InterfaceC0711Ka
        public Runnable OooOO0O;

        /* JADX INFO: renamed from: androidx.emoji2.text.OooO0o0$OooO0OO$OooO00o */
        public class OooO00o extends ContentObserver {
            public OooO00o(Handler handler) {
                super(handler);
            }

            @Override // android.database.ContentObserver
            public void onChange(boolean z, Uri uri) {
                OooO0OO.this.OooO0Oo();
            }
        }

        public OooO0OO(@InterfaceC1485da Context context, @InterfaceC1485da C4153oo00Ooo c4153oo00Ooo, @InterfaceC1485da OooO0O0 oooO0O0) {
            C1827ih.OooOOO0(context, "Context cannot be null");
            C1827ih.OooOOO0(c4153oo00Ooo, "FontRequest cannot be null");
            this.OooO00o = context.getApplicationContext();
            this.OooO0O0 = c4153oo00Ooo;
            this.OooO0OO = oooO0O0;
        }

        @Override // androidx.emoji2.text.OooO0OO.OooOO0
        @InterfaceC1300am(19)
        public void OooO00o(@InterfaceC1485da androidx.emoji2.text.OooO0OO.OooOO0O oooOO0O) {
            C1827ih.OooOOO0(oooOO0O, "LoaderCallback cannot be null");
            synchronized (this.OooO0Oo) {
                this.OooO = oooOO0O;
            }
            OooO0Oo();
        }

        public final void OooO0O0() {
            synchronized (this.OooO0Oo) {
                try {
                    this.OooO = null;
                    ContentObserver contentObserver = this.OooOO0;
                    if (contentObserver != null) {
                        this.OooO0OO.OooO0Oo(this.OooO00o, contentObserver);
                        this.OooOO0 = null;
                    }
                    Handler handler = this.OooO0o0;
                    if (handler != null) {
                        handler.removeCallbacks(this.OooOO0O);
                    }
                    this.OooO0o0 = null;
                    ThreadPoolExecutor threadPoolExecutor = this.OooO0oO;
                    if (threadPoolExecutor != null) {
                        threadPoolExecutor.shutdown();
                    }
                    this.OooO0o = null;
                    this.OooO0oO = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @InterfaceC1300am(19)
        @InterfaceC1612fK
        public void OooO0OO() {
            synchronized (this.OooO0Oo) {
                try {
                    if (this.OooO == null) {
                        return;
                    }
                    try {
                        C4173oo00oOOO.OooO0OO oooO0OOOooO0o0 = OooO0o0();
                        int iOooO0O0 = oooO0OOOooO0o0.OooO0O0();
                        if (iOooO0O0 == 2) {
                            synchronized (this.OooO0Oo) {
                                try {
                                    AbstractC0237OooO0Oo abstractC0237OooO0Oo = this.OooO0oo;
                                    if (abstractC0237OooO0Oo != null) {
                                        long jOooO00o = abstractC0237OooO0Oo.OooO00o();
                                        if (jOooO00o >= 0) {
                                            OooO0o(oooO0OOOooO0o0.OooO0Oo(), jOooO00o);
                                            return;
                                        }
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                        if (iOooO0O0 != 0) {
                            throw new RuntimeException("fetchFonts result is not OK. (" + iOooO0O0 + C5333v7.OooO0Oo);
                        }
                        try {
                            C5590zA.OooO0O0(OooOO0o);
                            Typeface typefaceOooO00o = this.OooO0OO.OooO00o(this.OooO00o, oooO0OOOooO0o0);
                            ByteBuffer byteBufferOooO0o = CC.OooO0o(this.OooO00o, null, oooO0OOOooO0o0.OooO0Oo());
                            if (byteBufferOooO0o == null || typefaceOooO00o == null) {
                                throw new RuntimeException("Unable to open file.");
                            }
                            OooO0o oooO0oOooO0o0 = OooO0o.OooO0o0(typefaceOooO00o, byteBufferOooO0o);
                            C5590zA.OooO0Oo();
                            synchronized (this.OooO0Oo) {
                                try {
                                    androidx.emoji2.text.OooO0OO.OooOO0O oooOO0O = this.OooO;
                                    if (oooOO0O != null) {
                                        oooOO0O.OooO0O0(oooO0oOooO0o0);
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                            OooO0O0();
                        } catch (Throwable th3) {
                            C5590zA.OooO0Oo();
                            throw th3;
                        }
                    } catch (Throwable th4) {
                        synchronized (this.OooO0Oo) {
                            try {
                                androidx.emoji2.text.OooO0OO.OooOO0O oooOO0O2 = this.OooO;
                                if (oooOO0O2 != null) {
                                    oooOO0O2.OooO00o(th4);
                                }
                                OooO0O0();
                            } catch (Throwable th5) {
                                throw th5;
                            }
                        }
                    }
                } catch (Throwable th6) {
                    throw th6;
                }
            }
        }

        @InterfaceC1300am(19)
        public void OooO0Oo() {
            synchronized (this.OooO0Oo) {
                try {
                    if (this.OooO == null) {
                        return;
                    }
                    if (this.OooO0o == null) {
                        ThreadPoolExecutor threadPoolExecutorOooO0OO = C3222oO00o00o.OooO0OO("emojiCompat");
                        this.OooO0oO = threadPoolExecutorOooO0OO;
                        this.OooO0o = threadPoolExecutorOooO0OO;
                    }
                    this.OooO0o.execute(new Runnable() { // from class: com.ninja.engine.oo00OooO
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.OooOOoo.OooO0OO();
                        }
                    });
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @InterfaceC1300am(19)
        @InterfaceC1612fK
        public final void OooO0o(Uri uri, long j) {
            synchronized (this.OooO0Oo) {
                try {
                    Handler handlerOooO0o0 = this.OooO0o0;
                    if (handlerOooO0o0 == null) {
                        handlerOooO0o0 = C3222oO00o00o.OooO0o0();
                        this.OooO0o0 = handlerOooO0o0;
                    }
                    if (this.OooOO0 == null) {
                        OooO00o oooO00o = new OooO00o(handlerOooO0o0);
                        this.OooOO0 = oooO00o;
                        this.OooO0OO.OooO0OO(this.OooO00o, uri, oooO00o);
                    }
                    if (this.OooOO0O == null) {
                        this.OooOO0O = new Runnable() { // from class: com.ninja.engine.oo00Oooo
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.OooOOoo.OooO0Oo();
                            }
                        };
                    }
                    handlerOooO0o0.postDelayed(this.OooOO0O, j);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @InterfaceC1612fK
        public final C4173oo00oOOO.OooO0OO OooO0o0() {
            try {
                C4173oo00oOOO.OooO0O0 OooO0O0 = this.OooO0OO.OooO0O0(this.OooO00o, this.OooO0O0);
                if (OooO0O0.OooO0o0() == 0) {
                    C4173oo00oOOO.OooO0OO[] oooO0OOArrOooO0OO = OooO0O0.OooO0OO();
                    if (oooO0OOArrOooO0OO == null || oooO0OOArrOooO0OO.length == 0) {
                        throw new RuntimeException("fetchFonts failed (empty result)");
                    }
                    return oooO0OOArrOooO0OO[0];
                }
                throw new RuntimeException("fetchFonts failed (" + OooO0O0.OooO0o0() + C5333v7.OooO0Oo);
            } catch (PackageManager.NameNotFoundException e) {
                throw new RuntimeException("provider not found", e);
            }
        }

        public void OooO0oO(@InterfaceC1485da Executor executor) {
            synchronized (this.OooO0Oo) {
                this.OooO0o = executor;
            }
        }

        public void OooO0oo(@InterfaceC0711Ka AbstractC0237OooO0Oo abstractC0237OooO0Oo) {
            synchronized (this.OooO0Oo) {
                this.OooO0oo = abstractC0237OooO0Oo;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.OooO0o0$OooO0Oo, reason: case insensitive filesystem */
    public static abstract class AbstractC0237OooO0Oo {
        public abstract long OooO00o();
    }

    public C0236OooO0o0(@InterfaceC1485da Context context, @InterfaceC1485da C4153oo00Ooo c4153oo00Ooo) {
        super(new OooO0OO(context, c4153oo00Ooo, OooOO0O));
    }

    @InterfaceC1485da
    @Deprecated
    public C0236OooO0o0 OooOO0o(@InterfaceC0711Ka Handler handler) {
        if (handler == null) {
            return this;
        }
        OooOOO0(C3222oO00o00o.OooO0O0(handler));
        return this;
    }

    @InterfaceC1485da
    public C0236OooO0o0 OooOOO(@InterfaceC0711Ka AbstractC0237OooO0Oo abstractC0237OooO0Oo) {
        ((OooO0OO) OooO00o()).OooO0oo(abstractC0237OooO0Oo);
        return this;
    }

    @InterfaceC1485da
    public C0236OooO0o0 OooOOO0(@InterfaceC1485da Executor executor) {
        ((OooO0OO) OooO00o()).OooO0oO(executor);
        return this;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public C0236OooO0o0(@InterfaceC1485da Context context, @InterfaceC1485da C4153oo00Ooo c4153oo00Ooo, @InterfaceC1485da OooO0O0 oooO0O0) {
        super(new OooO0OO(context, c4153oo00Ooo, oooO0O0));
    }
}
