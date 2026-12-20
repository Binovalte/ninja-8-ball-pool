package androidx.activity;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.activity.result.ActivityResultRegistry;
import androidx.lifecycle.AbstractC0265OooO0oo;
import androidx.lifecycle.C0266OooOO0o;
import androidx.lifecycle.C0271OooOOoo;
import androidx.lifecycle.C0274OooOo0O;
import androidx.lifecycle.FragmentC0270OooOOo0;
import androidx.lifecycle.InterfaceC0264OooO0oO;
import androidx.lifecycle.OooOO0O;
import androidx.lifecycle.OooOo00;
import com.ninja.engine.AbstractC2319o000OooO;
import com.ninja.engine.AbstractC2332o000o00O;
import com.ninja.engine.AbstractC3378oO0o0o0;
import com.ninja.engine.ActivityC3211oO00OoO0;
import com.ninja.engine.C1321b6;
import com.ninja.engine.C1354bg;
import com.ninja.engine.C1736hE;
import com.ninja.engine.C1834io;
import com.ninja.engine.C1877jH;
import com.ninja.engine.C1976kH;
import com.ninja.engine.C2043lH;
import com.ninja.engine.C2107mH;
import com.ninja.engine.C2298o000OOo0;
import com.ninja.engine.C2310o000Oo0o;
import com.ninja.engine.C2320o000Oooo;
import com.ninja.engine.C3146oH;
import com.ninja.engine.C3283oO0O0o0O;
import com.ninja.engine.C4228oo0O0oo;
import com.ninja.engine.C4696ooOoooOO;
import com.ninja.engine.C5396wA;
import com.ninja.engine.FG;
import com.ninja.engine.GG;
import com.ninja.engine.I7;
import com.ninja.engine.InterfaceC0688Jb;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC0769Mb;
import com.ninja.engine.InterfaceC0799Nb;
import com.ninja.engine.InterfaceC1041Sb;
import com.ninja.engine.InterfaceC1064Tb;
import com.ninja.engine.InterfaceC1118Vb;
import com.ninja.engine.InterfaceC1300am;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC1487dc;
import com.ninja.engine.InterfaceC1853j6;
import com.ninja.engine.InterfaceC1909jo;
import com.ninja.engine.InterfaceC2316o000OoOo;
import com.ninja.engine.InterfaceC2318o000Ooo0;
import com.ninja.engine.InterfaceC2333o000o00o;
import com.ninja.engine.InterfaceC2877o0o000O0;
import com.ninja.engine.InterfaceC3277oO0O0Oo;
import com.ninja.engine.InterfaceC3578oOOO0o0;
import com.ninja.engine.InterfaceC3798oOo00oO0;
import com.ninja.engine.InterfaceC3816oOo0oooO;
import com.ninja.engine.InterfaceC4231oo0O0ooo;
import com.ninja.engine.InterfaceC4236oo0OO00o;
import com.ninja.engine.InterfaceC5202t0;
import com.ninja.engine.O00O00OO;
import com.ninja.engine.O0O000O;
import com.ninja.engine.O7;
import com.ninja.engine.Y5;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class ComponentActivity extends ActivityC3211oO00OoO0 implements InterfaceC3277oO0O0Oo, O0O000O, GG, InterfaceC0264OooO0oO, InterfaceC1909jo, InterfaceC0688Jb, InterfaceC2333o000o00o, InterfaceC2318o000Ooo0, InterfaceC0769Mb, InterfaceC1487dc, InterfaceC1064Tb, InterfaceC1041Sb, InterfaceC1118Vb, Y5, InterfaceC4231oo0O0ooo {
    public static final String Oooo0oO = "android:support:activity-result";
    public final C1834io OooOo;
    public final C3283oO0O0o0O OooOo0;
    public final C1321b6 OooOo0O;
    public final C0266OooOO0o OooOo0o;
    public C0274OooOo0O.OooO0O0 OooOoO;
    public FG OooOoO0;
    public OnBackPressedDispatcher OooOoOO;

    @InterfaceC1485da
    public final C4228oo0O0oo OooOoo;
    public final OooO0o OooOoo0;

    @O00O00OO
    public int OooOooO;
    public final AtomicInteger OooOooo;
    public final CopyOnWriteArrayList<InterfaceC3798oOo00oO0<Intent>> Oooo0;
    public final ActivityResultRegistry Oooo000;
    public final CopyOnWriteArrayList<InterfaceC3798oOo00oO0<Configuration>> Oooo00O;
    public final CopyOnWriteArrayList<InterfaceC3798oOo00oO0<Integer>> Oooo00o;
    public final CopyOnWriteArrayList<InterfaceC3798oOo00oO0<I7>> Oooo0O0;
    public final CopyOnWriteArrayList<InterfaceC3798oOo00oO0<C1354bg>> Oooo0OO;
    public boolean Oooo0o;
    public boolean Oooo0o0;

    public class OooO00o extends ActivityResultRegistry {

        /* JADX INFO: renamed from: androidx.activity.ComponentActivity$OooO00o$OooO00o, reason: collision with other inner class name */
        public class RunnableC0000OooO00o implements Runnable {
            public final /* synthetic */ int OooOOoo;
            public final /* synthetic */ AbstractC2319o000OooO.OooO00o OooOo00;

            public RunnableC0000OooO00o(int i, AbstractC2319o000OooO.OooO00o oooO00o) {
                this.OooOOoo = i;
                this.OooOo00 = oooO00o;
            }

            @Override // java.lang.Runnable
            public void run() {
                OooO00o.this.OooO0OO(this.OooOOoo, this.OooOo00.OooO00o());
            }
        }

        public class OooO0O0 implements Runnable {
            public final /* synthetic */ int OooOOoo;
            public final /* synthetic */ IntentSender.SendIntentException OooOo00;

            public OooO0O0(int i, IntentSender.SendIntentException sendIntentException) {
                this.OooOOoo = i;
                this.OooOo00 = sendIntentException;
            }

            @Override // java.lang.Runnable
            public void run() {
                OooO00o.this.OooO0O0(this.OooOOoo, 0, new Intent().setAction(C2320o000Oooo.OooOOO.OooO0O0).putExtra(C2320o000Oooo.OooOOO.OooO0Oo, this.OooOo00));
            }
        }

        public OooO00o() {
        }

        @Override // androidx.activity.result.ActivityResultRegistry
        public <I, O> void OooO0o(int i, @InterfaceC1485da AbstractC2319o000OooO<I, O> abstractC2319o000OooO, I i2, @InterfaceC0711Ka C2310o000Oo0o c2310o000Oo0o) {
            Bundle bundleOooOOO;
            ComponentActivity componentActivity = ComponentActivity.this;
            AbstractC2319o000OooO.OooO00o<O> oooO00oOooO0O0 = abstractC2319o000OooO.OooO0O0(componentActivity, i2);
            if (oooO00oOooO0O0 != null) {
                new Handler(Looper.getMainLooper()).post(new RunnableC0000OooO00o(i, oooO00oOooO0O0));
                return;
            }
            Intent intentOooO00o = abstractC2319o000OooO.OooO00o(componentActivity, i2);
            if (intentOooO00o.getExtras() != null && intentOooO00o.getExtras().getClassLoader() == null) {
                intentOooO00o.setExtrasClassLoader(componentActivity.getClassLoader());
            }
            if (intentOooO00o.hasExtra(C2320o000Oooo.OooOOO0.OooO0O0)) {
                Bundle bundleExtra = intentOooO00o.getBundleExtra(C2320o000Oooo.OooOOO0.OooO0O0);
                intentOooO00o.removeExtra(C2320o000Oooo.OooOOO0.OooO0O0);
                bundleOooOOO = bundleExtra;
            } else {
                bundleOooOOO = c2310o000Oo0o != null ? c2310o000Oo0o.OooOOO() : null;
            }
            if (C2320o000Oooo.OooOO0O.OooO0O0.equals(intentOooO00o.getAction())) {
                String[] stringArrayExtra = intentOooO00o.getStringArrayExtra(C2320o000Oooo.OooOO0O.OooO0OO);
                if (stringArrayExtra == null) {
                    stringArrayExtra = new String[0];
                }
                C2298o000OOo0.Oooo0oO(componentActivity, stringArrayExtra, i);
                return;
            }
            if (!C2320o000Oooo.OooOOO.OooO0O0.equals(intentOooO00o.getAction())) {
                C2298o000OOo0.OoooOO0(componentActivity, intentOooO00o, i, bundleOooOOO);
                return;
            }
            C4696ooOoooOO c4696ooOoooOO = (C4696ooOoooOO) intentOooO00o.getParcelableExtra(C2320o000Oooo.OooOOO.OooO0OO);
            try {
                C2298o000OOo0.o000oOoO(componentActivity, c4696ooOoooOO.OooO0oo(), i, c4696ooOoooOO.OooO00o(), c4696ooOoooOO.OooO0O0(), c4696ooOoooOO.OooO0oO(), 0, bundleOooOOO);
            } catch (IntentSender.SendIntentException e) {
                new Handler(Looper.getMainLooper()).post(new OooO0O0(i, e));
            }
        }
    }

    public class OooO0O0 implements Runnable {
        public OooO0O0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ComponentActivity.super.onBackPressed();
            } catch (IllegalStateException e) {
                if (!TextUtils.equals(e.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                    throw e;
                }
            } catch (NullPointerException e2) {
                if (!TextUtils.equals(e2.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                    throw e2;
                }
            }
        }
    }

    @InterfaceC1300am(19)
    public static class OooO0OO {
        public static void OooO00o(View view) {
            view.cancelPendingInputEvents();
        }
    }

    /* JADX INFO: renamed from: androidx.activity.ComponentActivity$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC1300am(33)
    public static class C0160OooO0Oo {
        @InterfaceC3578oOOO0o0
        public static OnBackInvokedDispatcher OooO00o(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }
    }

    public interface OooO0o extends Executor {
        void OooO0oo();

        void o00oO0O(@InterfaceC1485da View view);
    }

    /* JADX INFO: renamed from: androidx.activity.ComponentActivity$OooO0o0, reason: case insensitive filesystem */
    public static final class C0161OooO0o0 {
        public Object OooO00o;
        public FG OooO0O0;
    }

    /* JADX INFO: renamed from: androidx.activity.ComponentActivity$OooO0oO, reason: case insensitive filesystem */
    @InterfaceC1300am(16)
    public class ViewTreeObserverOnDrawListenerC0162OooO0oO implements OooO0o, ViewTreeObserver.OnDrawListener, Runnable {
        public final long OooOOoo = SystemClock.uptimeMillis() + 10000;
        public boolean OooOo0 = false;
        public Runnable OooOo00;

        public ViewTreeObserverOnDrawListenerC0162OooO0oO() {
        }

        public final /* synthetic */ void OooO0O0() {
            Runnable runnable = this.OooOo00;
            if (runnable != null) {
                runnable.run();
                this.OooOo00 = null;
            }
        }

        @Override // androidx.activity.ComponentActivity.OooO0o
        public void OooO0oo() {
            ComponentActivity.this.getWindow().getDecorView().removeCallbacks(this);
            ComponentActivity.this.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.OooOo00 = runnable;
            View decorView = ComponentActivity.this.getWindow().getDecorView();
            if (!this.OooOo0) {
                decorView.postOnAnimation(new Runnable() { // from class: com.ninja.engine.oO00OoO
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.OooOOoo.OooO0O0();
                    }
                });
            } else if (Looper.myLooper() == Looper.getMainLooper()) {
                decorView.invalidate();
            } else {
                decorView.postInvalidate();
            }
        }

        @Override // androidx.activity.ComponentActivity.OooO0o
        public void o00oO0O(@InterfaceC1485da View view) {
            if (this.OooOo0) {
                return;
            }
            this.OooOo0 = true;
            view.getViewTreeObserver().addOnDrawListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public void onDraw() {
            Runnable runnable = this.OooOo00;
            if (runnable != null) {
                runnable.run();
                this.OooOo00 = null;
                if (!ComponentActivity.this.OooOoo.OooO0o0()) {
                    return;
                }
            } else if (SystemClock.uptimeMillis() <= this.OooOOoo) {
                return;
            }
            this.OooOo0 = false;
            ComponentActivity.this.getWindow().getDecorView().post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            ComponentActivity.this.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
        }
    }

    /* JADX INFO: renamed from: androidx.activity.ComponentActivity$OooO0oo, reason: case insensitive filesystem */
    public static class C0163OooO0oo implements OooO0o {
        public final Handler OooOOoo = OooO00o();

        @InterfaceC1485da
        public final Handler OooO00o() {
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper == null) {
                looperMyLooper = Looper.getMainLooper();
            }
            return new Handler(looperMyLooper);
        }

        @Override // androidx.activity.ComponentActivity.OooO0o
        public void OooO0oo() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.OooOOoo.postAtFrontOfQueue(runnable);
        }

        @Override // androidx.activity.ComponentActivity.OooO0o
        public void o00oO0O(@InterfaceC1485da View view) {
        }
    }

    public ComponentActivity() {
        this.OooOo0 = new C3283oO0O0o0O();
        this.OooOo0O = new C1321b6(new Runnable() { // from class: com.ninja.engine.oO00Oo0
            @Override // java.lang.Runnable
            public final void run() {
                this.OooOOoo.OooOoo();
            }
        });
        this.OooOo0o = new C0266OooOO0o(this);
        C1834io c1834ioOooO00o = C1834io.OooO00o(this);
        this.OooOo = c1834ioOooO00o;
        this.OooOoOO = null;
        OooO0o oooO0oOoooOO0 = OoooOO0();
        this.OooOoo0 = oooO0oOoooOO0;
        this.OooOoo = new C4228oo0O0oo(oooO0oOoooOO0, new InterfaceC4236oo0OO00o() { // from class: com.ninja.engine.oO00Oo0O
            @Override // com.ninja.engine.InterfaceC4236oo0OO00o
            public final Object OooOO0O() {
                return this.OooOOoo.OoooOo0();
            }
        });
        this.OooOooo = new AtomicInteger();
        this.Oooo000 = new OooO00o();
        this.Oooo00O = new CopyOnWriteArrayList<>();
        this.Oooo00o = new CopyOnWriteArrayList<>();
        this.Oooo0 = new CopyOnWriteArrayList<>();
        this.Oooo0O0 = new CopyOnWriteArrayList<>();
        this.Oooo0OO = new CopyOnWriteArrayList<>();
        this.Oooo0o0 = false;
        this.Oooo0o = false;
        if (OooO00o() == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
        }
        int i = Build.VERSION.SDK_INT;
        OooO00o().OooO00o(new OooOO0O() { // from class: androidx.activity.ComponentActivity.2
            @Override // androidx.lifecycle.OooOO0O
            public void OooO0Oo(@InterfaceC1485da O0O000O o0o000o, @InterfaceC1485da AbstractC0265OooO0oo.OooO00o oooO00o) {
                if (oooO00o == AbstractC0265OooO0oo.OooO00o.ON_STOP) {
                    Window window = ComponentActivity.this.getWindow();
                    View viewPeekDecorView = window != null ? window.peekDecorView() : null;
                    if (viewPeekDecorView != null) {
                        OooO0OO.OooO00o(viewPeekDecorView);
                    }
                }
            }
        });
        OooO00o().OooO00o(new OooOO0O() { // from class: androidx.activity.ComponentActivity.3
            @Override // androidx.lifecycle.OooOO0O
            public void OooO0Oo(@InterfaceC1485da O0O000O o0o000o, @InterfaceC1485da AbstractC0265OooO0oo.OooO00o oooO00o) {
                if (oooO00o == AbstractC0265OooO0oo.OooO00o.ON_DESTROY) {
                    ComponentActivity.this.OooOo0.OooO0O0();
                    if (!ComponentActivity.this.isChangingConfigurations()) {
                        ComponentActivity.this.OooOo00().OooO00o();
                    }
                    ComponentActivity.this.OooOoo0.OooO0oo();
                }
            }
        });
        OooO00o().OooO00o(new OooOO0O() { // from class: androidx.activity.ComponentActivity.4
            @Override // androidx.lifecycle.OooOO0O
            public void OooO0Oo(@InterfaceC1485da O0O000O o0o000o, @InterfaceC1485da AbstractC0265OooO0oo.OooO00o oooO00o) {
                ComponentActivity.this.o000oOoO();
                ComponentActivity.this.OooO00o().OooO0Oo(this);
            }
        });
        c1834ioOooO00o.OooO0OO();
        C0271OooOOoo.OooO0OO(this);
        if (i <= 23) {
            OooO00o().OooO00o(new ImmLeaksCleaner(this));
        }
        OooOo().OooOO0(Oooo0oO, new androidx.savedstate.OooO00o.OooO0OO() { // from class: com.ninja.engine.oO00Oo0o
            @Override // androidx.savedstate.OooO00o.OooO0OO
            public final Bundle OooO00o() {
                return this.OooO00o.OoooOoO();
            }
        });
        OooOOo(new InterfaceC0799Nb() { // from class: com.ninja.engine.oO00Oo
            @Override // com.ninja.engine.InterfaceC0799Nb
            public final void OooO00o(Context context) {
                this.OooO00o.OoooOoo(context);
            }
        });
    }

    @Override // com.ninja.engine.InterfaceC4231oo0O0ooo
    @InterfaceC1485da
    public C4228oo0O0oo OooO() {
        return this.OooOoo;
    }

    @Override // com.ninja.engine.ActivityC3211oO00OoO0, com.ninja.engine.O0O000O
    @InterfaceC1485da
    public AbstractC0265OooO0oo OooO00o() {
        return this.OooOo0o;
    }

    @Override // com.ninja.engine.InterfaceC1487dc
    public final void OooO0O0(@InterfaceC1485da InterfaceC3798oOo00oO0<Integer> interfaceC3798oOo00oO0) {
        this.Oooo00o.add(interfaceC3798oOo00oO0);
    }

    @Override // com.ninja.engine.Y5
    @SuppressLint({"LambdaLast"})
    public void OooO0OO(@InterfaceC1485da InterfaceC1853j6 interfaceC1853j6, @InterfaceC1485da O0O000O o0o000o, @InterfaceC1485da AbstractC0265OooO0oo.OooO0O0 oooO0O0) {
        this.OooOo0O.OooO0o0(interfaceC1853j6, o0o000o, oooO0O0);
    }

    @Override // com.ninja.engine.InterfaceC2318o000Ooo0
    @InterfaceC1485da
    public final <I, O> AbstractC2332o000o00O<I> OooO0o(@InterfaceC1485da AbstractC2319o000OooO<I, O> abstractC2319o000OooO, @InterfaceC1485da InterfaceC2316o000OoOo<O> interfaceC2316o000OoOo) {
        return OooOoo0(abstractC2319o000OooO, this.Oooo000, interfaceC2316o000OoOo);
    }

    @Override // com.ninja.engine.InterfaceC0688Jb
    @InterfaceC1485da
    public final OnBackPressedDispatcher OooO0o0() {
        if (this.OooOoOO == null) {
            this.OooOoOO = new OnBackPressedDispatcher(new OooO0O0());
            OooO00o().OooO00o(new OooOO0O() { // from class: androidx.activity.ComponentActivity.6
                @Override // androidx.lifecycle.OooOO0O
                public void OooO0Oo(@InterfaceC1485da O0O000O o0o000o, @InterfaceC1485da AbstractC0265OooO0oo.OooO00o oooO00o) {
                    if (oooO00o != AbstractC0265OooO0oo.OooO00o.ON_CREATE || Build.VERSION.SDK_INT < 33) {
                        return;
                    }
                    ComponentActivity.this.OooOoOO.OooOOoo(C0160OooO0Oo.OooO00o((ComponentActivity) o0o000o));
                }
            });
        }
        return this.OooOoOO;
    }

    @Override // com.ninja.engine.InterfaceC1041Sb
    public final void OooO0oO(@InterfaceC1485da InterfaceC3798oOo00oO0<I7> interfaceC3798oOo00oO0) {
        this.Oooo0O0.remove(interfaceC3798oOo00oO0);
    }

    @Override // com.ninja.engine.InterfaceC1041Sb
    public final void OooO0oo(@InterfaceC1485da InterfaceC3798oOo00oO0<I7> interfaceC3798oOo00oO0) {
        this.Oooo0O0.add(interfaceC3798oOo00oO0);
    }

    @Override // com.ninja.engine.InterfaceC0769Mb
    public final void OooOO0(@InterfaceC1485da InterfaceC3798oOo00oO0<Configuration> interfaceC3798oOo00oO0) {
        this.Oooo00O.remove(interfaceC3798oOo00oO0);
    }

    @Override // androidx.lifecycle.InterfaceC0264OooO0oO
    @InterfaceC1485da
    @InterfaceC2877o0o000O0
    public AbstractC3378oO0o0o0 OooOOO() {
        O7 o7 = new O7();
        if (getApplication() != null) {
            o7.OooO0OO(C0274OooOo0O.OooO00o.OooO, getApplication());
        }
        o7.OooO0OO(C0271OooOOoo.OooO0OO, this);
        o7.OooO0OO(C0271OooOOoo.OooO0Oo, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            o7.OooO0OO(C0271OooOOoo.OooO0o0, getIntent().getExtras());
        }
        return o7;
    }

    @Override // androidx.lifecycle.InterfaceC0264OooO0oO
    @InterfaceC1485da
    public C0274OooOo0O.OooO0O0 OooOOO0() {
        if (this.OooOoO == null) {
            this.OooOoO = new OooOo00(getApplication(), this, getIntent() != null ? getIntent().getExtras() : null);
        }
        return this.OooOoO;
    }

    @Override // com.ninja.engine.InterfaceC3277oO0O0Oo
    @InterfaceC0711Ka
    public Context OooOOOO() {
        return this.OooOo0.OooO0Oo();
    }

    @Override // com.ninja.engine.InterfaceC3277oO0O0Oo
    public final void OooOOo(@InterfaceC1485da InterfaceC0799Nb interfaceC0799Nb) {
        this.OooOo0.OooO00o(interfaceC0799Nb);
    }

    @Override // com.ninja.engine.InterfaceC2333o000o00o
    @InterfaceC1485da
    public final ActivityResultRegistry OooOOo0() {
        return this.Oooo000;
    }

    @Override // com.ninja.engine.InterfaceC1909jo
    @InterfaceC1485da
    public final androidx.savedstate.OooO00o OooOo() {
        return this.OooOo.OooO0O0();
    }

    @Override // com.ninja.engine.Y5
    public void OooOo0(@InterfaceC1485da InterfaceC1853j6 interfaceC1853j6) {
        this.OooOo0O.OooOO0o(interfaceC1853j6);
    }

    @Override // com.ninja.engine.GG
    @InterfaceC1485da
    public FG OooOo00() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        o000oOoO();
        return this.OooOoO0;
    }

    @Override // com.ninja.engine.InterfaceC1118Vb
    public final void OooOo0O(@InterfaceC1485da InterfaceC3798oOo00oO0<C1354bg> interfaceC3798oOo00oO0) {
        this.Oooo0OO.remove(interfaceC3798oOo00oO0);
    }

    @Override // com.ninja.engine.InterfaceC1064Tb
    public final void OooOo0o(@InterfaceC1485da InterfaceC3798oOo00oO0<Intent> interfaceC3798oOo00oO0) {
        this.Oooo0.add(interfaceC3798oOo00oO0);
    }

    @Override // com.ninja.engine.InterfaceC1064Tb
    public final void OooOoO(@InterfaceC1485da InterfaceC3798oOo00oO0<Intent> interfaceC3798oOo00oO0) {
        this.Oooo0.remove(interfaceC3798oOo00oO0);
    }

    @Override // com.ninja.engine.InterfaceC1487dc
    public final void OooOoO0(@InterfaceC1485da InterfaceC3798oOo00oO0<Integer> interfaceC3798oOo00oO0) {
        this.Oooo00o.remove(interfaceC3798oOo00oO0);
    }

    @Override // com.ninja.engine.Y5
    public void OooOoo() {
        invalidateOptionsMenu();
    }

    @Override // com.ninja.engine.InterfaceC2318o000Ooo0
    @InterfaceC1485da
    public final <I, O> AbstractC2332o000o00O<I> OooOoo0(@InterfaceC1485da AbstractC2319o000OooO<I, O> abstractC2319o000OooO, @InterfaceC1485da ActivityResultRegistry activityResultRegistry, @InterfaceC1485da InterfaceC2316o000OoOo<O> interfaceC2316o000OoOo) {
        return activityResultRegistry.OooOO0("activity_rq#" + this.OooOooo.getAndIncrement(), this, abstractC2319o000OooO, interfaceC2316o000OoOo);
    }

    @Override // com.ninja.engine.InterfaceC0769Mb
    public final void OooOooO(@InterfaceC1485da InterfaceC3798oOo00oO0<Configuration> interfaceC3798oOo00oO0) {
        this.Oooo00O.add(interfaceC3798oOo00oO0);
    }

    @Override // com.ninja.engine.Y5
    public void OooOooo(@InterfaceC1485da InterfaceC1853j6 interfaceC1853j6, @InterfaceC1485da O0O000O o0o000o) {
        this.OooOo0O.OooO0Oo(interfaceC1853j6, o0o000o);
    }

    @Override // com.ninja.engine.Y5
    public void Oooo000(@InterfaceC1485da InterfaceC1853j6 interfaceC1853j6) {
        this.OooOo0O.OooO0OO(interfaceC1853j6);
    }

    @Override // com.ninja.engine.InterfaceC3277oO0O0Oo
    public final void Oooo00O(@InterfaceC1485da InterfaceC0799Nb interfaceC0799Nb) {
        this.OooOo0.OooO0o0(interfaceC0799Nb);
    }

    @Override // com.ninja.engine.InterfaceC1118Vb
    public final void Oooo00o(@InterfaceC1485da InterfaceC3798oOo00oO0<C1354bg> interfaceC3798oOo00oO0) {
        this.Oooo0OO.add(interfaceC3798oOo00oO0);
    }

    public final OooO0o OoooOO0() {
        return new ViewTreeObserverOnDrawListenerC0162OooO0oO();
    }

    @InterfaceC0711Ka
    @Deprecated
    public Object OoooOOO() {
        C0161OooO0o0 c0161OooO0o0 = (C0161OooO0o0) getLastNonConfigurationInstance();
        if (c0161OooO0o0 != null) {
            return c0161OooO0o0.OooO00o;
        }
        return null;
    }

    @InterfaceC2877o0o000O0
    public void OoooOOo() {
        C1976kH.OooO0O0(getWindow().getDecorView(), this);
        C3146oH.OooO0O0(getWindow().getDecorView(), this);
        C2107mH.OooO0O0(getWindow().getDecorView(), this);
        C2043lH.OooO0O0(getWindow().getDecorView(), this);
        C1877jH.OooO0O0(getWindow().getDecorView(), this);
    }

    public final /* synthetic */ C1736hE OoooOo0() {
        reportFullyDrawn();
        return null;
    }

    public final /* synthetic */ Bundle OoooOoO() {
        Bundle bundle = new Bundle();
        this.Oooo000.OooO0oo(bundle);
        return bundle;
    }

    public final /* synthetic */ void OoooOoo(Context context) {
        Bundle bundleOooO0O0 = OooOo().OooO0O0(Oooo0oO);
        if (bundleOooO0O0 != null) {
            this.Oooo000.OooO0oO(bundleOooO0O0);
        }
    }

    @InterfaceC0711Ka
    @Deprecated
    public Object Ooooo00() {
        return null;
    }

    @Override // android.app.Activity
    public void addContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View view, @SuppressLint({"UnknownNullness", "MissingNullability"}) ViewGroup.LayoutParams layoutParams) {
        OoooOOo();
        this.OooOoo0.o00oO0O(getWindow().getDecorView());
        super.addContentView(view, layoutParams);
    }

    public void o000oOoO() {
        if (this.OooOoO0 == null) {
            C0161OooO0o0 c0161OooO0o0 = (C0161OooO0o0) getLastNonConfigurationInstance();
            if (c0161OooO0o0 != null) {
                this.OooOoO0 = c0161OooO0o0.OooO0O0;
            }
            if (this.OooOoO0 == null) {
                this.OooOoO0 = new FG();
            }
        }
    }

    @Override // android.app.Activity
    @InterfaceC2877o0o000O0
    @Deprecated
    public void onActivityResult(int i, int i2, @InterfaceC0711Ka Intent intent) {
        if (this.Oooo000.OooO0O0(i, i2, intent)) {
            return;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity
    @InterfaceC2877o0o000O0
    @InterfaceC5202t0
    @Deprecated
    public void onBackPressed() {
        OooO0o0().OooOOOo();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    @InterfaceC2877o0o000O0
    public void onConfigurationChanged(@InterfaceC1485da Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Iterator<InterfaceC3798oOo00oO0<Configuration>> it = this.Oooo00O.iterator();
        while (it.hasNext()) {
            it.next().accept(configuration);
        }
    }

    @Override // com.ninja.engine.ActivityC3211oO00OoO0, android.app.Activity
    public void onCreate(@InterfaceC0711Ka Bundle bundle) {
        this.OooOo.OooO0Oo(bundle);
        this.OooOo0.OooO0OO(this);
        super.onCreate(bundle);
        FragmentC0270OooOOo0.OooO0oO(this);
        int i = this.OooOooO;
        if (i != 0) {
            setContentView(i);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i, @InterfaceC1485da Menu menu) {
        if (i != 0) {
            return true;
        }
        super.onCreatePanelMenu(i, menu);
        this.OooOo0O.OooO0oo(menu, getMenuInflater());
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, @InterfaceC1485da MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0) {
            return this.OooOo0O.OooOO0(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    @InterfaceC2877o0o000O0
    public void onMultiWindowModeChanged(boolean z) {
        if (this.Oooo0o0) {
            return;
        }
        Iterator<InterfaceC3798oOo00oO0<I7>> it = this.Oooo0O0.iterator();
        while (it.hasNext()) {
            it.next().accept(new I7(z));
        }
    }

    @Override // android.app.Activity
    @InterfaceC2877o0o000O0
    public void onNewIntent(@SuppressLint({"UnknownNullness", "MissingNullability"}) Intent intent) {
        super.onNewIntent(intent);
        Iterator<InterfaceC3798oOo00oO0<Intent>> it = this.Oooo0.iterator();
        while (it.hasNext()) {
            it.next().accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, @InterfaceC1485da Menu menu) {
        this.OooOo0O.OooO(menu);
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    @InterfaceC2877o0o000O0
    public void onPictureInPictureModeChanged(boolean z) {
        if (this.Oooo0o) {
            return;
        }
        Iterator<InterfaceC3798oOo00oO0<C1354bg>> it = this.Oooo0OO.iterator();
        while (it.hasNext()) {
            it.next().accept(new C1354bg(z));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i, @InterfaceC0711Ka View view, @InterfaceC1485da Menu menu) {
        if (i != 0) {
            return true;
        }
        super.onPreparePanel(i, view, menu);
        this.OooOo0O.OooOO0O(menu);
        return true;
    }

    @Override // android.app.Activity
    @InterfaceC2877o0o000O0
    @Deprecated
    public void onRequestPermissionsResult(int i, @InterfaceC1485da String[] strArr, @InterfaceC1485da int[] iArr) {
        if (this.Oooo000.OooO0O0(i, -1, new Intent().putExtra(C2320o000Oooo.OooOO0O.OooO0OO, strArr).putExtra(C2320o000Oooo.OooOO0O.OooO0Oo, iArr)) || Build.VERSION.SDK_INT < 23) {
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    @InterfaceC0711Ka
    public final Object onRetainNonConfigurationInstance() {
        C0161OooO0o0 c0161OooO0o0;
        Object objOoooo00 = Ooooo00();
        FG fg = this.OooOoO0;
        if (fg == null && (c0161OooO0o0 = (C0161OooO0o0) getLastNonConfigurationInstance()) != null) {
            fg = c0161OooO0o0.OooO0O0;
        }
        if (fg == null && objOoooo00 == null) {
            return null;
        }
        C0161OooO0o0 c0161OooO0o1 = new C0161OooO0o0();
        c0161OooO0o1.OooO00o = objOoooo00;
        c0161OooO0o1.OooO0O0 = fg;
        return c0161OooO0o1;
    }

    @Override // com.ninja.engine.ActivityC3211oO00OoO0, android.app.Activity
    @InterfaceC2877o0o000O0
    public void onSaveInstanceState(@InterfaceC1485da Bundle bundle) {
        AbstractC0265OooO0oo abstractC0265OooO0ooOooO00o = OooO00o();
        if (abstractC0265OooO0ooOooO00o instanceof C0266OooOO0o) {
            ((C0266OooOO0o) abstractC0265OooO0ooOooO00o).OooOOoo(AbstractC0265OooO0oo.OooO0O0.CREATED);
        }
        super.onSaveInstanceState(bundle);
        this.OooOo.OooO0o0(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    @InterfaceC2877o0o000O0
    public void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator<InterfaceC3798oOo00oO0<Integer>> it = this.Oooo00o.iterator();
        while (it.hasNext()) {
            it.next().accept(Integer.valueOf(i));
        }
    }

    @Override // android.app.Activity
    public void reportFullyDrawn() {
        try {
            if (C5396wA.OooO()) {
                C5396wA.OooO0OO("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            this.OooOoo.OooO0Oo();
        } finally {
            C5396wA.OooO0o();
        }
    }

    @Override // android.app.Activity
    public void setContentView(@O00O00OO int i) {
        OoooOOo();
        this.OooOoo0.o00oO0O(getWindow().getDecorView());
        super.setContentView(i);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startActivityForResult(@InterfaceC1485da Intent intent, int i) {
        super.startActivityForResult(intent, i);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startIntentSenderForResult(@InterfaceC1485da IntentSender intentSender, int i, @InterfaceC0711Ka Intent intent, int i2, int i3, int i4) throws IntentSender.SendIntentException {
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
    }

    @InterfaceC3816oOo0oooO
    public ComponentActivity(@O00O00OO int i) {
        this();
        this.OooOooO = i;
    }

    @Override // android.app.Activity
    @InterfaceC1300am(api = 26)
    @InterfaceC2877o0o000O0
    public void onMultiWindowModeChanged(boolean z, @InterfaceC1485da Configuration configuration) {
        this.Oooo0o0 = true;
        try {
            super.onMultiWindowModeChanged(z, configuration);
            this.Oooo0o0 = false;
            Iterator<InterfaceC3798oOo00oO0<I7>> it = this.Oooo0O0.iterator();
            while (it.hasNext()) {
                it.next().accept(new I7(z, configuration));
            }
        } catch (Throwable th) {
            this.Oooo0o0 = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    @InterfaceC1300am(api = 26)
    @InterfaceC2877o0o000O0
    public void onPictureInPictureModeChanged(boolean z, @InterfaceC1485da Configuration configuration) {
        this.Oooo0o = true;
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            this.Oooo0o = false;
            Iterator<InterfaceC3798oOo00oO0<C1354bg>> it = this.Oooo0OO.iterator();
            while (it.hasNext()) {
                it.next().accept(new C1354bg(z, configuration));
            }
        } catch (Throwable th) {
            this.Oooo0o = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void setContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View view) {
        OoooOOo();
        this.OooOoo0.o00oO0O(getWindow().getDecorView());
        super.setContentView(view);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startActivityForResult(@InterfaceC1485da Intent intent, int i, @InterfaceC0711Ka Bundle bundle) {
        super.startActivityForResult(intent, i, bundle);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startIntentSenderForResult(@InterfaceC1485da IntentSender intentSender, int i, @InterfaceC0711Ka Intent intent, int i2, int i3, int i4, @InterfaceC0711Ka Bundle bundle) throws IntentSender.SendIntentException {
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
    }

    @Override // android.app.Activity
    public void setContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View view, @SuppressLint({"UnknownNullness", "MissingNullability"}) ViewGroup.LayoutParams layoutParams) {
        OoooOOo();
        this.OooOoo0.o00oO0O(getWindow().getDecorView());
        super.setContentView(view, layoutParams);
    }
}
