package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.ninja.engine.C3751oOOooOo0;
import com.ninja.engine.C4897ooooo0;
import com.ninja.engine.InterfaceC0687Ja;
import com.ninja.engine.InterfaceC1993ka;
import com.ninja.engine.InterfaceC4832oooo000O;
import com.ninja.engine.PH;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class OooOO0 {

    @InterfaceC1993ka
    public static final OooOO0 OooO00o = new OooOO0();

    @InterfaceC1993ka
    public static final AtomicBoolean OooO0O0 = new AtomicBoolean(false);

    @PH
    public static final class OooO00o extends C3751oOOooOo0 {
        @Override // com.ninja.engine.C3751oOOooOo0, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(@InterfaceC1993ka Activity activity, @InterfaceC0687Ja Bundle bundle) {
            C4897ooooo0.OooOOOo(activity, androidx.appcompat.widget.OooO0O0.OooOOo);
            FragmentC0270OooOOo0.OooOo00.OooO0Oo(activity);
        }
    }

    @InterfaceC4832oooo000O
    public static final void OooO00o(@InterfaceC1993ka Context context) {
        C4897ooooo0.OooOOOo(context, "context");
        if (OooO0O0.getAndSet(true)) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        C4897ooooo0.OooOOO(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new OooO00o());
    }
}
