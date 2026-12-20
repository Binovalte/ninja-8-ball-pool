package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.app.FragmentManager;
import android.os.Build;
import android.os.Bundle;
import com.ninja.engine.C3469oOO000oo;
import com.ninja.engine.C4897ooooo0;
import com.ninja.engine.C5090ra;
import com.ninja.engine.InterfaceC0687Ja;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1300am;
import com.ninja.engine.InterfaceC1993ka;
import com.ninja.engine.InterfaceC4821oooOooO0;
import com.ninja.engine.InterfaceC4832oooo000O;
import com.ninja.engine.O0O000O;
import com.ninja.engine.O0O00O;

/* JADX INFO: renamed from: androidx.lifecycle.OooOOo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class FragmentC0270OooOOo0 extends Fragment {

    @InterfaceC1993ka
    public static final String OooOo0 = "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag";

    @InterfaceC1993ka
    public static final OooO0O0 OooOo00 = new OooO0O0(null);

    @InterfaceC0687Ja
    public OooO00o OooOOoo;

    /* JADX INFO: renamed from: androidx.lifecycle.OooOOo0$OooO00o */
    public interface OooO00o {
        void OooO0O0();

        void OooO0OO();

        void OooO0Oo();
    }

    /* JADX INFO: renamed from: androidx.lifecycle.OooOOo0$OooO0O0 */
    public static final class OooO0O0 {
        public OooO0O0() {
        }

        @InterfaceC4832oooo000O
        public static /* synthetic */ void OooO0OO(Activity activity) {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @InterfaceC4832oooo000O
        public final void OooO00o(@InterfaceC1993ka Activity activity, @InterfaceC1993ka AbstractC0265OooO0oo.OooO00o oooO00o) {
            C4897ooooo0.OooOOOo(activity, androidx.appcompat.widget.OooO0O0.OooOOo);
            C4897ooooo0.OooOOOo(oooO00o, C5090ra.o00000O);
            if (activity instanceof O0O00O) {
                ((O0O00O) activity).OooO00o().OooOO0o(oooO00o);
            } else if (activity instanceof O0O000O) {
                AbstractC0265OooO0oo abstractC0265OooO0ooOooO00o = ((O0O000O) activity).OooO00o();
                if (abstractC0265OooO0ooOooO00o instanceof C0266OooOO0o) {
                    ((C0266OooOO0o) abstractC0265OooO0ooOooO00o).OooOO0o(oooO00o);
                }
            }
        }

        @InterfaceC4821oooOooO0(name = "get")
        @InterfaceC1993ka
        public final FragmentC0270OooOOo0 OooO0O0(@InterfaceC1993ka Activity activity) {
            C4897ooooo0.OooOOOo(activity, "<this>");
            Fragment fragmentFindFragmentByTag = activity.getFragmentManager().findFragmentByTag(FragmentC0270OooOOo0.OooOo0);
            C4897ooooo0.OooOOO(fragmentFindFragmentByTag, "null cannot be cast to non-null type androidx.lifecycle.ReportFragment");
            return (FragmentC0270OooOOo0) fragmentFindFragmentByTag;
        }

        @InterfaceC4832oooo000O
        public final void OooO0Oo(@InterfaceC1993ka Activity activity) {
            C4897ooooo0.OooOOOo(activity, androidx.appcompat.widget.OooO0O0.OooOOo);
            if (Build.VERSION.SDK_INT >= 29) {
                OooO0OO.Companion.OooO00o(activity);
            }
            FragmentManager fragmentManager = activity.getFragmentManager();
            if (fragmentManager.findFragmentByTag(FragmentC0270OooOOo0.OooOo0) == null) {
                fragmentManager.beginTransaction().add(new FragmentC0270OooOOo0(), FragmentC0270OooOOo0.OooOo0).commit();
                fragmentManager.executePendingTransactions();
            }
        }

        public /* synthetic */ OooO0O0(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.OooOOo0$OooO0OO */
    @InterfaceC1300am(29)
    public static final class OooO0OO implements Application.ActivityLifecycleCallbacks {

        @InterfaceC1993ka
        public static final OooO00o Companion = new OooO00o(null);

        /* JADX INFO: renamed from: androidx.lifecycle.OooOOo0$OooO0OO$OooO00o */
        public static final class OooO00o {
            public OooO00o() {
            }

            @InterfaceC4832oooo000O
            public final void OooO00o(@InterfaceC1993ka Activity activity) {
                C4897ooooo0.OooOOOo(activity, androidx.appcompat.widget.OooO0O0.OooOOo);
                activity.registerActivityLifecycleCallbacks(new OooO0OO());
            }

            public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
                this();
            }
        }

        @InterfaceC4832oooo000O
        public static final void registerIn(@InterfaceC1993ka Activity activity) {
            Companion.OooO00o(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(@InterfaceC1993ka Activity activity, @InterfaceC0687Ja Bundle bundle) {
            C4897ooooo0.OooOOOo(activity, androidx.appcompat.widget.OooO0O0.OooOOo);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(@InterfaceC1993ka Activity activity) {
            C4897ooooo0.OooOOOo(activity, androidx.appcompat.widget.OooO0O0.OooOOo);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(@InterfaceC1993ka Activity activity) {
            C4897ooooo0.OooOOOo(activity, androidx.appcompat.widget.OooO0O0.OooOOo);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostCreated(@InterfaceC1993ka Activity activity, @InterfaceC0687Ja Bundle bundle) {
            C4897ooooo0.OooOOOo(activity, androidx.appcompat.widget.OooO0O0.OooOOo);
            FragmentC0270OooOOo0.OooOo00.OooO00o(activity, AbstractC0265OooO0oo.OooO00o.ON_CREATE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(@InterfaceC1993ka Activity activity) {
            C4897ooooo0.OooOOOo(activity, androidx.appcompat.widget.OooO0O0.OooOOo);
            FragmentC0270OooOOo0.OooOo00.OooO00o(activity, AbstractC0265OooO0oo.OooO00o.ON_RESUME);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(@InterfaceC1993ka Activity activity) {
            C4897ooooo0.OooOOOo(activity, androidx.appcompat.widget.OooO0O0.OooOOo);
            FragmentC0270OooOOo0.OooOo00.OooO00o(activity, AbstractC0265OooO0oo.OooO00o.ON_START);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreDestroyed(@InterfaceC1993ka Activity activity) {
            C4897ooooo0.OooOOOo(activity, androidx.appcompat.widget.OooO0O0.OooOOo);
            FragmentC0270OooOOo0.OooOo00.OooO00o(activity, AbstractC0265OooO0oo.OooO00o.ON_DESTROY);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPrePaused(@InterfaceC1993ka Activity activity) {
            C4897ooooo0.OooOOOo(activity, androidx.appcompat.widget.OooO0O0.OooOOo);
            FragmentC0270OooOOo0.OooOo00.OooO00o(activity, AbstractC0265OooO0oo.OooO00o.ON_PAUSE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreStopped(@InterfaceC1993ka Activity activity) {
            C4897ooooo0.OooOOOo(activity, androidx.appcompat.widget.OooO0O0.OooOOo);
            FragmentC0270OooOOo0.OooOo00.OooO00o(activity, AbstractC0265OooO0oo.OooO00o.ON_STOP);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(@InterfaceC1993ka Activity activity) {
            C4897ooooo0.OooOOOo(activity, androidx.appcompat.widget.OooO0O0.OooOOo);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(@InterfaceC1993ka Activity activity, @InterfaceC1993ka Bundle bundle) {
            C4897ooooo0.OooOOOo(activity, androidx.appcompat.widget.OooO0O0.OooOOo);
            C4897ooooo0.OooOOOo(bundle, "bundle");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(@InterfaceC1993ka Activity activity) {
            C4897ooooo0.OooOOOo(activity, androidx.appcompat.widget.OooO0O0.OooOOo);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(@InterfaceC1993ka Activity activity) {
            C4897ooooo0.OooOOOo(activity, androidx.appcompat.widget.OooO0O0.OooOOo);
        }
    }

    @InterfaceC4832oooo000O
    public static final void OooO0O0(@InterfaceC1993ka Activity activity, @InterfaceC1993ka AbstractC0265OooO0oo.OooO00o oooO00o) {
        OooOo00.OooO00o(activity, oooO00o);
    }

    @InterfaceC4821oooOooO0(name = "get")
    @InterfaceC1993ka
    public static final FragmentC0270OooOOo0 OooO0o(@InterfaceC1993ka Activity activity) {
        return OooOo00.OooO0O0(activity);
    }

    @InterfaceC4832oooo000O
    public static final void OooO0oO(@InterfaceC1993ka Activity activity) {
        OooOo00.OooO0Oo(activity);
    }

    public final void OooO00o(AbstractC0265OooO0oo.OooO00o oooO00o) {
        if (Build.VERSION.SDK_INT < 29) {
            OooO0O0 oooO0O0 = OooOo00;
            Activity activity = getActivity();
            C4897ooooo0.OooOOOO(activity, androidx.appcompat.widget.OooO0O0.OooOOo);
            oooO0O0.OooO00o(activity, oooO00o);
        }
    }

    public final void OooO0OO(OooO00o oooO00o) {
        if (oooO00o != null) {
            oooO00o.OooO0OO();
        }
    }

    public final void OooO0Oo(OooO00o oooO00o) {
        if (oooO00o != null) {
            oooO00o.OooO0Oo();
        }
    }

    public final void OooO0o0(OooO00o oooO00o) {
        if (oooO00o != null) {
            oooO00o.OooO0O0();
        }
    }

    public final void OooO0oo(@InterfaceC0687Ja OooO00o oooO00o) {
        this.OooOOoo = oooO00o;
    }

    @Override // android.app.Fragment
    public void onActivityCreated(@InterfaceC0687Ja Bundle bundle) {
        super.onActivityCreated(bundle);
        OooO0OO(this.OooOOoo);
        OooO00o(AbstractC0265OooO0oo.OooO00o.ON_CREATE);
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        OooO00o(AbstractC0265OooO0oo.OooO00o.ON_DESTROY);
        this.OooOOoo = null;
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
        OooO00o(AbstractC0265OooO0oo.OooO00o.ON_PAUSE);
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        OooO0Oo(this.OooOOoo);
        OooO00o(AbstractC0265OooO0oo.OooO00o.ON_RESUME);
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        OooO0o0(this.OooOOoo);
        OooO00o(AbstractC0265OooO0oo.OooO00o.ON_START);
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        OooO00o(AbstractC0265OooO0oo.OooO00o.ON_STOP);
    }
}
