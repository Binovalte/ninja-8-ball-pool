package com.ninja.engine;

import android.os.Build;
import android.view.View;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Objects;

/* JADX INFO: renamed from: com.ninja.engine.q1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public final class C4995q1 {

    @InterfaceC0711Ka
    public final InterfaceC4996OooO0Oo OooO00o;

    @InterfaceC1485da
    public final InterfaceC4936p1 OooO0O0;

    @InterfaceC1485da
    public final View OooO0OO;

    /* JADX INFO: renamed from: com.ninja.engine.q1$OooO0O0 */
    @InterfaceC1300am(33)
    public static class OooO0O0 implements InterfaceC4996OooO0Oo {

        @InterfaceC0711Ka
        public OnBackInvokedCallback OooO00o;

        public OooO0O0() {
        }

        @Override // com.ninja.engine.C4995q1.InterfaceC4996OooO0Oo
        @InterfaceC3578oOOO0o0
        public void OooO00o(@InterfaceC1485da View view) {
            OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher();
            if (onBackInvokedDispatcherFindOnBackInvokedDispatcher == null) {
                return;
            }
            onBackInvokedDispatcherFindOnBackInvokedDispatcher.unregisterOnBackInvokedCallback(this.OooO00o);
            this.OooO00o = null;
        }

        @Override // com.ninja.engine.C4995q1.InterfaceC4996OooO0Oo
        @InterfaceC3578oOOO0o0
        public void OooO0O0(@InterfaceC1485da InterfaceC4936p1 interfaceC4936p1, @InterfaceC1485da View view, boolean z) {
            OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
            if (this.OooO00o == null && (onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher()) != null) {
                OnBackInvokedCallback onBackInvokedCallbackOooO0OO = OooO0OO(interfaceC4936p1);
                this.OooO00o = onBackInvokedCallbackOooO0OO;
                onBackInvokedDispatcherFindOnBackInvokedDispatcher.registerOnBackInvokedCallback(z ? 1000000 : 0, onBackInvokedCallbackOooO0OO);
            }
        }

        public OnBackInvokedCallback OooO0OO(@InterfaceC1485da final InterfaceC4936p1 interfaceC4936p1) {
            Objects.requireNonNull(interfaceC4936p1);
            return new OnBackInvokedCallback() { // from class: com.ninja.engine.s1
                @Override // android.window.OnBackInvokedCallback
                public final void onBackInvoked() {
                    interfaceC4936p1.OooO0OO();
                }
            };
        }

        public boolean OooO0Oo() {
            return this.OooO00o != null;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.q1$OooO0OO */
    @InterfaceC1300am(34)
    public static class OooO0OO extends OooO0O0 {

        /* JADX INFO: renamed from: com.ninja.engine.q1$OooO0OO$OooO00o */
        public class OooO00o implements OnBackAnimationCallback {
            public final /* synthetic */ InterfaceC4936p1 OooO00o;

            public OooO00o(InterfaceC4936p1 interfaceC4936p1) {
                this.OooO00o = interfaceC4936p1;
            }

            @Override // android.window.OnBackAnimationCallback
            public void onBackCancelled() {
                if (OooO0OO.this.OooO0Oo()) {
                    this.OooO00o.OooO0o();
                }
            }

            @Override // android.window.OnBackInvokedCallback
            public void onBackInvoked() {
                this.OooO00o.OooO0OO();
            }

            @Override // android.window.OnBackAnimationCallback
            public void onBackProgressed(@InterfaceC1485da BackEvent backEvent) {
                if (OooO0OO.this.OooO0Oo()) {
                    this.OooO00o.OooO0o0(new C2667o0O0oOO0(backEvent));
                }
            }

            @Override // android.window.OnBackAnimationCallback
            public void onBackStarted(@InterfaceC1485da BackEvent backEvent) {
                if (OooO0OO.this.OooO0Oo()) {
                    this.OooO00o.OooO0oO(new C2667o0O0oOO0(backEvent));
                }
            }
        }

        public OooO0OO() {
            super();
        }

        @Override // com.ninja.engine.C4995q1.OooO0O0
        public OnBackInvokedCallback OooO0OO(@InterfaceC1485da InterfaceC4936p1 interfaceC4936p1) {
            return new OooO00o(interfaceC4936p1);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.q1$OooO0Oo, reason: case insensitive filesystem */
    public interface InterfaceC4996OooO0Oo {
        void OooO00o(@InterfaceC1485da View view);

        void OooO0O0(@InterfaceC1485da InterfaceC4936p1 interfaceC4936p1, @InterfaceC1485da View view, boolean z);
    }

    public <T extends View & InterfaceC4936p1> C4995q1(@InterfaceC1485da T t) {
        this(t, t);
    }

    @InterfaceC0711Ka
    public static InterfaceC4996OooO0Oo OooO00o() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            return new OooO0OO();
        }
        if (i >= 33) {
            return new OooO0O0();
        }
        return null;
    }

    public boolean OooO0O0() {
        return this.OooO00o != null;
    }

    public void OooO0OO() {
        OooO0Oo(false);
    }

    public final void OooO0Oo(boolean z) {
        InterfaceC4996OooO0Oo interfaceC4996OooO0Oo = this.OooO00o;
        if (interfaceC4996OooO0Oo != null) {
            interfaceC4996OooO0Oo.OooO0O0(this.OooO0O0, this.OooO0OO, z);
        }
    }

    public void OooO0o() {
        InterfaceC4996OooO0Oo interfaceC4996OooO0Oo = this.OooO00o;
        if (interfaceC4996OooO0Oo != null) {
            interfaceC4996OooO0Oo.OooO00o(this.OooO0OO);
        }
    }

    public void OooO0o0() {
        OooO0Oo(true);
    }

    public C4995q1(@InterfaceC1485da InterfaceC4936p1 interfaceC4936p1, @InterfaceC1485da View view) {
        this.OooO00o = OooO00o();
        this.OooO0O0 = interfaceC4936p1;
        this.OooO0OO = view;
    }
}
