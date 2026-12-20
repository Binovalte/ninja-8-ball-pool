package com.ninja.engine;

import android.app.Dialog;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.RelativeLayout;
import com.roger.catloadinglibrary.EyelidView;
import com.roger.catloadinglibrary.GraduallyTextView;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.ninja.engine.oO0OO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u0016\u0010 \u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010\u001bR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010&\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010#R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010,\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010)R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00106\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u0010#R\u0018\u00109\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010>\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006?"}, d2 = {"Lcom/ninja/engine/oO0OO;", "Lcom/ninja/engine/o0OO000;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "o00O0O0o", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Lcom/ninja/engine/hE;", "o0000Oo", "o0000OO0", "o00000oo", "", "labelText", "o00O0oOO", "(Ljava/lang/String;)V", "", "flag", "o00O0oO", "(Z)V", "", "color", "o00O0o", "(I)V", "Landroid/view/animation/Animation;", "o0000o0O", "Landroid/view/animation/Animation;", "operatingAnim", "o0000o0o", "eyeLeftAnim", "o0000o", "eyeRightAnim", "Landroid/view/View;", "o0000oO0", "Landroid/view/View;", "eyeLeft", "o0000oOO", "eyeRight", "Lcom/roger/catloadinglibrary/EyelidView;", "o0000oOo", "Lcom/roger/catloadinglibrary/EyelidView;", "eyelidLeft", "o0000oo0", "eyelidRight", "Lcom/roger/catloadinglibrary/GraduallyTextView;", "o0000ooO", "Lcom/roger/catloadinglibrary/GraduallyTextView;", "graduallyTextView", "Landroid/widget/RelativeLayout;", "o000", "Landroid/widget/RelativeLayout;", C5090ra.C5111OooOoOO.OooOoo, "o000O000", "mouse", "o000OoO", "Ljava/lang/String;", "viewText", "o000O0o", "I", "o000Ooo", "Landroid/app/Dialog;", "mainDialog", "catloading_release"}, k = 1, mv = {2, 0, 0})
public final class C3295oO0OO extends ViewOnTouchListenerC2688o0OO000 {

    /* JADX INFO: renamed from: o000, reason: from kotlin metadata */
    public RelativeLayout background;

    /* JADX INFO: renamed from: o0000o, reason: from kotlin metadata */
    public Animation eyeRightAnim;

    /* JADX INFO: renamed from: o0000o0O, reason: from kotlin metadata */
    public Animation operatingAnim;

    /* JADX INFO: renamed from: o0000o0o, reason: from kotlin metadata */
    public Animation eyeLeftAnim;

    /* JADX INFO: renamed from: o0000oO0, reason: from kotlin metadata */
    public View eyeLeft;

    /* JADX INFO: renamed from: o0000oOO, reason: from kotlin metadata */
    public View eyeRight;

    /* JADX INFO: renamed from: o0000oOo, reason: from kotlin metadata */
    public EyelidView eyelidLeft;

    /* JADX INFO: renamed from: o0000oo0, reason: from kotlin metadata */
    public EyelidView eyelidRight;

    /* JADX INFO: renamed from: o0000ooO, reason: from kotlin metadata */
    public GraduallyTextView graduallyTextView;

    /* JADX INFO: renamed from: o000O000, reason: from kotlin metadata */
    public View mouse;

    /* JADX INFO: renamed from: o000O0o, reason: from kotlin metadata */
    public int color;

    /* JADX INFO: renamed from: o000OoO, reason: from kotlin metadata */
    @InterfaceC0687Ja
    public String viewText;

    /* JADX INFO: renamed from: o000Ooo, reason: from kotlin metadata */
    @InterfaceC0687Ja
    public Dialog mainDialog;

    /* JADX INFO: renamed from: com.ninja.engine.oO0OO$OooO00o */
    public static final class OooO00o implements Animation.AnimationListener {
        public OooO00o() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            C4897ooooo0.OooOOOo(animation, ExecutorServiceC4317oo0o0OOO.OooOoO0);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
            C4897ooooo0.OooOOOo(animation, ExecutorServiceC4317oo0o0OOO.OooOoO0);
            EyelidView eyelidView = C3295oO0OO.this.eyelidLeft;
            EyelidView eyelidView2 = null;
            if (eyelidView == null) {
                C4897ooooo0.OoooO0O("eyelidLeft");
                eyelidView = null;
            }
            eyelidView.OooO0Oo();
            EyelidView eyelidView3 = C3295oO0OO.this.eyelidRight;
            if (eyelidView3 == null) {
                C4897ooooo0.OoooO0O("eyelidRight");
            } else {
                eyelidView2 = eyelidView3;
            }
            eyelidView2.OooO0Oo();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            C4897ooooo0.OooOOOo(animation, ExecutorServiceC4317oo0o0OOO.OooOoO0);
        }
    }

    @Override // com.ninja.engine.DialogInterfaceOnCancelListenerC3515oOO0o0OO, androidx.fragment.app.Fragment
    public void o00000oo() {
        Dialog dialog = this.mainDialog;
        if (dialog != null && dialog.isShowing()) {
            Dialog dialog2 = this.mainDialog;
            if (dialog2 != null) {
                dialog2.dismiss();
            }
            this.mainDialog = null;
        }
        super.o00000oo();
    }

    @Override // androidx.fragment.app.Fragment
    public void o0000OO0() {
        View view = this.mouse;
        GraduallyTextView graduallyTextView = null;
        if (view == null) {
            C4897ooooo0.OoooO0O("mouse");
            view = null;
        }
        view.clearAnimation();
        View view2 = this.eyeLeft;
        if (view2 == null) {
            C4897ooooo0.OoooO0O("eyeLeft");
            view2 = null;
        }
        view2.clearAnimation();
        View view3 = this.eyeRight;
        if (view3 == null) {
            C4897ooooo0.OoooO0O("eyeRight");
            view3 = null;
        }
        view3.clearAnimation();
        EyelidView eyelidView = this.eyelidLeft;
        if (eyelidView == null) {
            C4897ooooo0.OoooO0O("eyelidLeft");
            eyelidView = null;
        }
        eyelidView.OooO0o();
        EyelidView eyelidView2 = this.eyelidRight;
        if (eyelidView2 == null) {
            C4897ooooo0.OoooO0O("eyelidRight");
            eyelidView2 = null;
        }
        eyelidView2.OooO0o();
        GraduallyTextView graduallyTextView2 = this.graduallyTextView;
        if (graduallyTextView2 == null) {
            C4897ooooo0.OoooO0O("graduallyTextView");
        } else {
            graduallyTextView = graduallyTextView2;
        }
        graduallyTextView.OooO();
        super.o0000OO0();
    }

    @Override // androidx.fragment.app.Fragment
    public void o0000Oo() {
        View view = this.mouse;
        GraduallyTextView graduallyTextView = null;
        if (view == null) {
            C4897ooooo0.OoooO0O("mouse");
            view = null;
        }
        Animation animation = this.operatingAnim;
        if (animation == null) {
            C4897ooooo0.OoooO0O("operatingAnim");
            animation = null;
        }
        view.setAnimation(animation);
        View view2 = this.eyeLeft;
        if (view2 == null) {
            C4897ooooo0.OoooO0O("eyeLeft");
            view2 = null;
        }
        Animation animation2 = this.eyeLeftAnim;
        if (animation2 == null) {
            C4897ooooo0.OoooO0O("eyeLeftAnim");
            animation2 = null;
        }
        view2.setAnimation(animation2);
        View view3 = this.eyeRight;
        if (view3 == null) {
            C4897ooooo0.OoooO0O("eyeRight");
            view3 = null;
        }
        Animation animation3 = this.eyeRightAnim;
        if (animation3 == null) {
            C4897ooooo0.OoooO0O("eyeRightAnim");
            animation3 = null;
        }
        view3.setAnimation(animation3);
        EyelidView eyelidView = this.eyelidLeft;
        if (eyelidView == null) {
            C4897ooooo0.OoooO0O("eyelidLeft");
            eyelidView = null;
        }
        eyelidView.OooO0o0();
        EyelidView eyelidView2 = this.eyelidRight;
        if (eyelidView2 == null) {
            C4897ooooo0.OoooO0O("eyelidRight");
            eyelidView2 = null;
        }
        eyelidView2.OooO0o0();
        GraduallyTextView graduallyTextView2 = this.graduallyTextView;
        if (graduallyTextView2 == null) {
            C4897ooooo0.OoooO0O("graduallyTextView");
        } else {
            graduallyTextView = graduallyTextView2;
        }
        graduallyTextView.OooO0oo();
        super.o0000Oo();
    }

    @Override // com.ninja.engine.DialogInterfaceOnCancelListenerC3515oOO0o0OO
    @InterfaceC1993ka
    public Dialog o00O0O0o(@InterfaceC0687Ja Bundle savedInstanceState) {
        Window window;
        View decorView;
        Drawable drawableOooO0O0;
        Dialog dialog = new Dialog(o000Oo0o(), C1767hk.OooO0o.OooO0O0);
        dialog.setContentView(C1767hk.C1768OooO0Oo.OooO00o);
        Window window2 = dialog.getWindow();
        if (window2 != null) {
            window2.setGravity(17);
        }
        this.mainDialog = dialog;
        RotateAnimation rotateAnimation = new RotateAnimation(360.0f, 0.0f, 1, 0.5f, 1, 0.5f);
        this.operatingAnim = rotateAnimation;
        rotateAnimation.setRepeatCount(-1);
        Animation animation = this.operatingAnim;
        Animation animation2 = null;
        if (animation == null) {
            C4897ooooo0.OoooO0O("operatingAnim");
            animation = null;
        }
        animation.setDuration(2000L);
        RotateAnimation rotateAnimation2 = new RotateAnimation(360.0f, 0.0f, 1, 0.5f, 1, 0.5f);
        this.eyeLeftAnim = rotateAnimation2;
        rotateAnimation2.setRepeatCount(-1);
        Animation animation3 = this.eyeLeftAnim;
        if (animation3 == null) {
            C4897ooooo0.OoooO0O("eyeLeftAnim");
            animation3 = null;
        }
        animation3.setDuration(2000L);
        RotateAnimation rotateAnimation3 = new RotateAnimation(360.0f, 0.0f, 1, 0.5f, 1, 0.5f);
        this.eyeRightAnim = rotateAnimation3;
        rotateAnimation3.setRepeatCount(-1);
        Animation animation4 = this.eyeRightAnim;
        if (animation4 == null) {
            C4897ooooo0.OoooO0O("eyeRightAnim");
            animation4 = null;
        }
        animation4.setDuration(2000L);
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        Animation animation5 = this.operatingAnim;
        if (animation5 == null) {
            C4897ooooo0.OoooO0O("operatingAnim");
            animation5 = null;
        }
        animation5.setInterpolator(linearInterpolator);
        Animation animation6 = this.eyeLeftAnim;
        if (animation6 == null) {
            C4897ooooo0.OoooO0O("eyeLeftAnim");
            animation6 = null;
        }
        animation6.setInterpolator(linearInterpolator);
        Animation animation7 = this.eyeRightAnim;
        if (animation7 == null) {
            C4897ooooo0.OoooO0O("eyeRightAnim");
            animation7 = null;
        }
        animation7.setInterpolator(linearInterpolator);
        Dialog dialog2 = this.mainDialog;
        if (dialog2 != null && (window = dialog2.getWindow()) != null && (decorView = window.getDecorView()) != null) {
            this.background = (RelativeLayout) decorView.findViewById(C1767hk.OooO0OO.OooO00o);
            if (this.color != 0 && (drawableOooO0O0 = C2503o00o0o0O.OooO0O0(decorView.getContext(), C1767hk.OooO0O0.OooO00o)) != null) {
                Drawable drawableOooOOo = C3603oOOOOoO.OooOOo(drawableOooO0O0);
                C3603oOOOOoO.OooOOO(drawableOooOOo, C3284oO0O0oO.OooO0oO(decorView.getContext(), this.color));
                RelativeLayout relativeLayout = this.background;
                if (relativeLayout == null) {
                    C4897ooooo0.OoooO0O(C5090ra.C5111OooOoOO.OooOoo);
                    relativeLayout = null;
                }
                relativeLayout.setBackground(drawableOooOOo);
            }
            this.mouse = decorView.findViewById(C1767hk.OooO0OO.OooO0oo);
            this.eyeLeft = decorView.findViewById(C1767hk.OooO0OO.OooO0OO);
            this.eyeRight = decorView.findViewById(C1767hk.OooO0OO.OooO0Oo);
            View viewFindViewById = decorView.findViewById(C1767hk.OooO0OO.OooO0o0);
            C4897ooooo0.OooOOO(viewFindViewById, "null cannot be cast to non-null type com.roger.catloadinglibrary.EyelidView");
            EyelidView eyelidView = (EyelidView) viewFindViewById;
            this.eyelidLeft = eyelidView;
            if (eyelidView == null) {
                C4897ooooo0.OoooO0O("eyelidLeft");
                eyelidView = null;
            }
            eyelidView.setColor(C3284oO0O0oO.OooO0oO(o000OoOO(), C1767hk.OooO00o.OooO00o));
            EyelidView eyelidView2 = this.eyelidLeft;
            if (eyelidView2 == null) {
                C4897ooooo0.OoooO0O("eyelidLeft");
                eyelidView2 = null;
            }
            eyelidView2.setFromFull(true);
            View viewFindViewById2 = decorView.findViewById(C1767hk.OooO0OO.OooO0o);
            C4897ooooo0.OooOOO(viewFindViewById2, "null cannot be cast to non-null type com.roger.catloadinglibrary.EyelidView");
            EyelidView eyelidView3 = (EyelidView) viewFindViewById2;
            this.eyelidRight = eyelidView3;
            if (eyelidView3 == null) {
                C4897ooooo0.OoooO0O("eyelidRight");
                eyelidView3 = null;
            }
            eyelidView3.setColor(C3284oO0O0oO.OooO0oO(o000OoOO(), C1767hk.OooO00o.OooO00o));
            EyelidView eyelidView4 = this.eyelidRight;
            if (eyelidView4 == null) {
                C4897ooooo0.OoooO0O("eyelidRight");
                eyelidView4 = null;
            }
            eyelidView4.setFromFull(true);
            View viewFindViewById3 = decorView.findViewById(C1767hk.OooO0OO.OooO0oO);
            C4897ooooo0.OooOOO(viewFindViewById3, "null cannot be cast to non-null type com.roger.catloadinglibrary.GraduallyTextView");
            this.graduallyTextView = (GraduallyTextView) viewFindViewById3;
            if (!TextUtils.isEmpty(this.viewText)) {
                GraduallyTextView graduallyTextView = this.graduallyTextView;
                if (graduallyTextView == null) {
                    C4897ooooo0.OoooO0O("graduallyTextView");
                    graduallyTextView = null;
                }
                graduallyTextView.setText(this.viewText);
            }
            Animation animation8 = this.operatingAnim;
            if (animation8 == null) {
                C4897ooooo0.OoooO0O("operatingAnim");
            } else {
                animation2 = animation8;
            }
            animation2.setAnimationListener(new OooO00o());
        }
        Dialog dialog3 = this.mainDialog;
        C4897ooooo0.OooOOO0(dialog3);
        return dialog3;
    }

    public final void o00O0o(int color) {
        this.color = color;
    }

    public final void o00O0oO(boolean flag) {
        o00O0OOo(flag);
    }

    public final void o00O0oOO(@InterfaceC0687Ja String labelText) {
        this.viewText = labelText;
    }
}
