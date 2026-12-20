package com.ninja.engine;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.ninja.engine.St, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1062St {
    public final OooO0OO OooO00o;

    /* JADX INFO: renamed from: com.ninja.engine.St$OooO00o */
    @InterfaceC1300am(20)
    public static class OooO00o extends OooO0OO {

        @InterfaceC0711Ka
        public final View OooO00o;

        public OooO00o(@InterfaceC0711Ka View view) {
            this.OooO00o = view;
        }

        public static /* synthetic */ void OooO0Oo(View view) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
        }

        @Override // com.ninja.engine.C1062St.OooO0OO
        public void OooO00o() {
            View view = this.OooO00o;
            if (view != null) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.OooO00o.getWindowToken(), 0);
            }
        }

        @Override // com.ninja.engine.C1062St.OooO0OO
        public void OooO0O0() {
            final View viewFindViewById = this.OooO00o;
            if (viewFindViewById == null) {
                return;
            }
            if (viewFindViewById.isInEditMode() || viewFindViewById.onCheckIsTextEditor()) {
                viewFindViewById.requestFocus();
            } else {
                viewFindViewById = viewFindViewById.getRootView().findFocus();
            }
            if (viewFindViewById == null) {
                viewFindViewById = this.OooO00o.getRootView().findViewById(android.R.id.content);
            }
            if (viewFindViewById == null || !viewFindViewById.hasWindowFocus()) {
                return;
            }
            viewFindViewById.post(new Runnable() { // from class: com.ninja.engine.Rt
                @Override // java.lang.Runnable
                public final void run() {
                    C1062St.OooO00o.OooO0Oo(viewFindViewById);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.St$OooO0O0 */
    @InterfaceC1300am(30)
    public static class OooO0O0 extends OooO00o {

        @InterfaceC0711Ka
        public View OooO0O0;

        @InterfaceC0711Ka
        public WindowInsetsController OooO0OO;

        public OooO0O0(@InterfaceC1485da View view) {
            super(view);
            this.OooO0O0 = view;
        }

        public static /* synthetic */ void OooO0o(AtomicBoolean atomicBoolean, WindowInsetsController windowInsetsController, int i) {
            atomicBoolean.set((i & 8) != 0);
        }

        @Override // com.ninja.engine.C1062St.OooO00o, com.ninja.engine.C1062St.OooO0OO
        public void OooO00o() {
            View view;
            WindowInsetsController windowInsetsController = this.OooO0OO;
            if (windowInsetsController == null) {
                View view2 = this.OooO0O0;
                windowInsetsController = view2 != null ? view2.getWindowInsetsController() : null;
            }
            if (windowInsetsController == null) {
                super.OooO00o();
                return;
            }
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            WindowInsetsController.OnControllableInsetsChangedListener onControllableInsetsChangedListener = new WindowInsetsController.OnControllableInsetsChangedListener() { // from class: com.ninja.engine.Zt
                @Override // android.view.WindowInsetsController.OnControllableInsetsChangedListener
                public final void onControllableInsetsChanged(WindowInsetsController windowInsetsController2, int i) {
                    C1062St.OooO0O0.OooO0o(atomicBoolean, windowInsetsController2, i);
                }
            };
            windowInsetsController.addOnControllableInsetsChangedListener(onControllableInsetsChangedListener);
            if (!atomicBoolean.get() && (view = this.OooO0O0) != null) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.OooO0O0.getWindowToken(), 0);
            }
            windowInsetsController.removeOnControllableInsetsChangedListener(onControllableInsetsChangedListener);
            windowInsetsController.hide(WindowInsets.Type.ime());
        }

        @Override // com.ninja.engine.C1062St.OooO00o, com.ninja.engine.C1062St.OooO0OO
        public void OooO0O0() {
            View view = this.OooO0O0;
            if (view != null && Build.VERSION.SDK_INT < 33) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).isActive();
            }
            WindowInsetsController windowInsetsController = this.OooO0OO;
            if (windowInsetsController == null) {
                View view2 = this.OooO0O0;
                windowInsetsController = view2 != null ? view2.getWindowInsetsController() : null;
            }
            if (windowInsetsController != null) {
                windowInsetsController.show(WindowInsets.Type.ime());
            }
            super.OooO0O0();
        }

        public OooO0O0(@InterfaceC0711Ka WindowInsetsController windowInsetsController) {
            super(null);
            this.OooO0OO = windowInsetsController;
        }
    }

    public C1062St(@InterfaceC1485da View view) {
        this.OooO00o = Build.VERSION.SDK_INT >= 30 ? new OooO0O0(view) : new OooO00o(view);
    }

    public void OooO00o() {
        this.OooO00o.OooO00o();
    }

    public void OooO0O0() {
        this.OooO00o.OooO0O0();
    }

    @InterfaceC1300am(30)
    @Deprecated
    public C1062St(@InterfaceC1485da WindowInsetsController windowInsetsController) {
        this.OooO00o = new OooO0O0(windowInsetsController);
    }

    /* JADX INFO: renamed from: com.ninja.engine.St$OooO0OO */
    public static class OooO0OO {
        public void OooO00o() {
        }

        public void OooO0O0() {
        }
    }
}
