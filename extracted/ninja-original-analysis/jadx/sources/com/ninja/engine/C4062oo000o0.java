package com.ninja.engine;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ninja.engine.oo000o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(21)
public class C4062oo000o0 extends com.google.android.material.floatingactionbutton.OooO00o {

    @InterfaceC0711Ka
    public StateListAnimator Ooooo0o;

    /* JADX INFO: renamed from: com.ninja.engine.oo000o0$OooO00o */
    public static class OooO00o extends C1851j5 {
        public OooO00o(C0668Iq c0668Iq) {
            super(c0668Iq);
        }

        @Override // com.ninja.engine.C1851j5, android.graphics.drawable.Drawable
        public boolean isStateful() {
            return true;
        }
    }

    public C4062oo000o0(FloatingActionButton floatingActionButton, InterfaceC0635Hq interfaceC0635Hq) {
        super(floatingActionButton, interfaceC0635Hq);
    }

    @Override // com.google.android.material.floatingactionbutton.OooO00o
    @InterfaceC1485da
    public C1851j5 OooOO0o() {
        return new OooO00o((C0668Iq) C1827ih.OooOO0o(this.OooO00o));
    }

    @Override // com.google.android.material.floatingactionbutton.OooO00o
    public float OooOOO() {
        return this.OooOo0o.getElevation();
    }

    @Override // com.google.android.material.floatingactionbutton.OooO00o
    public void OooOOoo(@InterfaceC1485da Rect rect) {
        if (this.OooOo.OooO0OO()) {
            super.OooOOoo(rect);
        } else {
            int sizeDimension = !OooooOo() ? (this.OooOO0O - this.OooOo0o.getSizeDimension()) / 2 : 0;
            rect.set(sizeDimension, sizeDimension, sizeDimension, sizeDimension);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.OooO00o
    public void OooOoO0(ColorStateList colorStateList, @InterfaceC0711Ka PorterDuff.Mode mode, ColorStateList colorStateList2, int i) {
        Drawable layerDrawable;
        C1851j5 c1851j5OooOO0o = OooOO0o();
        this.OooO0O0 = c1851j5OooOO0o;
        c1851j5OooOO0o.setTintList(colorStateList);
        if (mode != null) {
            this.OooO0O0.setTintMode(mode);
        }
        this.OooO0O0.OoooOoo(this.OooOo0o.getContext());
        if (i > 0) {
            this.OooO0Oo = o00O0O(i, colorStateList);
            layerDrawable = new LayerDrawable(new Drawable[]{(Drawable) C1827ih.OooOO0o(this.OooO0Oo), (Drawable) C1827ih.OooOO0o(this.OooO0O0)});
        } else {
            this.OooO0Oo = null;
            layerDrawable = this.OooO0O0;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(C5184sn.OooO0o0(colorStateList2), layerDrawable, null);
        this.OooO0OO = rippleDrawable;
        this.OooO0o0 = rippleDrawable;
    }

    @Override // com.google.android.material.floatingactionbutton.OooO00o
    public void OooOooO() {
        Ooooooo();
    }

    @Override // com.google.android.material.floatingactionbutton.OooO00o
    public void Oooo000(int[] iArr) {
        FloatingActionButton floatingActionButton;
        if (Build.VERSION.SDK_INT == 21) {
            float f = 0.0f;
            if (this.OooOo0o.isEnabled()) {
                this.OooOo0o.setElevation(this.OooO0oo);
                if (this.OooOo0o.isPressed()) {
                    floatingActionButton = this.OooOo0o;
                    f = this.OooOO0;
                } else if (this.OooOo0o.isFocused() || this.OooOo0o.isHovered()) {
                    floatingActionButton = this.OooOo0o;
                    f = this.OooO;
                }
                floatingActionButton.setTranslationZ(f);
            }
            this.OooOo0o.setElevation(0.0f);
            floatingActionButton = this.OooOo0o;
            floatingActionButton.setTranslationZ(f);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.OooO00o
    public void Oooo00O(float f, float f2, float f3) {
        if (Build.VERSION.SDK_INT == 21) {
            this.OooOo0o.refreshDrawableState();
        } else if (this.OooOo0o.getStateListAnimator() == this.Ooooo0o) {
            StateListAnimator stateListAnimatorO00Oo0 = o00Oo0(f, f2, f3);
            this.Ooooo0o = stateListAnimatorO00Oo0;
            this.OooOo0o.setStateListAnimator(stateListAnimatorO00Oo0);
        }
        if (OooooO0()) {
            Ooooooo();
        }
    }

    @Override // com.google.android.material.floatingactionbutton.OooO00o
    public boolean Oooo0oo() {
        return false;
    }

    @Override // com.google.android.material.floatingactionbutton.OooO00o
    public void OoooOoO(@InterfaceC0711Ka ColorStateList colorStateList) {
        Drawable drawable = this.OooO0OO;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(C5184sn.OooO0o0(colorStateList));
        } else {
            super.OoooOoO(colorStateList);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.OooO00o
    public boolean OooooO0() {
        return this.OooOo.OooO0OO() || !OooooOo();
    }

    @InterfaceC1485da
    public C2784o0Oo00oO o00O0O(int i, ColorStateList colorStateList) {
        Context context = this.OooOo0o.getContext();
        C2784o0Oo00oO c2784o0Oo00oO = new C2784o0Oo00oO((C0668Iq) C1827ih.OooOO0o(this.OooO00o));
        c2784o0Oo00oO.OooO0o(C3284oO0O0oO.OooO0oO(context, C1293ak.C1295OooO0o0.o000000O), C3284oO0O0oO.OooO0oO(context, C1293ak.C1295OooO0o0.o000000), C3284oO0O0oO.OooO0oO(context, C1293ak.C1295OooO0o0.o0O0O00), C3284oO0O0oO.OooO0oO(context, C1293ak.C1295OooO0o0.o000OOo));
        c2784o0Oo00oO.OooO0o0(i);
        c2784o0Oo00oO.OooO0Oo(colorStateList);
        return c2784o0Oo00oO;
    }

    @InterfaceC1485da
    public final StateListAnimator o00Oo0(float f, float f2, float f3) {
        StateListAnimator stateListAnimator = new StateListAnimator();
        stateListAnimator.addState(com.google.android.material.floatingactionbutton.OooO00o.OoooOOO, o00Ooo(f, f3));
        stateListAnimator.addState(com.google.android.material.floatingactionbutton.OooO00o.OoooOOo, o00Ooo(f, f2));
        stateListAnimator.addState(com.google.android.material.floatingactionbutton.OooO00o.OoooOo0, o00Ooo(f, f2));
        stateListAnimator.addState(com.google.android.material.floatingactionbutton.OooO00o.OoooOoO, o00Ooo(f, f2));
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofFloat(this.OooOo0o, "elevation", f).setDuration(0L));
        int i = Build.VERSION.SDK_INT;
        if (i >= 22 && i <= 24) {
            FloatingActionButton floatingActionButton = this.OooOo0o;
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, floatingActionButton.getTranslationZ()).setDuration(100L));
        }
        arrayList.add(ObjectAnimator.ofFloat(this.OooOo0o, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, 0.0f).setDuration(100L));
        animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
        animatorSet.setInterpolator(com.google.android.material.floatingactionbutton.OooO00o.OooOooO);
        stateListAnimator.addState(com.google.android.material.floatingactionbutton.OooO00o.OoooOoo, animatorSet);
        stateListAnimator.addState(com.google.android.material.floatingactionbutton.OooO00o.Ooooo00, o00Ooo(0.0f, 0.0f));
        return stateListAnimator;
    }

    @InterfaceC1485da
    public final Animator o00Ooo(float f, float f2) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(this.OooOo0o, "elevation", f).setDuration(0L)).with(ObjectAnimator.ofFloat(this.OooOo0o, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, f2).setDuration(100L));
        animatorSet.setInterpolator(com.google.android.material.floatingactionbutton.OooO00o.OooOooO);
        return animatorSet;
    }

    @Override // com.google.android.material.floatingactionbutton.OooO00o
    public void OooOoo0() {
    }

    @Override // com.google.android.material.floatingactionbutton.OooO00o
    public void Oooooo() {
    }
}
