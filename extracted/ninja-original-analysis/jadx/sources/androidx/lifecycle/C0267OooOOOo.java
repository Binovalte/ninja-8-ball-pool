package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import androidx.lifecycle.C0267OooOOOo;
import com.ninja.engine.C3469oOO000oo;
import com.ninja.engine.C3751oOOooOo0;
import com.ninja.engine.C4897ooooo0;
import com.ninja.engine.InterfaceC0687Ja;
import com.ninja.engine.InterfaceC1300am;
import com.ninja.engine.InterfaceC1993ka;
import com.ninja.engine.InterfaceC3578oOOO0o0;
import com.ninja.engine.InterfaceC4832oooo000O;
import com.ninja.engine.O0O000O;
import com.ninja.engine.PH;

/* JADX INFO: renamed from: androidx.lifecycle.OooOOOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0267OooOOOo implements O0O000O {

    @InterfaceC1993ka
    public static final OooO0O0 OooOoOO = new OooO0O0(null);

    @InterfaceC1993ka
    public static final C0267OooOOOo OooOoo = new C0267OooOOOo();
    public static final long OooOoo0 = 700;
    public int OooOOoo;
    public int OooOo00;

    @InterfaceC0687Ja
    public Handler OooOo0o;
    public boolean OooOo0 = true;
    public boolean OooOo0O = true;

    @InterfaceC1993ka
    public final C0266OooOO0o OooOo = new C0266OooOO0o(this);

    @InterfaceC1993ka
    public final Runnable OooOoO0 = new Runnable() { // from class: com.ninja.engine.Mh
        @Override // java.lang.Runnable
        public final void run() {
            C0267OooOOOo.OooOO0O(this.OooOOoo);
        }
    };

    @InterfaceC1993ka
    public final FragmentC0270OooOOo0.OooO00o OooOoO = new C0268OooO0Oo();

    /* JADX INFO: renamed from: androidx.lifecycle.OooOOOo$OooO00o */
    @InterfaceC1300am(29)
    public static final class OooO00o {

        @InterfaceC1993ka
        public static final OooO00o OooO00o = new OooO00o();

        @InterfaceC4832oooo000O
        @InterfaceC3578oOOO0o0
        public static final void OooO00o(@InterfaceC1993ka Activity activity, @InterfaceC1993ka Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
            C4897ooooo0.OooOOOo(activity, androidx.appcompat.widget.OooO0O0.OooOOo);
            C4897ooooo0.OooOOOo(activityLifecycleCallbacks, "callback");
            activity.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.OooOOOo$OooO0O0 */
    public static final class OooO0O0 {
        public OooO0O0() {
        }

        @PH
        public static /* synthetic */ void OooO0O0() {
        }

        @InterfaceC4832oooo000O
        @InterfaceC1993ka
        public final O0O000O OooO00o() {
            return C0267OooOOOo.OooOoo;
        }

        @InterfaceC4832oooo000O
        public final void OooO0OO(@InterfaceC1993ka Context context) {
            C4897ooooo0.OooOOOo(context, "context");
            C0267OooOOOo.OooOoo.OooOO0(context);
        }

        public /* synthetic */ OooO0O0(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.OooOOOo$OooO0OO */
    public static final class OooO0OO extends C3751oOOooOo0 {

        /* JADX INFO: renamed from: androidx.lifecycle.OooOOOo$OooO0OO$OooO00o */
        public static final class OooO00o extends C3751oOOooOo0 {
            final /* synthetic */ C0267OooOOOo this$0;

            public OooO00o(C0267OooOOOo c0267OooOOOo) {
                this.this$0 = c0267OooOOOo;
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostResumed(@InterfaceC1993ka Activity activity) {
                C4897ooooo0.OooOOOo(activity, androidx.appcompat.widget.OooO0O0.OooOOo);
                this.this$0.OooO0oO();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostStarted(@InterfaceC1993ka Activity activity) {
                C4897ooooo0.OooOOOo(activity, androidx.appcompat.widget.OooO0O0.OooOOo);
                this.this$0.OooO0oo();
            }
        }

        public OooO0OO() {
        }

        @Override // com.ninja.engine.C3751oOOooOo0, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(@InterfaceC1993ka Activity activity, @InterfaceC0687Ja Bundle bundle) {
            C4897ooooo0.OooOOOo(activity, androidx.appcompat.widget.OooO0O0.OooOOo);
            if (Build.VERSION.SDK_INT < 29) {
                FragmentC0270OooOOo0.OooOo00.OooO0O0(activity).OooO0oo(C0267OooOOOo.this.OooOoO);
            }
        }

        @Override // com.ninja.engine.C3751oOOooOo0, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(@InterfaceC1993ka Activity activity) {
            C4897ooooo0.OooOOOo(activity, androidx.appcompat.widget.OooO0O0.OooOOo);
            C0267OooOOOo.this.OooO0o();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        @InterfaceC1300am(29)
        public void onActivityPreCreated(@InterfaceC1993ka Activity activity, @InterfaceC0687Ja Bundle bundle) {
            C4897ooooo0.OooOOOo(activity, androidx.appcompat.widget.OooO0O0.OooOOo);
            OooO00o.OooO00o(activity, new OooO00o(C0267OooOOOo.this));
        }

        @Override // com.ninja.engine.C3751oOOooOo0, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(@InterfaceC1993ka Activity activity) {
            C4897ooooo0.OooOOOo(activity, androidx.appcompat.widget.OooO0O0.OooOOo);
            C0267OooOOOo.this.OooO();
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.OooOOOo$OooO0Oo, reason: case insensitive filesystem */
    public static final class C0268OooO0Oo implements FragmentC0270OooOOo0.OooO00o {
        public C0268OooO0Oo() {
        }

        @Override // androidx.lifecycle.FragmentC0270OooOOo0.OooO00o
        public void OooO0O0() {
            C0267OooOOOo.this.OooO0oo();
        }

        @Override // androidx.lifecycle.FragmentC0270OooOOo0.OooO00o
        public void OooO0OO() {
        }

        @Override // androidx.lifecycle.FragmentC0270OooOOo0.OooO00o
        public void OooO0Oo() {
            C0267OooOOOo.this.OooO0oO();
        }
    }

    public static final void OooOO0O(C0267OooOOOo c0267OooOOOo) {
        C4897ooooo0.OooOOOo(c0267OooOOOo, "this$0");
        c0267OooOOOo.OooOO0o();
        c0267OooOOOo.OooOOO0();
    }

    @InterfaceC4832oooo000O
    @InterfaceC1993ka
    public static final O0O000O OooOOO() {
        return OooOoOO.OooO00o();
    }

    @InterfaceC4832oooo000O
    public static final void OooOOOO(@InterfaceC1993ka Context context) {
        OooOoOO.OooO0OO(context);
    }

    public final void OooO() {
        this.OooOOoo--;
        OooOOO0();
    }

    @Override // com.ninja.engine.O0O000O
    @InterfaceC1993ka
    public AbstractC0265OooO0oo OooO00o() {
        return this.OooOo;
    }

    public final void OooO0o() {
        int i = this.OooOo00 - 1;
        this.OooOo00 = i;
        if (i == 0) {
            Handler handler = this.OooOo0o;
            C4897ooooo0.OooOOO0(handler);
            handler.postDelayed(this.OooOoO0, 700L);
        }
    }

    public final void OooO0oO() {
        int i = this.OooOo00 + 1;
        this.OooOo00 = i;
        if (i == 1) {
            if (this.OooOo0) {
                this.OooOo.OooOO0o(AbstractC0265OooO0oo.OooO00o.ON_RESUME);
                this.OooOo0 = false;
            } else {
                Handler handler = this.OooOo0o;
                C4897ooooo0.OooOOO0(handler);
                handler.removeCallbacks(this.OooOoO0);
            }
        }
    }

    public final void OooO0oo() {
        int i = this.OooOOoo + 1;
        this.OooOOoo = i;
        if (i == 1 && this.OooOo0O) {
            this.OooOo.OooOO0o(AbstractC0265OooO0oo.OooO00o.ON_START);
            this.OooOo0O = false;
        }
    }

    public final void OooOO0(@InterfaceC1993ka Context context) {
        C4897ooooo0.OooOOOo(context, "context");
        this.OooOo0o = new Handler();
        this.OooOo.OooOO0o(AbstractC0265OooO0oo.OooO00o.ON_CREATE);
        Context applicationContext = context.getApplicationContext();
        C4897ooooo0.OooOOO(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new OooO0OO());
    }

    public final void OooOO0o() {
        if (this.OooOo00 == 0) {
            this.OooOo0 = true;
            this.OooOo.OooOO0o(AbstractC0265OooO0oo.OooO00o.ON_PAUSE);
        }
    }

    public final void OooOOO0() {
        if (this.OooOOoo == 0 && this.OooOo0) {
            this.OooOo.OooOO0o(AbstractC0265OooO0oo.OooO00o.ON_STOP);
            this.OooOo0O = true;
        }
    }
}
