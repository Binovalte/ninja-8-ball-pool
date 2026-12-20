package com.ninja.engine;

import android.animation.Animator;

/* JADX INFO: renamed from: com.ninja.engine.o00O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt\n*L\n1#1,123:1\n85#1,18:124\n85#1,18:142\n85#1,18:160\n85#1,18:178\n*S KotlinDebug\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt\n*L\n29#1:124,18\n39#1:142,18\n49#1:160,18\n58#1:178,18\n*E\n"})
public final class C2356o00O {

    /* JADX INFO: renamed from: com.ninja.engine.o00O$OooO0o0, reason: case insensitive filesystem */
    public static final class C2358OooO0o0 implements Animator.AnimatorListener {
        public final /* synthetic */ InterfaceC4234oo0OO00<Animator, C1736hE> OooO00o;
        public final /* synthetic */ InterfaceC4234oo0OO00<Animator, C1736hE> OooO0O0;
        public final /* synthetic */ InterfaceC4234oo0OO00<Animator, C1736hE> OooO0OO;
        public final /* synthetic */ InterfaceC4234oo0OO00<Animator, C1736hE> OooO0Oo;

        /* JADX WARN: Multi-variable type inference failed */
        public C2358OooO0o0(InterfaceC4234oo0OO00<? super Animator, C1736hE> interfaceC4234oo0OO00, InterfaceC4234oo0OO00<? super Animator, C1736hE> interfaceC4234oo0OO01, InterfaceC4234oo0OO00<? super Animator, C1736hE> interfaceC4234oo0OO02, InterfaceC4234oo0OO00<? super Animator, C1736hE> interfaceC4234oo0OO03) {
            this.OooO00o = interfaceC4234oo0OO00;
            this.OooO0O0 = interfaceC4234oo0OO01;
            this.OooO0OO = interfaceC4234oo0OO02;
            this.OooO0Oo = interfaceC4234oo0OO03;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.OooO0OO.OooOoO(animator);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.OooO0O0.OooOoO(animator);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            this.OooO00o.OooOoO(animator);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.OooO0Oo.OooOoO(animator);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00O$OooO0oo, reason: case insensitive filesystem */
    public static final class C2360OooO0oo implements Animator.AnimatorPauseListener {
        public final /* synthetic */ InterfaceC4234oo0OO00<Animator, C1736hE> OooO00o;
        public final /* synthetic */ InterfaceC4234oo0OO00<Animator, C1736hE> OooO0O0;

        /* JADX WARN: Multi-variable type inference failed */
        public C2360OooO0oo(InterfaceC4234oo0OO00<? super Animator, C1736hE> interfaceC4234oo0OO00, InterfaceC4234oo0OO00<? super Animator, C1736hE> interfaceC4234oo0OO01) {
            this.OooO00o = interfaceC4234oo0OO00;
            this.OooO0O0 = interfaceC4234oo0OO01;
        }

        @Override // android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            this.OooO00o.OooOoO(animator);
        }

        @Override // android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            this.OooO0O0.OooOoO(animator);
        }
    }

    @InterfaceC1993ka
    public static final Animator.AnimatorPauseListener OooO(@InterfaceC1993ka Animator animator, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Animator, C1736hE> interfaceC4234oo0OO00) {
        return OooO0Oo(animator, interfaceC4234oo0OO00, null, 2, null);
    }

    @InterfaceC1993ka
    public static final Animator.AnimatorListener OooO00o(@InterfaceC1993ka Animator animator, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Animator, C1736hE> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Animator, C1736hE> interfaceC4234oo0OO01, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Animator, C1736hE> interfaceC4234oo0OO02, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Animator, C1736hE> interfaceC4234oo0OO03) {
        C2358OooO0o0 c2358OooO0o0 = new C2358OooO0o0(interfaceC4234oo0OO03, interfaceC4234oo0OO00, interfaceC4234oo0OO02, interfaceC4234oo0OO01);
        animator.addListener(c2358OooO0o0);
        return c2358OooO0o0;
    }

    public static /* synthetic */ Animator.AnimatorListener OooO0O0(Animator animator, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, InterfaceC4234oo0OO00 interfaceC4234oo0OO01, InterfaceC4234oo0OO00 interfaceC4234oo0OO02, InterfaceC4234oo0OO00 interfaceC4234oo0OO03, int i, Object obj) {
        if ((i & 1) != 0) {
            interfaceC4234oo0OO00 = OooO00o.OooOo00;
        }
        if ((i & 2) != 0) {
            interfaceC4234oo0OO01 = OooO0O0.OooOo00;
        }
        if ((i & 4) != 0) {
            interfaceC4234oo0OO02 = OooO0OO.OooOo00;
        }
        if ((i & 8) != 0) {
            interfaceC4234oo0OO03 = C2357OooO0Oo.OooOo00;
        }
        C2358OooO0o0 c2358OooO0o0 = new C2358OooO0o0(interfaceC4234oo0OO03, interfaceC4234oo0OO00, interfaceC4234oo0OO02, interfaceC4234oo0OO01);
        animator.addListener(c2358OooO0o0);
        return c2358OooO0o0;
    }

    @InterfaceC1993ka
    public static final Animator.AnimatorPauseListener OooO0OO(@InterfaceC1993ka Animator animator, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Animator, C1736hE> interfaceC4234oo0OO00, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Animator, C1736hE> interfaceC4234oo0OO01) {
        C2360OooO0oo c2360OooO0oo = new C2360OooO0oo(interfaceC4234oo0OO01, interfaceC4234oo0OO00);
        animator.addPauseListener(c2360OooO0oo);
        return c2360OooO0oo;
    }

    public static /* synthetic */ Animator.AnimatorPauseListener OooO0Oo(Animator animator, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, InterfaceC4234oo0OO00 interfaceC4234oo0OO01, int i, Object obj) {
        if ((i & 1) != 0) {
            interfaceC4234oo0OO00 = OooO0o.OooOo00;
        }
        if ((i & 2) != 0) {
            interfaceC4234oo0OO01 = C2359OooO0oO.OooOo00;
        }
        return OooO0OO(animator, interfaceC4234oo0OO00, interfaceC4234oo0OO01);
    }

    @InterfaceC1993ka
    public static final Animator.AnimatorListener OooO0o(@InterfaceC1993ka Animator animator, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Animator, C1736hE> interfaceC4234oo0OO00) {
        OooOO0 oooOO0 = new OooOO0(interfaceC4234oo0OO00);
        animator.addListener(oooOO0);
        return oooOO0;
    }

    @InterfaceC1993ka
    public static final Animator.AnimatorListener OooO0o0(@InterfaceC1993ka Animator animator, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Animator, C1736hE> interfaceC4234oo0OO00) {
        OooO oooO = new OooO(interfaceC4234oo0OO00);
        animator.addListener(oooO);
        return oooO;
    }

    @InterfaceC1993ka
    public static final Animator.AnimatorPauseListener OooO0oO(@InterfaceC1993ka Animator animator, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Animator, C1736hE> interfaceC4234oo0OO00) {
        return OooO0Oo(animator, null, interfaceC4234oo0OO00, 1, null);
    }

    @InterfaceC1993ka
    public static final Animator.AnimatorListener OooO0oo(@InterfaceC1993ka Animator animator, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Animator, C1736hE> interfaceC4234oo0OO00) {
        OooOO0O oooOO0O = new OooOO0O(interfaceC4234oo0OO00);
        animator.addListener(oooOO0O);
        return oooOO0O;
    }

    @InterfaceC1993ka
    public static final Animator.AnimatorListener OooOO0(@InterfaceC1993ka Animator animator, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Animator, C1736hE> interfaceC4234oo0OO00) {
        C2361OooOO0o c2361OooOO0o = new C2361OooOO0o(interfaceC4234oo0OO00);
        animator.addListener(c2361OooOO0o);
        return c2361OooOO0o;
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00O$OooO */
    @InterfaceC1585eu({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$1\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$2\n*L\n1#1,99:1\n89#2:100\n86#3:101\n87#4:102\n*E\n"})
    public static final class OooO implements Animator.AnimatorListener {
        public final /* synthetic */ InterfaceC4234oo0OO00 OooO00o;

        public OooO(InterfaceC4234oo0OO00 interfaceC4234oo0OO00) {
            this.OooO00o = interfaceC4234oo0OO00;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.OooO00o.OooOoO(animator);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00O$OooO00o */
    public static final class OooO00o extends O000OO0O implements InterfaceC4234oo0OO00<Animator, C1736hE> {
        public static final OooO00o OooOo00 = new OooO00o();

        public OooO00o() {
            super(1);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ C1736hE OooOoO(Animator animator) {
            OooO0OO(animator);
            return C1736hE.OooO00o;
        }

        public final void OooO0OO(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00O$OooO0O0 */
    public static final class OooO0O0 extends O000OO0O implements InterfaceC4234oo0OO00<Animator, C1736hE> {
        public static final OooO0O0 OooOo00 = new OooO0O0();

        public OooO0O0() {
            super(1);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ C1736hE OooOoO(Animator animator) {
            OooO0OO(animator);
            return C1736hE.OooO00o;
        }

        public final void OooO0OO(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00O$OooO0OO */
    public static final class OooO0OO extends O000OO0O implements InterfaceC4234oo0OO00<Animator, C1736hE> {
        public static final OooO0OO OooOo00 = new OooO0OO();

        public OooO0OO() {
            super(1);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ C1736hE OooOoO(Animator animator) {
            OooO0OO(animator);
            return C1736hE.OooO00o;
        }

        public final void OooO0OO(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00O$OooO0Oo, reason: case insensitive filesystem */
    public static final class C2357OooO0Oo extends O000OO0O implements InterfaceC4234oo0OO00<Animator, C1736hE> {
        public static final C2357OooO0Oo OooOo00 = new C2357OooO0Oo();

        public C2357OooO0Oo() {
            super(1);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ C1736hE OooOoO(Animator animator) {
            OooO0OO(animator);
            return C1736hE.OooO00o;
        }

        public final void OooO0OO(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00O$OooO0o */
    public static final class OooO0o extends O000OO0O implements InterfaceC4234oo0OO00<Animator, C1736hE> {
        public static final OooO0o OooOo00 = new OooO0o();

        public OooO0o() {
            super(1);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ C1736hE OooOoO(Animator animator) {
            OooO0OO(animator);
            return C1736hE.OooO00o;
        }

        public final void OooO0OO(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00O$OooO0oO, reason: case insensitive filesystem */
    public static final class C2359OooO0oO extends O000OO0O implements InterfaceC4234oo0OO00<Animator, C1736hE> {
        public static final C2359OooO0oO OooOo00 = new C2359OooO0oO();

        public C2359OooO0oO() {
            super(1);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ C1736hE OooOoO(Animator animator) {
            OooO0OO(animator);
            return C1736hE.OooO00o;
        }

        public final void OooO0OO(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00O$OooOO0 */
    @InterfaceC1585eu({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$2\n*L\n1#1,99:1\n89#2:100\n88#3:101\n87#4:102\n*E\n"})
    public static final class OooOO0 implements Animator.AnimatorListener {
        public final /* synthetic */ InterfaceC4234oo0OO00 OooO00o;

        public OooOO0(InterfaceC4234oo0OO00 interfaceC4234oo0OO00) {
            this.OooO00o = interfaceC4234oo0OO00;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.OooO00o.OooOoO(animator);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00O$OooOO0O */
    @InterfaceC1585eu({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$1\n+ 3 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$2\n*L\n1#1,99:1\n86#2:100\n88#3:101\n87#4:102\n*E\n"})
    public static final class OooOO0O implements Animator.AnimatorListener {
        public final /* synthetic */ InterfaceC4234oo0OO00 OooO00o;

        public OooOO0O(InterfaceC4234oo0OO00 interfaceC4234oo0OO00) {
            this.OooO00o = interfaceC4234oo0OO00;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            this.OooO00o.OooOoO(animator);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00O$OooOO0o, reason: case insensitive filesystem */
    @InterfaceC1585eu({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$1\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n*L\n1#1,99:1\n89#2:100\n86#3:101\n88#4:102\n*E\n"})
    public static final class C2361OooOO0o implements Animator.AnimatorListener {
        public final /* synthetic */ InterfaceC4234oo0OO00 OooO00o;

        public C2361OooOO0o(InterfaceC4234oo0OO00 interfaceC4234oo0OO00) {
            this.OooO00o = interfaceC4234oo0OO00;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.OooO00o.OooOoO(animator);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }
    }
}
