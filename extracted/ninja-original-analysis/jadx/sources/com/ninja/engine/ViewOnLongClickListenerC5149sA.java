package com.ninja.engine;

import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;

/* JADX INFO: renamed from: com.ninja.engine.sA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class ViewOnLongClickListenerC5149sA implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {
    public static final String OooOoo = "TooltipCompatHandler";
    public static final long OooOooO = 2500;
    public static final long OooOooo = 15000;
    public static final long Oooo000 = 3000;
    public static ViewOnLongClickListenerC5149sA Oooo00O;
    public static ViewOnLongClickListenerC5149sA Oooo00o;
    public final View OooOOoo;
    public int OooOo;
    public final int OooOo0;
    public final CharSequence OooOo00;
    public final Runnable OooOo0O = new Runnable() { // from class: com.ninja.engine.qA
        @Override // java.lang.Runnable
        public final void run() {
            this.OooOOoo.OooO0o0();
        }
    };
    public final Runnable OooOo0o = new Runnable() { // from class: com.ninja.engine.rA
        @Override // java.lang.Runnable
        public final void run() {
            this.OooOOoo.OooO0Oo();
        }
    };
    public C5270uA OooOoO;
    public int OooOoO0;
    public boolean OooOoOO;
    public boolean OooOoo0;

    public ViewOnLongClickListenerC5149sA(View view, CharSequence charSequence) {
        this.OooOOoo = view;
        this.OooOo00 = charSequence;
        this.OooOo0 = C2179nG.OooO0oO(ViewConfiguration.get(view.getContext()));
        OooO0OO();
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    public static void OooO0oO(ViewOnLongClickListenerC5149sA viewOnLongClickListenerC5149sA) {
        ViewOnLongClickListenerC5149sA viewOnLongClickListenerC5149sA2 = Oooo00O;
        if (viewOnLongClickListenerC5149sA2 != null) {
            viewOnLongClickListenerC5149sA2.OooO0O0();
        }
        Oooo00O = viewOnLongClickListenerC5149sA;
        if (viewOnLongClickListenerC5149sA != null) {
            viewOnLongClickListenerC5149sA.OooO0o();
        }
    }

    public static void OooO0oo(View view, CharSequence charSequence) {
        ViewOnLongClickListenerC5149sA viewOnLongClickListenerC5149sA = Oooo00O;
        if (viewOnLongClickListenerC5149sA != null && viewOnLongClickListenerC5149sA.OooOOoo == view) {
            OooO0oO(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new ViewOnLongClickListenerC5149sA(view, charSequence);
            return;
        }
        ViewOnLongClickListenerC5149sA viewOnLongClickListenerC5149sA2 = Oooo00o;
        if (viewOnLongClickListenerC5149sA2 != null && viewOnLongClickListenerC5149sA2.OooOOoo == view) {
            viewOnLongClickListenerC5149sA2.OooO0Oo();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    public void OooO(boolean z) {
        long longPressTimeout;
        long j;
        long j2;
        if (this.OooOOoo.isAttachedToWindow()) {
            OooO0oO(null);
            ViewOnLongClickListenerC5149sA viewOnLongClickListenerC5149sA = Oooo00o;
            if (viewOnLongClickListenerC5149sA != null) {
                viewOnLongClickListenerC5149sA.OooO0Oo();
            }
            Oooo00o = this;
            this.OooOoOO = z;
            C5270uA c5270uA = new C5270uA(this.OooOOoo.getContext());
            this.OooOoO = c5270uA;
            c5270uA.OooO0o0(this.OooOOoo, this.OooOo, this.OooOoO0, this.OooOoOO, this.OooOo00);
            this.OooOOoo.addOnAttachStateChangeListener(this);
            if (this.OooOoOO) {
                j2 = OooOooO;
            } else {
                if ((C1864jG.o000000o(this.OooOOoo) & 1) == 1) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j = Oooo000;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j = OooOooo;
                }
                j2 = j - longPressTimeout;
            }
            this.OooOOoo.removeCallbacks(this.OooOo0o);
            this.OooOOoo.postDelayed(this.OooOo0o, j2);
        }
    }

    public final void OooO0O0() {
        this.OooOOoo.removeCallbacks(this.OooOo0O);
    }

    public final void OooO0OO() {
        this.OooOoo0 = true;
    }

    public void OooO0Oo() {
        if (Oooo00o == this) {
            Oooo00o = null;
            C5270uA c5270uA = this.OooOoO;
            if (c5270uA != null) {
                c5270uA.OooO0OO();
                this.OooOoO = null;
                OooO0OO();
                this.OooOOoo.removeOnAttachStateChangeListener(this);
            }
        }
        if (Oooo00O == this) {
            OooO0oO(null);
        }
        this.OooOOoo.removeCallbacks(this.OooOo0o);
    }

    public final void OooO0o() {
        this.OooOOoo.postDelayed(this.OooOo0O, ViewConfiguration.getLongPressTimeout());
    }

    public final /* synthetic */ void OooO0o0() {
        OooO(false);
    }

    public final boolean OooOO0(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (!this.OooOoo0 && Math.abs(x - this.OooOo) <= this.OooOo0 && Math.abs(y - this.OooOoO0) <= this.OooOo0) {
            return false;
        }
        this.OooOo = x;
        this.OooOoO0 = y;
        this.OooOoo0 = false;
        return true;
    }

    @Override // android.view.View.OnHoverListener
    public boolean onHover(View view, MotionEvent motionEvent) {
        if (this.OooOoO != null && this.OooOoOO) {
            return false;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.OooOOoo.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                OooO0OO();
                OooO0Oo();
            }
        } else if (this.OooOOoo.isEnabled() && this.OooOoO == null && OooOO0(motionEvent)) {
            OooO0oO(this);
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        this.OooOo = view.getWidth() / 2;
        this.OooOoO0 = view.getHeight() / 2;
        OooO(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        OooO0Oo();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }
}
