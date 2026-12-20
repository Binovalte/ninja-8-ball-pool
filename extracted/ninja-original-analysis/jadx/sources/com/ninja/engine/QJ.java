package com.ninja.engine;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.CancellationSignal;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsAnimationControlListener;
import android.view.WindowInsetsAnimationController;
import android.view.WindowInsetsController;
import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public final class QJ {

    @Deprecated
    public static final int OooO0O0 = 0;
    public static final int OooO0OO = 1;

    @Deprecated
    public static final int OooO0Oo = 1;
    public static final int OooO0o0 = 2;
    public final C0969OooO0oO OooO00o;

    @InterfaceC1300am(23)
    public static class OooO0O0 extends OooO00o {
        public OooO0O0(@InterfaceC1485da Window window, @InterfaceC1485da C1062St c1062St) {
            super(window, c1062St);
        }

        @Override // com.ninja.engine.QJ.C0969OooO0oO
        public void OooO(boolean z) {
            if (!z) {
                OooOOOo(8192);
                return;
            }
            OooOOo0(67108864);
            OooOOO(Integer.MIN_VALUE);
            OooOOO0(8192);
        }

        @Override // com.ninja.engine.QJ.C0969OooO0oO
        public boolean OooO0o() {
            return (this.OooO0O0.getDecorView().getSystemUiVisibility() & 8192) != 0;
        }
    }

    @InterfaceC1300am(26)
    public static class OooO0OO extends OooO0O0 {
        public OooO0OO(@InterfaceC1485da Window window, @InterfaceC1485da C1062St c1062St) {
            super(window, c1062St);
        }

        @Override // com.ninja.engine.QJ.C0969OooO0oO
        public boolean OooO0o0() {
            return (this.OooO0O0.getDecorView().getSystemUiVisibility() & 16) != 0;
        }

        @Override // com.ninja.engine.QJ.C0969OooO0oO
        public void OooO0oo(boolean z) {
            if (!z) {
                OooOOOo(16);
                return;
            }
            OooOOo0(134217728);
            OooOOO(Integer.MIN_VALUE);
            OooOOO0(16);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.QJ$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC1300am(30)
    public static class C0967OooO0Oo extends C0969OooO0oO {
        public final QJ OooO0O0;
        public final WindowInsetsController OooO0OO;
        public final C1062St OooO0Oo;
        public Window OooO0o;
        public final C1714gt<InterfaceC0970OooO0oo, WindowInsetsController.OnControllableInsetsChangedListener> OooO0o0;

        /* JADX INFO: renamed from: com.ninja.engine.QJ$OooO0Oo$OooO00o */
        public class OooO00o implements WindowInsetsAnimationControlListener {
            public C1978kJ OooO00o = null;
            public final /* synthetic */ ZI OooO0O0;

            public OooO00o(ZI zi) {
                this.OooO0O0 = zi;
            }

            @Override // android.view.WindowInsetsAnimationControlListener
            public void onCancelled(@InterfaceC0711Ka WindowInsetsAnimationController windowInsetsAnimationController) {
                this.OooO0O0.OooO0O0(windowInsetsAnimationController == null ? null : this.OooO00o);
            }

            @Override // android.view.WindowInsetsAnimationControlListener
            public void onFinished(@InterfaceC1485da WindowInsetsAnimationController windowInsetsAnimationController) {
                this.OooO0O0.OooO00o(this.OooO00o);
            }

            @Override // android.view.WindowInsetsAnimationControlListener
            public void onReady(@InterfaceC1485da WindowInsetsAnimationController windowInsetsAnimationController, int i) {
                C1978kJ c1978kJ = new C1978kJ(windowInsetsAnimationController);
                this.OooO00o = c1978kJ;
                this.OooO0O0.OooO0OO(c1978kJ, i);
            }
        }

        public C0967OooO0Oo(@InterfaceC1485da Window window, @InterfaceC1485da QJ qj, @InterfaceC1485da C1062St c1062St) {
            this(window.getInsetsController(), qj, c1062St);
            this.OooO0o = window;
        }

        @Override // com.ninja.engine.QJ.C0969OooO0oO
        public void OooO(boolean z) {
            if (z) {
                if (this.OooO0o != null) {
                    OooOOO(8192);
                }
                this.OooO0OO.setSystemBarsAppearance(8, 8);
            } else {
                if (this.OooO0o != null) {
                    OooOOOO(8192);
                }
                this.OooO0OO.setSystemBarsAppearance(0, 8);
            }
        }

        @Override // com.ninja.engine.QJ.C0969OooO0oO
        public void OooO00o(@InterfaceC1485da final InterfaceC0970OooO0oo interfaceC0970OooO0oo) {
            if (this.OooO0o0.containsKey(interfaceC0970OooO0oo)) {
                return;
            }
            WindowInsetsController.OnControllableInsetsChangedListener onControllableInsetsChangedListener = new WindowInsetsController.OnControllableInsetsChangedListener() { // from class: com.ninja.engine.YJ
                @Override // android.view.WindowInsetsController.OnControllableInsetsChangedListener
                public final void onControllableInsetsChanged(WindowInsetsController windowInsetsController, int i) {
                    this.OooO00o.OooOOO0(interfaceC0970OooO0oo, windowInsetsController, i);
                }
            };
            this.OooO0o0.put(interfaceC0970OooO0oo, onControllableInsetsChangedListener);
            this.OooO0OO.addOnControllableInsetsChangedListener(onControllableInsetsChangedListener);
        }

        @Override // com.ninja.engine.QJ.C0969OooO0oO
        public void OooO0O0(int i, long j, @InterfaceC0711Ka Interpolator interpolator, @InterfaceC0711Ka CancellationSignal cancellationSignal, @InterfaceC1485da ZI zi) {
            this.OooO0OO.controlWindowInsetsAnimation(i, j, interpolator, cancellationSignal, new OooO00o(zi));
        }

        @Override // com.ninja.engine.QJ.C0969OooO0oO
        @SuppressLint({"WrongConstant"})
        public int OooO0OO() {
            Window window = this.OooO0o;
            if (window == null) {
                return this.OooO0OO.getSystemBarsBehavior();
            }
            Object tag = window.getDecorView().getTag(C0969OooO0oO.OooO00o);
            if (tag != null) {
                return ((Integer) tag).intValue();
            }
            return 1;
        }

        @Override // com.ninja.engine.QJ.C0969OooO0oO
        public void OooO0Oo(int i) {
            if ((i & 8) != 0) {
                this.OooO0Oo.OooO00o();
            }
            this.OooO0OO.hide(i & (-9));
        }

        @Override // com.ninja.engine.QJ.C0969OooO0oO
        public boolean OooO0o() {
            this.OooO0OO.setSystemBarsAppearance(0, 0);
            return (this.OooO0OO.getSystemBarsAppearance() & 8) != 0;
        }

        @Override // com.ninja.engine.QJ.C0969OooO0oO
        public boolean OooO0o0() {
            this.OooO0OO.setSystemBarsAppearance(0, 0);
            return (this.OooO0OO.getSystemBarsAppearance() & 16) != 0;
        }

        @Override // com.ninja.engine.QJ.C0969OooO0oO
        public void OooO0oO(@InterfaceC1485da InterfaceC0970OooO0oo interfaceC0970OooO0oo) {
            WindowInsetsController.OnControllableInsetsChangedListener onControllableInsetsChangedListenerOooO00o = WJ.OooO00o(this.OooO0o0.remove(interfaceC0970OooO0oo));
            if (onControllableInsetsChangedListenerOooO00o != null) {
                this.OooO0OO.removeOnControllableInsetsChangedListener(onControllableInsetsChangedListenerOooO00o);
            }
        }

        @Override // com.ninja.engine.QJ.C0969OooO0oO
        public void OooO0oo(boolean z) {
            if (z) {
                if (this.OooO0o != null) {
                    OooOOO(16);
                }
                this.OooO0OO.setSystemBarsAppearance(16, 16);
            } else {
                if (this.OooO0o != null) {
                    OooOOOO(16);
                }
                this.OooO0OO.setSystemBarsAppearance(0, 16);
            }
        }

        @Override // com.ninja.engine.QJ.C0969OooO0oO
        public void OooOO0(int i) {
            Window window = this.OooO0o;
            if (window == null) {
                this.OooO0OO.setSystemBarsBehavior(i);
                return;
            }
            window.getDecorView().setTag(C0969OooO0oO.OooO00o, Integer.valueOf(i));
            if (i == 0) {
                OooOOOO(6144);
                return;
            }
            if (i == 1) {
                OooOOOO(4096);
                OooOOO(2048);
            } else {
                if (i != 2) {
                    return;
                }
                OooOOOO(2048);
                OooOOO(4096);
            }
        }

        @Override // com.ninja.engine.QJ.C0969OooO0oO
        public void OooOO0O(int i) {
            if ((i & 8) != 0) {
                this.OooO0Oo.OooO0O0();
            }
            this.OooO0OO.show(i & (-9));
        }

        public void OooOOO(int i) {
            View decorView = this.OooO0o.getDecorView();
            decorView.setSystemUiVisibility(i | decorView.getSystemUiVisibility());
        }

        public final /* synthetic */ void OooOOO0(InterfaceC0970OooO0oo interfaceC0970OooO0oo, WindowInsetsController windowInsetsController, int i) {
            if (this.OooO0OO == windowInsetsController) {
                interfaceC0970OooO0oo.OooO00o(this.OooO0O0, i);
            }
        }

        public void OooOOOO(int i) {
            View decorView = this.OooO0o.getDecorView();
            decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
        }

        public C0967OooO0Oo(@InterfaceC1485da WindowInsetsController windowInsetsController, @InterfaceC1485da QJ qj, @InterfaceC1485da C1062St c1062St) {
            this.OooO0o0 = new C1714gt<>();
            this.OooO0OO = windowInsetsController;
            this.OooO0O0 = qj;
            this.OooO0Oo = c1062St;
        }
    }

    @InterfaceC1300am(35)
    public static class OooO0o extends C0968OooO0o0 {
        public OooO0o(@InterfaceC1485da Window window, @InterfaceC1485da QJ qj, @InterfaceC1485da C1062St c1062St) {
            super(window, qj, c1062St);
        }

        @Override // com.ninja.engine.QJ.C0967OooO0Oo, com.ninja.engine.QJ.C0969OooO0oO
        public boolean OooO0o() {
            return (this.OooO0OO.getSystemBarsAppearance() & 8) != 0;
        }

        @Override // com.ninja.engine.QJ.C0967OooO0Oo, com.ninja.engine.QJ.C0969OooO0oO
        public boolean OooO0o0() {
            return (this.OooO0OO.getSystemBarsAppearance() & 16) != 0;
        }

        public OooO0o(@InterfaceC1485da WindowInsetsController windowInsetsController, @InterfaceC1485da QJ qj, @InterfaceC1485da C1062St c1062St) {
            super(windowInsetsController, qj, c1062St);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.QJ$OooO0o0, reason: case insensitive filesystem */
    @InterfaceC1300am(31)
    public static class C0968OooO0o0 extends C0967OooO0Oo {
        public C0968OooO0o0(@InterfaceC1485da Window window, @InterfaceC1485da QJ qj, @InterfaceC1485da C1062St c1062St) {
            super(window, qj, c1062St);
        }

        @Override // com.ninja.engine.QJ.C0967OooO0Oo, com.ninja.engine.QJ.C0969OooO0oO
        @SuppressLint({"WrongConstant"})
        public int OooO0OO() {
            return this.OooO0OO.getSystemBarsBehavior();
        }

        @Override // com.ninja.engine.QJ.C0967OooO0Oo, com.ninja.engine.QJ.C0969OooO0oO
        public void OooOO0(int i) {
            this.OooO0OO.setSystemBarsBehavior(i);
        }

        public C0968OooO0o0(@InterfaceC1485da WindowInsetsController windowInsetsController, @InterfaceC1485da QJ qj, @InterfaceC1485da C1062St c1062St) {
            super(windowInsetsController, qj, c1062St);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.QJ$OooO0oo, reason: case insensitive filesystem */
    public interface InterfaceC0970OooO0oo {
        void OooO00o(@InterfaceC1485da QJ qj, int i);
    }

    public QJ(@InterfaceC1485da Window window, @InterfaceC1485da View view) {
        C1062St c1062St = new C1062St(view);
        int i = Build.VERSION.SDK_INT;
        this.OooO00o = i >= 35 ? new OooO0o(window, this, c1062St) : i >= 30 ? new C0967OooO0Oo(window, this, c1062St) : i >= 26 ? new OooO0OO(window, c1062St) : i >= 23 ? new OooO0O0(window, c1062St) : new OooO00o(window, c1062St);
    }

    @InterfaceC1300am(30)
    @InterfaceC1485da
    @Deprecated
    public static QJ OooOO0o(@InterfaceC1485da WindowInsetsController windowInsetsController) {
        return new QJ(windowInsetsController);
    }

    public void OooO(boolean z) {
        this.OooO00o.OooO(z);
    }

    public void OooO00o(@InterfaceC1485da InterfaceC0970OooO0oo interfaceC0970OooO0oo) {
        this.OooO00o.OooO00o(interfaceC0970OooO0oo);
    }

    public void OooO0O0(int i, long j, @InterfaceC0711Ka Interpolator interpolator, @InterfaceC0711Ka CancellationSignal cancellationSignal, @InterfaceC1485da ZI zi) {
        this.OooO00o.OooO0O0(i, j, interpolator, cancellationSignal, zi);
    }

    @SuppressLint({"WrongConstant"})
    public int OooO0OO() {
        return this.OooO00o.OooO0OO();
    }

    public void OooO0Oo(int i) {
        this.OooO00o.OooO0Oo(i);
    }

    public boolean OooO0o() {
        return this.OooO00o.OooO0o();
    }

    public boolean OooO0o0() {
        return this.OooO00o.OooO0o0();
    }

    public void OooO0oO(@InterfaceC1485da InterfaceC0970OooO0oo interfaceC0970OooO0oo) {
        this.OooO00o.OooO0oO(interfaceC0970OooO0oo);
    }

    public void OooO0oo(boolean z) {
        this.OooO00o.OooO0oo(z);
    }

    public void OooOO0(int i) {
        this.OooO00o.OooOO0(i);
    }

    public void OooOO0O(int i) {
        this.OooO00o.OooOO0O(i);
    }

    @InterfaceC1300am(30)
    @Deprecated
    public QJ(@InterfaceC1485da WindowInsetsController windowInsetsController) {
        this.OooO00o = Build.VERSION.SDK_INT >= 35 ? new OooO0o(windowInsetsController, this, new C1062St(windowInsetsController)) : new C0967OooO0Oo(windowInsetsController, this, new C1062St(windowInsetsController));
    }

    @InterfaceC1300am(20)
    public static class OooO00o extends C0969OooO0oO {

        @InterfaceC1485da
        public final Window OooO0O0;

        @InterfaceC1485da
        public final C1062St OooO0OO;

        public OooO00o(@InterfaceC1485da Window window, @InterfaceC1485da C1062St c1062St) {
            this.OooO0O0 = window;
            this.OooO0OO = c1062St;
        }

        @Override // com.ninja.engine.QJ.C0969OooO0oO
        public int OooO0OO() {
            Object tag = this.OooO0O0.getDecorView().getTag(C0969OooO0oO.OooO00o);
            if (tag != null) {
                return ((Integer) tag).intValue();
            }
            return 1;
        }

        @Override // com.ninja.engine.QJ.C0969OooO0oO
        public void OooO0Oo(int i) {
            for (int i2 = 1; i2 <= 256; i2 <<= 1) {
                if ((i & i2) != 0) {
                    OooOO0o(i2);
                }
            }
        }

        @Override // com.ninja.engine.QJ.C0969OooO0oO
        public void OooOO0(int i) {
            this.OooO0O0.getDecorView().setTag(C0969OooO0oO.OooO00o, Integer.valueOf(i));
            if (i == 0) {
                OooOOOo(6144);
                return;
            }
            if (i == 1) {
                OooOOOo(4096);
                OooOOO0(2048);
            } else {
                if (i != 2) {
                    return;
                }
                OooOOOo(2048);
                OooOOO0(4096);
            }
        }

        @Override // com.ninja.engine.QJ.C0969OooO0oO
        public void OooOO0O(int i) {
            for (int i2 = 1; i2 <= 256; i2 <<= 1) {
                if ((i & i2) != 0) {
                    OooOOOO(i2);
                }
            }
        }

        public final void OooOO0o(int i) {
            if (i == 1) {
                OooOOO0(4);
            } else if (i == 2) {
                OooOOO0(2);
            } else {
                if (i != 8) {
                    return;
                }
                this.OooO0OO.OooO00o();
            }
        }

        public void OooOOO(int i) {
            this.OooO0O0.addFlags(i);
        }

        public void OooOOO0(int i) {
            View decorView = this.OooO0O0.getDecorView();
            decorView.setSystemUiVisibility(i | decorView.getSystemUiVisibility());
        }

        public final void OooOOOO(int i) {
            if (i == 1) {
                OooOOOo(4);
                OooOOo0(1024);
            } else if (i == 2) {
                OooOOOo(2);
            } else {
                if (i != 8) {
                    return;
                }
                this.OooO0OO.OooO0O0();
            }
        }

        public void OooOOOo(int i) {
            View decorView = this.OooO0O0.getDecorView();
            decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
        }

        public void OooOOo0(int i) {
            this.OooO0O0.clearFlags(i);
        }

        @Override // com.ninja.engine.QJ.C0969OooO0oO
        public void OooO00o(InterfaceC0970OooO0oo interfaceC0970OooO0oo) {
        }

        @Override // com.ninja.engine.QJ.C0969OooO0oO
        public void OooO0oO(@InterfaceC1485da InterfaceC0970OooO0oo interfaceC0970OooO0oo) {
        }

        @Override // com.ninja.engine.QJ.C0969OooO0oO
        public void OooO0O0(int i, long j, Interpolator interpolator, CancellationSignal cancellationSignal, ZI zi) {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.QJ$OooO0oO, reason: case insensitive filesystem */
    public static class C0969OooO0oO {
        public static final int OooO00o = 356039078;

        public int OooO0OO() {
            return 1;
        }

        public boolean OooO0o() {
            return false;
        }

        public boolean OooO0o0() {
            return false;
        }

        public void OooO(boolean z) {
        }

        public void OooO00o(InterfaceC0970OooO0oo interfaceC0970OooO0oo) {
        }

        public void OooO0Oo(int i) {
        }

        public void OooO0oO(@InterfaceC1485da InterfaceC0970OooO0oo interfaceC0970OooO0oo) {
        }

        public void OooO0oo(boolean z) {
        }

        public void OooOO0(int i) {
        }

        public void OooOO0O(int i) {
        }

        public void OooO0O0(int i, long j, Interpolator interpolator, CancellationSignal cancellationSignal, ZI zi) {
        }
    }
}
