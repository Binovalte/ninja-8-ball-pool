package com.ninja.engine;

import android.annotation.SuppressLint;
import android.view.WindowInsetsAnimationController;

/* JADX INFO: renamed from: com.ninja.engine.kJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1978kJ {
    public final OooO0O0 OooO00o;

    /* JADX INFO: renamed from: com.ninja.engine.kJ$OooO00o */
    @InterfaceC1300am(30)
    public static class OooO00o extends OooO0O0 {
        public final WindowInsetsAnimationController OooO00o;

        public OooO00o(@InterfaceC1485da WindowInsetsAnimationController windowInsetsAnimationController) {
            this.OooO00o = windowInsetsAnimationController;
        }

        @Override // com.ninja.engine.C1978kJ.OooO0O0
        public boolean OooO() {
            return this.OooO00o.isFinished();
        }

        @Override // com.ninja.engine.C1978kJ.OooO0O0
        public void OooO00o(boolean z) {
            this.OooO00o.finish(z);
        }

        @Override // com.ninja.engine.C1978kJ.OooO0O0
        public float OooO0O0() {
            return this.OooO00o.getCurrentAlpha();
        }

        @Override // com.ninja.engine.C1978kJ.OooO0O0
        public float OooO0OO() {
            return this.OooO00o.getCurrentFraction();
        }

        @Override // com.ninja.engine.C1978kJ.OooO0O0
        @InterfaceC1485da
        public C4659ooOoOoOO OooO0Oo() {
            return C4659ooOoOoOO.OooO0oO(this.OooO00o.getCurrentInsets());
        }

        @Override // com.ninja.engine.C1978kJ.OooO0O0
        @InterfaceC1485da
        public C4659ooOoOoOO OooO0o() {
            return C4659ooOoOoOO.OooO0oO(this.OooO00o.getShownStateInsets());
        }

        @Override // com.ninja.engine.C1978kJ.OooO0O0
        @InterfaceC1485da
        public C4659ooOoOoOO OooO0o0() {
            return C4659ooOoOoOO.OooO0oO(this.OooO00o.getHiddenStateInsets());
        }

        @Override // com.ninja.engine.C1978kJ.OooO0O0
        @SuppressLint({"WrongConstant"})
        public int OooO0oO() {
            return this.OooO00o.getTypes();
        }

        @Override // com.ninja.engine.C1978kJ.OooO0O0
        public boolean OooO0oo() {
            return this.OooO00o.isCancelled();
        }

        @Override // com.ninja.engine.C1978kJ.OooO0O0
        public void OooOO0(@InterfaceC0711Ka C4659ooOoOoOO c4659ooOoOoOO, float f, float f2) {
            this.OooO00o.setInsetsAndAlpha(c4659ooOoOoOO == null ? null : c4659ooOoOoOO.OooO0oo(), f, f2);
        }
    }

    @InterfaceC1300am(30)
    public C1978kJ(@InterfaceC1485da WindowInsetsAnimationController windowInsetsAnimationController) {
        this.OooO00o = new OooO00o(windowInsetsAnimationController);
    }

    public boolean OooO() {
        return this.OooO00o.OooO();
    }

    public void OooO00o(boolean z) {
        this.OooO00o.OooO00o(z);
    }

    public float OooO0O0() {
        return this.OooO00o.OooO0O0();
    }

    @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o)
    public float OooO0OO() {
        return this.OooO00o.OooO0OO();
    }

    @InterfaceC1485da
    public C4659ooOoOoOO OooO0Oo() {
        return this.OooO00o.OooO0Oo();
    }

    @InterfaceC1485da
    public C4659ooOoOoOO OooO0o() {
        return this.OooO00o.OooO0o();
    }

    @InterfaceC1485da
    public C4659ooOoOoOO OooO0o0() {
        return this.OooO00o.OooO0o0();
    }

    public int OooO0oO() {
        return this.OooO00o.OooO0oO();
    }

    public boolean OooO0oo() {
        return this.OooO00o.OooO0oo();
    }

    public boolean OooOO0() {
        return (OooO() || OooO0oo()) ? false : true;
    }

    public void OooOO0O(@InterfaceC0711Ka C4659ooOoOoOO c4659ooOoOoOO, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f2) {
        this.OooO00o.OooOO0(c4659ooOoOoOO, f, f2);
    }

    /* JADX INFO: renamed from: com.ninja.engine.kJ$OooO0O0 */
    public static class OooO0O0 {
        public boolean OooO() {
            return false;
        }

        public float OooO0O0() {
            return 0.0f;
        }

        @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o)
        public float OooO0OO() {
            return 0.0f;
        }

        @InterfaceC1485da
        public C4659ooOoOoOO OooO0Oo() {
            return C4659ooOoOoOO.OooO0o0;
        }

        @InterfaceC1485da
        public C4659ooOoOoOO OooO0o() {
            return C4659ooOoOoOO.OooO0o0;
        }

        @InterfaceC1485da
        public C4659ooOoOoOO OooO0o0() {
            return C4659ooOoOoOO.OooO0o0;
        }

        public int OooO0oO() {
            return 0;
        }

        public boolean OooO0oo() {
            return true;
        }

        public void OooO00o(boolean z) {
        }

        public void OooOO0(@InterfaceC0711Ka C4659ooOoOoOO c4659ooOoOoOO, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f2) {
        }
    }
}
