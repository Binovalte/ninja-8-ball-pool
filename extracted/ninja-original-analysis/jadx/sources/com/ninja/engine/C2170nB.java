package com.ninja.engine;

import android.transition.Transition;

/* JADX INFO: renamed from: com.ninja.engine.nB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/core/transition/TransitionKt\n*L\n1#1,69:1\n47#1,9:70\n66#1,2:79\n47#1,9:81\n66#1,2:90\n47#1,9:92\n66#1,2:101\n47#1,9:103\n66#1,2:112\n47#1,9:114\n66#1,2:123\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/core/transition/TransitionKt\n*L\n24#1:70,9\n24#1:79,2\n29#1:81,9\n29#1:90,2\n34#1:92,9\n34#1:101,2\n39#1:103,9\n39#1:112,2\n44#1:114,9\n44#1:123,2\n*E\n"})
public final class C2170nB {

    /* JADX INFO: renamed from: com.ninja.engine.nB$OooO0o */
    public static final class OooO0o implements Transition.TransitionListener {
        public final /* synthetic */ InterfaceC4234oo0OO00<Transition, C1736hE> OooO00o;
        public final /* synthetic */ InterfaceC4234oo0OO00<Transition, C1736hE> OooO0O0;
        public final /* synthetic */ InterfaceC4234oo0OO00<Transition, C1736hE> OooO0OO;
        public final /* synthetic */ InterfaceC4234oo0OO00<Transition, C1736hE> OooO0Oo;
        public final /* synthetic */ InterfaceC4234oo0OO00<Transition, C1736hE> OooO0o0;

        /* JADX WARN: Multi-variable type inference failed */
        public OooO0o(InterfaceC4234oo0OO00<? super Transition, C1736hE> interfaceC4234oo0OO00, InterfaceC4234oo0OO00<? super Transition, C1736hE> interfaceC4234oo0OO01, InterfaceC4234oo0OO00<? super Transition, C1736hE> interfaceC4234oo0OO02, InterfaceC4234oo0OO00<? super Transition, C1736hE> interfaceC4234oo0OO03, InterfaceC4234oo0OO00<? super Transition, C1736hE> interfaceC4234oo0OO04) {
            this.OooO00o = interfaceC4234oo0OO00;
            this.OooO0O0 = interfaceC4234oo0OO01;
            this.OooO0OO = interfaceC4234oo0OO02;
            this.OooO0Oo = interfaceC4234oo0OO03;
            this.OooO0o0 = interfaceC4234oo0OO04;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
            this.OooO0Oo.OooOoO(transition);
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            this.OooO00o.OooOoO(transition);
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
            this.OooO0OO.OooOoO(transition);
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
            this.OooO0O0.OooOoO(transition);
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
            this.OooO0o0.OooOoO(transition);
        }
    }

    @InterfaceC1993ka
    public static final Transition.TransitionListener OooO00o(@InterfaceC1993ka Transition transition, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Transition, C1736hE> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Transition, C1736hE> interfaceC4234oo0OO01, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Transition, C1736hE> interfaceC4234oo0OO02, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Transition, C1736hE> interfaceC4234oo0OO03, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Transition, C1736hE> interfaceC4234oo0OO04) {
        OooO0o oooO0o = new OooO0o(interfaceC4234oo0OO00, interfaceC4234oo0OO03, interfaceC4234oo0OO04, interfaceC4234oo0OO02, interfaceC4234oo0OO01);
        transition.addListener(oooO0o);
        return oooO0o;
    }

    public static /* synthetic */ Transition.TransitionListener OooO0O0(Transition transition, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, InterfaceC4234oo0OO00 interfaceC4234oo0OO01, InterfaceC4234oo0OO00 interfaceC4234oo0OO02, InterfaceC4234oo0OO00 interfaceC4234oo0OO03, InterfaceC4234oo0OO00 interfaceC4234oo0OO04, int i, Object obj) {
        if ((i & 1) != 0) {
            interfaceC4234oo0OO00 = OooO00o.OooOo00;
        }
        if ((i & 2) != 0) {
            interfaceC4234oo0OO01 = OooO0O0.OooOo00;
        }
        InterfaceC4234oo0OO00 interfaceC4234oo0OO05 = interfaceC4234oo0OO01;
        if ((i & 4) != 0) {
            interfaceC4234oo0OO02 = OooO0OO.OooOo00;
        }
        InterfaceC4234oo0OO00 interfaceC4234oo0OO06 = interfaceC4234oo0OO02;
        if ((i & 8) != 0) {
            interfaceC4234oo0OO03 = C2171OooO0Oo.OooOo00;
        }
        if ((i & 16) != 0) {
            interfaceC4234oo0OO04 = C2172OooO0o0.OooOo00;
        }
        OooO0o oooO0o = new OooO0o(interfaceC4234oo0OO00, interfaceC4234oo0OO03, interfaceC4234oo0OO04, interfaceC4234oo0OO06, interfaceC4234oo0OO05);
        transition.addListener(oooO0o);
        return oooO0o;
    }

    @InterfaceC1993ka
    public static final Transition.TransitionListener OooO0OO(@InterfaceC1993ka Transition transition, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Transition, C1736hE> interfaceC4234oo0OO00) {
        C2173OooO0oO c2173OooO0oO = new C2173OooO0oO(interfaceC4234oo0OO00);
        transition.addListener(c2173OooO0oO);
        return c2173OooO0oO;
    }

    @InterfaceC1993ka
    public static final Transition.TransitionListener OooO0Oo(@InterfaceC1993ka Transition transition, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Transition, C1736hE> interfaceC4234oo0OO00) {
        C2174OooO0oo c2174OooO0oo = new C2174OooO0oo(interfaceC4234oo0OO00);
        transition.addListener(c2174OooO0oo);
        return c2174OooO0oo;
    }

    @InterfaceC1993ka
    public static final Transition.TransitionListener OooO0o(@InterfaceC1993ka Transition transition, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Transition, C1736hE> interfaceC4234oo0OO00) {
        OooOO0 oooOO0 = new OooOO0(interfaceC4234oo0OO00);
        transition.addListener(oooOO0);
        return oooOO0;
    }

    @InterfaceC1993ka
    public static final Transition.TransitionListener OooO0o0(@InterfaceC1993ka Transition transition, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Transition, C1736hE> interfaceC4234oo0OO00) {
        OooO oooO = new OooO(interfaceC4234oo0OO00);
        transition.addListener(oooO);
        return oooO;
    }

    @InterfaceC1993ka
    public static final Transition.TransitionListener OooO0oO(@InterfaceC1993ka Transition transition, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Transition, C1736hE> interfaceC4234oo0OO00) {
        OooOO0O oooOO0O = new OooOO0O(interfaceC4234oo0OO00);
        transition.addListener(oooOO0O);
        return oooOO0O;
    }

    /* JADX INFO: renamed from: com.ninja.engine.nB$OooO */
    @InterfaceC1585eu({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$listener$1\n+ 2 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$1\n+ 3 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$4\n+ 4 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$3\n+ 5 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$2\n*L\n1#1,64:1\n48#2:65\n51#3:66\n50#4:67\n49#5:68\n*E\n"})
    public static final class OooO implements Transition.TransitionListener {
        public final /* synthetic */ InterfaceC4234oo0OO00 OooO00o;

        public OooO(InterfaceC4234oo0OO00 interfaceC4234oo0OO00) {
            this.OooO00o = interfaceC4234oo0OO00;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
            this.OooO00o.OooOoO(transition);
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.nB$OooO00o */
    public static final class OooO00o extends O000OO0O implements InterfaceC4234oo0OO00<Transition, C1736hE> {
        public static final OooO00o OooOo00 = new OooO00o();

        public OooO00o() {
            super(1);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ C1736hE OooOoO(Transition transition) {
            OooO0OO(transition);
            return C1736hE.OooO00o;
        }

        public final void OooO0OO(Transition transition) {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.nB$OooO0O0 */
    public static final class OooO0O0 extends O000OO0O implements InterfaceC4234oo0OO00<Transition, C1736hE> {
        public static final OooO0O0 OooOo00 = new OooO0O0();

        public OooO0O0() {
            super(1);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ C1736hE OooOoO(Transition transition) {
            OooO0OO(transition);
            return C1736hE.OooO00o;
        }

        public final void OooO0OO(Transition transition) {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.nB$OooO0OO */
    public static final class OooO0OO extends O000OO0O implements InterfaceC4234oo0OO00<Transition, C1736hE> {
        public static final OooO0OO OooOo00 = new OooO0OO();

        public OooO0OO() {
            super(1);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ C1736hE OooOoO(Transition transition) {
            OooO0OO(transition);
            return C1736hE.OooO00o;
        }

        public final void OooO0OO(Transition transition) {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.nB$OooO0Oo, reason: case insensitive filesystem */
    public static final class C2171OooO0Oo extends O000OO0O implements InterfaceC4234oo0OO00<Transition, C1736hE> {
        public static final C2171OooO0Oo OooOo00 = new C2171OooO0Oo();

        public C2171OooO0Oo() {
            super(1);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ C1736hE OooOoO(Transition transition) {
            OooO0OO(transition);
            return C1736hE.OooO00o;
        }

        public final void OooO0OO(Transition transition) {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.nB$OooO0o0, reason: case insensitive filesystem */
    public static final class C2172OooO0o0 extends O000OO0O implements InterfaceC4234oo0OO00<Transition, C1736hE> {
        public static final C2172OooO0o0 OooOo00 = new C2172OooO0o0();

        public C2172OooO0o0() {
            super(1);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ C1736hE OooOoO(Transition transition) {
            OooO0OO(transition);
            return C1736hE.OooO00o;
        }

        public final void OooO0OO(Transition transition) {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.nB$OooO0oO, reason: case insensitive filesystem */
    @InterfaceC1585eu({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$listener$1\n+ 2 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$1\n+ 3 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$4\n+ 4 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$5\n+ 5 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$2\n*L\n1#1,64:1\n48#2:65\n51#3:66\n52#4:67\n49#5:68\n*E\n"})
    public static final class C2173OooO0oO implements Transition.TransitionListener {
        public final /* synthetic */ InterfaceC4234oo0OO00 OooO00o;

        public C2173OooO0oO(InterfaceC4234oo0OO00 interfaceC4234oo0OO00) {
            this.OooO00o = interfaceC4234oo0OO00;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
            this.OooO00o.OooOoO(transition);
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.nB$OooO0oo, reason: case insensitive filesystem */
    @InterfaceC1585eu({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$listener$1\n+ 2 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$4\n+ 3 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$5\n+ 4 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$3\n+ 5 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$2\n*L\n1#1,64:1\n51#2:65\n52#3:66\n50#4:67\n49#5:68\n*E\n"})
    public static final class C2174OooO0oo implements Transition.TransitionListener {
        public final /* synthetic */ InterfaceC4234oo0OO00 OooO00o;

        public C2174OooO0oo(InterfaceC4234oo0OO00 interfaceC4234oo0OO00) {
            this.OooO00o = interfaceC4234oo0OO00;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            this.OooO00o.OooOoO(transition);
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.nB$OooOO0 */
    @InterfaceC1585eu({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$listener$1\n+ 2 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$1\n+ 3 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$5\n+ 4 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$3\n+ 5 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$2\n*L\n1#1,64:1\n48#2:65\n52#3:66\n50#4:67\n49#5:68\n*E\n"})
    public static final class OooOO0 implements Transition.TransitionListener {
        public final /* synthetic */ InterfaceC4234oo0OO00 OooO00o;

        public OooOO0(InterfaceC4234oo0OO00 interfaceC4234oo0OO00) {
            this.OooO00o = interfaceC4234oo0OO00;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
            this.OooO00o.OooOoO(transition);
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.nB$OooOO0O */
    @InterfaceC1585eu({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$listener$1\n+ 2 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$1\n+ 3 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$4\n+ 4 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$5\n+ 5 Transition.kt\nandroidx/core/transition/TransitionKt$addListener$3\n*L\n1#1,64:1\n48#2:65\n51#3:66\n52#4:67\n50#5:68\n*E\n"})
    public static final class OooOO0O implements Transition.TransitionListener {
        public final /* synthetic */ InterfaceC4234oo0OO00 OooO00o;

        public OooOO0O(InterfaceC4234oo0OO00 interfaceC4234oo0OO00) {
            this.OooO00o = interfaceC4234oo0OO00;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
            this.OooO00o.OooOoO(transition);
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
        }
    }
}
