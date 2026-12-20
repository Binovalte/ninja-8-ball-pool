package com.ninja.engine;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;

/* JADX INFO: renamed from: com.ninja.engine.oOOo00O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3660oOOo00O extends AbstractC3780oOo00O0 {

    @InterfaceC3028o0oo0000(api = 21)
    public static final boolean OooOOoo = true;
    public static final int OooOo0 = 67;
    public static final int OooOo00 = 50;
    public final View.OnClickListener OooO;
    public final int OooO0o;
    public final int OooO0o0;

    @InterfaceC1485da
    public final TimeInterpolator OooO0oO;

    @InterfaceC0711Ka
    public AutoCompleteTextView OooO0oo;
    public final View.OnFocusChangeListener OooOO0;
    public final C0920OoooOoO.InterfaceC0922OooO0o0 OooOO0O;
    public boolean OooOO0o;
    public boolean OooOOO;
    public boolean OooOOO0;
    public long OooOOOO;

    @InterfaceC0711Ka
    public AccessibilityManager OooOOOo;
    public ValueAnimator OooOOo;
    public ValueAnimator OooOOo0;

    /* JADX INFO: renamed from: com.ninja.engine.oOOo00O$OooO00o */
    public class OooO00o extends AnimatorListenerAdapter {
        public OooO00o() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C3660oOOo00O.this.OooOOo();
            C3660oOOo00O.this.OooOOo.start();
        }
    }

    public C3660oOOo00O(@InterfaceC1485da com.google.android.material.textfield.OooO00o oooO00o) {
        super(oooO00o);
        this.OooO = new View.OnClickListener() { // from class: com.ninja.engine.oOOo000O
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.OooOOoo.Oooo0O0(view);
            }
        };
        this.OooOO0 = new View.OnFocusChangeListener() { // from class: com.ninja.engine.oOOo000o
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.OooO00o.Oooo0OO(view, z);
            }
        };
        this.OooOO0O = new C0920OoooOoO.InterfaceC0922OooO0o0() { // from class: com.ninja.engine.oOOo00
            @Override // com.ninja.engine.C0920OoooOoO.InterfaceC0922OooO0o0
            public final void onTouchExplorationStateChanged(boolean z) {
                this.OooO00o.Oooo0o0(z);
            }
        };
        this.OooOOOO = Long.MAX_VALUE;
        this.OooO0o = C5333v7.OooO0o(oooO00o.getContext(), C1293ak.OooO0OO.o0oo00Oo, 67);
        this.OooO0o0 = C5333v7.OooO0o(oooO00o.getContext(), C1293ak.OooO0OO.o0oo00Oo, 50);
        this.OooO0oO = C5333v7.OooO0oO(oooO00o.getContext(), C1293ak.OooO0OO.o0oo0o, C2399o00O0oOo.OooO00o);
    }

    @InterfaceC1485da
    public static AutoCompleteTextView OooOooO(EditText editText) {
        if (editText instanceof AutoCompleteTextView) {
            return (AutoCompleteTextView) editText;
        }
        throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
    }

    private void Oooo000() {
        this.OooOOo = OooOooo(this.OooO0o, 0.0f, 1.0f);
        ValueAnimator valueAnimatorOooOooo = OooOooo(this.OooO0o0, 1.0f, 0.0f);
        this.OooOOo0 = valueAnimatorOooOooo;
        valueAnimatorOooOooo.addListener(new OooO00o());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Oooo0O0(View view) {
        OoooO00();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Oooo0OO(View view, boolean z) {
        this.OooOO0o = z;
        OooOOo();
        if (z) {
            return;
        }
        Oooo0oo(false);
        this.OooOOO0 = false;
    }

    @Override // com.ninja.engine.AbstractC3780oOo00O0
    public boolean OooO(int i) {
        return i != 0;
    }

    @Override // com.ninja.engine.AbstractC3780oOo00O0
    public void OooO00o(Editable editable) {
        if (this.OooOOOo.isTouchExplorationEnabled() && C3722oOOoOoO.OooO00o(this.OooO0oo) && !this.OooO0Oo.hasFocus()) {
            this.OooO0oo.dismissDropDown();
        }
        this.OooO0oo.post(new Runnable() { // from class: com.ninja.engine.oOOo00O0
            @Override // java.lang.Runnable
            public final void run() {
                this.OooOOoo.Oooo00o();
            }
        });
    }

    @Override // com.ninja.engine.AbstractC3780oOo00O0
    public int OooO0OO() {
        return C1293ak.OooOOO0.o000oOoO;
    }

    @Override // com.ninja.engine.AbstractC3780oOo00O0
    public int OooO0Oo() {
        return OooOOoo ? C1293ak.C1296OooO0oO.o000Ooo0 : C1293ak.C1296OooO0oO.o000OooO;
    }

    @Override // com.ninja.engine.AbstractC3780oOo00O0
    public View.OnClickListener OooO0o() {
        return this.OooO;
    }

    @Override // com.ninja.engine.AbstractC3780oOo00O0
    public View.OnFocusChangeListener OooO0o0() {
        return this.OooOO0;
    }

    @Override // com.ninja.engine.AbstractC3780oOo00O0
    public C0920OoooOoO.InterfaceC0922OooO0o0 OooO0oo() {
        return this.OooOO0O;
    }

    @Override // com.ninja.engine.AbstractC3780oOo00O0
    public boolean OooOO0() {
        return true;
    }

    @Override // com.ninja.engine.AbstractC3780oOo00O0
    public boolean OooOO0O() {
        return this.OooOO0o;
    }

    @Override // com.ninja.engine.AbstractC3780oOo00O0
    public boolean OooOO0o() {
        return true;
    }

    @Override // com.ninja.engine.AbstractC3780oOo00O0
    public void OooOOO(@InterfaceC0711Ka EditText editText) {
        this.OooO0oo = OooOooO(editText);
        Oooo();
        this.OooO00o.setErrorIconDrawable((Drawable) null);
        if (!C3722oOOoOoO.OooO00o(editText) && this.OooOOOo.isTouchExplorationEnabled()) {
            C1864jG.o000o0O(this.OooO0Oo, 2);
        }
        this.OooO00o.setEndIconVisible(true);
    }

    @Override // com.ninja.engine.AbstractC3780oOo00O0
    public boolean OooOOO0() {
        return this.OooOOO;
    }

    @Override // com.ninja.engine.AbstractC3780oOo00O0
    public void OooOOOO(View view, @InterfaceC1485da C2247o0000OOO c2247o0000OOO) {
        if (!C3722oOOoOoO.OooO00o(this.OooO0oo)) {
            c2247o0000OOO.o0000oOO(Spinner.class.getName());
        }
        if (c2247o0000OOO.o00000OO()) {
            c2247o0000OOO.o000O0o0(null);
        }
    }

    @Override // com.ninja.engine.AbstractC3780oOo00O0
    @SuppressLint({"WrongConstant"})
    public void OooOOOo(View view, @InterfaceC1485da AccessibilityEvent accessibilityEvent) {
        if (!this.OooOOOo.isEnabled() || C3722oOOoOoO.OooO00o(this.OooO0oo)) {
            return;
        }
        boolean z = (accessibilityEvent.getEventType() == 32768 || accessibilityEvent.getEventType() == 8) && this.OooOOO && !this.OooO0oo.isPopupShowing();
        if (accessibilityEvent.getEventType() == 1 || z) {
            OoooO00();
            OoooO0();
        }
    }

    @Override // com.ninja.engine.AbstractC3780oOo00O0
    public void OooOOoo() {
        Oooo000();
        this.OooOOOo = (AccessibilityManager) this.OooO0OO.getSystemService("accessibility");
    }

    @Override // com.ninja.engine.AbstractC3780oOo00O0
    @SuppressLint({"ClickableViewAccessibility"})
    public void OooOo0() {
        AutoCompleteTextView autoCompleteTextView = this.OooO0oo;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener(null);
            if (OooOOoo) {
                this.OooO0oo.setOnDismissListener(null);
            }
        }
    }

    @Override // com.ninja.engine.AbstractC3780oOo00O0
    public boolean OooOo00() {
        return true;
    }

    public final ValueAnimator OooOooo(int i, float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.OooO0oO);
        valueAnimatorOfFloat.setDuration(i);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.ninja.engine.oOOOoooo
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.OooO00o.Oooo0(valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void Oooo() {
        this.OooO0oo.setOnTouchListener(new View.OnTouchListener() { // from class: com.ninja.engine.oOOo0000
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.OooOOoo.Oooo0o(view, motionEvent);
            }
        });
        if (OooOOoo) {
            this.OooO0oo.setOnDismissListener(new AutoCompleteTextView.OnDismissListener() { // from class: com.ninja.engine.oOOo000
                @Override // android.widget.AutoCompleteTextView.OnDismissListener
                public final void onDismiss() {
                    this.OooO00o.Oooo0oO();
                }
            });
        }
        this.OooO0oo.setThreshold(0);
    }

    public final /* synthetic */ void Oooo0(ValueAnimator valueAnimator) {
        this.OooO0Oo.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public final boolean Oooo00O() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.OooOOOO;
        return jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300;
    }

    public final /* synthetic */ void Oooo00o() {
        boolean zIsPopupShowing = this.OooO0oo.isPopupShowing();
        Oooo0oo(zIsPopupShowing);
        this.OooOOO0 = zIsPopupShowing;
    }

    public final /* synthetic */ boolean Oooo0o(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            if (Oooo00O()) {
                this.OooOOO0 = false;
            }
            OoooO00();
            OoooO0();
        }
        return false;
    }

    public final /* synthetic */ void Oooo0o0(boolean z) {
        AutoCompleteTextView autoCompleteTextView = this.OooO0oo;
        if (autoCompleteTextView == null || C3722oOOoOoO.OooO00o(autoCompleteTextView)) {
            return;
        }
        C1864jG.o000o0O(this.OooO0Oo, z ? 2 : 1);
    }

    public final /* synthetic */ void Oooo0oO() {
        OoooO0();
        Oooo0oo(false);
    }

    public final void Oooo0oo(boolean z) {
        if (this.OooOOO != z) {
            this.OooOOO = z;
            this.OooOOo.cancel();
            this.OooOOo0.start();
        }
    }

    public final void OoooO0() {
        this.OooOOO0 = true;
        this.OooOOOO = System.currentTimeMillis();
    }

    public final void OoooO00() {
        if (this.OooO0oo == null) {
            return;
        }
        if (Oooo00O()) {
            this.OooOOO0 = false;
        }
        if (this.OooOOO0) {
            this.OooOOO0 = false;
            return;
        }
        if (OooOOoo) {
            Oooo0oo(!this.OooOOO);
        } else {
            this.OooOOO = !this.OooOOO;
            OooOOo();
        }
        if (!this.OooOOO) {
            this.OooO0oo.dismissDropDown();
        } else {
            this.OooO0oo.requestFocus();
            this.OooO0oo.showDropDown();
        }
    }
}
