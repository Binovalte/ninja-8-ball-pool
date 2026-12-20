package com.ninja.engine;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.ninja.engine.oOoo00O0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3907oOoo00O0 extends KH {
    public static final int o000000 = 1;
    public static final int o000000O = 2;
    public static final String o000OOo = "Fade";
    public static final String o0O0O00 = "android:fade:transitionAlpha";

    /* JADX INFO: renamed from: com.ninja.engine.oOoo00O0$OooO00o */
    public static class OooO00o extends AnimatorListenerAdapter implements VA.OooOO0 {
        public final View OooO00o;
        public boolean OooO0O0 = false;

        public OooO00o(View view) {
            this.OooO00o = view;
        }

        @Override // com.ninja.engine.VA.OooOO0
        public void OooO00o(@InterfaceC1485da VA va) {
            this.OooO00o.setTag(C0749Lj.OooO00o.OooOO0, null);
        }

        @Override // com.ninja.engine.VA.OooOO0
        public void OooOOOO(@InterfaceC1485da VA va) {
            this.OooO00o.setTag(C0749Lj.OooO00o.OooOO0, Float.valueOf(this.OooO00o.getVisibility() == 0 ? C5157sH.OooO0O0(this.OooO00o) : 0.0f));
        }

        @Override // com.ninja.engine.VA.OooOO0
        public /* synthetic */ void OooOo00(VA va, boolean z) {
            ZA.OooO00o(this, va, z);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            C5157sH.OooO0o(this.OooO00o, 1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.OooO00o.hasOverlappingRendering() && this.OooO00o.getLayerType() == 0) {
                this.OooO0O0 = true;
                this.OooO00o.setLayerType(2, null);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@InterfaceC1485da Animator animator, boolean z) {
            if (this.OooO0O0) {
                this.OooO00o.setLayerType(0, null);
            }
            if (z) {
                return;
            }
            C5157sH.OooO0o(this.OooO00o, 1.0f);
            C5157sH.OooO00o(this.OooO00o);
        }

        @Override // com.ninja.engine.VA.OooOO0
        public void OooO0OO(@InterfaceC1485da VA va) {
        }

        @Override // com.ninja.engine.VA.OooOO0
        public void OooO0o0(@InterfaceC1485da VA va) {
        }

        @Override // com.ninja.engine.VA.OooOO0
        public void OooOOo0(@InterfaceC1485da VA va) {
        }

        @Override // com.ninja.engine.VA.OooOO0
        public void OooO0O0(@InterfaceC1485da VA va, boolean z) {
        }
    }

    public C3907oOoo00O0() {
    }

    public static float o0000OoO(DB db, float f) {
        Float f2;
        return (db == null || (f2 = (Float) db.OooO00o.get(o0O0O00)) == null) ? f : f2.floatValue();
    }

    @Override // com.ninja.engine.KH, com.ninja.engine.VA
    public void OooOo0o(@InterfaceC1485da DB db) {
        super.OooOo0o(db);
        Float fValueOf = (Float) db.OooO0O0.getTag(C0749Lj.OooO00o.OooOO0);
        if (fValueOf == null) {
            fValueOf = Float.valueOf(db.OooO0O0.getVisibility() == 0 ? C5157sH.OooO0O0(db.OooO0O0) : 0.0f);
        }
        db.OooO00o.put(o0O0O00, fValueOf);
    }

    @Override // com.ninja.engine.KH
    @InterfaceC0711Ka
    public Animator o0000OO0(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC1485da View view, @InterfaceC0711Ka DB db, @InterfaceC0711Ka DB db2) {
        C5157sH.OooO0OO(view);
        return o0000Oo(view, o0000OoO(db, 0.0f), 1.0f);
    }

    @Override // com.ninja.engine.KH
    @InterfaceC0711Ka
    public Animator o0000OOO(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC1485da View view, @InterfaceC0711Ka DB db, @InterfaceC0711Ka DB db2) {
        C5157sH.OooO0OO(view);
        Animator animatorO0000Oo = o0000Oo(view, o0000OoO(db, 1.0f), 0.0f);
        if (animatorO0000Oo == null) {
            C5157sH.OooO0o(view, o0000OoO(db2, 1.0f));
        }
        return animatorO0000Oo;
    }

    public final Animator o0000Oo(View view, float f, float f2) {
        if (f == f2) {
            return null;
        }
        C5157sH.OooO0o(view, f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, C5157sH.OooO0OO, f2);
        OooO00o oooO00o = new OooO00o(view);
        objectAnimatorOfFloat.addListener(oooO00o);
        OoooOoO().OooO0o0(oooO00o);
        return objectAnimatorOfFloat;
    }

    @Override // com.ninja.engine.VA
    public boolean o0OoOo0() {
        return true;
    }

    public C3907oOoo00O0(int i) {
        o0000Oo0(i);
    }

    public C3907oOoo00O0(@InterfaceC1485da Context context, @InterfaceC1485da AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5501xw.OooO0o);
        o0000Oo0(C1666gC.OooOO0O(typedArrayObtainStyledAttributes, (XmlResourceParser) attributeSet, "fadingMode", 0, o0000O0O()));
        typedArrayObtainStyledAttributes.recycle();
    }
}
