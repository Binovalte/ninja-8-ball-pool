package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.AbstractC0265OooO0oo;
import androidx.lifecycle.ProcessLifecycleInitializer;
import com.ninja.engine.C2529o00oOOoO;
import com.ninja.engine.C3222oO00o00o;
import com.ninja.engine.C4865ooooO000;
import com.ninja.engine.C5590zA;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1300am;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC1612fK;
import com.ninja.engine.InterfaceC4624ooOo0oOO;
import com.ninja.engine.InterfaceC4892ooooOoOo;
import com.ninja.engine.O0O000O;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements InterfaceC4624ooOo0oOO<Boolean> {
    public static final long OooO00o = 500;
    public static final String OooO0O0 = "EmojiCompatInitializer";

    @InterfaceC1300am(19)
    public static class OooO00o extends androidx.emoji2.text.OooO0OO.OooO0Oo {
        public OooO00o(Context context) {
            super(new OooO0O0(context));
            OooO0o(1);
        }
    }

    @InterfaceC1300am(19)
    public static class OooO0O0 implements androidx.emoji2.text.OooO0OO.OooOO0 {
        public final Context OooO00o;

        public class OooO00o extends androidx.emoji2.text.OooO0OO.OooOO0O {
            public final /* synthetic */ androidx.emoji2.text.OooO0OO.OooOO0O OooO00o;
            public final /* synthetic */ ThreadPoolExecutor OooO0O0;

            public OooO00o(androidx.emoji2.text.OooO0OO.OooOO0O oooOO0O, ThreadPoolExecutor threadPoolExecutor) {
                this.OooO00o = oooOO0O;
                this.OooO0O0 = threadPoolExecutor;
            }

            @Override // androidx.emoji2.text.OooO0OO.OooOO0O
            public void OooO00o(@InterfaceC0711Ka Throwable th) {
                try {
                    this.OooO00o.OooO00o(th);
                } finally {
                    this.OooO0O0.shutdown();
                }
            }

            @Override // androidx.emoji2.text.OooO0OO.OooOO0O
            public void OooO0O0(@InterfaceC1485da OooO0o oooO0o) {
                try {
                    this.OooO00o.OooO0O0(oooO0o);
                } finally {
                    this.OooO0O0.shutdown();
                }
            }
        }

        public OooO0O0(Context context) {
            this.OooO00o = context.getApplicationContext();
        }

        @Override // androidx.emoji2.text.OooO0OO.OooOO0
        public void OooO00o(@InterfaceC1485da final androidx.emoji2.text.OooO0OO.OooOO0O oooOO0O) {
            final ThreadPoolExecutor threadPoolExecutorOooO0OO = C3222oO00o00o.OooO0OO(EmojiCompatInitializer.OooO0O0);
            threadPoolExecutorOooO0OO.execute(new Runnable() { // from class: com.ninja.engine.oOOoo0OO
                @Override // java.lang.Runnable
                public final void run() {
                    this.OooOOoo.OooO0Oo(oooOO0O, threadPoolExecutorOooO0OO);
                }
            });
        }

        @InterfaceC1612fK
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public void OooO0Oo(@InterfaceC1485da androidx.emoji2.text.OooO0OO.OooOO0O oooOO0O, @InterfaceC1485da ThreadPoolExecutor threadPoolExecutor) {
            try {
                C0236OooO0o0 c0236OooO0o0OooO00o = androidx.emoji2.text.OooO00o.OooO00o(this.OooO00o);
                if (c0236OooO0o0OooO00o == null) {
                    throw new RuntimeException("EmojiCompat font provider not available on this device.");
                }
                c0236OooO0o0OooO00o.OooOOO0(threadPoolExecutor);
                c0236OooO0o0OooO00o.OooO00o().OooO00o(new OooO00o(oooOO0O, threadPoolExecutor));
            } catch (Throwable th) {
                oooOO0O.OooO00o(th);
                threadPoolExecutor.shutdown();
            }
        }
    }

    public static class OooO0OO implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                C5590zA.OooO0O0("EmojiCompat.EmojiCompatInitializer.run");
                if (androidx.emoji2.text.OooO0OO.OooOOo0()) {
                    androidx.emoji2.text.OooO0OO.OooO0OO().OooOo00();
                }
            } finally {
                C5590zA.OooO0Oo();
            }
        }
    }

    @Override // com.ninja.engine.InterfaceC4624ooOo0oOO
    @InterfaceC1485da
    public List<Class<? extends InterfaceC4624ooOo0oOO<?>>> OooO00o() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // com.ninja.engine.InterfaceC4624ooOo0oOO
    @InterfaceC1485da
    /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
    public Boolean OooO0O0(@InterfaceC1485da Context context) {
        androidx.emoji2.text.OooO0OO.OooOOOo(new OooO00o(context));
        OooO0Oo(context);
        return Boolean.TRUE;
    }

    @InterfaceC1300am(19)
    public void OooO0Oo(@InterfaceC1485da Context context) {
        final AbstractC0265OooO0oo abstractC0265OooO0ooOooO00o = ((O0O000O) C2529o00oOOoO.OooO0o0(context).OooO0o(ProcessLifecycleInitializer.class)).OooO00o();
        abstractC0265OooO0ooOooO00o.OooO00o(new InterfaceC4892ooooOoOo() { // from class: androidx.emoji2.text.EmojiCompatInitializer.1
            @Override // com.ninja.engine.InterfaceC4892ooooOoOo
            public /* synthetic */ void OooO00o(O0O000O o0o000o) {
                C4865ooooO000.OooO0OO(this, o0o000o);
            }

            @Override // com.ninja.engine.InterfaceC4892ooooOoOo
            public void OooO0O0(@InterfaceC1485da O0O000O o0o000o) {
                EmojiCompatInitializer.this.OooO0o0();
                abstractC0265OooO0ooOooO00o.OooO0Oo(this);
            }

            @Override // com.ninja.engine.InterfaceC4892ooooOoOo
            public /* synthetic */ void OooO0OO(O0O000O o0o000o) {
                C4865ooooO000.OooO00o(this, o0o000o);
            }

            @Override // com.ninja.engine.InterfaceC4892ooooOoOo
            public /* synthetic */ void onDestroy(O0O000O o0o000o) {
                C4865ooooO000.OooO0O0(this, o0o000o);
            }

            @Override // com.ninja.engine.InterfaceC4892ooooOoOo
            public /* synthetic */ void onStart(O0O000O o0o000o) {
                C4865ooooO000.OooO0o0(this, o0o000o);
            }

            @Override // com.ninja.engine.InterfaceC4892ooooOoOo
            public /* synthetic */ void onStop(O0O000O o0o000o) {
                C4865ooooO000.OooO0o(this, o0o000o);
            }
        });
    }

    @InterfaceC1300am(19)
    public void OooO0o0() {
        C3222oO00o00o.OooO0o0().postDelayed(new OooO0OO(), 500L);
    }
}
