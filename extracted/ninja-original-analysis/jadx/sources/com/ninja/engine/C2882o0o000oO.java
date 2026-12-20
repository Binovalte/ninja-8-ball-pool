package com.ninja.engine;

import android.graphics.Typeface;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.ninja.engine.o0o000oO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2882o0o000oO {

    @InterfaceC1485da
    public final C4173oo00oOOO.C4174OooO0Oo OooO00o;

    @InterfaceC1485da
    public final Executor OooO0O0;

    /* JADX INFO: renamed from: com.ninja.engine.o0o000oO$OooO00o */
    public class OooO00o implements Runnable {
        public final /* synthetic */ C4173oo00oOOO.C4174OooO0Oo OooOOoo;
        public final /* synthetic */ Typeface OooOo00;

        public OooO00o(C4173oo00oOOO.C4174OooO0Oo c4174OooO0Oo, Typeface typeface) {
            this.OooOOoo = c4174OooO0Oo;
            this.OooOo00 = typeface;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.OooOOoo.OooO0O0(this.OooOo00);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0o000oO$OooO0O0 */
    public class OooO0O0 implements Runnable {
        public final /* synthetic */ C4173oo00oOOO.C4174OooO0Oo OooOOoo;
        public final /* synthetic */ int OooOo00;

        public OooO0O0(C4173oo00oOOO.C4174OooO0Oo c4174OooO0Oo, int i) {
            this.OooOOoo = c4174OooO0Oo;
            this.OooOo00 = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.OooOOoo.OooO00o(this.OooOo00);
        }
    }

    public C2882o0o000oO(@InterfaceC1485da C4173oo00oOOO.C4174OooO0Oo c4174OooO0Oo) {
        this(c4174OooO0Oo, C0958Pl.OooO0O0(C2883o0o000oo.OooO00o()));
    }

    public final void OooO00o(int i) {
        this.OooO0O0.execute(new OooO0O0(this.OooO00o, i));
    }

    public void OooO0O0(@InterfaceC1485da C4161oo00o00O.C4163OooO0o0 c4163OooO0o0) {
        if (c4163OooO0o0.OooO00o()) {
            OooO0OO(c4163OooO0o0.OooO00o);
        } else {
            OooO00o(c4163OooO0o0.OooO0O0);
        }
    }

    public final void OooO0OO(@InterfaceC1485da Typeface typeface) {
        this.OooO0O0.execute(new OooO00o(this.OooO00o, typeface));
    }

    public C2882o0o000oO(@InterfaceC1485da C4173oo00oOOO.C4174OooO0Oo c4174OooO0Oo, @InterfaceC1485da Executor executor) {
        this.OooO00o = c4174OooO0Oo;
        this.OooO0O0 = executor;
    }
}
