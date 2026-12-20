package com.ninja.engine;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.textfield.TextInputLayout;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.ooOo0o0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4621ooOo0o0O {
    public static final int OooOoo = 217;
    public static final int OooOooO = 167;
    public static final int OooOooo = 0;
    public static final int Oooo0 = 1;
    public static final int Oooo000 = 1;
    public static final int Oooo00O = 2;
    public static final int Oooo00o = 0;
    public static final int Oooo0O0 = 2;
    public LinearLayout OooO;
    public final int OooO00o;
    public final int OooO0O0;
    public final int OooO0OO;

    @InterfaceC1485da
    public final TimeInterpolator OooO0Oo;

    @InterfaceC1485da
    public final TimeInterpolator OooO0o;

    @InterfaceC1485da
    public final TimeInterpolator OooO0o0;
    public final Context OooO0oO;

    @InterfaceC1485da
    public final TextInputLayout OooO0oo;
    public int OooOO0;
    public FrameLayout OooOO0O;

    @InterfaceC0711Ka
    public Animator OooOO0o;
    public int OooOOO;
    public final float OooOOO0;
    public int OooOOOO;

    @InterfaceC0711Ka
    public CharSequence OooOOOo;

    @InterfaceC0711Ka
    public TextView OooOOo;
    public boolean OooOOo0;

    @InterfaceC0711Ka
    public CharSequence OooOOoo;
    public boolean OooOo;
    public int OooOo0;
    public int OooOo00;

    @InterfaceC0711Ka
    public ColorStateList OooOo0O;
    public CharSequence OooOo0o;
    public int OooOoO;

    @InterfaceC0711Ka
    public TextView OooOoO0;

    @InterfaceC0711Ka
    public ColorStateList OooOoOO;
    public Typeface OooOoo0;

    /* JADX INFO: renamed from: com.ninja.engine.ooOo0o0O$OooO00o */
    public class OooO00o extends AnimatorListenerAdapter {
        public final /* synthetic */ int OooO00o;
        public final /* synthetic */ TextView OooO0O0;
        public final /* synthetic */ int OooO0OO;
        public final /* synthetic */ TextView OooO0Oo;

        public OooO00o(int i, TextView textView, int i2, TextView textView2) {
            this.OooO00o = i;
            this.OooO0O0 = textView;
            this.OooO0OO = i2;
            this.OooO0Oo = textView2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C4621ooOo0o0O.this.OooOOO = this.OooO00o;
            C4621ooOo0o0O.this.OooOO0o = null;
            TextView textView = this.OooO0O0;
            if (textView != null) {
                textView.setVisibility(4);
                if (this.OooO0OO == 1 && C4621ooOo0o0O.this.OooOOo != null) {
                    C4621ooOo0o0O.this.OooOOo.setText((CharSequence) null);
                }
            }
            TextView textView2 = this.OooO0Oo;
            if (textView2 != null) {
                textView2.setTranslationY(0.0f);
                this.OooO0Oo.setAlpha(1.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            TextView textView = this.OooO0Oo;
            if (textView != null) {
                textView.setVisibility(0);
                this.OooO0Oo.setAlpha(0.0f);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ooOo0o0O$OooO0O0 */
    public class OooO0O0 extends View.AccessibilityDelegate {
        public OooO0O0() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            EditText editText = C4621ooOo0o0O.this.OooO0oo.getEditText();
            if (editText != null) {
                accessibilityNodeInfo.setLabeledBy(editText);
            }
        }
    }

    public C4621ooOo0o0O(@InterfaceC1485da TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.OooO0oO = context;
        this.OooO0oo = textInputLayout;
        this.OooOOO0 = context.getResources().getDimensionPixelSize(C1293ak.OooO0o.o000Oo0O);
        this.OooO00o = C5333v7.OooO0o(context, C1293ak.OooO0OO.o0oo00o0, 217);
        this.OooO0O0 = C5333v7.OooO0o(context, C1293ak.OooO0OO.o0oo00O0, 167);
        this.OooO0OO = C5333v7.OooO0o(context, C1293ak.OooO0OO.o0oo00o0, 167);
        this.OooO0Oo = C5333v7.OooO0oO(context, C1293ak.OooO0OO.o0oo0O0, C2399o00O0oOo.OooO0Oo);
        int i = C1293ak.OooO0OO.o0oo0O0;
        TimeInterpolator timeInterpolator = C2399o00O0oOo.OooO00o;
        this.OooO0o0 = C5333v7.OooO0oO(context, i, timeInterpolator);
        this.OooO0o = C5333v7.OooO0oO(context, C1293ak.OooO0OO.o0oo0o, timeInterpolator);
    }

    public final void OooO(@InterfaceC1485da List<Animator> list, boolean z, @InterfaceC0711Ka TextView textView, int i, int i2, int i3) {
        if (textView == null || !z) {
            return;
        }
        if (i == i3 || i == i2) {
            ObjectAnimator objectAnimatorOooOO0 = OooOO0(textView, i3 == i);
            if (i == i3 && i2 != 0) {
                objectAnimatorOooOO0.setStartDelay(this.OooO0OO);
            }
            list.add(objectAnimatorOooOO0);
            if (i3 != i || i2 == 0) {
                return;
            }
            ObjectAnimator objectAnimatorOooOO0O = OooOO0O(textView);
            objectAnimatorOooOO0O.setStartDelay(this.OooO0OO);
            list.add(objectAnimatorOooOO0O);
        }
    }

    public void OooO0o() {
        if (OooO0oO()) {
            EditText editText = this.OooO0oo.getEditText();
            boolean zOooOO0 = C1795i5.OooOO0(this.OooO0oO);
            C1864jG.o000ooO(this.OooO, OooOo(zOooOO0, C1293ak.OooO0o.o0Oo0O0, C1864jG.o00Oo0(editText)), OooOo(zOooOO0, C1293ak.OooO0o.o0Oo0O0O, this.OooO0oO.getResources().getDimensionPixelSize(C1293ak.OooO0o.o0Oo0O00)), OooOo(zOooOO0, C1293ak.OooO0o.o0Oo0O0, C1864jG.o00O0O(editText)), 0);
        }
    }

    public void OooO0o0(TextView textView, int i) {
        if (this.OooO == null && this.OooOO0O == null) {
            LinearLayout linearLayout = new LinearLayout(this.OooO0oO);
            this.OooO = linearLayout;
            linearLayout.setOrientation(0);
            this.OooO0oo.addView(this.OooO, -1, -2);
            this.OooOO0O = new FrameLayout(this.OooO0oO);
            this.OooO.addView(this.OooOO0O, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (this.OooO0oo.getEditText() != null) {
                OooO0o();
            }
        }
        if (OooOooo(i)) {
            this.OooOO0O.setVisibility(0);
            this.OooOO0O.addView(textView);
        } else {
            this.OooO.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.OooO.setVisibility(0);
        this.OooOO0++;
    }

    public final boolean OooO0oO() {
        return (this.OooO == null || this.OooO0oo.getEditText() == null) ? false : true;
    }

    public void OooO0oo() {
        Animator animator = this.OooOO0o;
        if (animator != null) {
            animator.cancel();
        }
    }

    public final ObjectAnimator OooOO0(TextView textView, boolean z) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, z ? 1.0f : 0.0f);
        objectAnimatorOfFloat.setDuration(z ? this.OooO0O0 : this.OooO0OO);
        objectAnimatorOfFloat.setInterpolator(z ? this.OooO0o0 : this.OooO0o);
        return objectAnimatorOfFloat;
    }

    public final ObjectAnimator OooOO0O(TextView textView) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.TRANSLATION_Y, -this.OooOOO0, 0.0f);
        objectAnimatorOfFloat.setDuration(this.OooO00o);
        objectAnimatorOfFloat.setInterpolator(this.OooO0Oo);
        return objectAnimatorOfFloat;
    }

    public boolean OooOO0o() {
        return OooOoo(this.OooOOO);
    }

    @InterfaceC0711Ka
    public final TextView OooOOO(int i) {
        if (i == 1) {
            return this.OooOOo;
        }
        if (i != 2) {
            return null;
        }
        return this.OooOoO0;
    }

    public boolean OooOOO0() {
        return OooOoo(this.OooOOOO);
    }

    public int OooOOOO() {
        return this.OooOo00;
    }

    @InterfaceC0711Ka
    public CharSequence OooOOOo() {
        return this.OooOOoo;
    }

    @InterfaceC3158oO0000O
    public int OooOOo() {
        TextView textView = this.OooOOo;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    @InterfaceC0711Ka
    public CharSequence OooOOo0() {
        return this.OooOOOo;
    }

    @InterfaceC0711Ka
    public ColorStateList OooOOoo() {
        TextView textView = this.OooOOo;
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    public final int OooOo(boolean z, @InterfaceC3522oOO0o0oo int i, int i2) {
        return z ? this.OooO0oO.getResources().getDimensionPixelSize(i) : i2;
    }

    @InterfaceC0711Ka
    public View OooOo0() {
        return this.OooOoO0;
    }

    public CharSequence OooOo00() {
        return this.OooOo0o;
    }

    @InterfaceC0711Ka
    public ColorStateList OooOo0O() {
        TextView textView = this.OooOoO0;
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    @InterfaceC3158oO0000O
    public int OooOo0o() {
        TextView textView = this.OooOoO0;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    public boolean OooOoO() {
        return OooOooO(this.OooOOOO);
    }

    public boolean OooOoO0() {
        return OooOooO(this.OooOOO);
    }

    public void OooOoOO() {
        this.OooOOOo = null;
        OooO0oo();
        if (this.OooOOO == 1) {
            this.OooOOOO = (!this.OooOo || TextUtils.isEmpty(this.OooOo0o)) ? 0 : 2;
        }
        OoooOOo(this.OooOOO, this.OooOOOO, OoooOO0(this.OooOOo, ""));
    }

    public final boolean OooOoo(int i) {
        return (i != 1 || this.OooOOo == null || TextUtils.isEmpty(this.OooOOOo)) ? false : true;
    }

    public void OooOoo0() {
        OooO0oo();
        int i = this.OooOOO;
        if (i == 2) {
            this.OooOOOO = 0;
        }
        OoooOOo(i, this.OooOOOO, OoooOO0(this.OooOoO0, ""));
    }

    public final boolean OooOooO(int i) {
        return (i != 2 || this.OooOoO0 == null || TextUtils.isEmpty(this.OooOo0o)) ? false : true;
    }

    public boolean OooOooo(int i) {
        return i == 0 || i == 1;
    }

    public void Oooo(boolean z) {
        if (this.OooOo == z) {
            return;
        }
        OooO0oo();
        if (z) {
            C2515o00oO000 c2515o00oO000 = new C2515o00oO000(this.OooO0oO);
            this.OooOoO0 = c2515o00oO000;
            c2515o00oO000.setId(C1293ak.C1297OooO0oo.o00ooo00);
            this.OooOoO0.setTextAlignment(5);
            Typeface typeface = this.OooOoo0;
            if (typeface != null) {
                this.OooOoO0.setTypeface(typeface);
            }
            this.OooOoO0.setVisibility(4);
            C1864jG.o000OOoO(this.OooOoO0, 1);
            Oooo0oo(this.OooOoO);
            OoooO00(this.OooOoOO);
            OooO0o0(this.OooOoO0, 1);
            this.OooOoO0.setAccessibilityDelegate(new OooO0O0());
        } else {
            OooOoo0();
            Oooo00o(this.OooOoO0, 1);
            this.OooOoO0 = null;
            this.OooO0oo.o00000OO();
            this.OooO0oo.o0000O0O();
        }
        this.OooOo = z;
    }

    public final void Oooo0(int i, int i2) {
        TextView textViewOooOOO;
        TextView textViewOooOOO2;
        if (i == i2) {
            return;
        }
        if (i2 != 0 && (textViewOooOOO2 = OooOOO(i2)) != null) {
            textViewOooOOO2.setVisibility(0);
            textViewOooOOO2.setAlpha(1.0f);
        }
        if (i != 0 && (textViewOooOOO = OooOOO(i)) != null) {
            textViewOooOOO.setVisibility(4);
            if (i == 1) {
                textViewOooOOO.setText((CharSequence) null);
            }
        }
        this.OooOOO = i2;
    }

    public boolean Oooo000() {
        return this.OooOOo0;
    }

    public boolean Oooo00O() {
        return this.OooOo;
    }

    public void Oooo00o(TextView textView, int i) {
        ViewGroup viewGroup;
        if (this.OooO == null) {
            return;
        }
        if (!OooOooo(i) || (viewGroup = this.OooOO0O) == null) {
            viewGroup = this.OooO;
        }
        viewGroup.removeView(textView);
        int i2 = this.OooOO0 - 1;
        this.OooOO0 = i2;
        OoooO(this.OooO, i2);
    }

    public void Oooo0O0(int i) {
        this.OooOo00 = i;
        TextView textView = this.OooOOo;
        if (textView != null) {
            C1864jG.o000OOoO(textView, i);
        }
    }

    public void Oooo0OO(@InterfaceC0711Ka CharSequence charSequence) {
        this.OooOOoo = charSequence;
        TextView textView = this.OooOOo;
        if (textView != null) {
            textView.setContentDescription(charSequence);
        }
    }

    public void Oooo0o(@InterfaceC5439ww int i) {
        this.OooOo0 = i;
        TextView textView = this.OooOOo;
        if (textView != null) {
            this.OooO0oo.o0ooOoO(textView, i);
        }
    }

    public void Oooo0o0(boolean z) {
        if (this.OooOOo0 == z) {
            return;
        }
        OooO0oo();
        if (z) {
            C2515o00oO000 c2515o00oO000 = new C2515o00oO000(this.OooO0oO);
            this.OooOOo = c2515o00oO000;
            c2515o00oO000.setId(C1293ak.C1297OooO0oo.o00ooOoo);
            this.OooOOo.setTextAlignment(5);
            Typeface typeface = this.OooOoo0;
            if (typeface != null) {
                this.OooOOo.setTypeface(typeface);
            }
            Oooo0o(this.OooOo0);
            Oooo0oO(this.OooOo0O);
            Oooo0OO(this.OooOOoo);
            Oooo0O0(this.OooOo00);
            this.OooOOo.setVisibility(4);
            OooO0o0(this.OooOOo, 0);
        } else {
            OooOoOO();
            Oooo00o(this.OooOOo, 0);
            this.OooOOo = null;
            this.OooO0oo.o00000OO();
            this.OooO0oo.o0000O0O();
        }
        this.OooOOo0 = z;
    }

    public void Oooo0oO(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.OooOo0O = colorStateList;
        TextView textView = this.OooOOo;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    public void Oooo0oo(@InterfaceC5439ww int i) {
        this.OooOoO = i;
        TextView textView = this.OooOoO0;
        if (textView != null) {
            Ny.OooOooO(textView, i);
        }
    }

    public final void OoooO(@InterfaceC1485da ViewGroup viewGroup, int i) {
        if (i == 0) {
            viewGroup.setVisibility(8);
        }
    }

    public final void OoooO0(@InterfaceC0711Ka TextView textView, Typeface typeface) {
        if (textView != null) {
            textView.setTypeface(typeface);
        }
    }

    public void OoooO00(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.OooOoOO = colorStateList;
        TextView textView = this.OooOoO0;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    public void OoooO0O(Typeface typeface) {
        if (typeface != this.OooOoo0) {
            this.OooOoo0 = typeface;
            OoooO0(this.OooOOo, typeface);
            OoooO0(this.OooOoO0, typeface);
        }
    }

    public final boolean OoooOO0(@InterfaceC0711Ka TextView textView, @InterfaceC1485da CharSequence charSequence) {
        return C1864jG.o0000OO(this.OooO0oo) && this.OooO0oo.isEnabled() && !(this.OooOOOO == this.OooOOO && textView != null && TextUtils.equals(textView.getText(), charSequence));
    }

    public void OoooOOO(CharSequence charSequence) {
        OooO0oo();
        this.OooOo0o = charSequence;
        this.OooOoO0.setText(charSequence);
        int i = this.OooOOO;
        if (i != 2) {
            this.OooOOOO = 2;
        }
        OoooOOo(i, this.OooOOOO, OoooOO0(this.OooOoO0, charSequence));
    }

    public final void OoooOOo(int i, int i2, boolean z) {
        if (i == i2) {
            return;
        }
        if (z) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.OooOO0o = animatorSet;
            ArrayList arrayList = new ArrayList();
            OooO(arrayList, this.OooOo, this.OooOoO0, 2, i, i2);
            OooO(arrayList, this.OooOOo0, this.OooOOo, 1, i, i2);
            C2406o00OO00O.OooO00o(animatorSet, arrayList);
            animatorSet.addListener(new OooO00o(i2, OooOOO(i), i, OooOOO(i2)));
            animatorSet.start();
        } else {
            Oooo0(i, i2);
        }
        this.OooO0oo.o00000OO();
        this.OooO0oo.o00000oo(z);
        this.OooO0oo.o0000O0O();
    }

    public void o000oOoO(CharSequence charSequence) {
        OooO0oo();
        this.OooOOOo = charSequence;
        this.OooOOo.setText(charSequence);
        int i = this.OooOOO;
        if (i != 1) {
            this.OooOOOO = 1;
        }
        OoooOOo(i, this.OooOOOO, OoooOO0(this.OooOOo, charSequence));
    }
}
