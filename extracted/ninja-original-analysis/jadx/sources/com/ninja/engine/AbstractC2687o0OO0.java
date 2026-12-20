package com.ninja.engine;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.Property;
import android.view.View;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.o0OO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2687o0OO0 implements com.google.android.material.floatingactionbutton.OooO0O0 {
    public final Context OooO00o;

    @InterfaceC1485da
    public final ExtendedFloatingActionButton OooO0O0;
    public final ArrayList<Animator.AnimatorListener> OooO0OO = new ArrayList<>();
    public final C2407o00OO00o OooO0Oo;

    @InterfaceC0711Ka
    public C5146s7 OooO0o;

    @InterfaceC0711Ka
    public C5146s7 OooO0o0;

    /* JADX INFO: renamed from: com.ninja.engine.o0OO0$OooO00o */
    public class OooO00o extends Property<ExtendedFloatingActionButton, Float> {
        public OooO00o(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public Float get(ExtendedFloatingActionButton extendedFloatingActionButton) {
            return Float.valueOf(C2399o00O0oOo.OooO00o(0.0f, 1.0f, (Color.alpha(extendedFloatingActionButton.getCurrentTextColor()) / 255.0f) / Color.alpha(extendedFloatingActionButton.Oooooo0.getColorForState(extendedFloatingActionButton.getDrawableState(), AbstractC2687o0OO0.this.OooO0O0.Oooooo0.getDefaultColor()))));
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public void set(ExtendedFloatingActionButton extendedFloatingActionButton, Float f) {
            int colorForState = extendedFloatingActionButton.Oooooo0.getColorForState(extendedFloatingActionButton.getDrawableState(), AbstractC2687o0OO0.this.OooO0O0.Oooooo0.getDefaultColor());
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(Color.argb((int) (C2399o00O0oOo.OooO00o(0.0f, Color.alpha(colorForState) / 255.0f, f.floatValue()) * 255.0f), Color.red(colorForState), Color.green(colorForState), Color.blue(colorForState)));
            if (f.floatValue() == 1.0f) {
                extendedFloatingActionButton.OoooOOo(extendedFloatingActionButton.Oooooo0);
            } else {
                extendedFloatingActionButton.OoooOOo(colorStateListValueOf);
            }
        }
    }

    public AbstractC2687o0OO0(@InterfaceC1485da ExtendedFloatingActionButton extendedFloatingActionButton, C2407o00OO00o c2407o00OO00o) {
        this.OooO0O0 = extendedFloatingActionButton;
        this.OooO00o = extendedFloatingActionButton.getContext();
        this.OooO0Oo = c2407o00OO00o;
    }

    @Override // com.google.android.material.floatingactionbutton.OooO0O0
    public final void OooO(@InterfaceC1485da Animator.AnimatorListener animatorListener) {
        this.OooO0OO.add(animatorListener);
    }

    @Override // com.google.android.material.floatingactionbutton.OooO0O0
    @InterfaceC2877o0o000O0
    public void OooO00o() {
        this.OooO0Oo.OooO0O0();
    }

    @Override // com.google.android.material.floatingactionbutton.OooO0O0
    @InterfaceC2877o0o000O0
    public void OooO0O0() {
        this.OooO0Oo.OooO0O0();
    }

    @Override // com.google.android.material.floatingactionbutton.OooO0O0
    public final C5146s7 OooO0OO() {
        C5146s7 c5146s7 = this.OooO0o;
        if (c5146s7 != null) {
            return c5146s7;
        }
        if (this.OooO0o0 == null) {
            this.OooO0o0 = C5146s7.OooO0Oo(this.OooO00o, OooO0Oo());
        }
        return (C5146s7) C1827ih.OooOO0o(this.OooO0o0);
    }

    @Override // com.google.android.material.floatingactionbutton.OooO0O0
    @InterfaceC0711Ka
    public C5146s7 OooO0o() {
        return this.OooO0o;
    }

    @Override // com.google.android.material.floatingactionbutton.OooO0O0
    public final void OooO0oo(@InterfaceC1485da Animator.AnimatorListener animatorListener) {
        this.OooO0OO.remove(animatorListener);
    }

    @Override // com.google.android.material.floatingactionbutton.OooO0O0
    public final void OooOO0(@InterfaceC0711Ka C5146s7 c5146s7) {
        this.OooO0o = c5146s7;
    }

    @Override // com.google.android.material.floatingactionbutton.OooO0O0
    public AnimatorSet OooOO0O() {
        return OooOOOO(OooO0OO());
    }

    @Override // com.google.android.material.floatingactionbutton.OooO0O0
    @InterfaceC1485da
    public final List<Animator.AnimatorListener> OooOO0o() {
        return this.OooO0OO;
    }

    @InterfaceC1485da
    public AnimatorSet OooOOOO(@InterfaceC1485da C5146s7 c5146s7) {
        ArrayList arrayList = new ArrayList();
        if (c5146s7.OooOO0("opacity")) {
            arrayList.add(c5146s7.OooO0o("opacity", this.OooO0O0, View.ALPHA));
        }
        if (c5146s7.OooOO0("scale")) {
            arrayList.add(c5146s7.OooO0o("scale", this.OooO0O0, View.SCALE_Y));
            arrayList.add(c5146s7.OooO0o("scale", this.OooO0O0, View.SCALE_X));
        }
        if (c5146s7.OooOO0("width")) {
            arrayList.add(c5146s7.OooO0o("width", this.OooO0O0, ExtendedFloatingActionButton.o0ooOOo));
        }
        if (c5146s7.OooOO0("height")) {
            arrayList.add(c5146s7.OooO0o("height", this.OooO0O0, ExtendedFloatingActionButton.o0ooOoO));
        }
        if (c5146s7.OooOO0("paddingStart")) {
            arrayList.add(c5146s7.OooO0o("paddingStart", this.OooO0O0, ExtendedFloatingActionButton.o0OOO0o));
        }
        if (c5146s7.OooOO0("paddingEnd")) {
            arrayList.add(c5146s7.OooO0o("paddingEnd", this.OooO0O0, ExtendedFloatingActionButton.o0Oo0oo));
        }
        if (c5146s7.OooOO0("labelOpacity")) {
            arrayList.add(c5146s7.OooO0o("labelOpacity", this.OooO0O0, new OooO00o(Float.class, "LABEL_OPACITY_PROPERTY")));
        }
        AnimatorSet animatorSet = new AnimatorSet();
        C2406o00OO00O.OooO00o(animatorSet, arrayList);
        return animatorSet;
    }

    @Override // com.google.android.material.floatingactionbutton.OooO0O0
    @InterfaceC2877o0o000O0
    public void onAnimationStart(Animator animator) {
        this.OooO0Oo.OooO0OO(animator);
    }
}
