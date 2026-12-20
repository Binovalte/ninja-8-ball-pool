package com.bumptech.glide.manager;

import android.R;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.ninja.engine.ActivityC4194oo0O0000;
import com.ninja.engine.C1465dF;
import com.ninja.engine.C1760hh;
import com.ninja.engine.C2539o00oOoo0;
import com.ninja.engine.C2569o00ooo0o;
import com.ninja.engine.C3580oOOO0o0o;
import com.ninja.engine.C3757oOOooo0o;
import com.ninja.engine.C3972oOooOoo;
import com.ninja.engine.C4420ooO00o0O;
import com.ninja.engine.ComponentCallbacks2C1054Sl;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1104Ul;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC4226oo0O0oOO;
import com.ninja.engine.O00ooooO;
import com.ninja.engine.PH;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class OooO0O0 implements Handler.Callback {
    public static final InterfaceC0045OooO0O0 OooO = new OooO00o();

    @PH
    public static final String OooO0oo = "com.bumptech.glide.manager";
    public volatile ComponentCallbacks2C1054Sl OooO0OO;
    public final InterfaceC0045OooO0O0 OooO0Oo;
    public final InterfaceC4226oo0O0oOO OooO0o;
    public final C2569o00ooo0o<View, Fragment> OooO0o0 = new C2569o00ooo0o<>();
    public final com.bumptech.glide.manager.OooO00o OooO0oO;

    public class OooO00o implements InterfaceC0045OooO0O0 {
        @Override // com.bumptech.glide.manager.OooO0O0.InterfaceC0045OooO0O0
        @InterfaceC1485da
        public ComponentCallbacks2C1054Sl OooO00o(@InterfaceC1485da com.bumptech.glide.OooO00o oooO00o, @InterfaceC1485da O00ooooO o00ooooO, @InterfaceC1485da InterfaceC1104Ul interfaceC1104Ul, @InterfaceC1485da Context context) {
            return new ComponentCallbacks2C1054Sl(oooO00o, o00ooooO, interfaceC1104Ul, context);
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.manager.OooO0O0$OooO0O0, reason: collision with other inner class name */
    public interface InterfaceC0045OooO0O0 {
        @InterfaceC1485da
        ComponentCallbacks2C1054Sl OooO00o(@InterfaceC1485da com.bumptech.glide.OooO00o oooO00o, @InterfaceC1485da O00ooooO o00ooooO, @InterfaceC1485da InterfaceC1104Ul interfaceC1104Ul, @InterfaceC1485da Context context);
    }

    public OooO0O0(@InterfaceC0711Ka InterfaceC0045OooO0O0 interfaceC0045OooO0O0) {
        interfaceC0045OooO0O0 = interfaceC0045OooO0O0 == null ? OooO : interfaceC0045OooO0O0;
        this.OooO0Oo = interfaceC0045OooO0O0;
        this.OooO0oO = new com.bumptech.glide.manager.OooO00o(interfaceC0045OooO0O0);
        this.OooO0o = OooO0O0();
    }

    @TargetApi(17)
    public static void OooO00o(@InterfaceC1485da Activity activity) {
        if (activity.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
    }

    public static InterfaceC4226oo0O0oOO OooO0O0() {
        return (C4420ooO00o0O.OooO0oO && C4420ooO00o0O.OooO0o) ? new C3972oOooOoo() : new C3580oOOO0o0o();
    }

    @InterfaceC0711Ka
    public static Activity OooO0OO(@InterfaceC1485da Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return OooO0OO(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static void OooO0Oo(@InterfaceC0711Ka Collection<Fragment> collection, @InterfaceC1485da Map<View, Fragment> map) {
        if (collection == null) {
            return;
        }
        for (Fragment fragment : collection) {
            if (fragment != null && fragment.Oooooo() != null) {
                map.put(fragment.Oooooo(), fragment);
                OooO0Oo(fragment.OooOOo().o00000O(), map);
            }
        }
    }

    public static boolean OooOOO0(Context context) {
        Activity activityOooO0OO = OooO0OO(context);
        return activityOooO0OO == null || !activityOooO0OO.isFinishing();
    }

    @InterfaceC1485da
    public ComponentCallbacks2C1054Sl OooO(@InterfaceC1485da View view) {
        if (!C1465dF.OooOo0()) {
            C1760hh.OooO0o0(view);
            C1760hh.OooO0o(view.getContext(), "Unable to obtain a request manager for a view without a Context");
            Activity activityOooO0OO = OooO0OO(view.getContext());
            if (activityOooO0OO != null && (activityOooO0OO instanceof ActivityC4194oo0O0000)) {
                ActivityC4194oo0O0000 activityC4194oo0O0000 = (ActivityC4194oo0O0000) activityOooO0OO;
                Fragment fragmentOooO0o0 = OooO0o0(view, activityC4194oo0O0000);
                return fragmentOooO0o0 != null ? OooOO0(fragmentOooO0o0) : OooOO0O(activityC4194oo0O0000);
            }
        }
        return OooO0oo(view.getContext().getApplicationContext());
    }

    @InterfaceC1485da
    @Deprecated
    public ComponentCallbacks2C1054Sl OooO0o(@InterfaceC1485da Activity activity) {
        return OooO0oo(activity.getApplicationContext());
    }

    @InterfaceC0711Ka
    public final Fragment OooO0o0(@InterfaceC1485da View view, @InterfaceC1485da ActivityC4194oo0O0000 activityC4194oo0O0000) {
        this.OooO0o0.clear();
        OooO0Oo(activityC4194oo0O0000.Oooooo().o00000O(), this.OooO0o0);
        View viewFindViewById = activityC4194oo0O0000.findViewById(R.id.content);
        Fragment fragment = null;
        while (!view.equals(viewFindViewById) && (fragment = this.OooO0o0.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.OooO0o0.clear();
        return fragment;
    }

    @InterfaceC1485da
    @TargetApi(17)
    @Deprecated
    public ComponentCallbacks2C1054Sl OooO0oO(@InterfaceC1485da android.app.Fragment fragment) {
        if (fragment.getActivity() != null) {
            return OooO0oo(fragment.getActivity().getApplicationContext());
        }
        throw new IllegalArgumentException("You cannot start a load on a fragment before it is attached");
    }

    @InterfaceC1485da
    public ComponentCallbacks2C1054Sl OooO0oo(@InterfaceC1485da Context context) {
        if (context == null) {
            throw new IllegalArgumentException("You cannot start a load on a null Context");
        }
        if (C1465dF.OooOo0O() && !(context instanceof Application)) {
            if (context instanceof ActivityC4194oo0O0000) {
                return OooOO0O((ActivityC4194oo0O0000) context);
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return OooO0oo(contextWrapper.getBaseContext());
                }
            }
        }
        return OooOO0o(context);
    }

    @InterfaceC1485da
    public ComponentCallbacks2C1054Sl OooOO0(@InterfaceC1485da Fragment fragment) {
        C1760hh.OooO0o(fragment.OooOOoo(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
        if (C1465dF.OooOo0()) {
            return OooO0oo(fragment.OooOOoo().getApplicationContext());
        }
        if (fragment.OooOO0O() != null) {
            this.OooO0o.OooO00o(fragment.OooOO0O());
        }
        FragmentManager fragmentManagerOooOOo = fragment.OooOOo();
        Context contextOooOOoo = fragment.OooOOoo();
        return this.OooO0oO.OooO0O0(contextOooOOoo, com.bumptech.glide.OooO00o.OooO0o0(contextOooOOoo.getApplicationContext()), fragment.OooO00o(), fragmentManagerOooOOo, fragment.o0OO00O());
    }

    @InterfaceC1485da
    public ComponentCallbacks2C1054Sl OooOO0O(@InterfaceC1485da ActivityC4194oo0O0000 activityC4194oo0O0000) {
        if (C1465dF.OooOo0()) {
            return OooO0oo(activityC4194oo0O0000.getApplicationContext());
        }
        OooO00o(activityC4194oo0O0000);
        this.OooO0o.OooO00o(activityC4194oo0O0000);
        boolean zOooOOO0 = OooOOO0(activityC4194oo0O0000);
        return this.OooO0oO.OooO0O0(activityC4194oo0O0000, com.bumptech.glide.OooO00o.OooO0o0(activityC4194oo0O0000.getApplicationContext()), activityC4194oo0O0000.OooO00o(), activityC4194oo0O0000.Oooooo(), zOooOOO0);
    }

    @InterfaceC1485da
    public final ComponentCallbacks2C1054Sl OooOO0o(@InterfaceC1485da Context context) {
        if (this.OooO0OO == null) {
            synchronized (this) {
                try {
                    if (this.OooO0OO == null) {
                        this.OooO0OO = this.OooO0Oo.OooO00o(com.bumptech.glide.OooO00o.OooO0o0(context.getApplicationContext()), new C2539o00oOoo0(), new C3757oOOooo0o(), context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.OooO0OO;
    }

    @Override // android.os.Handler.Callback
    @Deprecated
    public boolean handleMessage(Message message) {
        return false;
    }
}
