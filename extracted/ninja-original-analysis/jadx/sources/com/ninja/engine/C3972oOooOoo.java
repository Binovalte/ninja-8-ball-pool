package com.ninja.engine;

import android.app.Activity;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.ninja.engine.oOooOoo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(26)
public final class C3972oOooOoo implements InterfaceC4226oo0O0oOO {
    public final Set<Activity> OooO00o = Collections.newSetFromMap(new WeakHashMap());
    public volatile boolean OooO0O0;

    /* JADX INFO: renamed from: com.ninja.engine.oOooOoo$OooO00o */
    public class OooO00o implements ViewTreeObserver.OnDrawListener {
        public final /* synthetic */ View OooOOoo;

        /* JADX INFO: renamed from: com.ninja.engine.oOooOoo$OooO00o$OooO00o, reason: collision with other inner class name */
        public class RunnableC0113OooO00o implements Runnable {
            public final /* synthetic */ ViewTreeObserver.OnDrawListener OooOOoo;

            public RunnableC0113OooO00o(ViewTreeObserver.OnDrawListener onDrawListener) {
                this.OooOOoo = onDrawListener;
            }

            @Override // java.lang.Runnable
            public void run() {
                C4420ooO00o0O.OooO0OO().OooO();
                C3972oOooOoo.this.OooO0O0 = true;
                C3972oOooOoo.OooO0O0(OooO00o.this.OooOOoo, this.OooOOoo);
                C3972oOooOoo.this.OooO00o.clear();
            }
        }

        public OooO00o(View view) {
            this.OooOOoo = view;
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public void onDraw() {
            C1465dF.OooOoO0(new RunnableC0113OooO00o(this));
        }
    }

    public static void OooO0O0(View view, ViewTreeObserver.OnDrawListener onDrawListener) {
        view.getViewTreeObserver().removeOnDrawListener(onDrawListener);
    }

    @Override // com.ninja.engine.InterfaceC4226oo0O0oOO
    public void OooO00o(Activity activity) {
        if (!this.OooO0O0 && this.OooO00o.add(activity)) {
            View decorView = activity.getWindow().getDecorView();
            decorView.getViewTreeObserver().addOnDrawListener(new OooO00o(decorView));
        }
    }
}
